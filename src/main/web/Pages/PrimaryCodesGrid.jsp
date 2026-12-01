<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%
    UserInfo currentUserObj = (UserInfo) session.getAttribute(Constants.USERSESSION);
    if (currentUserObj != null && currentUserObj.getUserType() != null && currentUserObj.getUserType().getId() == 3) {
        response.sendRedirect(request.getContextPath() + "/Pages/SecondaryCodesGrid.jsp");
        return;
    }
    if (currentUserObj != null && currentUserObj.getUserType() != null && currentUserObj.getUserType().getId() == 1) {
        response.sendRedirect(request.getContextPath() + "/Pages/ProductDashboard.jsp");
        return;
    }
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <%@ include file="/common/common.jsp"%>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Primary Production Batches</title>
    
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</head>
<style>
    :root {
        --bg-gradient: linear-gradient(135deg, #f8fafc 0%, #e2e8f0 100%);
        --primary-color: #4f46e5;
        --secondary-color: #0f172a;
        --card-bg: rgba(255, 255, 255, 0.85);
        --card-border: rgba(255, 255, 255, 0.4);
        --shadow-md: 0 10px 15px -3px rgb(0 0 0 / 0.08), 0 4px 6px -4px rgb(0 0 0 / 0.08);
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

    /* SOLID STRUCTURAL WINDOW WRAPPERS: 
       Enforces a balanced flex layout side-by-side with the left menu.
    */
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

    /* SCROLL MANAGEMENT CONTAINER:
       Locks the scrolling views dynamically right above the fixed base footer bar.
    */
    .main-content {
        padding: 2rem;
        overflow-y: auto !important;
        flex: 1 !important;
    }

    /* Glassmorphic Container Cards */
    .glass-card {
        background: var(--card-bg);
        backdrop-filter: blur(16px);
        -webkit-backdrop-filter: blur(16px);
        border: 1px solid var(--card-border);
        border-radius: 16px;
        box-shadow: var(--shadow-md);
        padding: 1.5rem;
        margin-bottom: 0rem; /* Flushed drop parameters */
    }

    /* Modern Flex Page Headers */
    .dashboard-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        flex-wrap: wrap;
        gap: 1rem;
        margin-bottom: 2rem;
    }

    .page-title h2 {
        font-weight: 700;
        color: var(--secondary-color);
        margin: 0;
    }

    /* Custom Add Icon Action Button */
    .btn-add-action {
        background: linear-gradient(135deg, #4f46e5 0%, #6366f1 100%);
        color: #ffffff !important;
        padding: 0.6rem 1.2rem;
        border-radius: 10px;
        font-weight: 600;
        font-size: 0.9rem;
        text-decoration: none !important;
        display: inline-flex;
        align-items: center;
        gap: 8px;
        box-shadow: 0 4px 12px rgba(79, 70, 229, 0.25);
        transition: transform 0.2s ease, box-shadow 0.2s ease;
    }

    .btn-add-action:hover {
        transform: translateY(-1px);
        box-shadow: 0 6px 16px rgba(79, 70, 229, 0.35);
    }

    /* Elegant Custom Table Layout Grid Components */
    .custom-table {
        margin-bottom: 0;
    }

    .custom-table thead th {
        background-color: #0f172a !important;
        color: #ffffff !important;
        font-weight: 600;
        text-transform: uppercase;
        font-size: 0.8rem;
        letter-spacing: 0.5px;
        padding: 1rem;
        border: none;
        text-align: center;
    }

    .custom-table tbody tr {
        transition: background-color 0.15s ease;
    }

    .custom-table tbody tr:hover {
        background-color: rgba(241, 245, 249, 0.8) !important;
    }

    .custom-table td {
        padding: 1rem;
        vertical-align: middle;
        border-color: #e2e8f0;
        font-weight: 500;
        font-size: 0.9rem;
        text-align: center;
        color: #334155;
    }

    /* DataTables Pagination UI Tweaks */
    .dataTables_wrapper .dataTables_paginate .paginate_button.current {
        background: var(--primary-color) !important;
        color: #fff !important;
        border-radius: 8px !important;
        border: none !important;
    }

    /* Modern Loader Screen Overlay */
    .loader-overlay {
        position: fixed; top: 0; left: 0; width: 100%; height: 100%;
        background: rgba(15, 23, 42, 0.3); backdrop-filter: blur(4px);
        z-index: 9999; display: flex; align-items: center; justify-content: center;
    }

    @media(max-width: 992px) {
        .dashboard-container { flex-direction: column !important; }
    }
</style>
<body id="page-top" class="hanvika-admin-page"> 
    <div class="loader-overlay" id="dashboardLoader" style="display: none;">
        <div class="spinner-border text-primary" style="width: 3rem; height: 3rem;" role="status">
            <span class="visually-hidden">Loading...</span>
        </div>
    </div>

    <div class="dashboard-container">
        <%@ include file="/common/menu.jsp"%>
        
        <div class="main-wrapper">
            <%-- Dynamic header title configuration parameters context line mapping --%>
            <% request.setAttribute("pageTitle", "Primary Code Batches Management"); %>
            <%@ include file="/common/topbar.jsp"%>
            
            <main class="main-content">
                <div class="dashboard-header">
                    <div class="page-title">
                        <h2><i class="fa-solid fa-qrcode text-indigo me-2"></i>Primary Production Batches</h2>
                    </div>
                    <div>
                        <a href="<%=request.getContextPath()%>/Pages/GenerateCodes.jsp" class="btn-add-action">
                            <i class="fa-solid fa-plus-circle"></i> Generate New Codes
                        </a>
                    </div>
                </div>

                <div class="glass-card">
                    <input type="hidden" name="CurrentstatusID" id="CurrentstatusID" value="">
                    <input type="hidden" name="CurrentStatusFlag" id="CurrentStatusFlag" value="">
                    
                    <div class="table-responsive">
                        <table id="GenerateCodesListData" class="table custom-table table-bordered align-middle">
                            <thead>
                                <tr>
                                    <th>Sno</th>
                                    <th>Generated on Date/Time</th>
                                    <th>Company Name</th> 
                                    <th>Company Code</th> 
                                    <th>Plant Code</th> 
                                    <th>Line Code</th> 
                                    <th>Year</th>
                                    <th>No of Lots</th>
                                    <th>Total Codes</th>
                                    <th>Used Codes</th>   
                                </tr>
                            </thead>
                            <tbody></tbody>
                        </table>
                    </div>
                </div>

                <div class="notify-notifications clearfix">
                    <div id="messages"></div>
                </div>
            </main>
            
            <%@ include file="/common/footer.jsp"%>
        </div> 
    </div>
       
    <script src="<%=request.getContextPath()%>/includes/MasterJs/GenerateCodesGrid.js"></script>
</body>
</html>
