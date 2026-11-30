(function ($) {
    'use strict';
    var contextPath = window.HANVIKA_CONTEXT_PATH || '';
    var products = [];
    var filtered = [];
    var page = 1;
    var pageSize = 10;
    var charts = {};
    var palette = ['#347844', '#75a95c', '#c4d9a8', '#df263b', '#e7a35a', '#7494c4', '#7b65a7', '#51a6a1'];

    function esc(value) { return $('<span>').text(value == null ? '' : String(value)).html(); }
    function isActive(p) { return p.active === true || p.active === 1 || p.active === '1' || p.active === 'true'; }
    function api(path) { return contextPath + '/master/centralProduct/' + path; }

    function loadProducts() {
        $.getJSON(api('list'), { page: 1, size: 100, status: 'all', sortBy: 'id', sortOrder: 'desc' })
            .done(function (first) {
                var pageCount = Math.max(1, Number(first.totalPages || 1));
                var pages = [Promise.resolve(first)];
                for (var p = 2; p <= pageCount; p++) {
                    pages.push($.getJSON(api('list'), { page: p, size: 100, status: 'all', sortBy: 'id', sortOrder: 'desc' }));
                }
                Promise.all(pages).then(function (results) {
                    products = [];
                    results.forEach(function (result) { products = products.concat(result.list || []); });
                    products = products.slice(0, 1000);
                    updateSummary();
                    updateCharts();
                    applyFilter();
                }).catch(showLoadError);
            }).fail(showLoadError);
    }

    function showLoadError() {
        $('#productRows').html('<tr><td colspan="9" class="text-center text-danger p-4">Could not load product information. Check the server and MySQL connection.</td></tr>');
        $('#productCountSummary').text('Product data is unavailable.');
        ['totalProducts', 'activeProducts', 'inactiveProducts', 'qrReady'].forEach(function (id) { $('#' + id).text('0'); });
    }

    function updateSummary() {
        var activeCount = products.filter(isActive).length;
        var qrCount = products.filter(function (p) { return !!p.qrUid; }).length;
        $('#totalProducts').text(products.length.toLocaleString());
        $('#activeProducts').text(activeCount.toLocaleString());
        $('#inactiveProducts').text((products.length - activeCount).toLocaleString());
        $('#qrReady').text(qrCount.toLocaleString());
        $('#productCountSummary').text(products.length + ' of 1,000 product records · each QR opens its Hanvika verification page');
    }

    function countBy(field, fallback) {
        var counts = {};
        products.forEach(function (p) {
            var key = String(p[field] || '').trim() || fallback;
            counts[key] = (counts[key] || 0) + 1;
        });
        return Object.keys(counts).map(function (key) { return { label: key, count: counts[key] }; }).sort(function (a, b) { return b.count - a.count; });
    }

    function renderChart(id, type, labels, values, label, colors, horizontal) {
        if (charts[id]) charts[id].destroy();
        var options = {
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { display: type === 'doughnut', position: 'bottom', labels: { usePointStyle: true, boxWidth: 8, padding: 16 } }, tooltip: { displayColors: true } },
            scales: type === 'doughnut' ? {} : { x: { grid: { display: false }, ticks: { color: '#738176', maxRotation: 35, minRotation: 0 } }, y: { beginAtZero: true, grid: { color: '#edf2eb' }, ticks: { precision: 0, color: '#738176' } } }
        };
        if (horizontal) options.indexAxis = 'y';
        charts[id] = new Chart(document.getElementById(id), {
            type: type,
            data: { labels: labels, datasets: [{ label: label, data: values, backgroundColor: colors, borderColor: type === 'line' ? colors[0] : colors, borderWidth: type === 'line' ? 3 : 1, borderRadius: type === 'bar' ? 7 : 0, fill: false, tension: .35, pointRadius: type === 'line' ? 4 : 0 }] },
            options: options
        });
    }

    function updateCharts() {
        var categories = countBy('productCategory', 'Uncategorized').slice(0, 7);
        var companies = countBy('companyName', 'Hanvika').slice(0, 7);
        var activeCount = products.filter(isActive).length;
        renderChart('categoryChart', 'bar', categories.map(function (x) { return x.label; }), categories.map(function (x) { return x.count; }), 'Products', palette, true);
        renderChart('companyChart', 'line', companies.map(function (x) { return x.label; }), companies.map(function (x) { return x.count; }), 'Products', [palette[0]], false);
        renderChart('statusChart', 'doughnut', ['Active', 'Inactive'], [activeCount, products.length - activeCount], 'Products', [palette[0], '#e7b5b1'], false);
    }

    function applyFilter() {
        var q = String($('#productSearch').val() || '').trim().toLowerCase();
        filtered = products.filter(function (p) {
            return !q || [p.productName, p.productCode, p.companyName, p.productCategory, p.qrUid].join(' ').toLowerCase().indexOf(q) !== -1;
        });
        page = Math.min(page, Math.max(1, Math.ceil(filtered.length / pageSize)));
        renderRows();
    }

    function renderRows() {
        var start = (page - 1) * pageSize;
        var rows = filtered.slice(start, start + pageSize);
        if (!rows.length) {
            $('#productRows').html('<tr><td colspan="9" class="text-center text-secondary p-4">No matching products found.</td></tr>');
        } else {
            $('#productRows').html(rows.map(function (p) {
                var uid = p.qrUid || '';
                var verify = contextPath + '/hnvk?id=' + encodeURIComponent(uid);
                var qrBase = api('qr') + '?uid=' + encodeURIComponent(uid);
                return '<tr><td><div class="product-title">' + esc(p.productName) + '</div><small class="text-secondary">' + esc(p.productTechnicalName || '') + '</small></td>' +
                    '<td>' + esc(p.productCode) + '</td><td>' + esc(p.companyName || 'Hanvika') + '</td><td>' + esc(p.productCategory || '—') + '</td>' +
                    '<td class="uid">' + esc(uid) + '</td><td><span class="status-pill ' + (isActive(p) ? '' : 'inactive') + '">' + (isActive(p) ? 'Active' : 'Inactive') + '</span></td>' +
                    '<td><a class="btn btn-sm btn-outline-success qr-btn" href="' + qrBase + '" title="Download QR PNG"><i class="fa-regular fa-image me-1"></i>PNG</a></td>' +
                    '<td><a class="btn btn-sm btn-outline-primary qr-btn" href="' + qrBase + '&format=pdf" title="Download QR PDF"><i class="fa-regular fa-file-pdf me-1"></i>PDF</a></td>' +
                    '<td><a class="btn btn-sm btn-outline-secondary qr-btn" href="' + esc(verify) + '" target="_blank" rel="noopener">Open</a></td></tr>';
            }).join(''));
        }
        var pages = Math.max(1, Math.ceil(filtered.length / pageSize));
        var end = Math.min(start + pageSize, filtered.length);
        $('#pageInfo').text(filtered.length ? 'Showing ' + (start + 1) + '–' + end + ' of ' + filtered.length + ' products' : '0 products');
        var html = '';
        for (var i = 1; i <= pages && i <= 8; i++) html += '<li class="page-item ' + (i === page ? 'active' : '') + '"><button class="page-link" data-page="' + i + '">' + i + '</button></li>';
        if (pages > 8) html += '<li class="page-item disabled"><span class="page-link">…</span></li><li class="page-item ' + (page === pages ? 'active' : '') + '"><button class="page-link" data-page="' + pages + '">' + pages + '</button></li>';
        $('#pageLinks').html(html);
    }

    $(function () {
        loadProducts();
        $('#productSearch').on('input', function () { page = 1; applyFilter(); });
        $('#pageSize').on('change', function () { pageSize = Number(this.value) || 10; page = 1; renderRows(); });
        $('#pageLinks').on('click', '[data-page]', function () { page = Number($(this).data('page')); renderRows(); });
    });
})(jQuery);
