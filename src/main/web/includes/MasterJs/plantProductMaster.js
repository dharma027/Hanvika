/**
 * plantProductMaster.js
 * End-to-end client-side logic for Plant Product Master
 * Supports server-side pagination, search debouncing, filtering, sorting, CRUD, view specs, toggle status, and deletion.
 */

var currentPage = 1;
var pageSize = 10;
var currentSearch = "";
var currentStatus = "";
var currentSortBy = "id";
var currentSortOrder = "desc";
var searchDebounceTimer = null;
var actionCallback = null;

function setPackUnit(value) {
    var unit = value == null ? '' : String(value).trim();
    var $select = $('#packUnit');
    if (!unit) { $select.val(''); return; }
    var exact = $select.find('option').filter(function () { return this.value === unit; }).first();
    if (exact.length) { $select.val(unit); return; }
    var similar = $select.find('option').filter(function () { return this.value.toLowerCase() === unit.toLowerCase(); }).first();
    $select.append($('<option>', { value: unit, text: unit + (similar.length ? ' (saved value)' : ' (legacy value)') })).val(unit);
}function getBaseUrl(endpoint) {
    var ctx = (typeof contextPath !== 'undefined' && contextPath !== null) ? contextPath : '';
    if (ctx && ctx.endsWith('/')) {
        ctx = ctx.substring(0, ctx.length - 1);
    }
    if (!endpoint.startsWith('/')) {
        endpoint = '/' + endpoint;
    }
    return ctx + endpoint;
}

$(document).ready(function() {
    loadPlantProducts();

    // Search debouncing
    $("#searchInput").on("keyup", function() {
        clearTimeout(searchDebounceTimer);
        searchDebounceTimer = setTimeout(function() {
            currentSearch = $("#searchInput").val().trim();
            currentPage = 1;
            loadPlantProducts();
        }, 350);
    });

    // Status filter
    $("#statusFilter").on("change", function() {
        currentStatus = $(this).val();
        currentPage = 1;
        loadPlantProducts();
    });

    // Page size
    $("#pageSizeSelect").on("change", function() {
        pageSize = parseInt($(this).val());
        currentPage = 1;
        loadPlantProducts();
    });

    // Reset button
    $("#resetFiltersBtn").on("click", function() {
        $("#searchInput").val("");
        $("#statusFilter").val("");
        currentSearch = "";
        currentStatus = "";
        currentPage = 1;
        loadPlantProducts();
    });

    // Open Add Modal
    $("#openAddModalBtn").on("click", function() {
        resetPlantProductForm();
        $("#modalTitle").text("Add Plant Product");
        $("#addPlantProductModal").modal("show");
    });

    // Form submission
    $("#plantProductForm").on("submit", function(e) {
        e.preventDefault();
        savePlantProduct();
    });

    // Confirmation modal proceed button
    $("#confirmProceedBtn").on("click", function() {
        if (typeof actionCallback === "function") {
            actionCallback();
        }
    });
});

function loadPlantProducts() {
    $("#productTableBody").html('<tr><td colspan="9" class="text-center py-4"><i class="fa-solid fa-spinner fa-spin fa-2x text-primary"></i><p class="mt-2 text-muted">Loading plant products...</p></td></tr>');

    $.ajax({
        url: getBaseUrl("master/plantProduct/list"),
        type: "GET",
        data: {
            page: currentPage,
            size: pageSize,
            search: currentSearch,
            status: currentStatus,
            sortBy: currentSortBy,
            sortOrder: currentSortOrder
        },
        dataType: "json",
        success: function(response) {
            if (response && (response.success !== false && (response.list !== undefined || response.data !== undefined || response.status === "SUCCESS"))) {
                var items = response.list || response.data || [];
                renderPlantProductTable(items);
                renderPagination(response.currentPage || 1, response.totalPages || 1, response.totalRecords || 0);
            } else {
                $("#productTableBody").html('<tr><td colspan="9" class="text-center py-4 text-danger"><i class="fa-solid fa-triangle-exclamation fa-2x"></i><p class="mt-2">' + ((response && response.message) || 'Failed to fetch data') + '</p></td></tr>');
            }
        },
        error: function(xhr, status, error) {
            console.error("Error loading plant products:", error);
            $("#productTableBody").html('<tr><td colspan="9" class="text-center py-4 text-danger"><i class="fa-solid fa-triangle-exclamation fa-2x"></i><p class="mt-2">Unable to connect to server. Please try again.</p></td></tr>');
        }
    });
}

