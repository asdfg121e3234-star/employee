// employee.js
importHeaderAndSidebar();
function importHeaderAndSidebar() {
    fetch('components/header.html').then(r => r.text()).then(html => {
        document.getElementById('header').innerHTML = html;
    });
    fetch('components/sidebar.html').then(r => r.text()).then(html => {
        document.getElementById('sidebar').innerHTML = html;
    });
}

async function loadProfile() {
    const res = await authorizedFetch('/api/employee/me');
    if (!res.ok) return;
    const e = await res.json();
    document.getElementById('profileInfo').innerHTML = `<p>${e.firstName} ${e.lastName} - ${e.designation}</p>`;
}

document.getElementById('profilePhotoForm')?.addEventListener('submit', async (ev) => {
    ev.preventDefault();
    const file = document.getElementById('profilePhoto').files[0];
    if (!file) return alert('Select file');
    const fd = new FormData(); fd.append('file', file);
    const res = await authorizedFetch('/api/employee/me/photo', { method: 'POST', body: fd });
    if (res.ok) { alert('Uploaded'); loadProfile(); }
});

document.getElementById('checkInBtn')?.addEventListener('click', async () => {
    const res = await authorizedFetch('/api/employee/attendance/checkin', { method: 'POST' });
    if (res.ok) alert('Checked in');
});
document.getElementById('checkOutBtn')?.addEventListener('click', async () => {
    const res = await authorizedFetch('/api/employee/attendance/checkout', { method: 'POST' });
    if (res.ok) alert('Checked out');
});

document.getElementById('leaveForm')?.addEventListener('submit', async (ev) => {
    ev.preventDefault();
    const form = ev.target;
    const start = form.startDate.value;
    const end = form.endDate.value;
    const reason = form.reason.value;
    const res = await authorizedFetch('/api/employee/leaves', { method: 'POST', headers: {'Content-Type':'application/json'}, body: JSON.stringify({ startDate: start, endDate: end, reason }) });
    if (res.ok) { alert('Leave requested'); }
});

document.getElementById('searchInput')?.addEventListener('input', async (e) => {
    const q = e.target.value;
    const res = await fetch('/api/public/employees?search=' + encodeURIComponent(q));
    const data = await res.json();
    const container = document.getElementById('searchResults');
    container.innerHTML = '';
    data.forEach(emp => { const d = document.createElement('div'); d.textContent = `${emp.employeeCode} - ${emp.firstName} ${emp.lastName}`; container.appendChild(d); });
});

loadProfile();
