/**
 * userMaster.js
 * End-to-end client-side logic for User Master
 * Supports server-side pagination, search debouncing, filtering, sorting, CRUD, role dropdown population, password reset modal, toggle status, and deletion.
 */

var currentPage = 1;
var pageSize = 10;
var currentSearch = "";
var currentStatus = "";
var currentSortBy = "id";
var currentSortOrder = "desc";
var searchDebounceTimer = null;
var actionCallback = null;
var roleList = [];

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
    loadActiveRoles();
    loadUsers();

    // Search debouncing
    $("#searchInput").on("keyup", function() {
        clearTimeout(searchDebounceTimer);
        searchDebounceTimer = setTimeout(function() {
            currentSearch = $("#searchInput").val().trim();
            currentPage = 1;
            loadUsers();
        }, 350);
    });

    // Status filter
    $("#statusFilter").on("change", function() {
        currentStatus = $(this).val();
        currentPage = 1;
        loadUsers();
    });

    // Page size
    $("#pageSizeSelect").on("change", function() {
        pageSize = parseInt($(this).val());
        currentPage = 1;
        loadUsers();
    });

    // Reset button
    $("#resetFiltersBtn").on("click", function() {
        $("#searchInput").val("");
        $("#statusFilter").val("");
        currentSearch = "";
        currentStatus = "";
        currentPage = 1;
        loadUsers();
    });

    // Open Add Modal
    $("#openAddModalBtn").on("click", function() {
        resetUserForm();
        $("#modalTitle").text("Add New User");
        $("#password").prop("required", true);
        $("#pwdAsterisk").show();
        $("#pwdHint").text("Password is required for new users.");
        $("#addUserModal").modal("show");
    });

    // User Form submission
    $("#userForm").on("submit", function(e) {
        e.preventDefault();
        saveUser();
    });

    // Reset Password Form submission
    $("#resetPasswordForm").on("submit", function(e) {
        e.preventDefault();
        submitResetPassword();
    });

    // Confirmation modal proceed button
    $("#confirmProceedBtn").on("click", function() {
        if (typeof actionCallback === "function") {
            actionCallback();
        }
    });
});

function loadActiveRoles() {
    $.ajax({
        url: getBaseUrl("master/role/allActive"),
        type: "GET",
        dataType: "json",
        success: function(roles) {
            roleList = roles || [];
            var opts = '<option value="">-- Select Role --</option>';
            for (var i = 0; i < roleList.length; i++) {
                opts += '<option value="' + roleList[i].id + '">' + escapeHtml(roleList[i].name) + '</option>';
            }
            $("#roleSelect").html(opts);
        },
        error: function(err) {
            console.error("Failed to load active roles:", err);
        }
    });
}

function loadUsers() {
    $("#userTableBody").html('<tr><td colspan="8" class="text-center py-4"><i class="fa-solid fa-spinner fa-spin fa-2x text-primary"></i><p class="mt-2 text-muted">Loading users...</p></td></tr>');

    $.ajax({
        url: getBaseUrl("master/user/list"),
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
                renderUserTable(items);
                renderPagination(response.currentPage || 1, response.totalPages || 1, response.totalRecords || 0);
            } else {
                $("#userTableBody").html('<tr><td colspan="8" class="text-center py-4 text-danger"><i class="fa-solid fa-triangle-exclamation fa-2x"></i><p class="mt-2">' + ((response && response.message) || 'Failed to fetch data') + '</p></td></tr>');
            }
        },
        error: function(xhr, status, error) {
            console.error("Error loading users:", error);
            $("#userTableBody").html('<tr><td colspan="8" class="text-center py-4 text-danger"><i class="fa-solid fa-triangle-exclamation fa-2x"></i><p class="mt-2">Unable to connect to server. Please try again.</p></td></tr>');
        }
    });
}

