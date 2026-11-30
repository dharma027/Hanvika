/**
 * Product Analytics & UID Lookup Business Engine Controller Logic
 * Built for DN Enterprise Dashboard Ecosystem
 */

$(document).ready(function() {
    $(document).on('click', '#btnSearchUidData', function(e) {
        e.preventDefault();
        const uidCode = $("#txtSearchUidCode").val().trim();
        if (!uidCode) {
            alert("Please enter or scan a valid UID code or URL to search.");
            return;
        }
        fetchRecordByUidCode(uidCode);
    });

    $(document).on('click', '#btnClearUidSearch', function(e) {
        e.preventDefault();
        $("#txtSearchUidCode").val('');
        $("#cardUidResultContainer").fadeOut(150);
        $("#tbodyUidDetailsResult").empty();
        $("#divAdvancedProductSpecsTarget").empty();
        $("#imgProductMasterThumbnail").show().attr('src', '');
        $(".text-muted.small.m-0").remove();
    });

    $(document).on('keypress', '#txtSearchUidCode', function(e) {
        if (e.which === 13) {
            e.preventDefault();
            $("#btnSearchUidData").click();
        }
    });

    $(document).on('click', '#btnCloseLeafletModal, .leaflet-modal-overlay', function() {
        $("#leafletPreviewModalContainer").fadeOut(200, function() {
            $(this).remove();
        });
    });
});

/**
 * Fetch QR Code data and print details by scanning/entering the UID Code / URL
 */
function fetchRecordByUidCode(uidCode) {

    $.ajax({
        url: "../rest/dashboard/getRecordByUidCode",
        type: "GET",
        data: {
            uidCode: uidCode
        },
        dataType: "json",
        beforeSend: function () {
            $("#dashboardLoader").fadeIn(100);
        },
        success: function(res) {

            if (!res || res.statusCode !== "200" || !res.response) {
                alert("No printing record found matching UID / URL: " + uidCode);
                $("#cardUidResultContainer").fadeOut(150);
                return;
            }

            var data = (typeof res.response === "string")
                ? JSON.parse(res.response)
                : res.response;

            renderUidDetailsTable(data);
            renderProductInformationSpecs(data);
        },
        error: function(err) {
            console.error("Error retrieving UID record details.", err);
            alert("Failed to fetch record. Please verify the UID code.");
            $("#cardUidResultContainer").fadeOut(150);
        },
        complete: function() {
            $("#dashboardLoader").fadeOut(100);
        }
    });
}
//function fetchRecordByUidCode(uidCode) {
//    const contextPath = window.location.pathname.substring(0, window.location.pathname.indexOf('/', 2));
//    const targetUrl = contextPath + "/rest/dashboard/getRecordByUidCode";
//
//    $.ajax({
//        url: targetUrl,
//        type: "GET",
//        data: { uidCode: uidCode },
//        dataType: "json",
//        beforeSend: () => $("#dashboardLoader").fadeIn(100),
//        success: function(res) {
//            if (!res || res.statusCode !== "200" || !res.response) {
//                alert("No printing record found matching UID / URL: " + uidCode);
//                $("#cardUidResultContainer").fadeOut(150);
//                return;
//            }
//            const data = typeof res.response === 'string' ? JSON.parse(res.response) : res.response;
//            renderUidDetailsTable(data);
//            renderProductInformationSpecs(data);
//        },
//        error: function(err) {
//            console.error("Error retrieving UID record details.", err);
//            alert("Failed to fetch record. Please verify the UID code.");
//            $("#cardUidResultContainer").fadeOut(150);
//        },
//        complete: () => $("#dashboardLoader").fadeOut(100)
//    });
//}

