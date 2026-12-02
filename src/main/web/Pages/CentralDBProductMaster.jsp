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
    <title>Product Master - Hanvika</title>
    
    <link href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700&display=swap" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <script src="<%=request.getContextPath()%>/includes/js/jquery.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <style>
        :root {
            --bg-gradient: linear-gradient(135deg, #f2f8ec 0%, #e7f1dd 100%);
            --primary-color: #397844;
            --accent-green: #78a95a;
            --secondary-color: #244f36;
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
            background: linear-gradient(135deg, #397844 0%, #244f36 100%);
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
        .verification-url-cell { min-width: 320px; max-width: 430px; overflow-wrap: anywhere; font-size: .76rem; }
        .verification-url-cell a { color: #28613c; }
        .custom-table thead th {
            background-color: var(--secondary-color) !important;
            color: #ffffff !important;
            font-weight: 600;
            text-transform: uppercase;
            font-size: 0.8rem;
            letter-spacing: 0.5px;
            padding: 0.9rem;
            white-space: nowrap !important;
        }
        .custom-table tbody td {
            font-weight: 500;
            color: #334155;
            padding: 0.8rem;
            vertical-align: middle;
            font-size: 0.9rem;
        }
        .badge-active {
            background-color: #dcfce7;
            color: #15803d;
            font-weight: 600;
            padding: 0.35rem 0.75rem;
            border-radius: 20px;
            font-size: 0.75rem;
        }
        .badge-inactive {
            background-color: #fee2e2;
            color: #b91c1c;
            font-weight: 600;
            padding: 0.35rem 0.75rem;
            border-radius: 20px;
            font-size: 0.75rem;
        }
        .btn-action-icon {
            width: 32px;
            height: 32px;
            border-radius: 8px;
            display: inline-flex;
            align-items: center;
            justify-content: center;
            border: none;
            margin: 0 2px;
            transition: transform 0.15s ease;
        }
        .btn-action-icon:hover { transform: scale(1.1); }
        .btn-view { background: #e0e7ff; color: #4338ca; }
        .btn-edit { background: #fef3c7; color: #b45309; }
        .btn-toggle { background: #dbeafe; color: #1d4ed8; }
        .btn-delete { background: #fee2e2; color: #b91c1c; }
        .loader-overlay {
            position: fixed;
            top: 0; left: 0; width: 100%; height: 100%;
            background: rgba(15, 23, 42, 0.3);
            backdrop-filter: blur(4px);
            z-index: 9999;
            display: flex; align-items: center; justify-content: center;
        }
    </style>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/includes/css/hanvika-admin-polish.css?v=3">
</head>
<body class="hanvika-admin-page">
    <div class="loader-overlay" id="pageLoader" style="display: none;">
        <div class="spinner-border text-primary" style="width: 3rem; height: 3rem;" role="status">
            <span class="visually-hidden">Loading...</span>
        </div>
    </div>

    <div class="dashboard-container">
        <%@ include file="/common/menu.jsp"%>
        <div class="main-wrapper">
            <% request.setAttribute("pageTitle", "Hanvika Product Master"); %>
            <%@ include file="/common/topbar.jsp"%>

            <main class="main-content">
                <div id="alertPlaceholder"></div>

                <div class="dashboard-header">
                    <div>
                        <nav aria-label="breadcrumb">
                            <ol class="breadcrumb mb-1">
                                <li class="breadcrumb-item"><a href="<%=request.getContextPath()%>/home" class="text-decoration-none">Home</a></li>
                                <li class="breadcrumb-item">Masters</li>
                                <li class="breadcrumb-item active" aria-current="page">Hanvika Product Master</li>
                            </ol>
                        </nav>
                        <h2 class="h3 font-weight-bold" style="color: #244f36;">
                            <i class="fa-solid fa-boxes-stacked me-2 text-primary"></i>Hanvika Product Master
                        </h2>
                    </div>
                    <div class="d-flex flex-wrap gap-2 justify-content-end">
                        <input type="file" id="bulkProductExcel" accept=".xlsx,.xls,application/vnd.openxmlformats-officedocument.spreadsheetml.sheet,application/vnd.ms-excel" class="d-none">
                        <button type="button" class="btn btn-outline-success" id="bulkExcelButton" title="Upload Excel to insert new product codes or update matching product codes">
                            <i class="fa-solid fa-file-excel me-1"></i>Bulk Excel Upload
                        </button>
                        <a class="btn btn-outline-success" href="<%=request.getContextPath()%>/master/centralProduct/importTemplate.xls">
                            <i class="fa-solid fa-download me-1"></i>Excel Template
                        </a>
                        <a class="btn btn-outline-primary" href="<%=request.getContextPath()%>/master/centralProduct/qr/bulk.pdf">
                            <i class="fa-solid fa-file-pdf me-1"></i>Download All QR PDF
                        </a>
                        <a class="btn btn-outline-success" href="<%=request.getContextPath()%>/master/centralProduct/qr/bulk.docx">
                            <i class="fa-solid fa-file-word me-1"></i>Download All QR Word
                        </a>
                        <button class="btn btn-add-primary" onclick="openAddModal()">
                            <i class="fa-solid fa-plus me-2"></i>Add Hanvika Product
                        </button>
                    </div>
                </div>
                <div class="small text-muted mb-3" id="bulkExcelHelp">Excel columns: Product Name and Product Code are required. Matching product codes update existing products and keep their UID/QR; new products are added up to 1,000 total.</div>

                <!-- Filters & Search Toolbar -->
                <div class="glass-card mb-4 p-3">
                    <div class="row g-3 align-items-center">
                        <div class="col-md-5">
                            <div class="input-group">
                                <span class="input-group-text bg-white border-end-0"><i class="fa-solid fa-magnifying-glass text-muted"></i></span>
                                <input type="text" id="searchInput" class="form-control border-start-0" placeholder="Search by name, code, company, or technical formula...">
                            </div>
                        </div>
                        <div class="col-md-3">
                            <select id="statusFilter" class="form-select">
                                <option value="all">All Statuses</option>
                                <option value="1">Active Only</option>
                                <option value="0">Inactive Only</option>
                            </select>
                        </div>
                        <div class="col-md-2">
                            <select id="pageSizeSelect" class="form-select">
                                <option value="10">10 per page</option>
                                <option value="25">25 per page</option>
                                <option value="50">50 per page</option>
                            </select>
                        </div>
                        <div class="col-md-2 text-end">
                            <button class="btn btn-outline-secondary w-100" onclick="resetFilters()">
                                <i class="fa-solid fa-arrow-rotate-left me-1"></i>Reset
                            </button>
                        </div>
                    </div>
                </div>

                <!-- Data Table Card -->
                <div class="glass-card mb-0">
                    <div class="table-responsive">
                        <table class="table custom-table table-hover align-middle mb-0">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Product Code</th>
                                    <th>Product Name</th>
                                    <th>Category</th>
                                    <th>Company</th>
                                    <th>Pack Details</th>
                                    <th>UID</th><th>QR PNG</th><th>QR PDF</th><th>Edit</th><th>Microsite URL</th>
                                </tr>
                            </thead>
                            <tbody id="productTableBody">
                                <tr><td colspan="11" class="text-center py-4 text-muted">Loading product records...</td></tr>
                            </tbody>
                        </table>
                    </div>

                    <!-- Pagination Controls -->
                    <div class="d-flex justify-content-between align-items-center mt-3 flex-wrap gap-2">
                        <div id="paginationInfo" class="text-muted small font-weight-bold">Showing 0 to 0 of 0 entries</div>
                        <nav aria-label="Page navigation">
                            <ul class="pagination pagination-sm mb-0" id="paginationControls"></ul>
                        </nav>
                    </div>
                </div>
            </main>

            <%@ include file="/common/footer.jsp"%>
        </div>
    </div>

    <!-- ADD / EDIT MODAL -->
    <div class="modal fade" id="productFormModal" tabindex="-1" aria-hidden="true" data-bs-backdrop="static">
        <div class="modal-dialog modal-xl modal-dialog-centered modal-dialog-scrollable hanvika-form-dialog hanvika-product-dialog">
            <div class="modal-content border-0 shadow-lg rounded-4 hanvika-modal">
                <div class="modal-header bg-light">
                    <h5 class="modal-title font-weight-bold" id="formModalTitle">Add Hanvika Product</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <form id="productForm" >
                    <input type="hidden" id="editProductId" name="id">
                    <div class="modal-body p-4"><div id="formErrorAlert" class="alert alert-danger d-none"></div>
                        <div class="row g-3 hanvika-four-field-grid">
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Product Name <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="productName" required>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Product Code <span class="text-danger">*</span></label>
                                <input type="text" class="form-control" id="productCode" required>
                            </div>
                            <div class="col-md-6"><label class="form-label">Product category *</label><input class="form-control" id="productCategory" required placeholder="Botanical Extract"></div>
                            <div class="col-md-6"><label class="form-label">Gazette notification number & date *</label><input class="form-control" id="gazetteNotification" required></div>
                            <div class="col-md-6"><label class="form-label">TG / licence number *</label><input class="form-control" id="licNumber" required></div>
                            <div class="col-md-6"><label class="form-label">Name of crop *</label><input class="form-control" id="cropName" required></div>
                            <div class="col-md-6"><label class="form-label">Dosage *</label><input class="form-control" id="dosage" required></div>
                            <div class="col-md-6"><label class="form-label">Registration number *</label><input class="form-control" id="registratonNumber" required></div>
                            <div class="col-md-6"><label class="form-label">Cautionary symbol text *</label><input class="form-control" id="cautionarySymbol" required></div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Technical / Generic Name</label>
                                <input type="text" class="form-control" id="productTechnicalName">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Company Name</label>
                                <input type="text" class="form-control" id="companyName" placeholder="Hanvika">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Company ID / Code</label>
                                <input type="text" class="form-control" id="companyId" placeholder="e.g. 111">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Plant Name / ID</label>
                                <input type="text" class="form-control" id="plantName" placeholder="e.g. P1">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Line Name / ID</label>
                                <input type="text" class="form-control" id="lineName" placeholder="e.g. L1">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Pack Size</label>
                                <input type="number" step="0.01" class="form-control" id="packSize" placeholder="100.00">
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">Pack Unit</label>
                                <select class="form-select" id="packUnit"><option value="">Select pack unit</option><option value="ML">Millilitre (ML)</option><option value="LTR">Litre (LTR)</option><option value="L">Litre (L)</option><option value="GMS">Grams (GMS)</option><option value="GM">Gram (GM)</option><option value="KG">Kilogram (KG)</option><option value="MG">Milligram (MG)</option><option value="PCS">Pieces (PCS)</option><option value="NOS">Numbers (NOS)</option></select>
                            </div>
                            <div class="col-md-4">
                                <label class="form-label small font-weight-bold">MRP (₹)</label>
                                <input type="number" step="0.01" class="form-control" id="mrp" placeholder="0.00">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Unit Price (₹)</label>
                                <input type="number" step="0.01" class="form-control" id="unitPriceInGrmMl" placeholder="0.00">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Manufacturer Name</label>
                                <input type="text" class="form-control" id="manufacturerName">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Customer Care Contact</label>
                                <input type="text" class="form-control" id="customerCareDetails">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Antidote Statement</label>
                                <input type="text" class="form-control" id="antidoteStatement">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label small font-weight-bold">Status</label>
                                <select class="form-select" id="activeStatus">
                                    <option value="true">Active</option>
                                    <option value="false">Inactive</option>
                                </select>
                            </div>
                            <div class="col-12"><label class="form-label">Composition *</label><textarea class="form-control" id="compositionDetails" rows="3" required placeholder="Ingredient — content; one per line"></textarea></div>
                            <div class="col-12"><label class="form-label">Specifications *</label><textarea class="form-control" id="specificationDetails" rows="3" required placeholder="Parameter — value; one per line"></textarea></div>
                            <div class="col-md-6">
                                <label class="form-label">Product image</label>
                                <input type="file" class="form-control" id="productImageFile" accept="image/*">
                                <small class="text-muted" id="currentProductImage">Optional. Choose an image file.</small>
                                <small class="text-muted text-break d-block" id="savedProductImagePath">No saved file path.</small>
                                <a id="existingProductImageLink" class="d-none small d-block mt-1" target="_blank" rel="noopener">View saved image</a>
                                <img id="existingProductImagePreview" class="d-none mt-2" alt="Saved product image preview" style="max-width:120px;max-height:100px;object-fit:contain;border:1px solid #dee2e6;border-radius:6px;padding:4px">
                                <input type="hidden" id="productImagePath">
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Product leaflet</label>
                                <input type="file" class="form-control" id="leafletFile" accept="application/pdf,image/*">
                                <small class="text-muted" id="currentLeaflet">Optional. Choose a PDF or image file.</small>
                                <small class="text-muted text-break d-block" id="savedLeafletPath">No saved file path.</small>
                                <a id="existingLeafletLink" class="d-none small d-block mt-1" target="_blank" rel="noopener">Open saved leaflet</a>
                                <input type="hidden" id="leafLetPAth">
                            </div>
                        </div>
                    </div>
                    <div class="modal-footer bg-light">
                        <button type="button" class="btn btn-outline-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary px-4" id="submitBtn">Save Product</button>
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
                    <h5 class="modal-title font-weight-bold"><i class="fa-solid fa-eye me-2 text-primary"></i>Hanvika Product Specification</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                </div>
                <div class="modal-body p-4" id="viewModalBody">
                </div>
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
    <script src="<%=request.getContextPath()%>/includes/MasterJs/centralProductMaster.js?v=<%=System.currentTimeMillis()%>"></script>
</body>
</html>
