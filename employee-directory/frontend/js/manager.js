// manager.js
importHeaderAndSidebar();
function importHeaderAndSidebar() {
    fetch('components/header.html').then(r => r.text()).then(html => {
        document.getElementById('header').innerHTML = html;
    });
    fetch('components/sidebar.html').then(r => r.text()).then(html => {
        document.getElementById('sidebar').innerHTML = html;
    });
}

async function loadProjects() {
    const res = await authorizedFetch('/api/manager/projects');
    const data = await res.json();
    const container = document.getElementById('projectList');
    container.innerHTML = '';
    data.forEach(p => { const d = document.createElement('div'); d.textContent = `${p.id} - ${p.title}`; container.appendChild(d); });
}

async function loadTasks() {
    const res = await authorizedFetch('/api/manager/tasks');
    if (!res.ok) return;
    const data = await res.json();
    const container = document.getElementById('taskList');
    container.innerHTML = '';
    data.forEach(t => { const d = document.createElement('div'); d.textContent = `${t.id} - ${t.title} [${t.status}]`; container.appendChild(d); });
}

document.getElementById('createProjectBtn')?.addEventListener('click', async () => {
    const title = prompt('Project title');
    if (!title) return;
    await authorizedFetch('/api/manager/projects', { method: 'POST', headers: {'Content-Type':'application/json'}, body: JSON.stringify({ title }) });
    loadProjects();
});

document.getElementById('assignTaskBtn')?.addEventListener('click', async () => {
    const title = prompt('Task title');
    if (!title) return;
    await authorizedFetch('/api/manager/tasks', { method: 'POST', headers: {'Content-Type':'application/json'}, body: JSON.stringify({ title }) });
    loadTasks();
});

loadProjects();
loadTasks();