function renderPlantProductTable(data) {
    if (!data || data.length === 0) {
        $("#productTableBody").html('<tr><td colspan="9" class="text-center py-4 text-muted"><i class="fa-solid fa-inbox fa-2x"></i><p class="mt-2">No plant product records found.</p></td></tr>');
        return;
    }

    var html = "";
    var startIndex = (currentPage - 1) * pageSize;

    for (var i = 0; i < data.length; i++) {
        var p = data[i];
        var index = startIndex + i + 1;
        var isActive = (p.active === true || p.status === "Active");
        var statusBadge = isActive 
            ? '<span class="badge bg-success-subtle text-success border border-success-subtle rounded-pill px-3 py-1"><i class="fa-solid fa-circle-check me-1"></i>Active</span>'
            : '<span class="badge bg-danger-subtle text-danger border border-danger-subtle rounded-pill px-3 py-1"><i class="fa-solid fa-circle-xmark me-1"></i>Inactive</span>';
        
        var packInfo = (p.packSize ? p.packSize : '-') + ' ' + (p.packUnit ? p.packUnit : '');
        var mrpDisplay = p.mrp ? '₹' + parseFloat(p.mrp).toFixed(2) : '-';

        html += '<tr>';
        html += '<td class="text-center font-weight-bold text-muted">' + index + '</td>';
        html += '<td><span class="badge bg-light text-dark border font-monospace px-2 py-1">' + escapeHtml(p.productCode || '-') + '</span></td>';
        html += '<td><strong>' + escapeHtml(p.productName || '-') + '</strong></td>';
        html += '<td>' + escapeHtml(p.plantName || '-') + '</td>';
        html += '<td>' + escapeHtml(p.lineName || '-') + '</td>';
        html += '<td>' + escapeHtml(packInfo) + '</td>';
        html += '<td class="font-weight-bold text-primary">' + mrpDisplay + '</td>';
        html += '<td class="text-center">' + statusBadge + '</td>';
        html += '<td class="text-center action-btns">';
        html += '  <button class="btn btn-sm btn-outline-info me-1" title="View Details" onclick="viewPlantProductDetails(' + p.id + ')"><i class="fa-solid fa-eye"></i></button>';
        html += '  <button class="btn btn-sm btn-outline-primary me-1" title="Edit" onclick="editPlantProduct(' + p.id + ')"><i class="fa-solid fa-pen-to-square"></i></button>';
        
        if (isActive) {
            html += '  <button class="btn btn-sm btn-outline-warning me-1" title="Deactivate" onclick="confirmTogglePlantStatus(' + p.id + ', false)"><i class="fa-solid fa-ban"></i></button>';
        } else {
            html += '  <button class="btn btn-sm btn-outline-success me-1" title="Activate" onclick="confirmTogglePlantStatus(' + p.id + ', true)"><i class="fa-solid fa-check"></i></button>';
        }
        
        html += '  <button class="btn btn-sm btn-outline-danger" title="Delete" onclick="confirmDeletePlantProduct(' + p.id + ')"><i class="fa-solid fa-trash-can"></i></button>';
        html += '</td>';
        html += '</tr>';
    }

    $("#productTableBody").html(html);
}

function renderPagination(currPage, totalPages, totalRecords) {
    var startRecord = totalRecords > 0 ? (currPage - 1) * pageSize + 1 : 0;
    var endRecord = Math.min(currPage * pageSize, totalRecords);
    
    $("#pageInfo").html('Showing <strong>' + startRecord + '</strong> to <strong>' + endRecord + '</strong> of <strong>' + totalRecords + '</strong> records');

    if (totalPages <= 1) {
        $("#paginationContainer").html("");
        return;
    }

    var html = '<ul class="pagination pagination-sm m-0">';
    
    // First & Previous
    html += '<li class="page-item ' + (currPage === 1 ? 'disabled' : '') + '">';
    html += '<a class="page-link" href="javascript:void(0)" onclick="goToPage(1)"><i class="fa-solid fa-angles-left"></i></a></li>';
    html += '<li class="page-item ' + (currPage === 1 ? 'disabled' : '') + '">';
    html += '<a class="page-link" href="javascript:void(0)" onclick="goToPage(' + (currPage - 1) + ')"><i class="fa-solid fa-angle-left"></i></a></li>';

    var startP = Math.max(1, currPage - 2);
    var endP = Math.min(totalPages, currPage + 2);

    for (var i = startP; i <= endP; i++) {
        html += '<li class="page-item ' + (i === currPage ? 'active' : '') + '">';
        html += '<a class="page-link" href="javascript:void(0)" onclick="goToPage(' + i + ')">' + i + '</a></li>';
    }

    // Next & Last
    html += '<li class="page-item ' + (currPage === totalPages ? 'disabled' : '') + '">';
    html += '<a class="page-link" href="javascript:void(0)" onclick="goToPage(' + (currPage + 1) + ')"><i class="fa-solid fa-angle-right"></i></a></li>';
    html += '<li class="page-item ' + (currPage === totalPages ? 'disabled' : '') + '">';
    html += '<a class="page-link" href="javascript:void(0)" onclick="goToPage(' + totalPages + ')"><i class="fa-solid fa-angles-right"></i></a></li>';

    html += '</ul>';
    $("#paginationContainer").html(html);
}

