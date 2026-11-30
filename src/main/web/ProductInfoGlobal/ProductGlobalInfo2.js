// ================================================
// ProductGlobalInfo2.js - COMPLETE & UPDATED WITH MODALS & TOAST
// ================================================

$(document).ready(function () {
    "use strict";

    // ====================== 1. Datepickers ======================
    $("#effectiveFrom, #effectiveTo, #mfgDate, #expDate").datepicker({
        dateFormat: 'yy-mm-dd',
        changeMonth: true,
        changeYear: true,
        yearRange: "-10:+10"
    });

    // ====================== 2. CKEditor ======================
    if (typeof CKEDITOR !== 'undefined') {
        const editorConfig = { height: 320 };
        if (!CKEDITOR.instances.cautionaryEditor) CKEDITOR.replace('cautionaryEditor', editorConfig);
        if (!CKEDITOR.instances.customerEditor) CKEDITOR.replace('customerEditor', editorConfig);
        if (!CKEDITOR.instances.antidoteEditor) CKEDITOR.replace('antidoteEditor', editorConfig);
    }

    // ====================== 3. Unit Price ======================
//    function calculateUnitPrice() {
//        const mrp = parseFloat($("#mrp").val()?.replace(/[^0-9.]/g, '') || 0);
//        const packSize = parseFloat($("#packSizeNumeric").val() || 0);
//        if (packSize > 0 && mrp > 0) {
//            $("#unitPrice").val((mrp / packSize).toFixed(4));
//        }
//    }
    
    function calculateUnitPrice() {
        const existingUnitPrice = $("#unitPrice").val();

        if (existingUnitPrice && parseFloat(existingUnitPrice) > 0) {
            return;
        }

        const mrp = parseFloat($("#mrp").val()?.replace(/[^0-9.]/g, '') || 0);
        const packSize = parseFloat($("#packSizeNumeric").val() || 0);

        if (packSize > 0 && mrp > 0) {
            $("#unitPrice").val((mrp / packSize).toFixed(4));
        }
    }
//    calculateUnitPrice();
//    $("#mrp, #packSize").on("input change", calculateUnitPrice);
    const urlParams = new URLSearchParams(window.location.search);
    const up = urlParams.get("UP");

    if (up) {
        $("#unitPrice").val(parseFloat(up));
    }

    calculateUnitPrice();

    $("#mrp, #packSize").on("input change", function () {
        $("#unitPrice").val("");   // clear first
        calculateUnitPrice();
    });
    // ====================== 4. Auto Expiry ======================
    $("#mfgDate").on("change", function () {
        const mfg = $(this).val();
        if (!mfg) return $("#expDate").val("");
        const exp = new Date(mfg);
        exp.setFullYear(exp.getFullYear() + 2);
        $("#expDate").val(exp.toISOString().split('T')[0]);
    });

    // ====================== 5. Rich Text Save ======================
    function saveRichText(editorId, targetId, modalId) {
        const data = CKEDITOR.instances[editorId]?.getData()?.trim() || "";
        if (data) {
            const plain = data.replace(/<[^>]+>/g, '').substring(0, 150);
            $(targetId).val(plain + (data.length > 150 ? '...' : ''));
            $(modalId).modal('hide');
        } else {
            alert('Please enter some content.');
        }
    }

    $("#saveCautionary").on('click', () => saveRichText('cautionaryEditor', '#cautionarySymbol', '#CautionaryModal'));
    $("#saveCustomerCare").on('click', () => saveRichText('customerEditor', '#customerCare', '#CustomerCareModal'));
    $("#saveAntidote").on('click', () => saveRichText('antidoteEditor', '#antidoteStatement', '#AntidoteModal'));

    // ====================== Nice Confirmation Modal Function ======================
    function showConfirm(message, onConfirm) {
        $("#confirmMessage").html(message);   // Supports better formatting
        $("#confirmModal").modal('show');

        $("#confirmYes").off('click').on('click', function () {
            $("#confirmModal").modal('hide');
            if (onConfirm) onConfirm();
        });
    }

    // ====================== 6. IMAGE MANAGEMENT ======================
    let currentImageFile = null;
    let existingImagePath = null;

    function addImageRow(fileName) {
        const row = `
            <tr>
                <td class="file-name">${fileName}</td>
                <td class="text-right">
                    <button type="button" class="btn btn-sm btn-info img-view">View</button>
                    <button type="button" class="btn btn-sm btn-warning img-replace">Replace</button>
                    <button type="button" class="btn btn-sm btn-danger img-remove">Remove</button>
                </td>
            </tr>`;
        $("#imageTableBody").html(row);
        $("#imageTable").show();
        $("#imageHeading").show();
    }

    // View Image
    $(document).on("click", ".img-view", function () {
        if (currentImageFile) {
            window.open(URL.createObjectURL(currentImageFile), '_blank');
        } else if (existingImagePath) {
            window.open(existingImagePath, '_blank');
        } else {
            alert("No Image available to view.");
        }
    });

    // Replace Image
    $(document).on("click", ".img-replace", function () {
        $("#productImage").click();
    });

 // ====================== IMAGE REMOVE ======================
    $(document).on("click", ".img-remove", function () {
        const fileName = $(this).closest('tr').find('.file-name').text().trim() || "this image";
        showConfirm(`Remove this ${fileName} ?`, function () {
            currentImageFile = null;
            existingImagePath = null;
            $("#productImage").val("");
            $("#imageTableBody").empty();
            $("#imageTable").hide();
            $("#imageHeading").hide();
        });
    });

    // New Image Upload
    $("#productImage").on("change", function () {
        const file = this.files[0];
        if (!file) return;
        if (!file.type.startsWith("image/")) {
            alert("Only image files are allowed!");
            $(this).val("");
            return;
        }
        if (file.size > 50 * 1024 * 1024) {
            alert("File size must be less than 50 MB!");
            $(this).val("");
            return;
        }
        currentImageFile = file;
        addImageRow(file.name);
    });

    // ====================== 7. LEAFLET MANAGEMENT ======================
    let currentLeafletFile = null;
    let existingLeafletPath = null;

    function addLeafletRow(fileName) {
        const row = `
            <tr>
                <td class="file-name">${fileName}</td>
                <td class="text-right">
                    <button type="button" class="btn btn-sm btn-info btn-view">View</button>
                    <button type="button" class="btn btn-sm btn-warning btn-replace">Replace</button>
                    <button type="button" class="btn btn-sm btn-danger btn-remove">Remove</button>
                </td>
            </tr>`;
        $("#leafletTableBody").html(row);
        $("#leafletTable").show();
        $("#leafletHeading").show();
    }

    // View PDF
    $(document).on("click", ".btn-view", function () {
        if (currentLeafletFile) {
            window.open(URL.createObjectURL(currentLeafletFile), '_blank');
        } else if (existingLeafletPath) {
            window.open(existingLeafletPath, '_blank');
        } else {
            alert("No PDF available to view.");
        }
    });

    // Replace PDF
    $(document).on("click", ".btn-replace", function () {
        $("#leafletPDF").click();
    });

 // ====================== LEAFLET REMOVE ======================
    $(document).on("click", ".btn-remove", function () {
        const fileName = $(this).closest('tr').find('.file-name').text().trim() || "this leaflet";
        showConfirm(`Remove this ${fileName} ?`, function () {
            currentLeafletFile = null;
            existingLeafletPath = null;
            $("#leafletPDF").val("");
            $("#leafletTableBody").empty();
            $("#leafletTable").hide();
            $("#leafletHeading").hide();
        });
    });

    // New Leaflet Upload
    $("#leafletPDF").on("change", function () {
        const file = this.files[0];
        if (!file) return;
        if (file.type !== "application/pdf") {
            alert("Only PDF files are allowed!");
            $(this).val("");
            return;
        }
        if (file.size > 50 * 1024 * 1024) {
            alert("File size must be less than 50 MB!");
            $(this).val("");
            return;
        }
        currentLeafletFile = file;
        addLeafletRow(file.name);
    });

    // ====================== 8. Load Existing Product ======================
    const productCode = $("#productCode").val()?.trim();
    const mrp = $("#mrp").val()?.trim();
    if (productCode) {
        $.ajax({
            url: "../rest/snrg/getProductByCode",
          //  url: "../rest/snrg/getProductByCodeAndMRP",
            type: "GET",
            data: { productCode: productCode,
            	 mrp: mrp},
            success: function (res) {
                if (res?.statusCode === "200" && res?.response) {
                    const d = res.response;

//                    $("#productName").val(d.productName || "");
//                    $("#technicalName").val(d.productTechnicalName || "");
//                    $("#packSize").val(d.packSize || "");
//                    $("#packUnit").val(d.packUnit || "");
//                    $("#noOfUnits").val(d.noOfUnits || "");
//                    $("#packingDesc").val(d.packingDescription || "");
//                    $("#mrp").val(d.mrp || "");
//                    $("#unitPrice").val(d.unitPriceInGrmMl || "");
//                    $("#manufacturerName").val(d.manufacturerName || "");
                    $("#marketedBy").val(d.marketedBy || "");
                    $("#manufactureFor").val(d.manufactureFor || "");
                    $("#registrationNo").val(d.registratonNumber || "");
                    $("#licNumber").val(d.licNumber || "");
                    $("#cautionarySymbol").val(d.cautionarySymbol || "");
                    $("#customerCare").val(d.customerCareDetails || "");
                    $("#antidoteStatement").val(d.antidoteStatement || "");
                    $("#status").val(d.status || "APPROVED");

                    if (d.mfgDate) $("#mfgDate").val(d.mfgDate.split(" ")[0]);
                    if (d.expDate) $("#expDate").val(d.expDate.split(" ")[0]);
                    if (d.effectiveFromDate) $("#effectiveFrom").val(d.effectiveFromDate.split(" ")[0]);
                    if (d.effectiveToDate) $("#effectiveTo").val(d.effectiveToDate.split(" ")[0]);

                    // Load Existing Image
                    if (d.productImagePath && d.productImagePath.trim()) {
                        existingImagePath = d.productImagePath.trim();
                        const imgFileName = existingImagePath.split(/[\\/]+/).pop() || "product.jpg";
                        addImageRow(imgFileName);
                    }

                    // Load Existing Leaflet
                    if (d.leafLetPAth && d.leafLetPAth.trim()) {
                        existingLeafletPath = d.leafLetPAth.trim();
                        const fileName = existingLeafletPath.split(/[\\/]+/).pop() || "leaflet.pdf";
                        addLeafletRow(fileName);
                    }

                   // calculateUnitPrice();
                }
            }
        });
    }

    // ====================== 9. Save Product with Toast ======================
    $("#savetoProd").on("click", function (e) {
        e.preventDefault();
        const $btn = $(this);

        const payload = {
            companyCode: $("#companyID").val()?.trim() || "",
            securityKey: $("#secureKey").val()?.trim() || "",
            plantId: $("#plantCode").val()?.trim() || "",
            lineId: $("#lineCode").val()?.trim() || "",
            productName: $("#productName").val()?.trim() || "",
            productCode: $("#productCode").val()?.trim() || "",
            technicalName: $("#technicalName").val()?.trim() || "",
            packSize: $("#packSize").val()?.trim() || "",
            packUnit: $("#packUnit").val()?.trim() || "",
            noOfUnits: $("#noOfUnits").val()?.trim() || "",
            packingDesc: $("#packingDesc").val()?.trim() || "",
            mrp: $("#mrp").val()?.trim() || "0",
            unitPrice: $("#unitPrice").val()?.trim() || "0",
            mfgDate: $("#mfgDate").val()?.trim() || "",
            expDate: $("#expDate").val()?.trim() || "",
            manufacturerName: $("#manufacturerName").val()?.trim() || "",
            marketedBy: $("#marketedBy").val()?.trim() || "",
            manufactureFor: $("#manufactureFor").val()?.trim() || "",
            registrationNo: $("#registrationNo").val()?.trim() || "",
            licNumber: $("#licNumber").val()?.trim() || "",
            cautionarySymbol: $("#cautionarySymbol").val()?.trim() || "",
            customerCareDetails: $("#customerCare").val()?.trim() || "",
            antidoteStatement: $("#antidoteStatement").val()?.trim() || "",
            effectiveFromDate: $("#effectiveFrom").val()?.trim() || "",
            effectiveToDate: $("#effectiveTo").val()?.trim() || "",
            status: $("#status").val()?.trim() || ""
        };

        const formData = new FormData();
        formData.append("jsonData", JSON.stringify(payload));

        const imageFile = $("#productImage")[0]?.files[0];
        if (imageFile) formData.append("productImage", imageFile);

        if (currentLeafletFile) formData.append("leafletPDF", currentLeafletFile);

        $btn.prop("disabled", true).text("Saving...");

        $.ajax({
            url: "../rest/snrg/saveProductMasterDetailsNew",
            type: "POST",
            data: formData,
            processData: false,
            contentType: false,
            timeout: 120000,
            success: function (response) {
                if (response?.statusCode === "200" || response?.message?.toLowerCase().includes("success")) {
                    $("#successToast").toast('show');
                    setTimeout(() => window.close(), 2800);
                } else {
                    alert("❌ Save failed: " + (response?.message || "Unknown error"));
                }
            },
            error: function () {
                alert("❌ Error saving product!");
            },
            complete: function () {
                $btn.prop("disabled", false).text("Save Product");
            }
        });
    });

    $("#closePage").on("click", () => window.close());
});