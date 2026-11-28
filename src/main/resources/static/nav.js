document.querySelectorAll('.nav a').forEach(function (link) {
    var href = link.getAttribute('href');
    var current = window.location.pathname;

    if (href === current || (href !== '/' && current.indexOf(href) === 0)) {
        link.classList.add('active');
    }
});