function goToPage(page) {
    if (page < 1) return;
    currentPage = page;
    loadPlantProducts();
}

function resetPlantProductForm() {
    $("#productId").val("");
    $("#productCode").val("").prop("readonly", false);
    $("#productName").val("");
    $("#productTechnicalName").val("");
    $("#productType").val("");
    $("#plantName").val("");
    $("#lineName").val("");
    $("#packSize").val("");
    $("#packUnit").val("");
    $("#mrp").val("");
    $("#unitPrice").val("");
    $("#noOfUnits").val("");
    $("#companyName").val("");
    $("#manufacturerName").val("");
    $("#productDescription").val("");
    $("#activeStatus").val("Active");
    $("#formErrorAlert").addClass("d-none").text("");
}

function editPlantProduct(id) {
    $.ajax({
        url: getBaseUrl("master/plantProduct/get"),
        type: "GET",
        data: { id: id },
        dataType: "json",
        success: function(p) {
            if (p) {
                resetPlantProductForm();
                $("#modalTitle").text("Edit Plant Product: " + p.productName);
                $("#productId").val(p.id);
                $("#productCode").val(p.productCode || "").prop("readonly", true);
                $("#productName").val(p.productName || "");
                $("#productTechnicalName").val(p.productTechnicalName || "");
                $("#productType").val(p.productType || "");
                $("#plantName").val(p.plantName || "");
                $("#lineName").val(p.lineName || "");
                $("#packSize").val(p.packSize || "");
                setPackUnit(p.packUnit);
                $("#mrp").val(p.mrp || "");
                $("#unitPrice").val(p.unitPrice || "");
                $("#noOfUnits").val(p.noOfUnits || "");
                $("#companyName").val(p.companyName || "");
                $("#manufacturerName").val(p.manufacturerName || "");
                $("#productDescription").val(p.productDescription || "");
                var isActive = (p.active === true || p.status === "Active");
                $("#activeStatus").val(isActive ? "Active" : "Inactive");
                $("#addPlantProductModal").modal("show");
            }
        },
        error: function(err) {
            alert("Failed to load plant product details for editing.");
        }
    });
}

