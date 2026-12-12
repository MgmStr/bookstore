document.querySelectorAll('.nav a').forEach(function (link) {
    var href = link.getAttribute('href');
    var current = window.location.pathname;
    if (href === current || (href !== '/' && current.indexOf(href) === 0)) link.classList.add('active');
});

document.addEventListener('DOMContentLoaded', function () {
    const nav = document.querySelector('.nav');
    if (!nav) return;
    const token = localStorage.getItem('token');
    const username = localStorage.getItem('username');
    if (token && username) {
        const span = document.createElement('span');
        span.className = 'nav-user';
        span.style.cssText = 'margin-left:auto;padding:10px 12px;color:var(--muted);font-size:.9rem';
        span.textContent = username + (isAdmin() ? ' (админ)' : '');
        nav.appendChild(span);

        const out = document.createElement('a');
        out.href = '#'; out.textContent = 'Выйти';
        out.addEventListener('click', e => { e.preventDefault(); logout(); });
        nav.appendChild(out);
    } else {
        const inLink = document.createElement('a');
        inLink.href = '/login'; inLink.textContent = 'Войти';
        nav.appendChild(inLink);
    }
});