// utils.js
function getJwtToken() {
    return localStorage.getItem('jwtToken');
}
function setJwtToken(token) {
    localStorage.setItem('jwtToken', token);
}
function removeJwtToken() {
    localStorage.removeItem('jwtToken');
}
function authorizedFetch(url, options = {}) {
    const token = getJwtToken();
    options.headers = options.headers || {};
    if (token) {
        options.headers['Authorization'] = 'Bearer ' + token;
    }
    return fetch(url, options);
}
document.getElementById('logoutBtn')?.addEventListener('click', function() {
    removeJwtToken();
    window.location.href = 'login.html';
});
