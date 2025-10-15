document.getElementById('loginForm').addEventListener('submit', async function(e) {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;
    const role = document.getElementById('role').value;

    if (role === 'admin' && (username !== 'Ihithisham' || password !== 'admin')) {
        document.getElementById('loginError').textContent = 'Invalid admin credentials';
        return;
    }

    const res = await fetch('/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
    });
    const data = await res.json();
    if (res.ok && data.token) {
        localStorage.setItem('jwtToken', data.token);
        if (data.role === 'ROLE_ADMIN') {
            window.location.href = 'admin.html';
        } else if (data.role === 'ROLE_MANAGER') {
            window.location.href = 'manager.html';
        } else {
            window.location.href = 'employee.html';
        }
    } else {
        document.getElementById('loginError').textContent = data.message || 'Login failed';
    }
});
