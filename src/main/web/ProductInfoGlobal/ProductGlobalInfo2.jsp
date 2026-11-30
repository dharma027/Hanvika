<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Product Global Info</title>
   
    <!-- Strong Favicon Fix -->
    <link rel="icon" href="https://dntech.in/favicon.ico" type="image/x-icon">
    <link rel="shortcut icon" href="https://dntech.in/favicon.ico" type="image/x-icon">
    <link rel="apple-touch-icon" href="https://dntech.in/favicon.ico">
    <meta name="msapplication-TileImage" content="https://dntech.in/favicon.ico">
    <link rel="icon" href="data:;base64,=" type="image/x-icon">

    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://code.jquery.com/ui/1.13.2/themes/smoothness/jquery-ui.css">
    <link rel="stylesheet" href="https://use.fontawesome.com/releases/v5.7.0/css/all.css">
  
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.6.0/jquery.min.js"></script>
    <script src="https://code.jquery.com/ui/1.13.2/jquery-ui.min.js"></script>
    <script src="./ckeditor/ckeditor.js"></script>
    <script src="./ckfinder/ckfinder.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/popper.js/1.16.0/umd/popper.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/jquery-validate/1.19.5/jquery.validate.min.js"></script>

    <style>
        .fa.fa-edit { cursor: pointer; }
        .bg-primary { background-color: #007bff !important; color: #fff; text-transform: capitalize; }
        .error { color: red; font-size: 12px; padding-top: 0.5rem; }
      
        .ajax-loader {
            position: fixed; top: 0; left: 0; z-index: 9999; width: 100%; height: 100%; display: none;
            background: rgba(0, 0, 0, 0.5);
        }
        .cv-spinner { height: 100%; display: flex; justify-content: center; align-items: center; }
        .spinner {
            width: 50px; height: 50px; border: 5px #ddd solid; border-top: 5px #2e93e6 solid;
            border-radius: 50%; animation: sp-anime 0.9s infinite linear;
        }
        @keyframes sp-anime { 100% { transform: rotate(360deg); } }
       
        .form-group label { font-weight: 500; }
        .input-group-text { background-color: #f8f9fa; cursor: pointer; }
        #unitPrice[readonly] { background-color: #f8f9fa; color: #495057; }

        /* ==================== IMPROVED TABLES ==================== */
        .image-table, .leaflet-table {
            table-layout: fixed;
            width: 100%;
            margin-top: 8px;
            border-collapse: collapse;
            background-color: #fff;
            box-shadow: 0 2px 8px rgba(0,0,0,0.08);
            border-radius: 6px;
            overflow: hidden;
        }
        .image-table th, .leaflet-table th {
            background-color: #f8f9fa;
            font-weight: 600;
            padding: 14px 12px;
            text-align: left;
            border-bottom: 2px solid #dee2e6;
        }
        .image-table th:last-child, .leaflet-table th:last-child {
            text-align: right;
            width: 28%;
        }
        .image-table td, .leaflet-table td {
            padding: 14px 12px;
            vertical-align: middle;
            border-bottom: 1px solid #f1f1f1;
        }
        .image-table td:last-child, .leaflet-table td:last-child {
            text-align: right;
            white-space: nowrap;
        }
        .image-table td:first-child, .leaflet-table td:first-child {
            word-break: break-all;
            font-size: 14px;
            color: #495057;
        }
        .btn-sm {
            margin: 0 4px;
            padding: 6px 14px;
            font-size: 13px;
            border: none;
            border-radius: 4px;
            font-weight: 500;
        }
        .btn-info { background-color: #17a2b8; color: white; }
        .btn-warning { background-color: #ffc107; color: black; }
        .btn-danger { background-color: #dc3545; color: white; }

        /* Conditional Headings */
        .section-heading {
            display: none; /* Hidden by default */
            margin-bottom: 8px;
            font-weight: 600;
            color: #495057;
        }
    </style>
</head>
<body>
<div class="ajax-loader" id="loader">
    <div class="cv-spinner"><span class="spinner"></span></div>
</div>

<div class="container-fluid">
    <div class="card m-4 shadow">
        <div class="card-header bg-primary">
            <h5 class="mb-0">Product Global Information</h5>
        </div>
        <div class="card-body">
            <form id="productProductionData" method="POST" enctype="multipart/form-data">
               
                <!-- Hidden fields -->
                <input type="hidden" name="companyID" id="companyID" value="<%=request.getParameter("CID")%>">
                <input type="hidden" name="secureKey" id="secureKey" value="<%=request.getParameter("SK")%>">
                <input type="hidden" id="packSizeNumeric" value="<%=request.getParameter("PS") != null ? request.getParameter("PS").replaceAll("[^0-9.]", "") : "0"%>">

                <!-- Basic Product Info -->
                <div class="row gutters m-3">
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <div class="form-group">
                            <label>Product Name <span class="text-danger">*</span></label>
                            <input type="text" class="form-control" id="productName" name="productName" value="<%=request.getParameter("P")%>" disabled required>
                        </div>
                    </div>
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <div class="form-group">
                            <label>Product Code</label>
                            <input type="text" class="form-control" id="productCode" name="productCode" value="<%=request.getParameter("PC") != null ? request.getParameter("PC") : ""%>" disabled>
                        </div>
                    </div>
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <div class="form-group">
                            <label>Product Technical Name</label>
                            <input type="text" class="form-control" id="technicalName" name="technicalName" value="<%=request.getParameter("PTN") != null ? request.getParameter("PTN") : ""%>" disabled>
                        </div>
                    </div>
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <div class="form-group">
                            <label>Product Type</label>
                            <input type="text" class="form-control" id="productType" name="productType" value="<%=request.getParameter("PT") != null ? request.getParameter("PT") : ""%>" disabled>
                        </div>
                    </div>
                </div>

                <!-- Other Fields -->
                <div class="row gutters m-3">
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Plant Code</label><input type="text" class="form-control" id="plantCode" name="plantCode" value="<%=request.getParameter("PI") != null ? request.getParameter("PI") : ""%>" disabled></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Line Code</label><input type="text" class="form-control" id="lineCode" name="lineCode" value="<%=request.getParameter("LI") != null ? request.getParameter("LI") : ""%>" disabled></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Unit Price</label><input type="text" class="form-control" id="unitPrice" name="unitPrice" value="<%=request.getParameter("UP") != null ? request.getParameter("UP") : ""%>" disabled></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>No. of Units</label><input type="number" class="form-control" id="noOfUnits" name="noOfUnits" value="<%=request.getParameter("NU") != null ? request.getParameter("NU") : ""%>" disabled></div></div>
                </div>

                <div class="row gutters m-3">
                    <div class="col-xl-3 col-lg-4 col-md-6"><label>Pack Size</label><input type="text" class="form-control" id="packSize" name="packSize" value="<%=request.getParameter("PS") != null ? request.getParameter("PS") : ""%>" disabled></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>MRP (₹)</label><input type="number" step="0.05" class="form-control" id="mrp" name="mrp" value="<%=request.getParameter("M") != null ? request.getParameter("M") : ""%>" disabled></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Pack Unit</label><input type="text" class="form-control" id="packUnit" name="packUnit" value="<%=request.getParameter("PU") != null ? request.getParameter("PU") : ""%>" disabled></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Packing Description</label><input type="text" class="form-control" id="packingDesc" name="packingDesc" value="<%=request.getParameter("PD") != null ? request.getParameter("PD") : ""%>" disabled></div></div>
                </div>

                <div class="row gutters m-3">
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Manufacturer Name</label><input type="text" class="form-control" id="manufacturerName" name="manufacturerName" value="<%=request.getParameter("C")%>" disabled></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Marketed By</label><input type="text" class="form-control" id="marketedBy" name="marketedBy" placeholder="Marketing company name"></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Manufacture For / Third Party</label><input type="text" class="form-control" id="manufactureFor" name="manufactureFor" placeholder="Manufacture For"></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Registration / License No</label><input type="text" class="form-control" id="registrationNo" name="registrationNo" placeholder="License No"></div></div>
                </div>

                <div class="row gutters m-3">
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>LIC Number</label><input type="text" class="form-control" id="licNumber" name="licNumber" placeholder="LIC No"></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Mfg Date</label><input type="date" class="form-control" id="mfgDate" name="mfgDate"></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Exp Date <small class="text-muted">(+2 years auto)</small></label><input type="date" class="form-control" id="expDate" name="expDate"></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Effective From Date</label><input type="date" class="form-control" id="effectiveFrom" name="effectiveFrom"></div></div>
                </div>

                <div class="row gutters m-3">
                    <div class="col-xl-3 col-lg-4 col-md-6"><div class="form-group"><label>Effective To Date</label><input type="date" class="form-control" id="effectiveTo" name="effectiveTo"></div></div>
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <label>Antidote Statement</label>
                        <div class="input-group">
                            <input type="text" class="form-control" id="antidoteStatement" name="antidoteStatement" readonly>
                            <div class="input-group-append">
                                <span class="input-group-text" data-toggle="modal" data-target="#AntidoteModal"><i class="fa fa-edit"></i></span>
                            </div>
                        </div>
                    </div>
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <label>Cautionary Symbol</label>
                        <div class="input-group">
                            <input type="text" class="form-control" id="cautionarySymbol" name="cautionarySymbol" readonly>
                            <div class="input-group-append">
                                <span class="input-group-text" data-toggle="modal" data-target="#CautionaryModal"><i class="fa fa-edit"></i></span>
                            </div>
                        </div>
                    </div>
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <label>Customer Care Details</label>
                        <div class="input-group">
                            <input type="text" class="form-control" id="customerCare" name="customerCare" readonly>
                            <div class="input-group-append">
                                <span class="input-group-text" data-toggle="modal" data-target="#CustomerCareModal"><i class="fa fa-edit"></i></span>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Upload Section -->
                <div class="row gutters m-3">
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <div class="form-group">
                            <label>Status</label>
                            <select class="form-control" id="status" name="status">
                                <option value="APPROVED">APPROVED</option>
                                <option value="PENDING">PENDING</option>
                            </select>
                        </div>
                    </div>
                    <div class="col-xl-3 col-lg-4 col-md-6">
                        <div class="form-group">
                            <label>Product Image</label>
                            <input type="file" class="form-control" id="productImage" name="productImage" accept="image/*">
                        </div>
                    </div>
                    <div class="col-xl-6 col-lg-4 col-md-6 align-self-end">
                        <div class="form-group">
                            <label>Product Leaflet (PDF)</label>
                            <input type="file" class="form-control" id="leafletPDF" accept="application/pdf">
                        </div>
                    </div>
                </div>

                <!-- Conditional Image Preview -->
                <div class="row gutters m-3">
                    <div class="col-xl-12">
                        <h6 class="section-heading" id="imageHeading">Product Image</h6>
                        <table class="table table-bordered image-table" id="imageTable" style="display:none;">
                            <thead>
                                <tr>
                                    <th>Product Image</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody id="imageTableBody"></tbody>
                        </table>
                    </div>
                </div>

                <!-- Conditional Leaflet Preview -->
                <div class="row gutters m-3">
                    <div class="col-xl-12">
                        <h6 class="section-heading" id="leafletHeading">Product Leaflet (PDF)</h6>
                        <table class="table table-bordered leaflet-table" id="leafletTable" style="display:none;">
                            <thead>
                                <tr>
                                    <th>Leaflet File</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody id="leafletTableBody"></tbody>
                        </table>
                    </div>
                </div>

                <input type="hidden" name="leafletPaths" id="leafletPaths">

                <div class="text-right mt-4 mr-3">
                    <button type="button" class="btn btn-danger mr-2" id="closePage">Close</button>
                    <button type="button" class="btn btn-primary" id="savetoProd">Save Product</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Existing Modals -->
<div class="modal fade" id="CautionaryModal" tabindex="-1">
    <div class="modal-dialog modal-xl">
        <div class="modal-content">
            <div class="modal-header"><h5 class="modal-title">Cautionary Symbol</h5><button type="button" class="close" data-dismiss="modal">×</button></div>
            <div class="modal-body"><textarea class="ckeditor" id="cautionaryEditor"></textarea></div>
            <div class="modal-footer">
                <button type="button" class="btn btn-primary" id="saveCautionary">Save</button>
                <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="CustomerCareModal" tabindex="-1">
    <div class="modal-dialog modal-xl">
        <div class="modal-content">
            <div class="modal-header"><h5 class="modal-title">Customer Care Details</h5><button type="button" class="close" data-dismiss="modal">×</button></div>
            <div class="modal-body"><textarea class="ckeditor" id="customerEditor"></textarea></div>
            <div class="modal-footer">
                <button type="button" class="btn btn-primary" id="saveCustomerCare">Save</button>
                <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="AntidoteModal" tabindex="-1">
    <div class="modal-dialog modal-xl">
        <div class="modal-content">
            <div class="modal-header"><h5 class="modal-title">Antidote Statement</h5><button type="button" class="close" data-dismiss="modal">×</button></div>
            <div class="modal-body"><textarea class="ckeditor" id="antidoteEditor"></textarea></div>
            <div class="modal-footer">
                <button type="button" class="btn btn-primary" id="saveAntidote">Save</button>
                <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<!-- New Confirmation Modal -->
<div class="modal fade" id="confirmModal" tabindex="-1">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Confirmation</h5>
                <button type="button" class="close" data-dismiss="modal">X</button>
            </div>
            <div class="modal-body" id="confirmMessage">Are you sure?</div>
            <div class="modal-footer">
                <button type="button" class="btn btn-secondary" data-dismiss="modal">Cancel</button>
                <button type="button" class="btn btn-danger" id="confirmYes">OK</button>
            </div>
        </div>
    </div>
</div>

<!-- Success Toast -->
<div class="toast" id="successToast" style="position: fixed; top: 20px; right: 20px; z-index: 99999;" data-delay="2500">
    <div class="toast-header bg-success text-white">
        <strong class="mr-auto">Success</strong>
        <button type="button" class="ml-2 mb-1 close" data-dismiss="toast">X</button>
    </div>
    <div class="toast-body">Product saved successfully!</div>
</div>

<script src="<%=request.getContextPath()%>/ProductInfoGlobal/ProductGlobalInfo2.js"></script>
</body>
</html>