// admin.js
importHeaderAndSidebar();
function importHeaderAndSidebar() {
    fetch('components/header.html').then(r => r.text()).then(html => {
        document.getElementById('header').innerHTML = html;
    });
    fetch('components/sidebar.html').then(r => r.text()).then(html => {
        document.getElementById('sidebar').innerHTML = html;
    });
}

async function loadEmployees() {
    const res = await authorizedFetch('/api/admin/employees');
    const data = await res.json();
    const container = document.getElementById('employeeList');
    container.innerHTML = '';
    data.forEach(e => {
        const div = document.createElement('div');
        div.textContent = `${e.id} - ${e.firstName} ${e.lastName} (${e.email})`;
        container.appendChild(div);
    });
}

document.getElementById('exportExcel')?.addEventListener('click', () => { window.location = '/api/admin/reports/employees/excel'; });
document.getElementById('exportPdf')?.addEventListener('click', () => { window.location = '/api/admin/reports/employees/pdf'; });

document.getElementById('addEmployeeBtn')?.addEventListener('click', async () => {
    const firstName = prompt('Enter First Name');
    const lastName = prompt('Enter Last Name');
    const email = prompt('Enter Email');
    const role = prompt('Enter Role (manager/employee)');
    if (!firstName || !lastName || !email || !role) return alert('All fields are required');
    const res = await authorizedFetch('/api/admin/employees', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ firstName, lastName, email, role })
    });
    if (res.ok) alert('Employee added successfully');
    else alert('Failed to add employee');
});

document.getElementById('removeEmployeeBtn')?.addEventListener('click', async () => {
    const email = prompt('Enter Email of Employee to Remove');
    if (!email) return alert('Email is required');
    const res = await authorizedFetch(`/api/admin/employees/${encodeURIComponent(email)}`, { method: 'DELETE' });
    if (res.ok) alert('Employee removed successfully');
    else alert('Failed to remove employee');
});

document.getElementById('addDepartmentBtn')?.addEventListener('click', async () => {
    const name = prompt('Enter Department Name');
    if (!name) return alert('Department name is required');
    const res = await authorizedFetch('/api/admin/departments', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ name })
    });
    if (res.ok) alert('Department added successfully');
    else alert('Failed to add department');
});

document.getElementById('removeDepartmentBtn')?.addEventListener('click', async () => {
    const name = prompt('Enter Department Name to Remove');
    if (!name) return alert('Department name is required');
    const res = await authorizedFetch(`/api/admin/departments/${encodeURIComponent(name)}`, { method: 'DELETE' });
    if (res.ok) alert('Department removed successfully');
    else alert('Failed to remove department');
});

document.getElementById('generateReportBtn')?.addEventListener('click', async () => {
    const reportType = prompt('Enter Report Type (e.g., attendance, performance)');
    if (!reportType) return alert('Report type is required');
    const res = await authorizedFetch(`/api/admin/reports/${encodeURIComponent(reportType)}`);
    if (res.ok) alert('Report generated successfully');
    else alert('Failed to generate report');
});


loadEmployees();
