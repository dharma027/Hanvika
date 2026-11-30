<%@page import="com.hanvika.Constants"%>
<%@page import="com.hanvika.hibernate.models.UserInfo"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    UserInfo currentUserObj = (UserInfo) session.getAttribute(Constants.USERSESSION);
    if (currentUserObj == null || currentUserObj.getUserType() == null || currentUserObj.getUserType().getId() != 1) {
        response.sendRedirect(request.getContextPath() + "/home");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <%@ include file="/common/common.jsp"%>
    <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=5.0, user-scalable=yes">
    <title>Role Master - Hanvika</title>
    
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <script src="<%=request.getContextPath()%>/includes/js/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <style>
        :root {
            --bg-gradient: linear-gradient(135deg, #f8fafc 0%, #e2e8f0 100%);
            --primary-color: #094074;
            --accent-green: #3aa935;
            --secondary-color: #0b1e33;
            --card-bg: rgba(255, 255, 255, 0.9);
            --card-border: rgba(255, 255, 255, 0.5);
            --shadow-md: 0 10px 15px -3px rgba(9, 64, 116, 0.08), 0 4px 6px -4px rgba(9, 64, 116, 0.05);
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
            margin-bottom: 1.5rem;
        }
        .btn-add-primary {
            background: linear-gradient(135deg, #094074 0%, #0b1e33 100%);
            color: #ffffff !important;
            border: none;
            border-radius: 10px;
            padding: 0.6rem 1.25rem;
            font-weight: 600;
            box-shadow: 0 4px 12px rgba(9, 64, 116, 0.25);
            transition: all 0.2s ease;
        }
        .btn-add-primary:hover {
            transform: translateY(-2px);
            box-shadow: 0 6px 16px rgba(9, 64, 116, 0.35);
        }
        .table-responsive {
            border-radius: 12px;
            overflow-x: auto !important;
            border: 1px solid #e2e8f0;
            background: #ffffff;
        }
        .table th {
            background: #f8fafc;
            color: #475569;
            font-weight: 600;
            font-size: 0.85rem;
            text-transform: uppercase;
            letter-spacing: 0.05em;
            border-bottom: 2px solid #e2e8f0;
            padding: 1rem 0.75rem;
            white-space: nowrap;
        }
        .table td {
            vertical-align: middle;
            padding: 0.85rem 0.75rem;
            font-size: 0.9rem;
            border-bottom: 1px solid #f1f5f9;
        }
        .action-btns .btn {
            padding: 0.35rem 0.6rem;
            font-size: 0.8rem;
            border-radius: 6px;
        }
    </style>
</head>
<body class="hanvika-admin-page">
    <div class="dashboard-container">
        <%@ include file="/common/menu.jsp"%>
        
        <div class="main-wrapper">
            <% request.setAttribute("pageTitle", "Role Master"); %>
            <%@ include file="/common/topbar.jsp"%>
            
            <main class="main-content">
                <div class="dashboard-header">
                    <div>
                        <h2 class="h4 font-weight-bold text-dark mb-1">
                            <i class="fa-solid fa-user-shield text-primary me-2"></i>Role Master
                        </h2>
                        <p class="text-muted small mb-0">Manage authorization roles and security privilege classifications</p>
                    </div>
                    <div>
                        <button type="button" class="btn btn-add-primary" id="openAddModalBtn">
                            <i class="fa-solid fa-shield-halved me-1"></i> Add New Role
                        </button>
                    </div>
                </div>

                <!-- SEARCH & FILTER BAR -->
                <div class="glass-card mb-4 p-3">
                    <div class="row g-2 align-items-center">
                        <div class="col-md-5">
                            <div class="input-group">
                                <span class="input-group-text bg-white border-end-0 text-muted">
                                    <i class="fa-solid fa-magnifying-glass"></i>
                                </span>
                                <input type="text" class="form-control border-start-0 ps-0" id="searchInput" placeholder="Search by role name or description...">
                            </div>
                        </div>
                        <div class="col-md-3">
                            <select class="form-select" id="statusFilter">
                                <option value="">All Statuses</option>
                                <option value="true">Active</option>
                                <option value="false">Inactive</option>
                            </select>
                        </div>
                        <div class="col-md-2">
                            <select class="form-select" id="pageSizeSelect">
                                <option value="10">10 per page</option>
                                <option value="25">25 per page</option>
                                <option value="50">50 per page</option>
                                <option value="100">100 per page</option>
                            </select>
                        </div>
                        <div class="col-md-2 text-end">
                            <button type="button" class="btn btn-outline-secondary w-100" id="resetFiltersBtn">
                                <i class="fa-solid fa-arrow-rotate-left me-1"></i> Reset
                            </button>
                        </div>
                    </div>
                </div>

                <!-- DATA TABLE -->
                <div class="glass-card p-0">
                    <div class="table-responsive">
                        <table class="table table-hover align-middle mb-0" id="roleTable">
                            <thead>
                                <tr>
                                    <th class="text-center" style="width: 50px;">#</th>
                                    <th>Role ID</th>
                                    <th>Role Name</th>
                                    <th>Description / Responsibilities</th>
                                    <th class="text-center">Status</th>
                                    <th class="text-center" style="width: 170px;">Actions</th>
                                </tr>
                            </thead>
                            <tbody id="roleTableBody">
                                <!-- Dynamic records loaded via JS -->
                            </tbody>
                        </table>
                    </div>
                    <!-- PAGINATION BAR -->
                    <div class="d-flex justify-content-between align-items-center p-3 border-top bg-light rounded-bottom-4">
                        <div class="small text-muted" id="pageInfo">Showing 0 of 0 records</div>
                        <nav id="paginationContainer"></nav>
                    </div>
                </div>
            </main>
        </div>
    </div>

    <!-- ADD / EDIT ROLE MODAL -->
    <div class="modal fade" id="addRoleModal" tabindex="-1" aria-hidden="true" data-bs-backdrop="static">
        <div class="modal-dialog modal-dialog-centered modal-dialog-scrollable hanvika-form-dialog">
            <div class="modal-content border-0 shadow-lg rounded-4 hanvika-modal">
                <div class="modal-header bg-light">
                    <h5 class="modal-title font-weight-bold" id="modalTitle">Add New Role</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <form id="roleForm">
                    <div class="modal-body p-4">
                        <div id="formErrorAlert" class="alert alert-danger d-none mb-3"></div>
                        <input type="hidden" id="roleId">

                        <div class="row g-3 hanvika-four-field-grid">
                            <div class="col-12">
                                <label class="form-label small font-weight-bold">Role Name <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="roleName" required placeholder="e.g. SUPERVISOR or OPERATOR">
                            </div>
                            <div class="col-12">
                                <label class="form-label small font-weight-bold">Description</label>
                                <textarea class="form-control" id="roleDescription" rows="3" placeholder="Explain the responsibilities and scope of this role..."></textarea>
                            </div>
                            <div class="col-12">
                                <label class="form-label small font-weight-bold">Status</label>
                                <select class="form-select" id="activeStatus">
                                    <option value="true">Active</option>
                                    <option value="false">Inactive</option>
                                </select>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer bg-light">
                        <button type="button" class="btn btn-outline-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary px-4" id="submitBtn">Save Role</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- STATUS TOGGLE / DELETE CONFIRMATION MODAL -->
    <div class="modal fade" id="confirmActionModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content border-0 shadow rounded-4">
                <div class="modal-header">
                    <h5 class="modal-title font-weight-bold" id="confirmModalTitle">Confirm Action</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body" id="confirmModalMessage">
                    Are you sure you want to proceed?
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="button" class="btn btn-primary" id="confirmProceedBtn">Confirm</button>
                </div>
            </div>
        </div>
    </div>

    <!-- Master JS script -->
    <script src="<%=request.getContextPath()%>/includes/MasterJs/roleMaster.js?v=<%=System.currentTimeMillis()%>"></script>
</body>
</html>
