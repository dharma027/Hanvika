$(document).ready(function () {

    // Highlights the active vertical sidebar link
    $("#GeneratePrimaryCodesMenu").addClass('active-page');

    // Destroy existing DataTable if already initialized
    if ($.fn.DataTable.isDataTable('#GenerateCodesListData')) {
        $('#GenerateCodesListData').DataTable().destroy();
    }

    $('#GenerateCodesListData').DataTable({

        processing: true,
        serverSide: true,
        searching: true,
        paging: true,
        ordering: true,
        pageLength: 10,
        lengthMenu: [[10, 25, 50, 100], [10, 25, 50, 100]],
        order: [[1, "desc"]],

        ajax: {
            url: "../rest/snrg/getGenerateCodesHeader",
            type: "POST",
            contentType: "application/json",
            cache: false,

            data: function (d) {

                var pageNumber = (d.start / d.length) + 1;

                return JSON.stringify({
                    pageNumber: pageNumber,
                    pageSize: d.length,
                    searchValue: d.search.value,
                    sortColumn: d.columns[d.order[0].column].data,
                    sortDirection: d.order[0].dir
                });
            },

            dataSrc: function (json) {

                // DataTables server-side parameters
                json.recordsTotal = json.response.totalRecords;
                json.recordsFiltered = json.response.totalRecords;

                return json.response.data || [];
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

        columns: [
            { data: null },
            { data: "date" },
            { data: "companyName" },
            { data: "companyId" },
            { data: "plantId" },
            { data: "lineId" },
            { data: "year" },
            { data: "noOfLots" },
            { data: "noOfCodes" },
            { data: "noOfCodesUsed" }
        ],

        columnDefs: [

            {
                targets: 0,
                orderable: false,
                searchable: false,
                render: function (data, type, row, meta) {
                    return meta.settings._iDisplayStart + meta.row + 1;
                }
            },

            {
                targets: -2,
                render: function (data, type, row) {

                    var totalVal =
                        (parseInt(row.noOfLots) || 0) *
                        (parseInt(row.noOfCodes) || 0);

                    return '<span class="fw-bold text-dark">' +
                        totalVal.toLocaleString() +
                        '</span>';
                }
            },

            {
                targets: -1,
                render: function (data, type, row) {

                    var usedVal = parseInt(row.noOfCodesUsed) || 0;

                    return '<span class="badge bg-warning-subtle text-warning-emphasis border border-warning-subtle px-2 py-1 rounded-pill">' +
                        usedVal.toLocaleString() +
                        '</span>';
                }
            }
        ]
    });

});

//$(document).ready(function() {
//    
//    // Highlights the active vertical sidebar link
//    $("#GeneratePrimaryCodesMenu").addClass('active-page');
//    
//    // Safely clears old DataTables instances to avoid configuration collisions
//    if ($.fn.DataTable.isDataTable('#GenerateCodesListData')) {
//        $('#GenerateCodesListData').DataTable().destroy();
//    }
//        
//    var table = $('#GenerateCodesListData').DataTable({
//        "ajax": {
//            "url": "../rest/snrg/getGenerateCodesHeader",
//            "type": "POST",
//            "cache": true,
//            "dataSrc": function (json){ 
//                var qts = json.response || [];  
//                return qts; 
//            },
//            "beforeSend": function() {
//                $("#dashboardLoader").fadeIn(150);
//            },
//            "complete": function() {
//                $("#dashboardLoader").fadeOut(150);
//            }
//        }, 
//        'iDisplayLength': 10,
//        "order": [[ 0, "asc" ]],
//        "searching": true, // Enhanced search functionality for tracking specific lines/plants
//        "lengthMenu": [ [10, 25, 50, 100, -1], [10, 25, 50, 100, "All"] ],
//        "pageLength": 10,
//        "paging": true, 
//        "columnDefs" : [ 
//            { 
//                "targets": 0,  
//                "render": function (data, type, row, meta) {
//                    return meta.row + meta.settings._iDisplayStart + 1; 
//                }
//            },
//            { 
//                "targets": -2,  
//                "render": function (data, type, row, meta) {
//                    // Modern styled inline numeric count layout
//                    let totalVal = (parseInt(row.noOfLots) || 0) * (parseInt(row.noOfCodes) || 0);
//                    return '<span class="fw-bold text-dark">' + totalVal.toLocaleString() + '</span>'; 
//                }
//            },
//            {
//                "targets": -1,
//                "render": function(data, type, row) {
//                    // Highlights used code metrics dynamically inside a warning pill format
//                    let usedVal = parseInt(row.noOfCodesUsed) || 0;
//                    return '<span class="badge bg-warning-subtle text-warning-emphasis border border-warning-subtle px-2.5 py-1.5 rounded-pill">' + usedVal.toLocaleString() + '</span>';
//                }
//            }
//        ],
//        columns: [ 
//            { data: null }, // Row Index position
//            { data: "date" },
//            { data: "companyName" },
//            { data: "companyId" }, 
//            { data: "plantId" }, 
//            { data: "lineId" },
//            { data: "year" },
//            { data: "noOfLots" }, 
//            { data: "noOfCodes" },
//            { data: "noOfCodesUsed" }
//        ]
//    });
//});