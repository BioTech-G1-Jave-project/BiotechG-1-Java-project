try{document.documentElement.dataset.theme=localStorage.getItem("sit-lab-theme")==="dark"?"dark":"light"}catch(e){document.documentElement.dataset.theme="light"}

document.querySelectorAll('[data-filter]').forEach(input => {
  const table = input.closest('.panel').querySelector('tbody');
  input.addEventListener('input', () => {
    const query = input.value.trim().toLowerCase();
    for (const row of table.rows) row.hidden = !row.textContent.toLowerCase().includes(query);
  });
});

(()=>{const root=document.documentElement;const buttons=[...document.querySelectorAll('.theme-toggle')];function apply(theme,save){root.dataset.theme=theme;for(const b of buttons){const dark=theme==='dark';b.setAttribute('aria-pressed',String(dark));b.setAttribute('aria-label',dark?'Switch to light mode':'Switch to dark mode');b.title=dark?'Switch to light mode':'Switch to dark mode';b.querySelector('span').textContent=dark?'Light mode':'Dark mode'}if(save){try{localStorage.setItem('sit-lab-theme',theme)}catch(e){}}}for(const b of buttons)b.addEventListener('click',()=>apply(root.dataset.theme==='dark'?'light':'dark',true));apply(root.dataset.theme||'light',false)})();

(() => {
  const bar = document.querySelector('aside.top-navigation');
  if (!bar) return;
  let anchor = position(), queued = false;
  function position() {
    return Math.max(0, Math.min(window.scrollY, document.documentElement.scrollHeight - window.innerHeight));
  }
  function reveal() { bar.classList.remove('nav-retracted'); }
  function reset() {
    anchor = position();
    reveal();
  }
  function update() {
    queued = false;
    const y = position();
    if (document.body.classList.contains('entry-mode') || y <= 8) {
      anchor = y; reveal(); return;
    }
    // Track the extreme position since the last transition rather than
    // restarting on each tiny direction change (trackpad jitter).
    if (bar.classList.contains('nav-retracted')) {
      anchor = Math.max(anchor, y);
      if (anchor - y >= 6) { reveal(); anchor = y; }
    } else {
      anchor = Math.min(anchor, y);
      if (y - anchor >= 18 && y > bar.offsetHeight && !bar.querySelector(':focus-visible')) {
        bar.classList.add('nav-retracted'); anchor = y;
      }
    }
  }
  window.addEventListener('scroll', () => {
    if (!queued) { queued = true; requestAnimationFrame(update); }
  }, {passive: true});
  window.addEventListener('hashchange', reset);
  window.addEventListener('pageshow', reset);
  bar.addEventListener('focusin', reset);
  reset();
})();

const toggle=document.querySelector('#password-toggle');if(toggle){toggle.addEventListener('click',()=>{const p=document.querySelector('#login-password');const show=p.type==='password';p.type=show?'text':'password';toggle.textContent=show?'Hide':'Show';toggle.setAttribute('aria-pressed',String(show));});}
const catalogue=document.querySelector('[data-catalogue]');if(catalogue){const search=catalogue.querySelector('#student-search'),category=catalogue.querySelector('#student-category'),status=catalogue.querySelector('#student-availability'),rows=[...catalogue.querySelectorAll('tbody tr')].filter(r=>!r.querySelector('.empty'));for(const c of [...new Set(rows.map(r=>r.cells[2].textContent))].sort())category.add(new Option(c,c));function filter(){let count=0;for(const row of rows){const match=[0,1,2].some(i=>row.cells[i].textContent.toLowerCase().includes(search.value.trim().toLowerCase()))&&(!category.value||row.cells[2].textContent===category.value)&&(!status.value||row.cells[6].textContent===status.value);row.hidden=!match;if(match)count++;}catalogue.querySelector('#student-results').textContent=`Showing ${count} of ${rows.length} equipment items`;catalogue.querySelector('#student-empty').hidden=count!==0||rows.length===0;}search.addEventListener('input',filter);category.addEventListener('change',filter);status.addEventListener('change',filter);catalogue.querySelector('#student-reset').addEventListener('click',()=>{search.value=category.value=status.value='';filter();search.focus();});filter();}

