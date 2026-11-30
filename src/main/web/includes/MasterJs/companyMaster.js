/**
 * --     companyMaster.js
 * End-to-end client-side logic for Company & Plant Master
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

function getBaseUrl(endpoint) {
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
    loadCompanies();

    // Search debouncing
    $("#searchInput").on("keyup", function() {
        clearTimeout(searchDebounceTimer);
        searchDebounceTimer = setTimeout(function() {
            currentSearch = $("#searchInput").val().trim();
            currentPage = 1;
            loadCompanies();
        }, 350);
    });

    // Status filter
    $("#statusFilter").on("change", function() {
        currentStatus = $(this).val();
        currentPage = 1;
        loadCompanies();
    });

    // Page size
    $("#pageSizeSelect").on("change", function() {
        pageSize = parseInt($(this).val());
        currentPage = 1;
        loadCompanies();
    });

    // Reset button
    $("#resetFiltersBtn").on("click", function() {
        $("#searchInput").val("");
        $("#statusFilter").val("");
        currentSearch = "";
        currentStatus = "";
        currentPage = 1;
        loadCompanies();
    });

    // Open Add Modal
    $("#openAddModalBtn").on("click", function() {
        resetCompanyForm();
        $("#modalTitle").text("Add Company / Plant Line");
        $("#addCompanyModal").modal("show");
    });

    // Form submission
    $("#companyForm").on("submit", function(e) {
        e.preventDefault();
        saveCompany();
    });

    // Confirmation modal proceed button
    $("#confirmProceedBtn").on("click", function() {
        if (typeof actionCallback === "function") {
            actionCallback();
        }
    });
});

function loadCompanies() {
    $("#companyTableBody").html('<tr><td colspan="9" class="text-center py-4"><i class="fa-solid fa-spinner fa-spin fa-2x text-primary"></i><p class="mt-2 text-muted">Loading companies...</p></td></tr>');

    $.ajax({
        url: getBaseUrl("master/company/list"),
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
                renderCompanyTable(items);
                renderPagination(response.currentPage || 1, response.totalPages || 1, response.totalRecords || 0);
            } else {
                $("#companyTableBody").html('<tr><td colspan="9" class="text-center py-4 text-danger"><i class="fa-solid fa-triangle-exclamation fa-2x"></i><p class="mt-2">' + ((response && response.message) || 'Failed to fetch data') + '</p></td></tr>');
            }
        },
        error: function(xhr, status, error) {
            console.error("Error loading companies:", error);
            $("#companyTableBody").html('<tr><td colspan="9" class="text-center py-4 text-danger"><i class="fa-solid fa-triangle-exclamation fa-2x"></i><p class="mt-2">Unable to connect to server. Please try again.</p></td></tr>');
        }
    });
}

function renderCompanyTable(data) {
    if (!data || data.length === 0) {
        $("#companyTableBody").html('<tr><td colspan="9" class="text-center py-4 text-muted"><i class="fa-solid fa-inbox fa-2x"></i><p class="mt-2">No company/plant records found.</p></td></tr>');
        return;
    }

    var html = "";
    var startIndex = (currentPage - 1) * pageSize;

    for (var i = 0; i < data.length; i++) {
        var c = data[i];
        var index = startIndex + i + 1;
        var isActive = (c.active === true || c.status === "Active");
        var statusBadge = isActive 
            ? '<span class="badge bg-success-subtle text-success border border-success-subtle rounded-pill px-3 py-1"><i class="fa-solid fa-circle-check me-1"></i>Active</span>'
            : '<span class="badge bg-danger-subtle text-danger border border-danger-subtle rounded-pill px-3 py-1"><i class="fa-solid fa-circle-xmark me-1"></i>Inactive</span>';

        html += '<tr>';
        html += '<td class="text-center font-weight-bold text-muted">' + index + '</td>';
        html += '<td><span class="badge bg-light text-dark border font-monospace px-2 py-1">' + escapeHtml(c.companyId || '-') + '</span></td>';
        html += '<td><strong>' + escapeHtml(c.companyName || '-') + '</strong></td>';
        html += '<td><span class="badge bg-light text-secondary border font-monospace px-2 py-1">' + escapeHtml(c.plantId || '-') + '</span></td>';
        html += '<td>' + escapeHtml(c.plantName || '-') + '</td>';
        html += '<td><span class="badge bg-light text-secondary border font-monospace px-2 py-1">' + escapeHtml(c.lineId || '-') + '</span></td>';
        html += '<td>' + escapeHtml(c.lineName || '-') + '</td>';
        html += '<td class="text-center">' + statusBadge + '</td>';
        html += '<td class="text-center action-btns">';
        html += '  <button class="btn btn-sm btn-outline-info me-1" title="View Details" onclick="viewCompanyDetails(' + c.id + ')"><i class="fa-solid fa-eye"></i></button>';
        html += '  <button class="btn btn-sm btn-outline-primary me-1" title="Edit" onclick="editCompany(' + c.id + ')"><i class="fa-solid fa-pen-to-square"></i></button>';
        
        if (isActive) {
            html += '  <button class="btn btn-sm btn-outline-warning me-1" title="Deactivate" onclick="confirmToggleCompanyStatus(' + c.id + ', false)"><i class="fa-solid fa-ban"></i></button>';
        } else {
            html += '  <button class="btn btn-sm btn-outline-success me-1" title="Activate" onclick="confirmToggleCompanyStatus(' + c.id + ', true)"><i class="fa-solid fa-check"></i></button>';
        }
        
        html += '  <button class="btn btn-sm btn-outline-danger" title="Delete" onclick="confirmDeleteCompany(' + c.id + ')"><i class="fa-solid fa-trash-can"></i></button>';
        html += '</td>';
        html += '</tr>';
    }

    $("#companyTableBody").html(html);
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
    loadCompanies();
}

function resetCompanyForm() {
    $("#companyEntryId").val("");
    $("#companyId").val("").prop("readonly", false);
    $("#companyName").val("");
    $("#plantId").val("").prop("readonly", false);
    $("#plantName").val("");
    $("#lineId").val("").prop("readonly", false);
    $("#lineName").val("");
    $("#secureKey").val("");
    $("#activeStatus").val("true");
    $("#formErrorAlert").addClass("d-none").text("");
}

function editCompany(id) {
    $.ajax({
        url: getBaseUrl("master/company/get"),
        type: "GET",
        data: { id: id },
        dataType: "json",
        success: function(c) {
            if (c) {
                resetCompanyForm();
                $("#modalTitle").text("Edit Company / Plant Line: " + c.companyName);
                $("#companyEntryId").val(c.id);
                $("#companyId").val(c.companyId || "");
                $("#companyName").val(c.companyName || "");
                $("#plantId").val(c.plantId || "");
                $("#plantName").val(c.plantName || "");
                $("#lineId").val(c.lineId || "");
                $("#lineName").val(c.lineName || "");
                $("#secureKey").val(c.secureKey || "");
                $("#activeStatus").val(c.active ? "true" : "false");
                $("#addCompanyModal").modal("show");
            }
        },
        error: function(err) {
            alert("Failed to load company details for editing.");
        }
    });
}

function viewCompanyDetails(id) {
    $.ajax({
        url: getBaseUrl("master/company/get"),
        type: "GET",
        data: { id: id },
        dataType: "json",
        success: function(c) {
            if (c) {
                var isActive = (c.active === true || c.status === "Active");
                var bodyHtml = '<div class="row g-3">';
                bodyHtml += '<div class="col-md-6"><strong>Company ID:</strong> <span class="badge bg-light text-dark border font-monospace">' + escapeHtml(c.companyId || '-') + '</span></div>';
                bodyHtml += '<div class="col-md-6"><strong>Company Name:</strong> ' + escapeHtml(c.companyName || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Plant ID:</strong> <span class="badge bg-light text-secondary border font-monospace">' + escapeHtml(c.plantId || '-') + '</span></div>';
                bodyHtml += '<div class="col-md-6"><strong>Plant Name:</strong> ' + escapeHtml(c.plantName || '-') + '</div>';
                bodyHtml += '<div class="col-md-6"><strong>Line ID:</strong> <span class="badge bg-light text-secondary border font-monospace">' + escapeHtml(c.lineId || '-') + '</span></div>';
                bodyHtml += '<div class="col-md-6"><strong>Line Name:</strong> ' + escapeHtml(c.lineName || '-') + '</div>';
                bodyHtml += '<div class="col-12"><strong>Secure Key:</strong> <code class="bg-light p-1 rounded">' + escapeHtml(c.secureKey || '-') + '</code></div>';
                bodyHtml += '<div class="col-md-6"><strong>Status:</strong> ' + (isActive ? '<span class="badge bg-success">Active</span>' : '<span class="badge bg-danger">Inactive</span>') + '</div>';
                bodyHtml += '</div>';

                $("#viewModalBody").html(bodyHtml);
                $("#viewDetailsModal").modal("show");
            }
        },
        error: function(err) {
            alert("Failed to load details.");
        }
    });
}

function saveCompany() {
    var cId = $("#companyEntryId").val();
    var isAct = ($("#activeStatus").val() === "true" || $("#activeStatus").val() === "Active");
    var payload = {
        id: cId ? parseInt(cId) : null,
        companyId: $("#companyId").val().trim(),
        companyName: $("#companyName").val().trim(),
        plantId: $("#plantId").val().trim(),
        plantName: $("#plantName").val().trim(),
        lineId: $("#lineId").val().trim(),
        lineName: $("#lineName").val().trim(),
        secureKey: $("#secureKey").val().trim(),
        active: isAct,
        status: isAct ? "Active" : "Inactive"
    };

    if (!payload.companyId || !payload.companyName || !payload.plantId || !payload.lineId) {
        $("#formErrorAlert").removeClass("d-none").text("Company ID, Name, Plant ID, and Line ID are mandatory.");
        return;
    }

    $("#submitBtn").prop("disabled", true).html('<i class="fa-solid fa-spinner fa-spin me-1"></i>Saving...');

    $.ajax({
        url: getBaseUrl("master/company/save"),
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify(payload),
        dataType: "json",
        success: function(resp) {
            $("#submitBtn").prop("disabled", false).text("Save Details");
            if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                $("#addCompanyModal").modal("hide");
                loadCompanies();
            } else {
                $("#formErrorAlert").removeClass("d-none").text(resp.message || "Error saving company.");
            }
        },
        error: function(xhr, status, error) {
            $("#submitBtn").prop("disabled", false).text("Save Details");
            $("#formErrorAlert").removeClass("d-none").text("Server error while saving. Please try again.");
        }
    });
}

function confirmToggleCompanyStatus(id, activate) {
    var verb = activate ? "activate" : "deactivate";
    $("#confirmModalTitle").text("Confirm Status Change");
    $("#confirmModalMessage").html("Are you sure you want to <strong>" + verb + "</strong> this company/plant line?");
    $("#confirmProceedBtn").removeClass("btn-danger btn-success").addClass(activate ? "btn-success" : "btn-warning").text(activate ? "Activate" : "Deactivate");

    actionCallback = function() {
        $.ajax({
            url: getBaseUrl("master/company/toggleStatus"),
            type: "POST",
            data: { id: id },
            dataType: "json",
            success: function(resp) {
                $("#confirmActionModal").modal("hide");
                if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                    loadCompanies();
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

function confirmDeleteCompany(id) {
    $("#confirmModalTitle").text("Confirm Record Deletion");
    $("#confirmModalMessage").html("Are you sure you want to delete this company/plant line?<br><br><span class=\"text-danger\"><i class=\"fa-solid fa-triangle-exclamation me-1\"></i>Note: The record will be safely deactivated (status set to Inactive) to maintain historical integrity.</span>");
    $("#confirmProceedBtn").removeClass("btn-warning btn-success").addClass("btn-danger").text("Deactivate");

    actionCallback = function() {
        $.ajax({
            url: getBaseUrl("master/company/delete"),
            type: "POST",
            data: { id: id },
            dataType: "json",
            success: function(resp) {
                $("#confirmActionModal").modal("hide");
                if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                    loadCompanies();
                } else {
                    alert(resp.message || "Failed to delete company.");
                }
            },
            error: function(err) {
                $("#confirmActionModal").modal("hide");
                alert("Server error deleting company.");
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
