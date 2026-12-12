function setAuth(token, role, username) {
    localStorage.setItem('token', token);
    localStorage.setItem('role', role);
    localStorage.setItem('username', username);
}
function getToken()
    { return localStorage.getItem('token'); }
function getRole()     {
    return localStorage.getItem('role'); }
function getUsername() {
    return localStorage.getItem('username'); }
function isAdmin()     {
    return getRole() === 'ADMIN'; }
function logout()      {
    localStorage.clear(); window.location.href = '/login'; }
function authHeaders() {
    const t = getToken();
    return t ? { 'Authorization': 'Bearer ' + t } : {};
}
function requireAuth() {
    if (!getToken()) { window.location.href = '/login'; return false; }
    return true;
}