function renderUidDetailsTable(data) {
    const tbody = $("#tbodyUidDetailsResult").empty();
    let html = `
        <tr>
            <td class="font-weight-bold text-muted" width="25%">Product Name</td>
            <td>${data.productName || 'N/A'}</td>
            <td class="font-weight-bold text-muted" width="25%">Line Code</td>
            <td>${data.lineCode || 'N/A'}</td>
        </tr>
        <tr>
            <td class="font-weight-bold text-muted">Batch Number</td>
            <td>${data.batchNumber || 'N/A'}</td>
            <td class="font-weight-bold text-muted">Pack Size & Unit</td>
            <td>${data.packSize || 0} ${data.packUnit || ''}</td>
        </tr>
        <tr>
            <td class="font-weight-bold text-muted">MRP (INR)</td>
            <td>${data.mrp || '0.00'}</td>
            <td class="font-weight-bold text-muted">Unit Price (INR)</td>
            <td>${data.unitPrice || '0.00'}</td>
        </tr>
        <tr>
            <td class="font-weight-bold text-muted">Mfg Date</td>
            <td>${data.manufactureDate || 'N/A'}</td>
            <td class="font-weight-bold text-muted">Expiry Date</td>
            <td>${data.expiryDate || 'N/A'}</td>
        </tr>
        <tr>
            <td class="font-weight-bold text-muted">Printed On</td>
            <td>${data.printedOn || 'N/A'}</td>
            <td class="font-weight-bold text-muted">Status / Sync</td>
            <td><span class="badge bg-success">${data.status || 'Printed'}</span></td>
        </tr>
        <tr>
            <td class="font-weight-bold text-muted">UID Code</td>
            <td colspan="3" class="font-monospace text-primary font-weight-bold">${data.uidCode || 'N/A'}</td>
        </tr>`;
    tbody.html(html);
}

function renderProductInformationSpecs(dataObj) {
    const infoContainer = $("#divAdvancedProductSpecsTarget").empty();
    
    // Reset Image View and Bind Product Image Path
    $(".text-muted.small.m-0").remove();
    const imgElement = $("#imgProductMasterThumbnail").show();
    const imgPath = dataObj.productImagePath || '';
    if (imgPath) {
        imgElement.attr('src', imgPath);
    } else {
        imgElement.attr('src', '');
    }

    const formatINR = (val) => parseFloat(val || 0).toLocaleString('en-IN', {
        minimumFractionDigits: 2, maximumFractionDigits: 2
    });

    const pName = dataObj.productName || 'N/A';
    const pSize = (dataObj.packSize || 0) + ' ' + (dataObj.packUnit || '');
    const bNo = dataObj.productCode || dataObj.batchNumber || 'N/A';
    
    const formatDateOnly = (dateVal) => {
        if (!dateVal) return 'N/A';
        const dateStr = String(dateVal).trim();
        if (/^\d{2}-\d{2}-\d{4}$/.test(dateStr)) return dateStr;
        if (dateStr.indexOf(' ') > -1) {
            const onlyDate = dateStr.split(' ')[0];
            if (/^\d{4}-\d{2}-\d{2}$/.test(onlyDate)) {
                const parts = onlyDate.split('-');
                return `${parts[2]}-${parts[1]}-${parts[0]}`;
            }
        }
        if (/^\d{4}-\d{2}-\d{2}$/.test(dateStr)) {
            const parts = dateStr.split('-');
            return `${parts[2]}-${parts[1]}-${parts[0]}`;
        }
        return dateStr;
    };

    const mfgDate = formatDateOnly(dataObj.manufactureDate);
    const expDate = formatDateOnly(dataObj.expiryDate);
    const mrp = formatINR(dataObj.mrp);
    const uPrice = parseFloat(dataObj.unitPrice || 0).toLocaleString('en-IN', {
        minimumFractionDigits: 3, maximumFractionDigits: 3
    });
    const mfgBy = dataObj.manufacturerName || "DN Solutions Hyderabad Pvt. Ltd.";
    const hazard = dataObj.cautionarySymbol || "DANGER";
    const care = dataObj.customerCareDetails || "8143602769 (dharma.routhu009@gmail.com)";
    const leaflet = dataObj.leafletPath || "";

    let html = `
        <table class="table table-sm table-borderless m-0 small text-dark">
            <tbody>
                <tr class="border-bottom border-light"><td class="text-muted py-1" width="40%">Product Name</td><td class="font-weight-bold py-1">: ${pName}</td></tr>
                <tr class="border-bottom border-light"><td class="text-muted py-1">Pack Size</td><td class="font-weight-bold py-1">: ${pSize}</td></tr>
                <tr class="border-bottom border-light"><td class="text-muted py-1">Product Code</td><td class="font-weight-bold py-1">: ${bNo}</td></tr>
                <tr class="border-bottom border-light"><td class="text-muted py-1">Mfg Date</td><td class="font-weight-bold py-1">: ${mfgDate}</td></tr>
                <tr class="border-bottom border-light"><td class="text-muted py-1">Exp. Date</td><td class="font-weight-bold py-1">: ${expDate}</td></tr>
                <tr class="border-bottom border-light"><td class="text-muted py-1">MRP (In INR)</td><td class="font-weight-bold py-1 text-success">: ${mrp}</td></tr>
                <tr class="border-bottom border-light"><td class="text-muted py-1">Unit Price (In INR)</td><td class="font-weight-bold py-1">: ${uPrice}</td></tr>
                <tr class="border-bottom border-light"><td class="text-muted py-1">Manufactured By</td><td class="font-weight-bold py-1 text-wrap">: ${mfgBy}</td></tr>
                
                <tr class="border-bottom border-light">
                    <td class="text-muted py-1">Cautionary Symbol</td>
                    <td class="py-1">: <span class="badge bg-danger px-2 py-0.5 rounded font-weight-bold text-uppercase">${hazard}</span>
                        <div class="mt-1 text-muted font-weight-bold" style="font-size:10px;">
                            * Keep out of reach of children.<br>
                            * Protective clothing should be worn while mixing and spraying.<br>
                            * Avoid inhalation and direct contact with skin and eyes.
                        </div>
                    </td>
                </tr>
                <tr class="border-bottom border-light"><td class="text-muted py-1">Customer Care</td><td class="font-weight-bold py-1">: ${care}</td></tr>
                <tr>
                    <td class="text-muted py-1">Leaflet</td>
                    <td class="py-1">: ${leaflet ? `<button type="button" class="btn btn-xs btn-outline-danger small" onclick="triggerLeafletPdfPreview('${leaflet}')"><i class="fa-solid fa-file-pdf me-1"></i>View Leaflet</button>` : 'N/A'}</td>
                </tr>
            </tbody>
        </table>`;
    infoContainer.html(html);
    $("#cardUidResultContainer").fadeIn(200);
}