(()=>{const splash=document.getElementById('sit-splash');if(!splash)return;const reduced=matchMedia('(prefers-reduced-motion: reduce)').matches;const nav=performance.getEntriesByType('navigation')[0];if(reduced||location.pathname!=='/'||location.search||document.referrer.startsWith(location.origin)&&nav?.type!=='reload'){splash.remove();return;}splash.hidden=false;document.body.setAttribute('aria-busy','true');const entry=document.querySelector('.entry');if(entry)entry.inert=true;setTimeout(()=>{splash.classList.add('leaving');setTimeout(()=>{splash.remove();document.body.removeAttribute('aria-busy');if(entry)entry.inert=false;},660)},3850);})();
// Single protected institutional ID input for student self-registration.
function bindStudentRegistrationId(form) {
  const role = form.elements.role, id = form.elements.id;
  const label = form.querySelector('#registration-id-label');
  const prefix = 'SIT-ST-20', format = 'SIT-ST-20[0-9]{2}-[0-9]{5}';
  const student = () => role.value.toLowerCase() === 'student';
  let previousRole = '', lastValid = '';
  function setValue(value, caret = value.length) {
    id.value = value; lastValid = value;
    if (document.activeElement === id) id.setSelectionRange(caret, caret);
  }
  function update() {
    const current = role.value;
    if (current !== previousRole && (student() || previousRole.toLowerCase() === 'student')) setValue('');
    previousRole = current;
    label.textContent = student() ? 'Institutional Student ID' : 'Username';
    id.placeholder = student() ? 'Enter your institutional ID' : 'Enter your username';
    id.maxLength = student() ? 17 : 80;
    if (student()) { id.pattern = format; id.title = 'Use SIT-ST-20XX-XXXXX, e.g. SIT-ST-2030-00071'; }
    else { id.removeAttribute('pattern'); id.removeAttribute('title'); }
    if (student() && document.activeElement === id && !id.value) setValue(prefix);
  }
  function clampSelection() {
    if (!student()) return;
    if (id.selectionStart < prefix.length) id.setSelectionRange(prefix.length, Math.max(prefix.length, id.selectionEnd));
  }
  id.addEventListener('focus', () => {
    if (!student()) return;
    if (!id.value.startsWith(prefix)) setValue(prefix);
    else { lastValid = id.value; id.setSelectionRange(id.value.length, id.value.length); }
  });
  id.addEventListener('click', clampSelection);
  id.addEventListener('keydown', e => {
    if (!student()) return;
    clampSelection();
    if ((e.key === 'Backspace' && id.selectionStart === prefix.length && id.selectionEnd === prefix.length) || (e.key === 'ArrowLeft' && id.selectionStart === prefix.length && id.selectionEnd === prefix.length)) e.preventDefault();
    if (e.key === 'Home' && !e.shiftKey) { e.preventDefault(); id.setSelectionRange(prefix.length, prefix.length); }
  });
  id.addEventListener('beforeinput', e => {
    if (!student()) return;
    clampSelection();
    if (e.inputType.startsWith('delete') && id.selectionStart === prefix.length && id.selectionEnd === prefix.length && e.inputType.includes('Backward')) e.preventDefault();
    if (e.data && e.inputType.startsWith('insert') && /[^0-9-]/.test(e.data)) e.preventDefault();
  });
  id.addEventListener('paste', e => {
    if (!student()) return;
    e.preventDefault(); clampSelection();
    let incoming = e.clipboardData.getData('text').trim();
    if (incoming.startsWith(prefix)) { setValue(prefix + incoming.slice(prefix.length).replace(/[^0-9-]/g, '').slice(0, 8)); return; }
    incoming = incoming.replace(/[^0-9-]/g, '');
    const start = id.selectionStart, end = id.selectionEnd;
    const next = (id.value.slice(0, start) + incoming + id.value.slice(end)).slice(0, 17);
    setValue(next, Math.min(start + incoming.length, next.length));
  });
  id.addEventListener('input', () => {
    if (!student()) return;
    if (!id.value.startsWith(prefix)) { setValue(lastValid.startsWith(prefix) ? lastValid : prefix); return; }
    const cursor = id.selectionStart;
    const clean = prefix + id.value.slice(prefix.length).replace(/[^0-9-]/g, '').slice(0, 8);
    if (clean !== id.value) setValue(clean, Math.min(clean.length, Math.max(prefix.length, cursor)));
    else lastValid = clean;
  });
  role.addEventListener('change', update);
  update();
  return update;
}
(()=>{const form=document.getElementById('registration-form');if(!form)return;bindStudentRegistrationId(form);const role=form.elements.role,year=form.elements.year;function update(){const student=role.value==='Student';year.closest('label').hidden=!student;year.required=student;year.disabled=!student;}role.addEventListener('change',update);update();for(const name of ['password','confirm']){form.elements[name].minLength=12;form.elements[name].maxLength=128;form.elements[name].autocomplete='new-password';}})();
