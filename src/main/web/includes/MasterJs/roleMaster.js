/**
 * roleMaster.js
 * End-to-end client-side logic for Role Master
 * Supports server-side pagination, search debouncing, filtering, sorting, CRUD, toggle status, and delete safety checks.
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
    loadRoles();

    // Search debouncing
    $("#searchInput").on("keyup", function() {
        clearTimeout(searchDebounceTimer);
        searchDebounceTimer = setTimeout(function() {
            currentSearch = $("#searchInput").val().trim();
            currentPage = 1;
            loadRoles();
        }, 350);
    });

    // Status filter
    $("#statusFilter").on("change", function() {
        currentStatus = $(this).val();
        currentPage = 1;
        loadRoles();
    });

    // Page size
    $("#pageSizeSelect").on("change", function() {
        pageSize = parseInt($(this).val());
        currentPage = 1;
        loadRoles();
    });

    // Reset button
    $("#resetFiltersBtn").on("click", function() {
        $("#searchInput").val("");
        $("#statusFilter").val("");
        currentSearch = "";
        currentStatus = "";
        currentPage = 1;
        loadRoles();
    });

    // Open Add Modal
    $("#openAddModalBtn").on("click", function() {
        resetRoleForm();
        $("#modalTitle").text("Add New Role");
        $("#addRoleModal").modal("show");
    });

    // Role Form submission
    $("#roleForm").on("submit", function(e) {
        e.preventDefault();
        saveRole();
    });

    // Confirmation modal proceed button
    $("#confirmProceedBtn").on("click", function() {
        if (typeof actionCallback === "function") {
            actionCallback();
        }
    });
});

function loadRoles() {
    $("#roleTableBody").html('<tr><td colspan="6" class="text-center py-4"><i class="fa-solid fa-spinner fa-spin fa-2x text-primary"></i><p class="mt-2 text-muted">Loading roles...</p></td></tr>');

    $.ajax({
        url: getBaseUrl("master/role/list"),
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
                renderRoleTable(items);
                renderPagination(response.currentPage || 1, response.totalPages || 1, response.totalRecords || 0);
            } else {
                $("#roleTableBody").html('<tr><td colspan="6" class="text-center py-4 text-danger"><i class="fa-solid fa-triangle-exclamation fa-2x"></i><p class="mt-2">' + ((response && response.message) || 'Failed to fetch data') + '</p></td></tr>');
            }
        },
        error: function(xhr, status, error) {
            console.error("Error loading roles:", error);
            $("#roleTableBody").html('<tr><td colspan="6" class="text-center py-4 text-danger"><i class="fa-solid fa-triangle-exclamation fa-2x"></i><p class="mt-2">Unable to connect to server. Please try again.</p></td></tr>');
        }
    });
}

function renderRoleTable(data) {
    if (!data || data.length === 0) {
        $("#roleTableBody").html('<tr><td colspan="6" class="text-center py-4 text-muted"><i class="fa-solid fa-inbox fa-2x"></i><p class="mt-2">No roles found.</p></td></tr>');
        return;
    }

    var html = "";
    var startIndex = (currentPage - 1) * pageSize;

    for (var i = 0; i < data.length; i++) {
        var r = data[i];
        var index = startIndex + i + 1;
        var isActive = (r.active === true || r.active === 1 || r.active === "1");
        var statusBadge = isActive 
            ? '<span class="badge bg-success-subtle text-success border border-success-subtle rounded-pill px-3 py-1"><i class="fa-solid fa-circle-check me-1"></i>Active</span>'
            : '<span class="badge bg-danger-subtle text-danger border border-danger-subtle rounded-pill px-3 py-1"><i class="fa-solid fa-circle-xmark me-1"></i>Inactive</span>';

        html += '<tr>';
        html += '<td class="text-center font-weight-bold text-muted">' + index + '</td>';
        html += '<td><span class="badge bg-light text-dark border font-monospace px-2 py-1">ROLE-' + r.id + '</span></td>';
        html += '<td><strong>' + escapeHtml(r.name || '-') + '</strong></td>';
        html += '<td>' + escapeHtml(r.description || '-') + '</td>';
        html += '<td class="text-center">' + statusBadge + '</td>';
        html += '<td class="text-center action-btns">';
        html += '  <button class="btn btn-sm btn-outline-primary me-1" title="Edit" onclick="editRole(' + r.id + ')"><i class="fa-solid fa-pen-to-square"></i></button>';
        
        if (isActive) {
            html += '  <button class="btn btn-sm btn-outline-secondary me-1" title="Deactivate" onclick="confirmToggleRoleStatus(' + r.id + ', false)"><i class="fa-solid fa-ban"></i></button>';
        } else {
            html += '  <button class="btn btn-sm btn-outline-success me-1" title="Activate" onclick="confirmToggleRoleStatus(' + r.id + ', true)"><i class="fa-solid fa-check"></i></button>';
        }
        
        html += '  <button class="btn btn-sm btn-outline-danger" title="Delete" onclick="confirmDeleteRole(' + r.id + ')"><i class="fa-solid fa-trash-can"></i></button>';
        html += '</td>';
        html += '</tr>';
    }

    $("#roleTableBody").html(html);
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
    loadRoles();
}

function resetRoleForm() {
    $("#roleId").val("");
    $("#roleName").val("");
    $("#roleDescription").val("");
    $("#activeStatus").val("true");
    $("#formErrorAlert").addClass("d-none").text("");
}

function editRole(id) {
    $.ajax({
        url: getBaseUrl("master/role/get"),
        type: "GET",
        data: { id: id },
        dataType: "json",
        success: function(r) {
            if (r) {
                resetRoleForm();
                $("#modalTitle").text("Edit Role: " + r.name);
                $("#roleId").val(r.id);
                $("#roleName").val(r.name || "");
                $("#roleDescription").val(r.description || "");
                $("#activeStatus").val(r.active ? "true" : "false");
                $("#addRoleModal").modal("show");
            }
        },
        error: function(err) {
            alert("Failed to load role details for editing.");
        }
    });
}

function saveRole() {
    var rId = $("#roleId").val();
    var isAct = ($("#activeStatus").val() === "true" || $("#activeStatus").val() === "Active");
    var payload = {
        id: rId ? parseInt(rId) : null,
        name: $("#roleName").val().trim(),
        description: $("#roleDescription").val().trim(),
        active: isAct
    };

    if (!payload.name) {
        $("#formErrorAlert").removeClass("d-none").text("Role Name is mandatory.");
        return;
    }

    $("#submitBtn").prop("disabled", true).html('<i class="fa-solid fa-spinner fa-spin me-1"></i>Saving...');

    $.ajax({
        url: getBaseUrl("master/role/save"),
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify(payload),
        dataType: "json",
        success: function(resp) {
            $("#submitBtn").prop("disabled", false).text("Save Role");
            if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                $("#addRoleModal").modal("hide");
                loadRoles();
            } else {
                $("#formErrorAlert").removeClass("d-none").text(resp.message || "Error saving role.");
            }
        },
        error: function(xhr, status, error) {
            $("#submitBtn").prop("disabled", false).text("Save Role");
            $("#formErrorAlert").removeClass("d-none").text("Server error while saving. Please try again.");
        }
    });
}

function confirmToggleRoleStatus(id, activate) {
    var verb = activate ? "activate" : "deactivate";
    $("#confirmModalTitle").text("Confirm Status Change");
    $("#confirmModalMessage").html("Are you sure you want to <strong>" + verb + "</strong> this role?");
    $("#confirmProceedBtn").removeClass("btn-danger btn-success").addClass(activate ? "btn-success" : "btn-warning").text(activate ? "Activate" : "Deactivate");

    actionCallback = function() {
        $.ajax({
            url: getBaseUrl("master/role/toggleStatus"),
            type: "POST",
            data: { id: id },
            dataType: "json",
            success: function(resp) {
                $("#confirmActionModal").modal("hide");
                if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                    loadRoles();
                } else {
                    alert(resp.message || "Failed to update role status.");
                }
            },
            error: function(err) {
                $("#confirmActionModal").modal("hide");
                alert("Server error updating role status.");
            }
        });
    };

    $("#confirmActionModal").modal("show");
}

function confirmDeleteRole(id) {
    $("#confirmModalTitle").text("Confirm Role Deletion");
    $("#confirmModalMessage").html("Are you sure you want to delete this role?<br><br><span class=\"text-danger\"><i class=\"fa-solid fa-triangle-exclamation me-1\"></i>Note: If any active users are currently assigned to this role, deletion will be safely rejected.</span>");
    $("#confirmProceedBtn").removeClass("btn-warning btn-success").addClass("btn-danger").text("Deactivate");

    actionCallback = function() {
        $.ajax({
            url: getBaseUrl("master/role/delete"),
            type: "POST",
            data: { id: id },
            dataType: "json",
            success: function(resp) {
                $("#confirmActionModal").modal("hide");
                if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                    loadRoles();
                } else {
                    alert(resp.message || "Failed to delete role.");
                }
            },
            error: function(err) {
                $("#confirmActionModal").modal("hide");
                alert("Server error deleting role.");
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