function renderUserTable(data) {
    if (!data || data.length === 0) {
        $("#userTableBody").html('<tr><td colspan="8" class="text-center py-4 text-muted"><i class="fa-solid fa-inbox fa-2x"></i><p class="mt-2">No user records found.</p></td></tr>');
        return;
    }

    var html = "";
    var startIndex = (currentPage - 1) * pageSize;

    for (var i = 0; i < data.length; i++) {
        var u = data[i];
        var index = startIndex + i + 1;
        var isActive = (u.active === true || u.active === 1 || u.active === "1");
        var statusBadge = isActive 
            ? '<span class="badge bg-success-subtle text-success border border-success-subtle rounded-pill px-3 py-1"><i class="fa-solid fa-circle-check me-1"></i>Active</span>'
            : '<span class="badge bg-danger-subtle text-danger border border-danger-subtle rounded-pill px-3 py-1"><i class="fa-solid fa-circle-xmark me-1"></i>Inactive</span>';

        var roleBadgeClass = "bg-secondary";
        var rName = u.roleName || "Unassigned";
        if (rName.toUpperCase().indexOf("ADMIN") >= 0) roleBadgeClass = "bg-primary";
        else if (rName.toUpperCase().indexOf("PRIMARY") >= 0) roleBadgeClass = "bg-success";
        else if (rName.toUpperCase().indexOf("SECONDARY") >= 0) roleBadgeClass = "bg-info text-dark";

        html += '<tr>';
        html += '<td class="text-center font-weight-bold text-muted">' + index + '</td>';
        html += '<td><span class="badge bg-light text-dark border font-monospace px-2 py-1">' + escapeHtml(u.empId || '-') + '</span></td>';
        html += '<td><strong>' + escapeHtml(u.name || '-') + '</strong></td>';
        html += '<td>' + escapeHtml(u.emailId || '-') + '</td>';
        html += '<td>' + escapeHtml(u.mobileNo || '-') + '</td>';
        html += '<td><span class="badge ' + roleBadgeClass + ' px-2 py-1">' + escapeHtml(rName) + '</span></td>';
        html += '<td class="text-center">' + statusBadge + '</td>';
        html += '<td class="text-center action-btns">';
        html += '  <button class="btn btn-sm btn-outline-warning me-1" title="Reset Password" onclick="openResetPasswordModal(' + u.id + ', \'' + escapeHtml(u.name) + '\')"><i class="fa-solid fa-key"></i></button>';
        html += '  <button class="btn btn-sm btn-outline-primary me-1" title="Edit" onclick="editUser(' + u.id + ')"><i class="fa-solid fa-pen-to-square"></i></button>';
        
        if (isActive) {
            html += '  <button class="btn btn-sm btn-outline-secondary me-1" title="Deactivate" onclick="confirmToggleUserStatus(' + u.id + ', false)"><i class="fa-solid fa-ban"></i></button>';
        } else {
            html += '  <button class="btn btn-sm btn-outline-success me-1" title="Activate" onclick="confirmToggleUserStatus(' + u.id + ', true)"><i class="fa-solid fa-check"></i></button>';
        }
        
        html += '  <button class="btn btn-sm btn-outline-danger" title="Delete" onclick="confirmDeleteUser(' + u.id + ')"><i class="fa-solid fa-trash-can"></i></button>';
        html += '</td>';
        html += '</tr>';
    }

    $("#userTableBody").html(html);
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
    loadUsers();
}

function resetUserForm() {
    $("#userId").val("");
    $("#empId").val("").prop("readonly", false);
    $("#name").val("");
    $("#emailId").val("");
    $("#mobileNo").val("");
    $("#roleSelect").val("");
    $("#password").val("");
    $("#formErrorAlert").addClass("d-none").text("");
}

function editUser(id) {
    $.ajax({
        url: getBaseUrl("master/user/get"),
        type: "GET",
        data: { id: id },
        dataType: "json",
        success: function(u) {
            if (u) {
                resetUserForm();
                $("#modalTitle").text("Edit User: " + u.name);
                $("#userId").val(u.id);
                $("#empId").val(u.empId || "");
                $("#name").val(u.name || "");
                $("#emailId").val(u.emailId || "");
                $("#mobileNo").val(u.mobileNo || "");
                if (u.roleId) {
                    $("#roleSelect").val(u.roleId);
                }
                $("#password").prop("required", false);
                $("#pwdAsterisk").hide();
                $("#pwdHint").text("Leave blank to retain current password.");
                $("#addUserModal").modal("show");
            }
        },
        error: function(err) {
            alert("Failed to load user details for editing.");
        }
    });
}

