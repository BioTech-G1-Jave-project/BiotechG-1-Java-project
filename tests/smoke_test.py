"""Authenticated HTTP integration tests; temporary records only."""
import html, http.cookiejar, re, subprocess, tempfile, time, urllib.request, urllib.parse, urllib.error, socket
from pathlib import Path
count=0
def check(condition, label):
    global count
    assert condition,label
    count+=1; print('PASS:',label)
with tempfile.TemporaryDirectory() as tmp:
    path=Path(tmp); data=str(path/'state.dat')
    fixture=path/'Fixture.java'
    fixture.write_text('''import java.nio.file.*; public class Fixture { public static void main(String[] a)throws Exception { BackendState s=new BackendState(); User t=new Technician("T1","Lab technician","t1@lab.edu","Lab",true);t.setPassword("TechnicianPass123",false);s.users.addUser(t);s.save(Path.of(a[0]));}}''')
    subprocess.run(['javac','-cp','build','-d',tmp,str(fixture)],check=True)
    import os
    subprocess.run(['java','-cp','build'+os.pathsep+tmp,'Fixture',data],check=True)
    with socket.socket() as sock:
        sock.bind(('127.0.0.1',0));port=sock.getsockname()[1]
    base=f'http://127.0.0.1:{port}'
    def client():return urllib.request.build_opener(urllib.request.HTTPCookieProcessor(http.cookiejar.CookieJar()))
    def req(c,url='/',fields=None):
        try:
            with c.open(base+url,None if fields is None else urllib.parse.urlencode(fields).encode(),timeout=10) as r:return r.status,r.read().decode(),r.geturl()
        except urllib.error.HTTPError as e:return e.code,e.read().decode(),e.geturl()
    def login(c,uid,role,pw):return req(c,'/login',dict(username=uid,role=role,password=pw))
    def post(c,page,action,**fields):
        status,body,_=req(c,'/?page='+page);assert status==200
        token=html.unescape(re.search(r"name='token' value='([^']+)'",body)[1]);return req(c,'/?page='+page,dict(token=token,action=action,**fields))
    def ok(r):return '&ok=' in r[2]
    def start():
        proc=subprocess.Popen(['java','-cp','build','LabWeb',str(port),data],stdout=subprocess.DEVNULL,stderr=subprocess.DEVNULL)
        for _ in range(100):
            try:req(client());return proc
            except OSError:time.sleep(.05)
        proc.terminate();raise RuntimeError('server startup failed')
    p=start()
    try:
        t=client();s=client();f=client();s2=client()
        check('Sign in' in req(t)[1],'anonymous landing is login')
        applicant=client()
        def application(uid,role='Student',**extra):
            fields=dict(id=uid,role=role,name='Applicant '+uid,email=uid+'@lab.edu',department='Biology',year=1,password='ApplicantPass123',confirm='ApplicantPass123');fields.update(extra);return req(applicant,'/register',fields)
        check('Create an account' in req(applicant)[1] and 'Create an account' in req(applicant,'/register')[1],'registration accessible from login')
        check('studentNumber' not in req(applicant,'/register')[1], 'no separate student number on public form')
        check(application('SIT-ST-2030-ABC71')[0]==400,'student ID rejects letters in suffix')
        check(application('2030-00071')[0]==400,'student ID rejects missing prefix')
        check(application('SIT-ST-2030-0071')[0]==400,'student ID rejects wrong digit count')
        check(application('SIT-ST-203000071')[0]==400,'student ID rejects missing hyphen')
        check('sit-splash' in req(applicant)[1],'startup splash markup')
        check(application('SIT-ST-2030-00071')[0]==200,'student self-registration')
        check(application('SIT-ST-2030-00071')[0]==400,'duplicate pending ID rejected')
        check(application('SIT-ST-2030-00072',email='sit-st-2030-00071@lab.edu')[0]==400,'duplicate pending email rejected')
        check(application('R3','Technician')[0]==400,'public technician registration forbidden')
        check(application('SIT-ST-2030-00074',confirm='DifferentPass123')[0]==400,'mismatched confirmation rejected')
        check(application('R5','Faculty')[0]==200,'faculty self-registration')
        check(login(applicant,'SIT-ST-2030-00071','Student','ApplicantPass123')[0]==401,'pending applicant cannot sign in')

        check(req(t,'/?page=Users',{'action':'addUser'})[0]==401,'anonymous mutation denied')
        check(login(t,'T1','Student','TechnicianPass123')[0]==401,'wrong role denied')
        check(login(t,'T1','Technician','incorrect')[0]==401,'wrong password denied')
        check('Lab technician' in login(t,'T1','Technician','TechnicianPass123')[1],'technician login')
        check(req(t,'/?page=Reports')[0]==403,'technician report restriction')
        for uid,role in [('S1','Student'),('S2','Student'),('F1','Faculty')]:
            check(ok(post(t,'Users','addUser',id=uid,role=role,name=uid,email=uid+'@lab.edu',department='Lab',active='true',studentNumber=uid,year=1,cleared='true',password='TemporaryPass123')), 'register '+uid)
        fields=dict(id='EQ-0001',name='Microscope',category='Optics',description='Test',manufacturer='Olympus',model='CX23',purchase='',building=1,floor=1,room=1,students='true')
        check(ok(post(t,'Equipment','addEquipment',**fields)),'technician register equipment')
        for c,uid,role in [(s,'S1','Student'),(s2,'S2','Student'),(f,'F1','Faculty')]:
            check('Change your temporary password' in login(c,uid,role,'TemporaryPass123')[1],'temporary password gate '+uid)
            check('Change your temporary password' in req(c,'/?page=Equipment')[1],'gate prevents equipment access '+uid)
            check('Password updated' in post(c,'Account','password',oldPassword='TemporaryPass123',password='PersonalPass456',confirm='PersonalPass456')[1],'password change '+uid)
            check('Welcome' in login(c,uid,role,'PersonalPass456')[1],'new password login '+uid)
        check(req(s,'/?page=Users')[0]==403,'student cannot view users')
        check(req(s,'/?page=Reports')[0]==403,'student cannot view reports')
        check('Equipment by status' in req(f,'/?page=Reports')[1],'faculty reports available')
        check('Register equipment' not in req(s,'/?page=Equipment')[1],'student catalogue read-only controls')
        check(not ok(post(s,'Equipment','addEquipment',actor='T1',**dict(fields,id='EQ-0002'))),'forged technician action denied')
        check(req(s,'/?page=Equipment',dict(action='borrow',token='fake'))[0]==403,'invalid CSRF token denied')
        check(ok(post(s,'Loans','borrow',user='S2',id='EQ-0001',date='2026-12-19')),'borrow bound to session despite forged user')
        check('On loan' in req(s,'/?page=Loans')[1] and 'On loan' not in req(s2,'/?page=Loans')[1],'personal loan visibility')
        check(ok(post(s2,'Reservations','reserve',id='EQ-0001',date='2026-12-19')),'reservation')
        check('S2' not in req(s,'/?page=Reservations')[1],'personal reservation visibility')
        check(not ok(post(s2,'Loans','return',user='S1',id='EQ-0001',date='2026-12-19')),'cannot return another user loan')
        check(ok(post(t,'Loans','return',user='S1',id='EQ-0001',date='2026-12-19')),'technician processes return')
        check(ok(post(t,'Users','resetPassword',id='S2',password='ResetPassword123',confirm='ResetPassword123',oldPassword='TechnicianPass123',verified='true')),'technician resets password')
        check('Sign in' in req(s2)[1],'password reset invalidates session')
        check(ok(post(t,'Users','active',id='S1',active='false')),'deactivate account')
        check('Sign in' in req(s)[1],'deactivation invalidates session')
        check(login(s,'S1','Student','PersonalPass456')[0]==401,'inactive login denied')
        check('Sign in' in post(f,'Account','logout')[1],'logout')
        check('Sign in' in req(f,'/?page=Reports')[1],'logged out cannot access reports')
    finally:p.terminate();p.wait()
    p=start()
    try:
        t=client();check('Lab technician' in login(t,'T1','Technician','TechnicianPass123')[1],'credentials survive restart')
        check('Microscope' in req(t,'/?page=Equipment')[1],'inventory survives restart')
        check('Applicant SIT-ST-2030-00071' in req(t,'/?page=Users')[1] and 'Applicant R5' in req(t,'/?page=Users')[1],'pending registrations survive restart')
        check(ok(post(t,'Users','approveRegistration',id='SIT-ST-2030-00071')),'technician approves student')
        check(ok(post(t,'Users','rejectRegistration',id='R5')),'technician rejects faculty request')
        check('Welcome' in login(applicant,'SIT-ST-2030-00071','Student','ApplicantPass123')[1],'approved account can sign in with original password')
        check(not ok(post(applicant,'Account','approveRegistration',id='R5')),'student cannot approve requests')
        check(login(client(),'R5','Faculty','ApplicantPass123')[0]==401,'rejected account cannot sign in')
        check('Not cleared' in req(t,'/?page=Users')[1],'student safety clearance remains separate')
        check(b'ApplicantPass123' not in Path(data).read_bytes(),'registration password not stored in plaintext')
    finally:p.terminate();p.wait()
print(f'Passed: {count}; Failed: 0')
