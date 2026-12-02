<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    UserInfo currentUserObj = (UserInfo) session.getAttribute(Constants.USERSESSION);
    if (currentUserObj == null || currentUserObj.getUserType() == null || currentUserObj.getUserType().getId() != 1) {
        response.sendRedirect(request.getContextPath() + "/login?code=3");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <%@ include file="/common/common.jsp"%>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Hanvika Product Dashboard</title>
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700;800&display=swap" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="<%=request.getContextPath()%>/includes/js/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.1/dist/chart.umd.min.js"></script>
    <style>
        :root{--green:#347844;--deep:#205532;--red:#df263b;--ink:#1d3326;--muted:#718174;--canvas:#f4f8f2;--line:#e5ede1;--shadow:0 14px 40px rgba(34,77,46,.08)}
        *{box-sizing:border-box}body{margin:0;background:linear-gradient(145deg,#f5f9f2,#edf5e9 58%,#f7f8f2);color:var(--ink);font-family:'Plus Jakarta Sans',sans-serif}
        .dashboard-container{display:flex;min-height:100vh;width:100%;overflow:hidden}.main-wrapper{display:flex;flex-direction:column;height:100vh;min-width:0;flex:1;overflow:hidden}.main-content{padding:28px 32px 36px;overflow-y:auto;flex:1}
        .welcome{display:flex;align-items:center;justify-content:space-between;gap:18px;margin-bottom:24px}.eyebrow{color:var(--green);font-size:.75rem;text-transform:uppercase;letter-spacing:.13em;font-weight:800}.welcome h1{font-size:clamp(1.55rem,2.5vw,2.2rem);font-weight:800;margin:.2rem 0;color:#1f432b}.welcome p{margin:0;color:var(--muted)}
        .btn-brand{border:0;border-radius:12px;padding:12px 18px;background:linear-gradient(135deg,#348047,#205532);color:#fff;font-weight:700;box-shadow:0 8px 18px #28613c30}.btn-brand:hover{color:#fff;transform:translateY(-1px)}.btn-zip{border:1px solid #d7e6d1;background:#fff;color:var(--deep);font-weight:700;border-radius:11px;padding:10px 14px}.btn-zip:hover{background:#f0f7ed;color:var(--deep)}
        .kpis{display:grid;grid-template-columns:repeat(4,minmax(0,1fr));gap:16px;margin-bottom:20px}.kpi{background:#fff;border:1px solid #eaf0e7;border-radius:18px;padding:19px 20px;box-shadow:var(--shadow);display:flex;align-items:center;justify-content:space-between;min-height:112px}.kpi-label{font-size:.78rem;font-weight:700;color:var(--muted);text-transform:uppercase;letter-spacing:.055em}.kpi-value{font-size:1.9rem;line-height:1.1;font-weight:800;color:var(--ink);margin-top:8px}.kpi-icon{width:46px;height:46px;border-radius:14px;display:grid;place-items:center;background:#edf6e8;color:var(--green);font-size:1.1rem}.kpi:nth-child(2) .kpi-icon{background:#e8f5eb}.kpi:nth-child(3) .kpi-icon{background:#fff0ed;color:#cf3844}.kpi:nth-child(4) .kpi-icon{background:#eef3fb;color:#5877b8}
        .charts{display:grid;grid-template-columns:1.15fr 1fr .82fr;gap:16px;margin-bottom:20px}.panel{background:#fff;border:1px solid #eaf0e7;border-radius:18px;box-shadow:var(--shadow);padding:20px;min-width:0}.panel-heading{display:flex;align-items:flex-start;justify-content:space-between;gap:10px;margin-bottom:16px}.panel-heading h2{font-size:1rem;font-weight:800;margin:0;color:#294c32}.panel-heading p{font-size:.75rem;color:var(--muted);margin:5px 0 0}.chart-area{height:250px;position:relative}
        .products-panel{padding:0;overflow:hidden}.products-head{padding:20px 22px 15px;display:flex;align-items:center;justify-content:space-between;gap:14px;flex-wrap:wrap}.products-head h2{font-size:1.12rem;font-weight:800;margin:0;color:#294c32}.products-tools{display:flex;align-items:center;gap:9px;flex-wrap:wrap}.search-box{border:1px solid #dfe9dc;border-radius:10px;padding:9px 12px;min-width:220px;outline:none}.search-box:focus{border-color:#73a47a;box-shadow:0 0 0 3px #34784418}.table-responsive{border-top:1px solid var(--line);margin:0}.product-table{margin:0;min-width:960px}.product-table thead th{font-size:.69rem;text-transform:uppercase;letter-spacing:.06em;color:#fff;background:#285b39;padding:13px 12px;white-space:nowrap}.product-table tbody td{font-size:.8rem;padding:13px 12px;vertical-align:middle;border-color:#edf1eb}.product-table tbody tr:hover{background:#f7fbf5}.status-pill{font-size:.69rem;font-weight:800;padding:5px 9px;border-radius:20px;background:#e8f6ea;color:#307741}.status-pill.inactive{background:#fff0ee;color:#ba4141}.qr-btn{border-radius:9px;padding:6px 9px;font-size:.73rem;font-weight:700;white-space:nowrap}.uid{font-family:monospace;font-size:.72rem;color:#66766a}.product-title{font-weight:700;color:#27492f}.table-foot{padding:14px 20px;display:flex;align-items:center;justify-content:space-between;gap:12px;flex-wrap:wrap;color:var(--muted);font-size:.8rem}.pagination{margin:0}.pagination .page-link{color:var(--green)}.pagination .active .page-link{background:var(--green);border-color:var(--green);color:#fff}.loading{padding:30px;text-align:center;color:var(--muted)}
        @media(max-width:1200px){.charts{grid-template-columns:1fr 1fr}.charts .panel:first-child{grid-column:1/-1}.kpis{grid-template-columns:repeat(2,minmax(0,1fr))}}@media(max-width:700px){.main-content{padding:18px 13px}.welcome{align-items:flex-start;flex-direction:column}.charts{grid-template-columns:1fr}.charts .panel:first-child{grid-column:auto}.kpis{gap:10px}.kpi{padding:14px;min-height:96px}.kpi-value{font-size:1.5rem}.kpi-label{font-size:.68rem}.search-box{min-width:170px}}
    </style>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/includes/css/hanvika-admin-polish.css?v=3">
</head>
<body class="hanvika-admin-page">
<div class="dashboard-container">
    <%@ include file="/common/menu.jsp"%>
    <div class="main-wrapper">
        <% request.setAttribute("pageTitle", "Hanvika Product Dashboard"); %>
        <%@ include file="/common/topbar.jsp"%>
        <main class="main-content">
            <section class="welcome">
                <div><div class="eyebrow">Hanvika product intelligence</div><h1>Product Dashboard</h1><p>Catalog health, product trends and QR verification downloads.</p></div>
                <div class="d-flex gap-2 flex-wrap"><%-- <a class="btn btn-brand" href="<%=request.getContextPath()%>/Pages/CentralDBProductMaster.jsp?add=1"><i class="fa-solid fa-plus me-2"></i>Add Product</a> --%></div>
            </section>
            <section class="kpis">
                <article class="kpi"><div><div class="kpi-label">Total products</div><div class="kpi-value" id="totalProducts">—</div></div><div class="kpi-icon"><i class="fa-solid fa-boxes-stacked"></i></div></article>
                <article class="kpi"><div><div class="kpi-label">Active products</div><div class="kpi-value" id="activeProducts">—</div></div><div class="kpi-icon"><i class="fa-solid fa-circle-check"></i></div></article>
                <article class="kpi"><div><div class="kpi-label">Inactive products</div><div class="kpi-value" id="inactiveProducts">—</div></div><div class="kpi-icon"><i class="fa-solid fa-circle-pause"></i></div></article>
                <article class="kpi"><div><div class="kpi-label">QR codes ready</div><div class="kpi-value" id="qrReady">—</div></div><div class="kpi-icon"><i class="fa-solid fa-qrcode"></i></div></article>
            </section>
            <section class="charts">
                <article class="panel"><div class="panel-heading"><div><h2>Products by category</h2><p>Catalog mix across the leading categories</p></div><i class="fa-solid fa-chart-column text-success"></i></div><div class="chart-area"><canvas id="categoryChart"></canvas></div></article>
                <article class="panel"><div class="panel-heading"><div><h2>Products by company</h2><p>Company catalog comparison</p></div><i class="fa-solid fa-chart-line text-success"></i></div><div class="chart-area"><canvas id="companyChart"></canvas></div></article>
                <article class="panel"><div class="panel-heading"><div><h2>Active mix</h2><p>Active and inactive catalog share</p></div><i class="fa-solid fa-chart-pie text-success"></i></div><div class="chart-area"><canvas id="statusChart"></canvas></div></article>
            </section>
            <section class="panel products-panel">
                <div class="products-head"><div><h2><i class="fa-solid fa-qrcode me-2 text-success"></i>Product QR codes</h2><div class="small text-secondary mt-1" id="productCountSummary">Loading product list…</div></div><div class="products-tools"><a class="btn btn-zip" href="<%=request.getContextPath()%>/master/centralProduct/qr/bulk.docx"><i class="fa-solid fa-file-word me-1"></i>Download all QR codes</a><a class="btn btn-outline-primary" href="<%=request.getContextPath()%>/master/centralProduct/qr/bulk.pdf" title="Download all product details and QR codes as PDF"><i class="fa-solid fa-file-pdf me-1"></i>PDF</a><input id="productSearch" class="search-box" type="search" placeholder="Search product, code, company…"><select id="pageSize" class="form-select" style="width:auto"><option>10</option><option>25</option><option>50</option></select></div></div>
                <div class="table-responsive"><table class="table product-table align-middle"><thead><tr><th>Product</th><th>Product code</th><th>Company</th><th>Category</th><th>UID</th><th>Status</th><th>QR PNG</th><th>QR PDF</th><th>Verify</th></tr></thead><tbody id="productRows"><tr><td colspan="9" class="loading"><span class="spinner-border spinner-border-sm me-2"></span>Loading products from MySQL…</td></tr></tbody></table></div>
                <div class="table-foot"><span id="pageInfo"></span><nav><ul class="pagination pagination-sm" id="pageLinks"></ul></nav></div>
            </section>
        </main>
        <%@ include file="/common/footer.jsp"%>
    </div>
</div>
<script>window.HANVIKA_CONTEXT_PATH='<%=request.getContextPath()%>';</script>
<script src="<%=request.getContextPath()%>/includes/MasterJs/productDashboard.js?v=<%=System.currentTimeMillis()%>"></script>
</body>
</html>