function viewPlantProductDetails(id) {
    $.ajax({
        url: getBaseUrl("master/plantProduct/get"),
        type: "GET",
        data: { id: id },
        dataType: "json",
        success: function(p) {
            if (p) {
                var isActive = (p.active === true || p.status === "Active");
                var bodyHtml = '<div class="row g-3">';
                bodyHtml += '<div class="col-md-6"><strong>Product Code:</strong> <span class="badge bg-light text-dark border font-monospace">' + escapeHtml(p.productCode || '-') + '</span></div>';
                bodyHtml += '<div class="col-md-6"><strong>Product Name:</strong> ' + escapeHtml(p.productName || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Technical Name:</strong> ' + escapeHtml(p.productTechnicalName || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Product Type:</strong> ' + escapeHtml(p.productType || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Plant Name:</strong> ' + escapeHtml(p.plantName || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Line Name:</strong> ' + escapeHtml(p.lineName || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Pack Size & Unit:</strong> ' + escapeHtml((p.packSize || '-') + ' ' + (p.packUnit || '')) + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>No. of Units:</strong> ' + (p.noOfUnits || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>MRP:</strong> ₹' + (p.mrp ? parseFloat(p.mrp).toFixed(2) : '0.00') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Unit Price:</strong> ₹' + (p.unitPrice ? parseFloat(p.unitPrice).toFixed(2) : '0.00') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Company Name:</strong> ' + escapeHtml(p.companyName || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Manufacturer:</strong> ' + escapeHtml(p.manufacturerName || '-') + '</div>';
                bodyHtml += '<div class="col-12"><strong>Description / Remarks:</strong> ' + escapeHtml(p.productDescription || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Status:</strong> ' + (isActive ? '<span class="badge bg-success">Active</span>' : '<span class="badge bg-danger">Inactive</span>') + '</div>';
                bodyHtml += '</div>';

                $("#viewModalBody").html(bodyHtml);
                $("#viewDetailsModal").modal("show");
            }
        },
        error: function(err) {
            alert("Failed to load product details.");
        }
    });
}

function savePlantProduct() {
    var pId = $("#productId").val();
    var isAct = ($("#activeStatus").val() === "Active" || $("#activeStatus").val() === "true");
    var payload = {
        id: pId ? parseInt(pId) : null,
        productCode: $("#productCode").val().trim(),
        productName: $("#productName").val().trim(),
        productTechnicalName: $("#productTechnicalName").val().trim(),
        productType: $("#productType").val().trim(),
        plantName: $("#plantName").val().trim(),
        lineName: $("#lineName").val().trim(),
        packSize: $("#packSize").val().trim(),
        packUnit: $("#packUnit").val().trim(),
        mrp: $("#mrp").val() ? parseFloat($("#mrp").val()) : null,
        unitPrice: $("#unitPrice").val() ? parseFloat($("#unitPrice").val()) : null,
        noOfUnits: $("#noOfUnits").val() ? parseInt($("#noOfUnits").val()) : null,
        companyName: $("#companyName").val().trim(),
        manufacturerName: $("#manufacturerName").val().trim(),
        productDescription: $("#productDescription").val().trim(),
        active: isAct,
        status: isAct ? "Active" : "Inactive"
    };

    if (!payload.productCode || !payload.productName) {
        $("#formErrorAlert").removeClass("d-none").text("Product Code and Product Name are mandatory.");
        return;
    }

    $("#submitBtn").prop("disabled", true).html('<i class="fa-solid fa-spinner fa-spin me-1"></i>Saving...');

    $.ajax({
        url: getBaseUrl("master/plantProduct/save"),
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify(payload),
        dataType: "json",
        success: function(resp) {
            $("#submitBtn").prop("disabled", false).text("Save Plant Product");
            if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                $("#addPlantProductModal").modal("hide");
                loadPlantProducts();
            } else {
                $("#formErrorAlert").removeClass("d-none").text(resp.message || "Error saving plant product.");
            }
        },
        error: function(xhr, status, error) {
            $("#submitBtn").prop("disabled", false).text("Save Plant Product");
            $("#formErrorAlert").removeClass("d-none").text("Server error while saving. Please try again.");
        }
    });
}

function confirmTogglePlantStatus(id, activate) {
    var verb = activate ? "activate" : "deactivate";
    $("#confirmModalTitle").text("Confirm Status Change");
    $("#confirmModalMessage").html("Are you sure you want to <strong>" + verb + "</strong> this plant product?");
    $("#confirmProceedBtn").removeClass("btn-danger btn-success").addClass(activate ? "btn-success" : "btn-warning").text(activate ? "Activate" : "Deactivate");

    actionCallback = function() {
        $.ajax({
            url: getBaseUrl("master/plantProduct/toggleStatus"),
            type: "POST",
            data: { id: id },
            dataType: "json",
            success: function(resp) {
                $("#confirmActionModal").modal("hide");
                if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                    loadPlantProducts();
                } else {
                    alert(resp.message || "Failed to update status.");
                }
            },
            error: function(err) {
                $("#confirmActionModal").modal("hide");
                alert("Server error updating status.");
            }
        });
    };

    $("#confirmActionModal").modal("show");
}

function confirmDeletePlantProduct(id) {
    $("#confirmModalTitle").text("Confirm Product Deletion");
    $("#confirmModalMessage").html("Are you sure you want to delete this plant product record?<br><br><span class=\"text-danger\"><i class=\"fa-solid fa-triangle-exclamation me-1\"></i>Note: If packaging batches or QR codes reference this product, status will safely be toggled to Inactive instead of physical deletion.</span>");
    $("#confirmProceedBtn").removeClass("btn-warning btn-success").addClass("btn-danger").text("Delete");

    actionCallback = function() {
        $.ajax({
            url: getBaseUrl("master/plantProduct/delete"),
            type: "POST",
            data: { id: id },
            dataType: "json",
            success: function(resp) {
                $("#confirmActionModal").modal("hide");
                if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                    loadPlantProducts();
                } else {
                    alert(resp.message || "Failed to delete plant product.");
                }
            },
            error: function(err) {
                $("#confirmActionModal").modal("hide");
                alert("Server error deleting plant product.");
            }
        });
    };

    $("#confirmActionModal").modal("show");
}

function escapeHtml(text) {
    if (!text) return "";
    return String(text)
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}
