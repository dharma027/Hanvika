$(document).ready(function () {

    // Highlights the active vertical sidebar link
    $("#GenerateSecondaryCodesMenu").addClass('active-page');

    // Destroy existing DataTable if already initialized
    if ($.fn.DataTable.isDataTable('#GenerateSecondaryCodesListData')) {
        $('#GenerateSecondaryCodesListData').DataTable().destroy();
    }

    var table = $('#GenerateSecondaryCodesListData').DataTable({
        ajax: {
            url: "../rest/snrg/getSecondaryCodesHeader",
            type: "POST",
            contentType: "application/json",
            cache: false,
            data: function (d) {
                return JSON.stringify({});
            },
            dataSrc: function (json) {
                return json.response || [];
            },
            beforeSend: function () {
                $("#dashboardLoader").fadeIn(150);
            },
            complete: function () {
                $("#dashboardLoader").fadeOut(150);
            },
            error: function () {
                $("#dashboardLoader").fadeOut(150);
            }
        },
        pageLength: 10,
        order: [[1, "desc"]],
        searching: true,
        lengthMenu: [[10, 25, 50, 100, -1], [10, 25, 50, 100, "All"]],
        paging: true,
        columnDefs: [
            {
                targets: 0,
                render: function (data, type, row, meta) {
                    return meta.row + meta.settings._iDisplayStart + 1;
                }
            },
            {
                targets: -2,
                render: function (data, type, row, meta) {
                    return (row.noOfLots) * (row.noOfCodes);
                }
            }
        ],
        columns: [
            { data: "" },
            { data: "date" },
            { data: "companyName" },
            { data: "companyId" },
            { data: "plantId" },
            { data: "lineId" },
            { data: "year" },
            { data: "noOfLots" },
            { data: "noOfCodes" },
            { data: "noOfCodesUsed" }
        ]
    });

});