<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Product Global Info</title>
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
</head>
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
#unitPriceFeedback { color: #fd7e14; }
</style>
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

                <!-- ──────────────────────────────────────── Basic Product Info ──────────────────────────────────────── -->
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
                        <label>Cautionary Symbol (as per toxicity)</label>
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

                <!-- ────────────────────────────── LEAFLET + IMAGE + STATUS ────────────────────────────── -->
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

                    <div class="col-xl-3 col-lg-4 col-md-6 align-self-end">
                        <div class="form-group">
                            <label> </label>
                            <button type="button" class="btn btn-success form-control" id="showAddLeafletRow">Add  Leaflet</button>
                        </div>
                    </div>
                </div>

                <!-- Leaflet input row -->
                <div class="row gutters m-3" id="leafletInputRow" style="display:none;">
                    <div class="col-xl-4 col-lg-4 col-md-6">
                        <div class="form-group">
                            <label>Leaflet Language</label>
                            <select class="form-control" id="leafletLanguage">
                                <option value="">Select Language</option>
                                <option value="ENGLISH">English</option>
                                <option value="HINDI">Hindi</option>
                                <option value="TELUGU">Telugu</option>
                                <option value="TAMIL">Tamil</option>
                                <option value="KANNADA">Kannada</option>
                                <option value="MALAYALAM">Malayalam</option>
                                <option value="MARATHI">Marathi</option>
                                <option value="GUJARATI">Gujarati</option>
                                <option value="PUNJABI">Punjabi</option>
                            </select>
                        </div>
                    </div>
                    <div class="col-xl-4 col-lg-4 col-md-6">
                        <div class="form-group">
                            <label>Leaflet PDF</label>
                            <input type="file" class="form-control" id="leafletPDF" accept="application/pdf">
                        </div>
                    </div>
                    <div class="col-xl-3 col-lg-4 col-md-6 align-self-end">
                        <div class="form-group">
                            <label> </label>
                            <button type="button" class="btn btn-primary form-control" id="addLeafletBtn">Add</button>
                        </div>
                    </div>
                </div>

                <!-- Added leaflets table -->
                <div class="row gutters m-3">
                    <div class="col-xl-12 col-lg-12 col-md-12">
                        <table class="table table-bordered mt-2" id="leafletTable" style="display:none;">
                            <thead>
                                <tr>
                                    <th>Language</th>
                                    <th>PDF File</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody id="leafletTableBody"></tbody>
                        </table>
                    </div>
                </div>

                <!-- Hidden field that will contain comma-separated filenames -->
                <input type="hidden" name="leafletPaths" id="leafletPaths">

                <div class="text-right mt-4 mr-3">
                    <button type="button" class="btn btn-danger mr-2" id="closePage">Close</button>
                    <button type="button" class="btn btn-primary" id="savetoProd">Save Product</button>
                </div>

            </form>
        </div>
    </div>
</div>

<!-- Modals (unchanged) -->
<div class="modal fade" id="CautionaryModal" tabindex="-1" role="dialog">
    <div class="modal-dialog modal-xl" role="document">
        <div class="modal-content">
            <div class="modal-header"><h5 class="modal-title">Cautionary Symbol as per Toxicity</h5><button type="button" class="close" data-dismiss="modal">×</button></div>
            <div class="modal-body"><textarea class="ckeditor" name="cautionaryEditor" id="cautionaryEditor"></textarea></div>
            <div class="modal-footer">
                <button type="button" class="btn btn-primary" id="saveCautionary">Save</button>
                <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="CustomerCareModal" tabindex="-1" role="dialog">
    <div class="modal-dialog modal-xl" role="document">
        <div class="modal-content">
            <div class="modal-header"><h5 class="modal-title">Customer Care Details</h5><button type="button" class="close" data-dismiss="modal">×</button></div>
            <div class="modal-body"><textarea class="ckeditor" name="customerEditor" id="customerEditor"></textarea></div>
            <div class="modal-footer">
                <button type="button" class="btn btn-primary" id="saveCustomerCare">Save</button>
                <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<div class="modal fade" id="AntidoteModal" tabindex="-1" role="dialog">
    <div class="modal-dialog modal-xl" role="document">
        <div class="modal-content">
            <div class="modal-header"><h5 class="modal-title">Antidote Statement</h5><button type="button" class="close" data-dismiss="modal">×</button></div>
            <div class="modal-body"><textarea class="ckeditor" name="antidoteEditor" id="antidoteEditor"></textarea></div>
            <div class="modal-footer">
                <button type="button" class="btn btn-primary" id="saveAntidote">Save</button>
                <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<script>
// CKEditor
CKEDITOR.replace('cautionaryEditor', { height: 320 });
CKEDITOR.replace('customerEditor', { height: 320 });
CKEDITOR.replace('antidoteEditor', { height: 320 });

// Modal save → show truncated preview
$("#saveCautionary").click(function() {
    var data = CKEDITOR.instances.cautionaryEditor.getData();
    $("#cautionarySymbol").val(data.replace(/<[^>]+>/g, '').substring(0,120) + (data.length > 120 ? '...' : ''));
    $("#CautionaryModal").modal("hide");
});
$("#saveCustomerCare").click(function() {
    var data = CKEDITOR.instances.customerEditor.getData();
    $("#customerCare").val(data.replace(/<[^>]+>/g, '').substring(0,120) + (data.length > 120 ? '...' : ''));
    $("#CustomerCareModal").modal("hide");
});
$("#saveAntidote").click(function() {
    var data = CKEDITOR.instances.antidoteEditor.getData();
    $("#antidoteStatement").val(data.replace(/<[^>]+>/g, '').substring(0,120) + (data.length > 120 ? '...' : ''));
    $("#AntidoteModal").modal("hide");
});

$("#closePage").click(function() { window.close(); });
</script>

<!-- Your ProductGlobalInfo.js should be updated to handle filenames only -->
<script src="<%=request.getContextPath()%>/ProductInfoGlobal/ProductGlobalInfo.js"></script>

</body>
</html>