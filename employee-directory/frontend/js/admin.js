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

loadEmployees();
