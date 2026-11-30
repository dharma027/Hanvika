<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%
    UserInfo currentUserObj = (UserInfo) session.getAttribute(Constants.USERSESSION);
    if (currentUserObj != null && currentUserObj.getUserType() != null) {
        if (currentUserObj.getUserType().getId() == 3) {
            response.sendRedirect(request.getContextPath() + "/Pages/SecondaryCodesGrid.jsp");
            return;
        } else if (currentUserObj.getUserType().getId() == 2) {
            response.sendRedirect(request.getContextPath() + "/Pages/PrimaryCodesGrid.jsp");
            return;
        }
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <%@ include file="/common/common.jsp"%>
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=5.0, user-scalable=yes">
    <title>Reports & Analytics Dashboard</title>
    
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">
    
    <script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.1/dist/chart.umd.min.js"></script>
    <script src="<%=request.getContextPath()%>/includes/js/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <style>
        :root {
            --bg-gradient: linear-gradient(135deg, #f8fafc 0%, #e2e8f0 100%);
            --primary-color: #094074;
            --accent-green: #3aa935;
            --secondary-color: #0b1e33;
            --card-border: rgba(226, 232, 240, 0.8);
            --shadow-sm: 0 1px 3px 0 rgb(0 0 0 / 0.1), 0 1px 2px -1px rgb(0 0 0 / 0.1);
            --shadow-md: 0 4px 6px -1px rgb(0 0 0 / 0.05), 0 2px 4px -2px rgb(0 0 0 / 0.05);
        }
        body {
            margin: 0; padding: 0;
            font-family: 'Plus Jakarta Sans', sans-serif;
            background: var(--bg-gradient);
            background-attachment: fixed;
            color: #334155;
            min-height: 100vh;
        }
        .dashboard-container {
            display: flex !important;
            flex-direction: row !important;
            min-height: 100vh; width: 100vw;
            overflow: hidden !important;
        }
        .main-wrapper {
            display: flex; flex-direction: column;
            height: 100vh; flex: 1; overflow: hidden;
        }
        .main-content {
            padding: 1.5rem 2rem;
            overflow-y: auto !important;
            flex: 1 !important;
        }
        .glass-card {
            background: #ffffff;
            border: 1px solid var(--card-border);
            border-radius: 12px;
            box-shadow: var(--shadow-md);
            padding: 1.25rem 1.5rem;
            margin-bottom: 1.5rem;
        }
        .filter-select {
            border-radius: 8px;
            border: 1px solid #cbd5e1;
            padding: 0.5rem 1rem !important;
            font-weight: 500;
            background-color: #ffffff;
            font-size: 0.9rem;
        }
        .btn-toggle-group .btn {
            border: 1px solid #cbd5e1;
            background: #ffffff;
            color: #334155;
            font-weight: 600;
            font-size: 0.85rem;
            padding: 0.5rem 0.8rem;
        }
        .btn-toggle-group .btn.active {
            background: #0b1e33 !important;
            color: #ffffff !important;
            border-color: #0b1e33 !important;
        }
        .btn-search {
            background-color: #094074;
            color: white;
            font-weight: 600;
            padding: 0.5rem 1.5rem;
            border-radius: 8px;
            border: none;
            transition: all 0.2s;
        }
        .btn-search:hover { background-color: #0b1e33; color: white; }
        .btn-clear {
            background-color: #f1f5f9;
            color: #334155;
            font-weight: 600;
            padding: 0.5rem 1.5rem;
            border-radius: 8px;
            border: 1px solid #cbd5e1;
            transition: all 0.2s;
        }
        .btn-clear:hover { background-color: #e2e8f0; color: #0f172a; }
        
        .summary-badge-container { display: flex; flex-wrap: wrap; gap: 1rem; }
        .summary-mini-card {
            display: flex; align-items: center; gap: 1rem;
            background: #f8fafc; border-radius: 10px;
            padding: 0.75rem 1.25rem; min-width: 180px; flex: 1;
        }
        .summary-icon-box {
            width: 42px; height: 42px; border-radius: 8px;
            display: flex; align-items: center; justify-content: center;
            font-size: 1.2rem; flex-shrink: 0;
        }
        .kpi-total-printed-box {
            background: #f6fdf9; border: 1px solid #bbf7d0; border-radius: 10px;
            padding: 1rem; display: flex; flex-direction: column; justify-content: space-between;
        }
        .product-gallery-container { position: relative; display: flex; align-items: center; }
        .gallery-track {
            display: flex; gap: 1rem; overflow-x: auto; width: 100%; padding: 0.5rem;
            scroll-behavior: smooth;
        }
        .gallery-track::-webkit-scrollbar { display: none; }
        .gallery-item {
            flex: 0 0 calc(25% - 0.75rem); background: #ffffff;
            border: 1px solid #e2e8f0; border-radius: 8px; padding: 1rem;
            text-align: center; display: flex; flex-direction: column; align-items: center;
        }
        .gallery-item img { height: 100px; object-fit: contain; margin-bottom: 0.75rem; }
        .gallery-nav-btn {
            background: #ffffff; border: 1px solid #cbd5e1; width: 32px; height: 32px;
            border-radius: 50%; display: flex; align-items: center; justify-content: center;
            cursor: pointer; position: absolute; z-index: 10;
        }
        .gallery-nav-btn.prev { left: -15px; }
        .gallery-nav-btn.next { right: -15px; }

        .table-responsive { border-radius: 8px; overflow: hidden; border: 1px solid #e2e8f0; }
        .custom-table thead th {
            background-color: #094074 !important; color: #ffffff !important;
            font-weight: 600; text-transform: none; padding: 0.6rem 0.75rem;
            font-size: 0.82rem; text-align: left; white-space: nowrap;
        }
        .custom-table tbody td, .custom-table tbody th { padding: 0.55rem 0.75rem; font-size: 0.82rem; color: #334155; }
        .custom-table tbody tr:nth-child(even) { background-color: #f8fafc; }
        .custom-table tfoot tr th {
            background-color: #eff6ff !important; color: #094074 !important; font-weight: 700;
            padding: 0.6rem 0.75rem; font-size: 0.82rem;
        }

        .quick-download-card {
            background: #ffffff; border: 1px solid #e2e8f0; border-radius: 10px;
            padding: 1rem 1.25rem; display: flex; align-items: center; gap: 1rem;
            cursor: pointer; transition: all 0.2s ease; text-decoration: none; height: 100%;
        }
        .quick-download-card:hover {
            border-color: #094074; box-shadow: var(--shadow-sm); transform: translateY(-2px);
        }
        
        /* Disabled / Faded state for quick download cards */
        .quick-download-card.card-disabled {
            opacity: 0.35;
            pointer-events: none;
            cursor: not-allowed;
            background-color: #f8fafc !important;
        }

        .loader-overlay {
            position: fixed; top: 0; left: 0; width: 100%; height: 100%;
            background: rgba(15, 23, 42, 0.25); backdrop-filter: blur(3px);
            z-index: 9999; display: flex; align-items: center; justify-content: center;
        }
        
        .sidebar-link.active-page,
        .sidebar-wrapper .nav-item.active {
            background: linear-gradient(135deg, #094074 0%, #10508a 100%) !important;
            color: #ffffff !important;
            font-weight: 600 !important;
            box-shadow: 0 4px 14px rgba(9, 64, 116, 0.2) !important;
        }
        .sidebar-link.active-page i { color: #ffffff !important; }
        .sidebar-submenu-link.active-sub {
            color: #3aa935 !important;
            background-color: #f8fafc !important;
            font-weight: 600 !important;
        }
        .collapse-backup { display: none; }
        .collapse-backup.show { display: flex; flex-direction: column; }
        .sidebar-link.open-dropdown .chevron-icon { transform: rotate(90deg); }
    </style>
</head>
<body class="hanvika-admin-page">
    <div class="loader-overlay" id="reportsLoader" style="display: none;">
        <div class="spinner-border text-primary" style="width: 3rem; height: 3rem;" role="status">
            <span class="visually-hidden">Loading...</span>
        </div>
    </div>

    <div class="dashboard-container">
        <%@ include file="/common/menu.jsp"%>
        <div class="main-wrapper">
            <%@ include file="/common/topbar.jsp"%>

            <main class="main-content">
                <!-- Filters Section -->
                <div class="glass-card mb-3">
                    <div class="row align-items-end g-3">
                        <div class="col-md-3">
                            <label class="form-label font-weight-bold text-secondary small">Product</label>
                            <select class="form-select filter-select w-100" id="filterProduct">
                                <option value="ALL">All Products</option>
                            </select>
                        </div>
                        
                        <div class="col-md-2">
                            <label class="form-label font-weight-bold text-secondary small">Line</label>
                            <select class="form-select filter-select w-100" id="filterLine">
                                <option value="ALL">All Lines</option>
                            </select>
                        </div>

                        <div class="col-md-4">
                            <label class="form-label font-weight-bold text-secondary small">Filter Type</label>
                            <div class="btn-group btn-toggle-group d-flex w-100" role="group">
                                <button type="button" class="btn active" id="btnFilterYearWise">Year Wise</button>
                                <button type="button" class="btn" id="btnFilterMonthWise">Month Wise</button>
                                <button type="button" class="btn" id="btnFilterDateWise">Date Wise</button>
                            </div>
                        </div>

                        <!-- Dynamic Filter Input Controls -->
                        <div class="col-md-3 section-year-filter">
                            <label class="form-label font-weight-bold text-secondary small">Year</label>
                            <select class="form-select filter-select w-100" id="filterYear">
                                <option value="2026">2026</option>
                            </select>
                        </div>

                        <div class="col-md-3 section-month-filter" style="display: none;">
                            <label class="form-label font-weight-bold text-secondary small">Month</label>
                            <input type="month" class="form-control filter-select w-100" id="filterMonth">
                        </div>

                        <div class="col-md-2 section-date-filter" style="display: none;">
                            <label class="form-label font-weight-bold text-secondary small">From Date</label>
                            <input type="date" class="form-control filter-select w-100" id="filterFromDate">
                        </div>

                        <div class="col-md-2 section-date-filter" style="display: none;">
                            <label class="form-label font-weight-bold text-secondary small">To Date</label>
                            <input type="date" class="form-control filter-select w-100" id="filterToDate">
                        </div>

                        <div class="col-md-3 d-flex gap-2">
                            <button type="button" class="btn btn-search flex-grow-1" id="btnSearchReports">
                                <i class="fa fa-search me-2"></i>Search
                            </button>
                            <button type="button" class="btn btn-clear px-3" id="btnResetReports" title="Clear Filters">
                                <i class="fa fa-rotate-left"></i>
                            </button>
                        </div>
                    </div>
                </div>

                <!-- Summary Header Card / KPIs -->
                <div class="glass-card mb-3 shadow-sm">
                    <div class="row g-3">
                        <div class="col-xl-8 col-lg-7 d-flex flex-column justify-content-center">
                            <h6 class="font-weight-bold text-secondary mb-3" id="lblSummaryTitle">All Products Summary</h6>
                            <div class="summary-badge-container">
                                <div class="summary-mini-card" id="cardTotalProductsInfoBox">
                                    <div class="summary-icon-box bg-primary-subtle text-primary"><i class="fa fa-box"></i></div>
                                    <div>
                                        <small class="text-muted d-block font-weight-bold">Total Products</small>
                                        <h5 class="m-0 font-weight-bold" id="txtMetaTotalProducts">0</h5>
                                    </div>
                                </div>
                                <div class="summary-mini-card" id="cardActiveSubProducts" style="display:none;">
                                    <div class="summary-icon-box bg-warning-subtle text-warning"><i class="fa fa-circle-check"></i></div>
                                    <div>
                                        <small class="text-muted d-block font-weight-bold">Active Sub Products Count</small>
                                        <h5 class="m-0 font-weight-bold" id="txtMetaActiveSubProducts">0</h5>
                                    </div>
                                </div>
                                <div class="summary-mini-card">
                                    <div class="summary-icon-box bg-info-subtle text-info"><i class="fa fa-industry"></i></div>
                                    <div>
                                        <small class="text-muted d-block font-weight-bold">Total Lines Used</small>
                                        <h5 class="m-0 font-weight-bold" id="txtMetaTotalLines">0</h5>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col-xl-4 col-lg-5">
                            <div class="kpi-total-printed-box h-100">
                                <div class="d-flex justify-content-between align-items-start">
                                    <span class="text-success font-weight-bold small" id="lblKpiPrintedTitle">Total Printed & Volume</span>
                                    <span class="text-success fs-5"><i class="fa fa-print"></i></span>
                                </div>
                                <h2 class="font-weight-bold text-success my-2" id="txtKpiTotalPrinted">0</h2>
                                <button class="btn btn-success btn-sm w-100 font-weight-bold shadow-sm py-2" id="btnDownloadProductData">
                                    <i class="fa fa-download me-1"></i> Download All Products Data
                                </button>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Single Product Header Information & Carousel Images -->
                <div id="containerSingleProductHeaderInfo" class="row g-3 mb-3" style="display: none;">
                    <div class="col-lg-6">
                        <div class="glass-card h-100">
                            <h6 class="font-weight-bold text-dark mb-3"><i class="fa fa-images me-2 text-primary"></i>Product Images (Sub Products)</h6>
                            <div class="product-gallery-container">
                                <div class="gallery-nav-btn prev" id="btnSliderPrev"><i class="fa fa-chevron-left"></i></div>
                                <div class="gallery-track" id="sliderImagesTrack"></div>
                                <div class="gallery-nav-btn next" id="btnSliderNext"><i class="fa fa-chevron-right"></i></div>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-6">
                        <div class="glass-card h-100">
                            <h6 class="font-weight-bold text-dark mb-3"><i class="fa fa-circle-info me-2 text-success"></i>Product Information</h6>
                            <div class="row">
                                <div class="col-12" id="divAdvancedProductSpecsTarget"></div>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Charts Section -->
                <div class="row g-3 mb-3" id="wrapperAnalyticsVisualCharts" style="display:none;">
                    <div class="col-lg-7">
                        <div class="glass-card h-100">
                            <h6 class="font-weight-bold text-dark mb-3" id="lblTrendChartTitle"><i class="fa fa-chart-bar me-2 text-primary"></i>Production Trend</h6>
                            <div style="position: relative; height: 260px;">
                                <canvas id="chartProductTrendOutput"></canvas>
                            </div>
                        </div>
                    </div>
                    <div class="col-lg-5">
                        <div class="glass-card h-100">
                            <h6 class="font-weight-bold text-dark mb-3" id="lblPieChartTitle"><i class="fa fa-chart-pie me-2 text-success"></i>Variant Performance Split</h6>
                            <div class="row align-items-center h-100">
                                <div class="col-sm-5" style="position: relative; height: 200px;">
                                    <canvas id="chartProductPieOutput"></canvas>
                                </div>
                                <div class="col-sm-7">
                                    <div id="pieLegendListContainer" style="max-height: 220px; overflow-y: auto;"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Main Data Grid Table Container -->
                <div class="row g-3 mb-3" id="wrapperProductionSummaryTableContainer">
                    <div class="col-12">
                        <div class="glass-card h-100 mb-0">
                            <div class="d-flex justify-content-between align-items-center flex-wrap gap-3 mb-3">
                                <h6 class="m-0 font-weight-bold text-dark" id="lblLeftGridTableTitle"><i class="fa fa-table me-2 text-primary"></i>PRODUCTION DATA SUMMARY GRID</h6>
                                <div class="d-flex align-items-center gap-2">
                                    <div class="position-relative">
                                        <input type="text" class="form-control form-control-sm pe-4 filter-select" id="txtGridClientSearch" 
                                               placeholder="Search record..." style="min-width: 220px; border-radius: 6px;">
                                        <i class="fa fa-search position-absolute text-muted small" style="right: 12px; top: 10px;"></i>
                                    </div>
                                    <button type="button" class="btn btn-outline-success btn-sm font-weight-bold px-3" id="btnDownloadLeftGridExcel">
                                        <i class="fa fa-file-excel me-1"></i> Download Data
                                    </button>
                                </div>
                            </div>
                            <div class="table-responsive" style="overflow-x: auto; width: 100%; display: block;">
                                <table class="table custom-table table-bordered align-middle m-0" id="tableProductionDataBreakdown">
                                    <thead id="theadProductionDataBreakdown"></thead>
                                    <tbody id="tbodyProductionDataBreakdown"></tbody>
                                    <tfoot id="tfootProductionDataBreakdown"></tfoot>
                                </table>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Quick Downloads Footer Section -->
                <div class="glass-card mb-0">
                    <h6 class="font-weight-bold text-dark mb-3"><i class="fa fa-cloud-arrow-down me-2 text-primary"></i>Quick Downloads</h6>
                    <div class="row g-3">
                        <div class="col-md-3">
                            <div class="quick-download-card" id="cardComplete" onclick="triggerContextAwareDownload('COMPLETE')">
                                <div class="summary-icon-box bg-success-subtle text-success"><i class="fa fa-file-excel fs-4"></i></div>
                                <div>
                                    <h6 class="font-weight-bold text-dark m-0" id="quickDownloadTitleComplete" style="font-size: 13px;">Download Complete Report</h6>
                                    <small class="text-muted" style="font-size: 10px;">All products, all lines</small>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-3">
                            <div class="quick-download-card" id="cardProductWise" onclick="triggerContextAwareDownload('PRODUCT_WISE')">
                                <div class="summary-icon-box bg-primary-subtle text-primary"><i class="fa fa-box fs-4"></i></div>
                                <div>
                                    <h6 class="font-weight-bold text-dark m-0" id="quickDownloadTitleProduct" style="font-size: 13px;">Download Product Wise</h6>
                                    <small class="text-muted" style="font-size: 10px;">Categorized by product</small>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-3">
                            <div class="quick-download-card" id="cardLineWise" onclick="triggerContextAwareDownload('LINE_WISE')">
                                <div class="summary-icon-box bg-warning-subtle text-warning"><i class="fa fa-industry fs-4"></i></div>
                                <div>
                                    <h6 class="font-weight-bold text-dark m-0" id="quickDownloadTitleLine" style="font-size: 13px;">Download Line Wise</h6>
                                    <small class="text-muted" style="font-size: 10px;">Categorized by line</small>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-3">
                            <div class="quick-download-card" id="cardProductAndLine" onclick="triggerContextAwareDownload('PRODUCT_AND_LINE')">
                                <div class="summary-icon-box bg-info-subtle text-info"><i class="fa fa-layer-group fs-4"></i></div>
                                <div>
                                    <h6 class="font-weight-bold text-dark m-0" id="quickDownloadTitleProductAndLine" style="font-size: 13px;">Download Product & Line</h6>
                                    <small class="text-muted" style="font-size: 10px;">Filtered by product & line</small>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </main>

            <%@ include file="/common/footer.jsp"%>
        </div>
    </div>

    <!-- Reports Data Script Engine -->
    <script src="<%=request.getContextPath()%>/includes/MasterJs/ReportsData.js"></script>

    <script type="text/javascript">
    document.addEventListener("DOMContentLoaded", function() {
        var path = window.location.pathname;
        var toggleBtn = document.getElementById("DashboardMainMenuRoot");
        var collapseMenu = document.getElementById("dashboardCollapse");

        if(toggleBtn && collapseMenu) {
            toggleBtn.addEventListener("click", function(e) {
                e.preventDefault();
                if(collapseMenu.classList.contains("show")) {
                    collapseMenu.classList.remove("show");
                    toggleBtn.classList.remove("open-dropdown");
                } else {
                    collapseMenu.classList.add("show");
                    toggleBtn.classList.add("open-dropdown");
                }
            });
        }

        if (path.includes("Reports.jsp")) {
            var subMenu = document.getElementById("ReportsMenu");
            if(subMenu) subMenu.classList.add("active-sub");
            if(toggleBtn && collapseMenu) {
                toggleBtn.classList.add("active-page", "open-dropdown");
                collapseMenu.classList.add("show");
            }
        }
    });
    </script>
</body>
</html>
