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
    <title>Plant Product Master - Hanvika</title>
    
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
            <% request.setAttribute("pageTitle", "Plant Product Master"); %>
            <%@ include file="/common/topbar.jsp"%>
            
            <main class="main-content">
                <div class="dashboard-header">
                    <div>
                        <h2 class="h4 font-weight-bold text-dark mb-1">
                            <i class="fa-solid fa-industry text-primary me-2"></i>Plant Product Master
                        </h2>
                        <p class="text-muted small mb-0">Manage localized plant packaging lines, SKUs, and packaging master data</p>
                    </div>
                    <div>
                        <button type="button" class="btn btn-add-primary" id="openAddModalBtn">
                            <i class="fa-solid fa-plus me-1"></i> Add Plant Product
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
                                <input type="text" class="form-control border-start-0 ps-0" id="searchInput" placeholder="Search by name, code, plant or company...">
                            </div>
                        </div>
                        <div class="col-md-3">
                            <select class="form-select" id="statusFilter">
                                <option value="">All Statuses</option>
                                <option value="Active">Active</option>
                                <option value="Inactive">Inactive</option>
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
                        <table class="table table-hover align-middle mb-0" id="plantProductTable">
                            <thead>
                                <tr>
                                    <th class="text-center" style="width: 50px;">#</th>
                                    <th>Product Code</th>
                                    <th>Product Name</th>
                                    <th>Plant Name</th>
                                    <th>Line Name</th>
                                    <th>Pack Size</th>
                                    <th>MRP (₹)</th>
                                    <th class="text-center">Status</th>
                                    <th class="text-center" style="width: 170px;">Actions</th>
                                </tr>
                            </thead>
                            <tbody id="productTableBody">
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

    <!-- ADD / EDIT MODAL -->
    <div class="modal fade" id="addPlantProductModal" tabindex="-1" aria-hidden="true" data-bs-backdrop="static">
        <div class="modal-dialog modal-xl modal-dialog-centered modal-dialog-scrollable hanvika-form-dialog">
            <div class="modal-content border-0 shadow-lg rounded-4 hanvika-modal">
                <div class="modal-header bg-light">
                    <h5 class="modal-title font-weight-bold" id="modalTitle">Add Plant Product</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <form id="plantProductForm">
                    <div class="modal-body p-4">
                        <div id="formErrorAlert" class="alert alert-danger d-none mb-3"></div>
                        <input type="hidden" id="productId">

                        <div class="row g-3 hanvika-four-field-grid">
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Product Code <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="productCode" required placeholder="e.g. PP001">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Product Name <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="productName" required placeholder="e.g. Premium Formula">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Technical / Generic Name</label>
                                <input type="text" class="form-control" id="productTechnicalName" placeholder="Active compound name">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Product Type</label>
                                <input type="text" class="form-control" id="productType" placeholder="e.g. Bottle, Box, Pouch">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Plant Name / ID</label>
                                <input type="text" class="form-control" id="plantName" placeholder="e.g. Plant Unit 1">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Line Name / ID</label>
                                <input type="text" class="form-control" id="lineName" placeholder="e.g. High-Speed Line 1">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Pack Size</label>
                                <input type="text" class="form-control" id="packSize" placeholder="e.g. 250">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Pack Unit</label>
                                <select class="form-select" id="packUnit"><option value="">Select pack unit</option><option value="ML">Millilitre (ML)</option><option value="LTR">Litre (LTR)</option><option value="L">Litre (L)</option><option value="GMS">Grams (GMS)</option><option value="GM">Gram (GM)</option><option value="KG">Kilogram (KG)</option><option value="MG">Milligram (MG)</option><option value="PCS">Pieces (PCS)</option><option value="NOS">Numbers (NOS)</option></select>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">MRP (₹)</label>
                                <input type="number" step="0.01" class="form-control" id="mrp" placeholder="0.00">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Unit Price (₹)</label>
                                <input type="number" step="0.01" class="form-control" id="unitPrice" placeholder="0.00">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">No. of Units</label>
                                <input type="number" class="form-control" id="noOfUnits" placeholder="1">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Status</label>
                                <select class="form-select" id="activeStatus">
                                    <option value="Active">Active</option>
                                    <option value="Inactive">Inactive</option>
                                </select>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Company Name</label>
                                <input type="text" class="form-control" id="companyName" placeholder="Company name">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Manufacturer Name</label>
                                <input type="text" class="form-control" id="manufacturerName">
                            </div>
                            <div class="col-12">
                                <label class="form-label small font-weight-bold">Product Description / Notes</label>
                                <textarea class="form-control" id="productDescription" rows="2" placeholder="Optional notes..."></textarea>
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer bg-light">
                        <button type="button" class="btn btn-outline-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary px-4" id="submitBtn">Save Plant Product</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <!-- VIEW DETAILS MODAL -->
    <div class="modal fade" id="viewDetailsModal" tabindex="-1" aria-hidden="true">
        <div class="modal-dialog modal-lg modal-dialog-centered">
            <div class="modal-content border-0 shadow-lg rounded-4 hanvika-modal">
                <div class="modal-header bg-light">
                    <h5 class="modal-title font-weight-bold"><i class="fa-solid fa-eye me-2 text-primary"></i>Plant Product Details</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body p-4" id="viewModalBody"></div>
                <div class="modal-footer bg-light">
                    <button type="button" class="btn btn-secondary px-4" data-bs-dismiss="modal">Close</button>
                </div>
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
    <script src="<%=request.getContextPath()%>/includes/MasterJs/plantProductMaster.js?v=<%=System.currentTimeMillis()%>"></script>
</body>
</html>
