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
    <title>Secondary Codes Dashboard</title>
    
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
            --card-bg: rgba(255, 255, 255, 0.85);
            --card-border: rgba(255, 255, 255, 0.4);
            --shadow-sm: 0 4px 6px -1px rgb(0 0 0 / 0.05), 0 2px 4px -2px rgb(0 0 0 / 0.05);
            --shadow-md: 0 10px 15px -3px rgba(9, 64, 116, 0.06), 0 4px 6px -4px rgba(9, 64, 116, 0.06);
        }
        body {
            margin: 0;
            padding: 0;
            font-family: 'Plus Jakarta Sans', sans-serif;
            background: var(--bg-gradient);
            background-attachment: fixed;
            color: #334155;
            min-height: 100vh;
        }
        .dashboard-container {
            display: flex !important;
            flex-direction: row !important;
            min-height: 100vh;
            width: 100vw;
            overflow: hidden !important;
        }
        .main-wrapper {
            display: flex;
            flex-direction: column;
            height: 100vh;
            flex: 1;
            overflow: hidden;
        }
        .main-content {
            padding: 2rem;
            overflow-y: auto !important;
            flex: 1 !important;
        }
        .glass-card {
            background: var(--card-bg);
            backdrop-filter: blur(16px);
            -webkit-backdrop-filter: blur(16px);
            border: 1px solid var(--card-border);
            border-radius: 16px;
            box-shadow: var(--shadow-md);
            padding: 1.5rem;
            margin-bottom: 2rem;
        }
        .dashboard-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 1rem;
            margin-bottom: 2rem;
        }
        .filter-select {
            min-width: 200px;
            border-radius: 10px;
            border: 1px solid #cbd5e1;
            padding: 0.5rem 2.5rem 0.5rem 1rem !important;
            font-weight: 600;
            background-color: #ffffff;
            cursor: pointer;
        }
        .kpi-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 1.25rem;
            margin-bottom: 2rem;
        }
        .kpi-card {
            background: #ffffff;
            border-radius: 14px;
            padding: 1.25rem;
            box-shadow: var(--shadow-sm);
            border-left: 5px solid var(--primary-color);
            display: flex;
            align-items: center;
            justify-content: space-between;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }
        .kpi-card:hover {
            transform: translateY(-4px) scale(1.02);
            box-shadow: 0 20px 25px -5px rgba(9, 64, 116, 0.1);
        }
        .kpi-card.kpi-generated { border-left-color: var(--primary-color); }
        .kpi-card.kpi-used { border-left-color: var(--accent-green); }
        .kpi-card.kpi-available { border-left-color: #3b82f6; }
        .kpi-card.kpi-printed { border-left-color: #06b6d4; }
        .kpi-card.kpi-unused { border-left-color: #f59e0b; }
        .kpi-card.kpi-inactive { border-left-color: #ef4444; }

        .kpi-details p {
            margin: 0;
            font-size: 0.85rem;
            color: #64748b;
            font-weight: 600;
            text-transform: uppercase;
            letter-spacing: 0.5px;
        }
        .kpi-details h3 {
            margin: 0.25rem 0 0 0;
            font-size: 1.75rem;
            font-weight: 700;
            color: #1e293b;
        }
        .kpi-icon {
            width: 48px;
            height: 48px;
            border-radius: 12px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 1.25rem;
        }
        .bg-indigo-subtle { background: #e0e7ff; color: #4338ca; }
        .bg-success-subtle { background: #dcfce7; color: #15803d; }
        .bg-primary-subtle { background: #dbeafe; color: #1d4ed8; }
        .bg-info-subtle { background: #cffafe; color: #0e7490; }
        .bg-warning-subtle { background: #fef3c7; color: #b45309; }
        .bg-danger-subtle { background: #fee2e2; color: #b91c1c; }

        .table-responsive {
            border-radius: 12px;
            overflow-x: auto !important;
            overflow-y: hidden;
            width: 100% !important;
            border: 1px solid #e2e8f0;
        }
        .custom-table thead th {
            background-color: var(--secondary-color) !important;
            color: #ffffff !important;
            font-weight: 600;
            text-transform: uppercase;
            padding: 1rem;
            white-space: nowrap !important;
        }
        .custom-table tbody th, .custom-table thead th:first-child {
            background-color: #f8fafc;
            font-weight: 600;
            position: sticky !important;
            left: 0;
            z-index: 20;
            box-shadow: 2px 0 5px rgba(0, 0, 0, 0.02);
            min-width: 240px !important;
        }
        .custom-table tbody td {
            font-weight: 500;
            color: #334155;
            padding: 0.85rem 1rem;
        }
        .loader-overlay {
            position: fixed;
            top: 0; left: 0;
            width: 100%; height: 100%;
            background: rgba(15, 23, 42, 0.3);
            backdrop-filter: blur(4px);
            z-index: 9999;
            display: flex;
            align-items: center;
            justify-content: center;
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
            <% request.setAttribute("pageTitle", "Secondary Print Dashboard"); %>
            <%@ include file="/common/topbar.jsp"%>

            <main class="main-content">
                <div id="alertMessages"></div>

                <div class="dashboard-header">
                    <div class="page-title">
                        <h2><i class="fas fa-cubes me-2 text-primary"></i>Secondary Codes Insight</h2>
                    </div>
                    <div class="filter-card d-flex align-items-center gap-2">
                        <label for="year" class="mb-0 font-weight-bold text-secondary">
                            <i class="fa fa-calendar-alt"></i>
                        </label>
                        <select class="form-select filter-select" id="year" name="year">
                            <option value="">All Production Years</option>
                        </select>
                    </div>
                </div>

                <!-- KPI Cards -->
                <div class="kpi-grid" id="kpiOverviewContainer">
                    <div class="kpi-card kpi-generated">
                        <div class="kpi-details">
                            <p>Generated Codes</p>
                            <h3 id="totalGenerated">0</h3>
                        </div>
                        <div class="kpi-icon bg-indigo-subtle"><i class="fa fa-layer-group"></i></div>
                    </div>
                    <div class="kpi-card kpi-used">
                        <div class="kpi-details">
                            <p>Imported Codes</p>
                            <h3 id="totalUsed">0</h3>
                        </div>
                        <div class="kpi-icon bg-success-subtle"><i class="fa fa-file-import"></i></div>
                    </div>
                    <div class="kpi-card kpi-available">
                        <div class="kpi-details">
                            <p>Pending Import</p>
                            <h3 id="totalUnusedCodes">0</h3>
                        </div>
                        <div class="kpi-icon bg-primary-subtle"><i class="fa fa-box-open"></i></div>
                    </div>
                    <div class="kpi-card kpi-printed">
                        <div class="kpi-details">
                            <p>Printed / Consumed</p>
                            <h3 id="totalPrinted">0</h3>
                        </div>
                        <div class="kpi-icon bg-info-subtle"><i class="fa fa-print"></i></div>
                    </div>
                    <div class="kpi-card kpi-unused">
                        <div class="kpi-details">
                            <p>Unused Imported Codes</p>
                            <h3 id="totalPending">0</h3>
                        </div>
                        <div class="kpi-icon bg-warning-subtle"><i class="fa fa-hourglass-half"></i></div>
                    </div>
                    <div class="kpi-card kpi-inactive">
                        <div class="kpi-details">
                            <p>Inactive Codes</p>
                            <h3 id="totalInactive">0</h3>
                        </div>
                        <div class="kpi-icon bg-danger-subtle"><i class="fa fa-ban"></i></div>
                    </div>
                </div>

                <!-- Charts -->
                <div class="row">
                    <div class="col-xl-8 col-lg-7">
                        <div class="glass-card">
                            <h5 class="card-title mb-4 font-weight-bold" style="color: #0f172a;">
                                <i class="fa fa-chart-bar me-2 text-primary"></i> Secondary Lines Performance Mapping
                            </h5>
                            <div style="position: relative; height: 320px;">
                                <canvas id="lineProductionChart"></canvas>
                            </div>
                        </div>
                    </div>
                    <div class="col-xl-4 col-lg-5">
                        <div class="glass-card">
                            <h5 class="card-title mb-4 font-weight-bold" style="color: #0f172a;">
                                <i class="fa fa-chart-pie me-2 text-success"></i> Secondary Code Status Mix
                            </h5>
                            <div style="position: relative; height: 320px;">
                                <canvas id="statusMixPieChart"></canvas>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Table -->
                <div class="glass-card mb-0">
                    <div class="d-flex justify-content-between align-items-center mb-4">
                        <h5 class="m-0 font-weight-bold" style="color: #0f172a;">
                            <i class="fas fa-table me-2 text-primary"></i> Raw Secondary Production Data Summary Grid
                        </h5>
                    </div>
                    <div class="table-responsive">
                        <table class="table custom-table table-bordered align-middle" id="secondaryCodesTable">
                            <thead id="tableHeader">
                                <tr>
                                    <th style="min-width: 250px;">Performance Metric</th>
                                </tr>
                            </thead>
                            <tbody id="tableBody"></tbody>
                        </table>
                    </div>
                </div>
            </main>

            <%@ include file="/common/footer.jsp"%>
        </div>
    </div>

    <!-- JS File -->
    <script src="<%=request.getContextPath()%>/includes/MasterJs/dashBoard.js"></script>
</body>
</html>