function saveUser() {
    var uId = $("#userId").val();
    var payload = {
        id: uId ? parseInt(uId) : null,
        empId: $("#empId").val().trim(),
        name: $("#name").val().trim(),
        emailId: $("#emailId").val().trim(),
        mobileNo: $("#mobileNo").val().trim(),
        roleId: $("#roleSelect").val() ? parseInt($("#roleSelect").val()) : null,
        password: $("#password").val() ? $("#password").val().trim() : null
    };

    if (!payload.empId || !payload.name) {
        $("#formErrorAlert").removeClass("d-none").text("Username / Emp ID and Full Name are mandatory.");
        return;
    }

    if (!payload.roleId) {
        $("#formErrorAlert").removeClass("d-none").text("Please select a role for the user.");
        return;
    }

    if (!uId && (!payload.password || payload.password.length < 4)) {
        $("#formErrorAlert").removeClass("d-none").text("Password is required and must be at least 4 characters.");
        return;
    }

    $("#submitBtn").prop("disabled", true).html('<i class="fa-solid fa-spinner fa-spin me-1"></i>Saving...');

    $.ajax({
        url: getBaseUrl("master/user/save"),
        type: "POST",
        contentType: "application/json",
        data: JSON.stringify(payload),
        dataType: "json",
        success: function(resp) {
            $("#submitBtn").prop("disabled", false).text("Save User");
            if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                $("#addUserModal").modal("hide");
                loadUsers();
            } else {
                $("#formErrorAlert").removeClass("d-none").text(resp.message || "Error saving user.");
            }
        },
        error: function(xhr, status, error) {
            $("#submitBtn").prop("disabled", false).text("Save User");
            $("#formErrorAlert").removeClass("d-none").text("Server error while saving. Please try again.");
        }
    });
}

function openResetPasswordModal(id, name) {
    $("#resetUserId").val(id);
    $("#resetTargetUser").text(name);
    $("#newPasswordInput").val("");
    $("#confirmNewPasswordInput").val("");
    $("#resetErrorAlert").addClass("d-none").text("");
    $("#resetPasswordModal").modal("show");
}

function submitResetPassword() {
    var userId = $("#resetUserId").val();
    var p1 = $("#newPasswordInput").val();
    var p2 = $("#confirmNewPasswordInput").val();

    if (!p1 || p1.trim().length === 0) {
        $("#resetErrorAlert").removeClass("d-none").text("New password cannot be empty.");
        return;
    }

    if (p1 !== p2) {
        $("#resetErrorAlert").removeClass("d-none").text("Passwords do not match.");
        return;
    }

    $("#resetSubmitBtn").prop("disabled", true).html('<i class="fa-solid fa-spinner fa-spin me-1"></i>Updating...');

    $.ajax({
        url: getBaseUrl("master/user/resetPassword"),
        type: "POST",
        data: {
            userId: userId,
            newPassword: p1
        },
        dataType: "json",
        success: function(resp) {
            $("#resetSubmitBtn").prop("disabled", false).text("Update Password");
            if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                $("#resetPasswordModal").modal("hide");
                alert("Password reset successfully.");
            } else {
                $("#resetErrorAlert").removeClass("d-none").text(resp.message || "Failed to reset password.");
            }
        },
        error: function(err) {
            $("#resetSubmitBtn").prop("disabled", false).text("Update Password");
            $("#resetErrorAlert").removeClass("d-none").text("Server error resetting password.");
        }
    });
}

function confirmToggleUserStatus(id, activate) {
    var verb = activate ? "activate" : "deactivate";
    $("#confirmModalTitle").text("Confirm Status Change");
    $("#confirmModalMessage").html("Are you sure you want to <strong>" + verb + "</strong> this user account?");
    $("#confirmProceedBtn").removeClass("btn-danger btn-success").addClass(activate ? "btn-success" : "btn-warning").text(activate ? "Activate" : "Deactivate");

    actionCallback = function() {
        $.ajax({
            url: getBaseUrl("master/user/toggleStatus"),
            type: "POST",
            data: { id: id },
            dataType: "json",
            success: function(resp) {
                $("#confirmActionModal").modal("hide");
                if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                    loadUsers();
                } else {
                    alert(resp.message || "Failed to update user status.");
                }
            },
            error: function(err) {
                $("#confirmActionModal").modal("hide");
                alert("Server error updating user status.");
            }
        });
    };

    $("#confirmActionModal").modal("show");
}

function confirmDeleteUser(id) {
    $("#confirmModalTitle").text("Confirm User Deletion");
    $("#confirmModalMessage").html("Are you sure you want to delete this user?<br><br><span class=\"text-danger\"><i class=\"fa-solid fa-triangle-exclamation me-1\"></i>Note: The user will be safely deactivated (status set to Inactive) to maintain audit logs.</span>");
    $("#confirmProceedBtn").removeClass("btn-warning btn-success").addClass("btn-danger").text("Deactivate");

    actionCallback = function() {
        $.ajax({
            url: getBaseUrl("master/user/delete"),
            type: "POST",
            data: { id: id },
            dataType: "json",
            success: function(resp) {
                $("#confirmActionModal").modal("hide");
                if (resp && (resp.success === true || resp.status === "SUCCESS")) {
                    loadUsers();
                } else {
                    alert(resp.message || "Failed to delete user.");
                }
            },
            error: function(err) {
                $("#confirmActionModal").modal("hide");
                alert("Server error deleting user.");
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
