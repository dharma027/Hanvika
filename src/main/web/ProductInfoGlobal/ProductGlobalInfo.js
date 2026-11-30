$(document).ready(function () {
debugger;
    // 1. Initialize Datepickers
    $("#effectiveFrom, #effectiveTo, #mfgDate, #expDate").datepicker({
        dateFormat: 'yy-mm-dd',
        changeMonth: true,
        changeYear: true,
        yearRange: "-10:+10"
    });

    // 2. Initialize CKEditors (if used)
    if (typeof CKEDITOR !== 'undefined') {
        const editorConfig = {
            height: 320,
            removeButtons: 'About,Maximize,Preview,Print,Source',
            toolbarCanCollapse: true,
            toolbarGroups: [
                { name: 'document', groups: ['mode'] },
                { name: 'clipboard', groups: ['clipboard', 'undo'] },
                { name: 'basicstyles', groups: ['basicstyles', 'cleanup'] },
                { name: 'paragraph', groups: ['list', 'indent', 'blocks', 'align'] },
                { name: 'links' },
                { name: 'insert' },
                { name: 'styles' }
            ]
        };
        CKEDITOR.replace('cautionaryEditor', editorConfig);
        CKEDITOR.replace('customerEditor', editorConfig);
        CKEDITOR.replace('antidoteEditor', editorConfig);
    }

    // 3. Unit Price Calculation
    function calculateUnitPrice() {
        const mrp = parseFloat($("#mrp").val()?.replace(/[^0-9.]/g, '') || 0);
        const packSize = parseFloat($("#packSize").val() || 0);
        if (packSize > 0 && mrp > 0) {
            const unitPrice = (mrp / packSize).toFixed(4);
            $("#unitPrice").val(unitPrice);
            $("#unitPriceFeedback").hide();
            $("#unitPrice").removeClass("border-warning");
        }
    }

    calculateUnitPrice();
    $("#mrp, #packSize").on("input change", calculateUnitPrice);

    $("#unitPrice").on("input", function () {
        const mrp = parseFloat($("#mrp").val() || 0);
        const packSize = parseFloat($("#packSize").val() || 1);
        const autoVal = packSize > 0 ? (mrp / packSize).toFixed(4) : "";
        const entered = $(this).val()?.trim();
        if (entered !== "" && entered !== autoVal) {
            $("#unitPriceFeedback").show();
            $(this).addClass("border-warning");
        } else {
            $("#unitPriceFeedback").hide();
            $(this).removeClass("border-warning");
        }
    });

    // 4. Expiry Date Auto-calc
    $("#mfgDate").on("change", function () {
        const mfg = $(this).val();
        if (!mfg) {
            $("#expDate").val("");
            return;
        }
        const mfgDate = new Date(mfg);
        if (isNaN(mfgDate.getTime())) return;
        const expDate = new Date(mfgDate);
        expDate.setFullYear(mfgDate.getFullYear() + 2);
        $("#expDate").val(expDate.toISOString().split('T')[0]);
    });

    // 5. Rich Text Modal Saves
    function saveRichText(editorId, targetId, modalId, maxLen = 150) {
        const data = CKEDITOR.instances[editorId]?.getData()?.trim() || "";
        if (data) {
            const plain = data.replace(/<[^>]+>/g, '').substring(0, maxLen);
            $(targetId).val(plain + (data.length > maxLen ? '...' : ''));
            $(modalId).modal('hide');
        } else {
            alert('Please enter some content.');
        }
    }

    $("#saveCautionary").on('click', () => saveRichText('cautionaryEditor', '#cautionarySymbol', '#CautionaryModal'));
    $("#saveCustomerCare").on('click', () => saveRichText('customerEditor', '#customerCare', '#CustomerCareModal'));
    $("#saveAntidote").on('click', () => saveRichText('antidoteEditor', '#antidoteStatement', '#AntidoteModal'));

    // 6. Leaflet Management
    $("#showAddLeafletRow").on("click", function () {
        $("#leafletInputRow").slideDown(200);
        $(this).prop("disabled", true).text("Add More Leaflets");
        // Clear any edit mode when manually adding new
        $("#leafletInputRow").removeData("editLang");
    });

    $("#addLeafletBtn").on("click", function () {
        const language = $("#leafletLanguage").val().trim().toUpperCase();
        const file = $("#leafletPDF")[0]?.files[0];

        if (!language) return alert("Please select a language.");
        if (!file) return alert("Please select a PDF file.");
        if (file.type !== "application/pdf") return alert("Only PDF files are allowed.");
        if (file.size > 10 * 1024 * 1024) return alert("PDF file size must be less than 10MB.");

        // Check if this is replace/edit mode
        const editLang = $("#leafletInputRow").data("editLang");

        if (editLang) {
            // Replace mode → allow same language, remove old row
            if (language !== editLang) {
                alert("In edit mode, you must select the same language.");
                return;
            }
            // Remove the old row for this language
            $(`#leafletTableBody tr[data-lang="${language}"]`).remove();
            // Clear edit mode
            $("#leafletInputRow").removeData("editLang");
        } else {
            // Normal add mode → block duplicate
            if ($(`#leafletTableBody tr[data-lang="${language}"]`).length > 0) {
                alert("This language is already added.");
                return;
            }
        }

        // Add new row
        const rowHtml = `
            <tr data-lang="${language}">
                <td>${language}</td>
                <td>${file.name}</td>
                <td class="leaflet-actions">
                    <button type="button" class="btn btn-warning btn-sm btn-edit-leaflet">Edit</button>
                    <button type="button" class="btn btn-danger btn-sm btn-remove-leaflet">Remove</button>
                    <button type="button" class="btn btn-success btn-sm btn-add-more">+ Add</button>
                </td>
            </tr>`;

        $("#leafletTableBody").append(rowHtml);
        $("#leafletTable").show();

        window.leafletFiles = window.leafletFiles || {};
        window.leafletFiles[language] = file;

        // Reset form
        $("#leafletLanguage").val("");
        $("#leafletPDF").val("");
        $("#leafletInputRow").slideUp(200);
    });

    // Remove leaflet row
    $(document).on("click", ".btn-remove-leaflet", function () {
        const $tr = $(this).closest("tr");
        const lang = $tr.data("lang");
        if (window.leafletFiles) delete window.leafletFiles[lang];
        $tr.remove();

        if ($("#leafletTableBody tr").length === 0) {
            $("#leafletTable").hide();
            $("#showAddLeafletRow").prop("disabled", false).text("Add Another Leaflet");
            $("#leafletInputRow").slideDown(200);
        }
    });

    // + Add more → show input row
    $(document).on("click", ".btn-add-more", function () {
        $("#leafletInputRow").slideDown(200);
        $("#leafletInputRow").removeData("editLang"); // clear edit mode
    });

    // Edit button – prefill language and enter replace mode
    $(document).on("click", ".btn-edit-leaflet", function () {
        const $tr = $(this).closest("tr");
        const lang = $tr.data("lang");
        $("#leafletLanguage").val(lang);
        $("#leafletInputRow").slideDown(200);
        // Mark that we are in edit/replace mode for this language
        $("#leafletInputRow").data("editLang", lang);
    });

    // ────────────────────────────────────────────────
    // LOAD EXISTING PRODUCT DATA
    // ────────────────────────────────────────────────
    const productCode = $("#productCode").val()?.trim() ||
                       $("#productCodeFromServer").val()?.trim() || "";

    if (productCode) {
        $.ajax({
            url: "../rest/snrg/getProductByCode",
            type: "GET",
            data: { productCode: productCode },
            success: function (response) {
                if (response?.statusCode === "200" && response?.response) {
                    const data = response.response;

                    $("#productName").val(data.productName || "");
                    $("#productCode").val(data.productCode || "");
                    $("#technicalName").val(data.productTechnicalName || "");
                    $("#packSize").val(data.packSize || "");
                    $("#packUnit").val(data.packUnit || "");
                    $("#noOfUnits").val(data.noOfUnits || "");
                    $("#packingDesc").val(data.packingDescription || "");
                    $("#mrp").val(data.mrp || "");
                    $("#unitPrice").val(data.unitPriceInGrmMl || "");
                    $("#manufacturerName").val(data.manufacturerName || "");
                    $("#marketedBy").val(data.marketedBy || "");
                    $("#manufactureFor").val(data.manufactureFor || "");
                    $("#registrationNo").val(data.registratonNumber || "");
                    $("#licNumber").val(data.licNumber || "");
                    $("#cautionarySymbol").val(data.cautionarySymbol || "");
                    $("#customerCare").val(data.customerCareDetails || "");
                    $("#antidoteStatement").val(data.antidoteStatement || "");
                    $("#status").val(data.status || "APPROVED");

                    if (data.mfgDate) $("#mfgDate").val(data.mfgDate.split(" ")[0]);
                    if (data.expDate) $("#expDate").val(data.expDate.split(" ")[0]);
                    if (data.effectiveFromDate) $("#effectiveFrom").val(data.effectiveFromDate.split(" ")[0]);
                    if (data.effectiveToDate) $("#effectiveTo").val(data.effectiveToDate.split(" ")[0]);

                    // Leaflets
                    if (data.leafLetPAth) {
                        const entries = data.leafLetPAth.split(",");
                        entries.forEach(entry => {
                            const trimmed = entry.trim();
                            if (!trimmed) return;
                            const colonIndex = trimmed.indexOf(":");
                            if (colonIndex === -1) return;
                            const lang = trimmed.substring(0, colonIndex).trim().toUpperCase();
                            let pathPart = trimmed.substring(colonIndex + 1).trim();
                            pathPart = pathPart.replace(/^[a-zA-Z]:[\/\\]*/, '');
                            const fileName = pathPart.split(/[\\/]+/).filter(Boolean).pop() || "unnamed.pdf";

                            const rowHtml = `
                                <tr data-lang="${lang}">
                                    <td>${lang}</td>
                                    <td>${fileName}</td>
                                    <td class="leaflet-actions">
                                        <button type="button" class="btn btn-warning btn-sm btn-edit-leaflet">Edit</button>
                                        <button type="button" class="btn btn-danger btn-sm btn-remove-leaflet">Remove</button>
                                        <button type="button" class="btn btn-success btn-sm btn-add-more">+ Add</button>
                                    </td>
                                </tr>`;
                            $("#leafletTableBody").append(rowHtml);
                        });

                        if (entries.length > 0) {
                            $("#leafletTable").show();
                            $("#showAddLeafletRow").prop("disabled", true).text("Add More Leaflets");
                        }
                    }

                    if (data.productImagePath) {
                        const imgFileName = data.productImagePath.split(/[\\/]+/).filter(Boolean).pop() || "No file chosen";
                        $("#productImage").after(`<small class="text-muted ms-2">Current: ${imgFileName}</small>`);
                    }

                    calculateUnitPrice();
                } else {
                    console.warn("No product data or invalid response", response);
                }
            },
            error: function (xhr, status, error) {
                console.error("Failed to load product:", status, error, xhr.responseText);
            }
        });
    }

    // 7. Save Product
    $("#savetoProd").on("click", function (e) {
        e.preventDefault();
        const $btn = $(this);
        if ($btn.prop("disabled")) return;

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
            status: $("#status").val()?.trim() || "",
            leafletLanguages: $("#leafletTableBody tr").map(function () {
                return $(this).data("lang");
            }).get().join(",")
        };

        const formData = new FormData();
        formData.append("jsonData", JSON.stringify(payload));

        const imageFile = $("#productImage")[0]?.files[0];
        if (imageFile) formData.append("productImage", imageFile);

        if (window.leafletFiles) {
            Object.keys(window.leafletFiles).forEach(lang => {
                formData.append(`leafletPDF_${lang}`, window.leafletFiles[lang]);
            });
        }

        $btn.prop("disabled", true).text("Saving...");

        $.ajax({
            url: "../rest/snrg/saveProductMasterDetails",
            type: "POST",
            data: formData,
            processData: false,
            contentType: false,
            timeout: 120000,
            success: function (response) {
                if (response?.statusCode === "200" ||
                    response?.message?.toLowerCase().includes("success") ||
                    response?.message?.includes("successfully")) {
                    alert("Product details saved successfully.");
                    window.close();
                } else {
                    alert("Save failed: " + (response?.message || "Unknown error"));
                }
            },
            error: function (xhr) {
                console.error("Save error:", xhr);
                alert("Error saving product: " + (xhr.responseText || xhr.statusText));
            },
            complete: function () {
                $btn.prop("disabled", false).text("Save Product");
            }
        });
    });

    $("#closePage").on("click", function () {
        window.close();
    });

});