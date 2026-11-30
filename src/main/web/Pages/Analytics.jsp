<%@page import="org.codehaus.jackson.map.ObjectMapper"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.List"%>
<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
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
    <title>Product Analytics & UID Traceability Lookup</title>
    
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
        .table-responsive { border-radius: 8px; overflow: hidden; border: 1px solid #e2e8f0; }
        .custom-table thead th {
            background-color: #094074 !important; color: #ffffff !important;
            font-weight: 600; text-transform: none; padding: 0.6rem 0.75rem;
            font-size: 0.82rem; text-align: left; white-space: nowrap;
        }
        .custom-table tbody td, .custom-table tbody th { padding: 0.55rem 0.75rem; font-size: 0.82rem; color: #334155; }
        .custom-table tbody tr:nth-child(even) { background-color: #f8fafc; }
        .loader-overlay {
            position: fixed; top: 0; left: 0; width: 100%; height: 100%;
            background: rgba(15, 23, 42, 0.25); backdrop-filter: blur(3px);
            z-index: 9999; display: flex; align-items: center; justify-content: center;
        }
    </style>
</head>
<body class="hanvika-admin-page">
    <div class="loader-overlay" id="dashboardLoader" style="display: none;">
        <div class="spinner-border text-primary" style="width: 3rem; height: 3rem;" role="status">
            <span class="visually-hidden">Loading...</span>
        </div>
    </div>

    <div class="dashboard-container">
        <%@ include file="/common/menu.jsp"%>
        <div class="main-wrapper">
            <%@ include file="/common/topbar.jsp"%>

            <main class="main-content">
                <!-- UID & QR Code Traceability Lookup Card -->
                <div class="glass-card mb-3">
                    <h6 class="font-weight-bold text-dark mb-3"><i class="fa fa-qrcode me-2 text-primary"></i>UID & QR Code Traceability Lookup</h6>
                    <div class="row align-items-end g-3">
                        <div class="col-md-8">
                            <label class="form-label font-weight-bold text-secondary small">Enter Unique Identifier (UID Code or URL)</label>
                            <input type="text" class="form-control filter-select w-100" id="txtSearchUidCode" placeholder="Scan or type UID code / URL here...">
                        </div>
                        <div class="col-md-4 d-flex gap-2">
                            <button type="button" class="btn btn-search flex-grow-1" id="btnSearchUidData">
                                <i class="fa fa-search me-2"></i>Search UID Record
                            </button>
                            <button type="button" class="btn btn-outline-secondary px-3" id="btnClearUidSearch" title="Clear">
                                <i class="fa fa-rotate-left"></i>
                            </button>
                        </div>
                    </div>
                </div>

                <!-- UID Search Results Display Panel -->
                <div class="glass-card mb-3" id="cardUidResultContainer" style="display: none;">
                    <h6 class="font-weight-bold text-success mb-3"><i class="fa fa-circle-check me-2"></i>UID Printing Details Found</h6>
                    <div class="table-responsive mb-3">
                        <table class="table custom-table table-bordered align-middle m-0">
                            <tbody id="tbodyUidDetailsResult"></tbody>
                        </table>
                    </div>

                    <!-- Split View: Product Image on Left, Product Information Specs on Right -->
                    <div class="row g-3 mt-3">
                        <div class="col-lg-5">
                            <div class="glass-card h-100 mb-0">
                                <h6 class="font-weight-bold text-dark mb-3"><i class="fa fa-image me-2 text-primary"></i>Product Image</h6>
                                <div class="text-center p-3 border rounded bg-light d-flex align-items-center justify-content-center" style="min-height: 250px;">
                                    <img id="imgProductMasterThumbnail" src="" onerror="this.style.display='none'; $(this).after('<p class=\'text-muted small m-0\'>No Image Available</p>');" alt="Product Image" style="max-height: 220px; object-fit: contain;" class="img-fluid rounded">
                                </div>
                            </div>
                        </div>
                        <div class="col-lg-7">
                            <div class="glass-card h-100 mb-0">
                                <h6 class="font-weight-bold text-dark mb-3"><i class="fa fa-circle-info me-2 text-success"></i>Product Information Specification</h6>
                                <div class="row">
                                    <div class="col-12" id="divAdvancedProductSpecsTarget"></div>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </main>

            <%@ include file="/common/footer.jsp"%>
        </div>
    </div>

    <!-- External Analytics Engine Script File -->
    <script src="<%=request.getContextPath()%>/includes/MasterJs/AnalyticsData.js"></script>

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

        if (path.includes("Analytics.jsp")) {
            var subMenu = document.getElementById("AnalyticsMenu");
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
