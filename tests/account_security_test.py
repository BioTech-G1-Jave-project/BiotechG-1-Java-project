"""Account management, recovery, concurrent transaction and backup checks on temporary state."""
import html, http.cookiejar, re, subprocess, tempfile, time, urllib.request, urllib.parse, urllib.error, socket, os, concurrent.futures
from pathlib import Path
count=0
def check(condition,label):
    global count
    assert condition,label
    count+=1;print('PASS:',label,flush=True)
def client():return urllib.request.build_opener(urllib.request.HTTPCookieProcessor(http.cookiejar.CookieJar()))
with tempfile.TemporaryDirectory() as tmp:
    path=Path(tmp);data=path/'state.dat';fixture=path/'RecoveryFixture.java'
    fixture.write_text('''import java.nio.file.*; public class RecoveryFixture { public static void main(String[] a)throws Exception { BackendState s=new BackendState(); User t=new Technician("T1","Technician One","t1@lab.edu","Lab",true);t.setPassword("TechnicianPass123",false);s.users.addUser(t);User t2=new Technician("T2","Technician Two","t2@lab.edu","Lab",true);t2.setPassword("TechnicianPass123",false);s.users.addUser(t2);for(String id:new String[]{"S1","S2"}){User u=new Student(id,"Student "+id,id+"@lab.edu","Biology",true,id,2,true);u.setPassword("StudentPass123",false);s.users.addUser(u);}User f=new Faculty("F1","Faculty One","f1@lab.edu","Physics",true);f.setPassword("FacultyPass123",false);s.users.addUser(f);User inactive=new Faculty("I1","Inactive","i1@lab.edu","Physics",false);inactive.setPassword("FacultyPass123",false);s.users.addUser(inactive);s.inventory.addEquipment(new Equipment("EQ-0001","Microscope","Optics","","Brand","Model","",new Location(1,1,1),true,EquipmentStatus.AVAILABLE));s.recoveryRequests().put("S2",new RecoveryRequest("S2",0));s.save(Path.of(a[0]));}}''')
    subprocess.run(['javac','--release','17','-cp','build','-d',tmp,str(fixture)],check=True)
    subprocess.run(['java','-cp','build'+os.pathsep+tmp,'RecoveryFixture',str(data)],check=True,stdout=subprocess.DEVNULL)
    with socket.socket() as sock:sock.bind(('127.0.0.1',0));port=sock.getsockname()[1]
    base=f'http://127.0.0.1:{port}'
    def req(c,url='/',fields=None,headers=None):
        request=urllib.request.Request(base+url,None if fields is None else urllib.parse.urlencode(fields).encode(),headers or {})
        try:
            with c.open(request,timeout=15) as r:return r.status,r.read().decode(),r.geturl(),r.headers
        except urllib.error.HTTPError as e:return e.code,e.read().decode(),e.geturl(),e.headers
    def login(c,uid,role,pw):return req(c,'/login',dict(username=uid,role=role,password=pw))
    def post(c,page,action,**fields):
        r=req(c,'/?page='+page);assert r[0]==200
        token=html.unescape(re.search(r"name='token' value='([^']+)'",r[1])[1]);return req(c,'/?page='+page,dict(token=token,action=action,**fields))
    def ok(r):return '&ok=' in r[2]
    def start():
        proc=subprocess.Popen(['java','-cp','build','LabWeb',str(port),str(data)],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
        for _ in range(150):
            try:req(client());return proc
            except OSError:time.sleep(.05)
        proc.terminate();raise RuntimeError('server startup failed')
    def recovery(c,uid,email,role='Student'):return req(c,'/recover',dict(id=uid,email=email,role=role))
    def recovery_section(c):return req(c,'/?page=Users')[1].split('Password recovery requests',1)[1].split('Registration requests',1)[0]
    def stop(p):p.terminate();p.wait(timeout=10)
    t=client();s=client();f=client();s2=client();anon=client()
    p=start()
    try:
        check('Forgot your password?' in req(anon)[1],'forgot password link')
        check('Request password reset' in req(anon,'/recover')[1],'recovery form available')
        check(req(anon,'/recover',dict(id='S1',email='s1@lab.edu',role='Student'),{'Origin':'https://other.example'})[0]==403,'foreign origin recovery denied')
        check(req(anon,'/recover',dict(id='S1',email='s1@lab.edu',role='Student'),{'Sec-Fetch-Site':'cross-site'})[0]==403,'cross-site recovery denied')
        wrong=recovery(anon,'S1','wrong@lab.edu');unknown=recovery(anon,'MISSING','missing@lab.edu');tech=recovery(anon,'T1','t1@lab.edu','Technician');inactive=recovery(anon,'I1','i1@lab.edu','Faculty')
        check(wrong[1]==unknown[1]==tech[1]==inactive[1],'uniform response for ineligible accounts')
        check(login(t,'T1','Technician','TechnicianPass123')[0]==200,'technician authenticated')
        check('No records yet.' in recovery_section(t),'wrong identity, expired request and technician not queued')
        good=recovery(anon,'S1','s1@lab.edu');check(good[1]==unknown[1],'valid request has same public response')
        check(recovery(anon,'S1','s1@lab.edu')[0]==200 and recovery_section(t).count('Student S1')==1,'duplicate request coalesced')
        check(recovery(anon,'F1','f1@lab.edu','Faculty')[0]==200,'faculty recovery request')
        check(login(s,'S1','Student','StudentPass123')[0]==200,'request does not disable existing credentials')
        check(login(s2,'S2','Student','StudentPass123')[0]==200,'second student login')
        check(login(f,'F1','Faculty','FacultyPass123')[0]==200,'faculty login')
        check('Institutional email' in req(s,'/?page=Account')[1] and 'Safety clearance' in req(s,'/?page=Account')[1],'student profile shows institutional details')
        check('Appearance' in req(f,'/?page=Account')[1] and 'Faculty One' in req(f,'/?page=Account')[1],'faculty profile and theme preferences')
        check(not ok(post(s,'Account','profile',name='New Name',oldPassword='wrong')),'profile requires current password')
        check(ok(post(s,'Account','profile',name='Updated Student',oldPassword='StudentPass123',id='T1',role='Technician',email='other@lab.edu',cleared='false')),'profile change uses session identity')
        profile=req(s,'/?page=Account')[1];check('Updated Student' in profile and 'S1@lab.edu' in profile and 'Technician One' not in profile and 'Cleared' in profile,'profile cannot edit role, email or clearance')
        check(not ok(post(s,'Account','completeRecovery',id='S1',verified='true',oldPassword='StudentPass123',password='NewTemporary123',confirm='NewTemporary123')),'student cannot reset through recovery queue')
        check(not ok(post(t,'Users','completeRecovery',id='S1',verified='false',oldPassword='TechnicianPass123',password='NewTemporary123',confirm='NewTemporary123')),'verification required')
        check(not ok(post(t,'Users','completeRecovery',id='S1',verified='true',oldPassword='wrong',password='NewTemporary123',confirm='NewTemporary123')),'technician reauthentication required')
        check(not ok(post(t,'Users','completeRecovery',id='S1',verified='true',oldPassword='TechnicianPass123',password='NewTemporary123',confirm='MismatchPass123')),'reset confirmation required')
        check(not ok(post(t,'Users','resetPassword',id='T2',verified='true',oldPassword='TechnicianPass123',password='NewTemporary123',confirm='NewTemporary123')),'remote technician reset denied')
        check(not ok(post(t,'Users','completeRecovery',id='S2',verified='true',oldPassword='TechnicianPass123',password='NewTemporary123',confirm='NewTemporary123')),'expired or missing recovery denied')
        check(req(anon,'/data/lab-state.dat')[0]==404,'data not served over HTTP')
        headers=req(anon)[3];check(headers['Cache-Control']=='no-store' and headers['X-Frame-Options']=='DENY' and headers['Referrer-Policy']=='same-origin','security headers')
        other=subprocess.run(['java','-cp','build','LabWeb',str(port+1),str(data)],capture_output=True,timeout=10);check(other.returncode!=0 and b'State is in use' in other.stderr,'second server cannot open same state')
        backup=subprocess.run(['java','-cp','build','BackupState',str(data),str(path/'backups')],capture_output=True,timeout=10);check(backup.returncode!=0 and b'State is in use' in backup.stderr,'backup blocked while server running')
        for _ in range(5):check(login(client(),'S2','Student','wrong')[0]==401,'failed login rejected')
        check(login(client(),'S2','Student','StudentPass123')[0]==429,'per-account login throttling')
        check(login(client(),'T1','Technician','TechnicianPass123')[0]==200,'unrelated account still signs in')
        for _ in range(3):recovery(anon,'unknown','unknown@lab.edu')
        check(recovery(anon,'unknown','unknown@lab.edu')[0]==429,'recovery request rate limit')
    finally:stop(p)
    p=start()
    try:
        check(login(t,'T1','Technician','TechnicianPass123')[0]==200,'technician signs in after restart')
        check('Updated Student' in recovery_section(t) and 'Faculty One' in recovery_section(t),'recovery requests and profile persist')
        check(login(s,'S1','Student','StudentPass123')[0]==200,'existing session before password reset')
        check(ok(post(t,'Users','completeRecovery',id='S1',verified='true',oldPassword='TechnicianPass123',password='NewTemporary123',confirm='NewTemporary123')),'verified technician recovery completed')
        check('Updated Student' not in recovery_section(t),'completed request removed')
        check('Sign in' in req(s)[1],'reset revokes prior session')
        check(login(s,'S1','Student','StudentPass123')[0]==401,'old password rejected')
        check('Change your temporary password' in login(s,'S1','Student','NewTemporary123')[1],'temporary password requires change')
        check(not ok(post(s,'Account','profile',name='Bypass',oldPassword='NewTemporary123')),'temporary password gate blocks profile writes')
        check('Password updated' in post(s,'Account','password',oldPassword='NewTemporary123',password='RecoveredPass456',confirm='RecoveredPass456')[1],'recovered account changes password')
        check(login(s,'S1','Student','RecoveredPass456')[0]==200,'recovered account signs in')
        check(ok(post(t,'Users','dismissRecovery',id='F1')),'technician dismisses request')
        check('No records yet.' in recovery_section(t),'dismissed request removed')
        check(login(f,'F1','Faculty','FacultyPass123')[0]==200,'dismissal leaves credentials unchanged')
        check(login(s2,'S2','Student','StudentPass123')[0]==200,'second borrower login')
        with concurrent.futures.ThreadPoolExecutor(max_workers=2) as ex:
            results=list(ex.map(lambda c:post(c,'Loans','borrow',id='EQ-0001',date='2026-12-22'),[s,s2]))
        check(sum(ok(r) for r in results)==1,'simultaneous borrowers cannot double-book equipment')
        check(b'NewTemporary123' not in data.read_bytes() and b'RecoveredPass456' not in data.read_bytes(),'recovery credentials not stored plaintext')
    finally:stop(p)
    backups=path/'backups';subprocess.run(['java','-cp','build','BackupState',str(data),str(backups)],check=True,stdout=subprocess.DEVNULL)
    files=list(backups.glob('*.dat'));check(len(files)==1 and files[0].read_bytes()==data.read_bytes(),'offline verified backup matches current state')
    # Restore into a separate test path; never overwrite the original state.
    original=data;data=path/'restored.dat';data.write_bytes(files[0].read_bytes());p=start()
    try:
        restored=client();check(login(restored,'S1','Student','RecoveredPass456')[0]==200,'restored backup retains new credentials')
        check('Updated Student' in req(restored,'/?page=Account')[1],'restored profile')
        check('BORROWED' in req(restored,'/?page=Equipment')[1],'restored inventory status')
    finally:stop(p)
print(f'Passed: {count}; Failed: 0')