function triggerLeafletPdfPreview(pdfDocumentUrl) {
    if (!pdfDocumentUrl) return;
    const contextPath = window.location.pathname.substring(0, window.location.pathname.indexOf('/', 2));
    const completePdfTargetRoute = pdfDocumentUrl.startsWith("http") ? pdfDocumentUrl : (contextPath + pdfDocumentUrl);
    
    const viewModalHtml = `
        <div id="leafletPreviewModalContainer" class="leaflet-modal-overlay" 
             style="position: fixed; top:0; left:0; width:100%; height:100%; background: rgba(15, 23, 42, 0.4); 
                    backdrop-filter: blur(8px); -webkit-backdrop-filter: blur(8px); z-index: 10000; 
                    display: flex; align-items: center; justify-content: center; padding: 2rem;">
            <div class="modal-card shadow-lg bg-white rounded-3 overflow-hidden d-flex flex-column" 
                 style="width: 85%; height: 90%; max-width: 1100px;">
                <div class="modal-header d-flex justify-content-between align-items-center px-4 py-3 bg-light border-bottom">
                    <h5 class="m-0 font-weight-bold text-dark"><i class="fa-solid fa-book-open-reader me-2 text-danger"></i>Digital Product Leaflet Manual</h5>
                    <button type="button" class="btn-close" id="btnCloseLeafletModal" aria-label="Close" style="cursor: pointer;"></button>
                </div>
                <div class="modal-body flex-1 bg-secondary-subtle p-0" style="height: calc(100% - 60px);">
                    <iframe src="${completePdfTargetRoute}#toolbar=0&navpanes=0" width="100%" height="100%" style="border: none;"></iframe>
                </div>
            </div>
        </div>`;
    $("body").append(viewModalHtml).find("#leafletPreviewModalContainer").fadeIn(200);
}
