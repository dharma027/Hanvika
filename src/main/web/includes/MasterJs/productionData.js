/**
 * Product Analytics Dashboard Business Engine Controller Logic
 * Built for DN Enterprise Dashboard Ecosystem
 */

// Global ChartJS Workspace Handles
let trendChartInstance = null;
let pieChartInstance = null;

// Global Selection Caches Configuration
let selectedFilterType = "YEAR_WISE"; // YEAR_WISE | DATE_WISE
let productDropdownCatalog = [];
let currentSubProductsCache = []; 

$(document).ready(function() {
    initializeDefaultFilterState();
    loadProductDropdownCatalog();
    executeDataPipelineQuery();

    // Event Bindings for Filter Mode Selections
    $("#btnFilterYearWise").on('click', function() {
        $(".btn-toggle-group .btn").removeClass('active');
        $(this).addClass('active');
        $(".section-year-filter").show();
        $(".section-date-filter").hide();
        selectedFilterType = "YEAR_WISE";
    });

    $("#btnFilterDateWise").on('click', function() {
        $(".btn-toggle-group .btn").removeClass('active');
        $(this).addClass('active');
        $(".section-year-filter").hide();
        $(".section-date-filter").show();
        selectedFilterType = "DATE_WISE";
    });

    $("#btnSearchAnalytics").on('click', function() {
        executeDataPipelineQuery();
    });

    // Sub-Product Variant Carousel Layout Slider Control Logic Hooks
    $("#btnSliderPrev").on('click', function() {
        const track = document.getElementById('sliderImagesTrack');
        if (track) track.scrollBy({ left: -220, behavior: 'smooth' });
    });
    $("#btnSliderNext").on('click', function() {
        const track = document.getElementById('sliderImagesTrack');
        if (track) track.scrollBy({ left: 220, behavior: 'smooth' });
    });

    $(document).on('click', '#btnCloseLeafletModal, .leaflet-modal-overlay', function() {
        $("#leafletPreviewModalContainer").fadeOut(200, function() {
            $(this).remove();
        });
    });

    // Handle Click Actions exclusively on Enabled Cards
    $(document).on('click', '.gallery-item-clickable:not(.disabled-variant-card)', function() {
        $(".gallery-item-clickable").removeClass('border-primary bg-primary-subtle').addClass('border-secondary-subtle');
        $(this).removeClass('border-secondary-subtle').addClass('border-primary bg-primary-subtle');
        
        const selectedIndex = $(this).data('variant-index');
        populateAdvancedProductSpecs(selectedIndex);
    });

    // Inline row action handler button click
    $(document).on('click', '.btn-row-download-excel', function() {
        const rowTimeDimension = $(this).data('time-dimension');
        triggerExcelExportRoute("MONTH_ROW", rowTimeDimension);
    });

    // REAL-TIME CLIENT SEARCH
    $(document).on('keyup', '#txtGridClientSearch', function() {
        const searchInputToken = $(this).val().toLowerCase().trim();
        $("#tbodyProductionDataBreakdown tr").each(function() {
            const tableRowTextContent = $(this).text().toLowerCase();
            if (tableRowTextContent.indexOf(searchInputToken) === -1) {
                $(this).hide();
            } else {
                $(this).show();
            }
        });
    });
});

/**
 * Configure context dates bounds elements defaults
 */
function initializeDefaultFilterState() {
    const today = new Date();
    const formattedDate = today.toISOString().split('T')[0];
    $("#filterToDate").val(formattedDate);
    
    const startYearDate = new Date(today.getFullYear(), 0, 2).toISOString().split('T')[0];
    $("#filterFromDate").val(startYearDate);
}

/**
 * Fetch and Populate Main Dropdown Catalog
 */
//function loadProductDropdownCatalog() {
//    $.ajax({
//        url: "../rest/dashboard/getProductsCatalogList",
//        type: "GET",
//        dataType: "json",
//        success: function(res) {
//            if (!res || !res.response) return;
//            productDropdownCatalog = res.response;
//            const dropdown = $("#filterProduct");
//            dropdown.find('option:gt(0)').remove();
//            
//            $.each(productDropdownCatalog, function(idx, obj) {
//                dropdown.append(`<option value="${obj.productName}">${obj.productName}</option>`);
//            });
//        },
//        error: function(err) { console.error("Error retrieving catalog dropdown list configurations.", err); }
//    });
//}
function loadProductDropdownCatalog() {

    $.ajax({
       // url: "../rest/dashboard/getProductsCatalogList",
    	url: "../rest/dashboard/getProductsCatalogListNew",
        type: "GET",
        dataType: "json",
        success: function(res) {

            if (!res || !res.response) return;

            const data = JSON.parse(res.response);

            // Products
            const productDropdown = $("#filterProduct");
            productDropdown.find("option:gt(0)").remove();

            $.each(data.products, function(i, obj) {
                productDropdown.append(
                    `<option value="${obj.productName}">${obj.productName}</option>`
                );
            });

            // Lines
            const lineDropdown = $("#filterLine");
            lineDropdown.find("option:gt(0)").remove();

            $.each(data.lines, function(i, obj) {
                lineDropdown.append(
                    `<option value="${obj.lineCode}">${obj.lineCode}</option>`
                );
            });
        }
    });
}
/**
 * Execute Dashboard Pipeline Data Query Workflows Orchestrator
 */
function executeDataPipelineQuery() {

	const productSelection = $("#filterProduct").val();
	const selectedLine = $("#filterLine").val() || "ALL";

	const requestPayload = {
	    filterMode: selectedFilterType,
	    productId: productSelection,
	    lineCode: selectedLine === "ALL" ? "" : selectedLine,
	    year: $("#filterYear").val(),
	    fromDate: $("#filterFromDate").val(),
	    toDate: $("#filterToDate").val()
	};

    $("#txtGridClientSearch").val('');

    if (productSelection === "ALL") {
        $("#containerSingleProductHeaderInfo").hide();
        $("#cardActiveSubProducts").hide();
        $("#cardTotalProductsInfoBox").show(); 
        $("#wrapperAnalyticsVisualCharts").hide();
        
        // HIDE THE GRID WHEN "ALL" IS SELECTED
        $("#wrapperProductionSummaryTableContainer").hide(); 
        
        $("#btnDownloadProductData").html('<i class="fa fa-download me-1"></i> Download All Products Data');
        $("#btnDownloadLeftGridExcel").html('<i class="fa fa-file-excel me-1"></i> Download All Months Data');
        fetchSummaryDataForAllProducts(requestPayload);
    } else {
        $("#containerSingleProductHeaderInfo").show();
        $("#cardActiveSubProducts").show();
        $("#cardTotalProductsInfoBox").hide(); 
        $("#wrapperAnalyticsVisualCharts").show();
        
        // SHOW THE GRID WHEN A SPECIFIC PRODUCT IS SELECTED
        $("#wrapperProductionSummaryTableContainer").show();
        
        $("#btnDownloadProductData").html('<i class="fa fa-download me-1"></i> Download Complete Product Data');
        $("#btnDownloadLeftGridExcel").html('<i class="fa fa-file-excel me-1"></i> Download Complete Month Wise Product Data');
        fetchMetricDetailsForSingleProduct(requestPayload);
    }
}

function fetchSummaryDataForAllProducts(payload) {
    $.ajax({
        url: "../rest/dashboard/getAllProductsSummaryMetricsNew",
        type: "POST",
        data: JSON.stringify(payload),
        contentType: "application/json; charset=utf-8",
        dataType: "json",
        beforeSend: () => $("#dashboardLoader").fadeIn(100),
        success: function(data) {
            if (!data || data.statusCode !== "200" || !data.response) {
                clearWorkspaceDisplays();
                return;
            }
            const responseData = JSON.parse(data.response);
            updateWorkspaceLabelsAndMeta(responseData, "ALL");
            renderProductionBreakdownTableGrid(responseData.leftGridColumns || [], responseData.leftGridRows || []);
        },
        error: () => clearWorkspaceDisplays(),
        complete: () => $("#dashboardLoader").fadeOut(100)
    });
}

/**
 * Optimized Dashboard Pipeline Data Query
 */
function fetchMetricDetailsForSingleProduct(payload) {
    $.ajax({
        url: "../rest/dashboard/getAllProductsSummaryMetrics",
        type: "POST",
        data: JSON.stringify(payload),
        contentType: "application/json; charset=utf-8",
        dataType: "json",
        beforeSend: () => $("#dashboardLoader").fadeIn(100),
        success: function(data) {
            if (!data || data.statusCode !== "200" || !data.response) {
                clearWorkspaceDisplays();
                return;
            }
            const responseData = JSON.parse(data.response);
            currentSubProductsCache = responseData.subProductsGallery || [];

            updateWorkspaceLabelsAndMeta(responseData, "SINGLE");
            renderSubProductCarouselGallery(currentSubProductsCache, responseData.leafletPath);
            
            // FIX: Ensure charts use the aggregated data from the response.
            // If the API returns full year data in trendDatasets, the charts will render 31.
            // Ensure your API 'pieValues' reflects the sum of 31, not just a subset.
            buildTrendBarChart(responseData.chartLabels || [], responseData.trendDatasets || []);
            buildPieContributionChart(responseData.pieLabels || [], responseData.pieValues || [], responseData.piePercentages || []);
            
            renderProductionBreakdownTableGrid(responseData.leftGridColumns || [], responseData.leftGridRows || []);
            
            // UI VERIFICATION: Force the KPI to match the sum of the rows if there's a sync issue
            const totalSum = responseData.leftGridRows.reduce((sum, row) => {
                return sum + responseData.leftGridColumns.reduce((rowSum, col) => rowSum + (+row[col.columnKeyProperty] || 0), 0);
            }, 0);
            $("#txtKpiTotalPrinted").text(totalSum.toLocaleString());
        },
        error: () => clearWorkspaceDisplays(),
        complete: () => $("#dashboardLoader").fadeOut(100)
    });
}

/**
 * UI Header and KPI Callouts Text Modifier Core Component Functions
 */
function updateWorkspaceLabelsAndMeta(res, mode) {
    $("#txtMetaTotalProducts").text(res.metaTotalProducts || "53");
    $("#txtMetaTotalSubProducts").text(res.metaTotalSubProducts || "0");
    $("#txtMetaTotalLines").text(res.metaTotalLinesUsed || "0");
    $("#txtKpiTotalPrinted").text((+res.kpiTotalPrintedValue || 0).toLocaleString());
    $("#txtMetaActiveSubProducts").text(res.metaActiveSubProductsCount || "0");

    const chosenProductName = $("#filterProduct option:selected").text();
    if (mode === "ALL") {
        $("#lblSummaryTitle").text("All Products Summary (Year Wise - 2026)");
        $("#lblKpiPrintedTitle").text("Total Printed (All Products)");
        $("#lblLeftGridTableTitle").html(`<i class="fa fa-table me-2 text-primary"></i>PRODUCTION DATA SUMMARY GRID`);
    } else {
        $("#lblSummaryTitle").text(`${chosenProductName} Performance Summary`);
        $("#lblKpiPrintedTitle").text(`Total Printed (${chosenProductName})`);
        $("#lblTrendChartTitle").html(`<i class="fa fa-chart-bar me-2 text-primary"></i>Monthly Production Trend - ${chosenProductName}`);
        $("#lblPieChartTitle").html(`<i class="fa fa-chart-pie me-2 text-success"></i>Variant Performance Split`);
        $("#lblLeftGridTableTitle").html(`<i class="fa fa-table me-2 text-primary"></i>MONTHLY PRODUCTION DATA - ${chosenProductName}`);
    }
}

/**
 * Configure Pulse Bar Chart Trend Mappings
 */
function buildTrendBarChart(labels, datasetsArray) {
    if (trendChartInstance !== null) trendChartInstance.destroy();
    const formattedDatasets = [];
    const colorPalette = ['#0ea5e9', '#10b981', '#f59e0b', '#ef4444', '#8b5cf6', '#ec4899'];

    $.each(datasetsArray, function(idx, item) {
        formattedDatasets.push({
            label: item.seriesName,
            data: item.dataPointsValues || [],
            backgroundColor: colorPalette[idx % colorPalette.length],
            borderColor: colorPalette[idx % colorPalette.length],
            borderWidth: 1,
            borderRadius: 5,
            barPercentage: 0.4,
            categoryPercentage: 0.5
        });
    });

    const ctx = document.getElementById('chartProductTrendOutput').getContext('2d');
    trendChartInstance = new Chart(ctx, {
        type: 'bar',
        data: { labels: labels, datasets: formattedDatasets },
        options: {
            responsive: true, maintainAspectRatio: false,
            plugins: { legend: { position: 'top', labels: { font: { family: 'Plus Jakarta Sans', size: 10, weight: '600' } } } },
            scales: {
                y: { grid: { color: '#f1f5f9' }, ticks: { font: { family: 'Plus Jakarta Sans', size: 10 } } },
                x: { grid: { display: false }, ticks: { font: { family: 'Plus Jakarta Sans', size: 10, weight: '500' } } }
            }
        }
    });
}

/**
 * Generate Contribution Doughnut Chart with Custom Side-Table Legend Look and Feel
 */
function buildPieContributionChart(labels, values, percentages) {
    if (pieChartInstance !== null) pieChartInstance.destroy();
    const colorsList = ['#0ea5e9', '#10b981', '#f59e0b', '#ef4444', '#8b5cf6', '#ec4899'];
    const ctx = document.getElementById('chartProductPieOutput').getContext('2d');
    
    pieChartInstance = new Chart(ctx, {
        type: 'doughnut',
        data: {
            labels: labels,
            datasets: [{
                data: values,
                backgroundColor: colorsList.slice(0, labels.length),
                borderWidth: 1.5, hoverOffset: 4
            }]
        },
        options: { responsive: true, maintainAspectRatio: false, plugins: { legend: { display: false } }, cutout: '70%' }
    });

    const legendContainer = $("#pieLegendListContainer").empty();
    let legendHtml = `<table class="table table-borderless table-sm m-0 small w-100"><tbody>`;
    $.each(labels, function(i, lbl) {
        const color = colorsList[i] || '#cbd5e1';
        legendHtml += `
            <tr style="border-bottom: 1px dashed #f1f5f9;">
                <td><i class="fa fa-circle me-2" style="color: ${color}; font-size: 9px; vertical-align:middle;"></i><span class="font-weight-bold text-dark">${lbl}</span></td>
                <td class="text-end font-weight-bold text-secondary">${(+values[i]||0).toLocaleString()}</td>
                <td class="text-end font-weight-bold text-primary" width="30%">(${percentages[i]})</td>
            </tr>`;
    });
    legendHtml += `</tbody></table><div class="text-end font-weight-bold mt-2 small text-dark pr-2">Total : ${(+values.reduce((a, b) => a + b, 0)).toLocaleString()}</div>`;
    legendContainer.append(legendHtml);
}

/**
 * Full Screen Width Row Generation Matrix Engine (Month Wise Printed Counts)
 */
function renderProductionBreakdownTableGrid(columns, rows) {
    const thead = $("#theadProductionDataBreakdown").empty();
    const tbody = $("#tbodyProductionDataBreakdown").empty();
    const tfoot = $("#tfootProductionDataBreakdown").empty();

    let headHtml = `<tr><th>Month</th>`;
    $.each(columns, function(i, col) { headHtml += `<th>${col.columnHeaderName}</th>`; });
    headHtml += `<th class="bg-light font-weight-bold text-primary">Total Printed</th><th class="text-center" width="10%">Actions</th></tr>`;
    thead.append(headHtml);

    if (!rows || rows.length === 0) {
        tbody.html(`<tr><td colspan="${columns.length + 3}" class="text-center py-4 text-muted">No data logs available matching selections.</td></tr>`);
        return;
    }

    const totalsMap = {};
    $.each(columns, function(i, col) { totalsMap[col.columnKeyProperty] = 0; });
    let totalPrintedSum = 0;

    $.each(rows, function(idx, r) {
        const timeDimensionValue = r.timeDimensionLabel || '--';
        let rowHtml = `<td class="font-weight-bold text-dark">${timeDimensionValue}</td>`;
        
        let dynamicRowSum = 0;
        $.each(columns, function(i, col) {
            const val = +r[col.columnKeyProperty] || 0;
            dynamicRowSum += val;
            totalsMap[col.columnKeyProperty] += val;
            rowHtml += `<td>${val.toLocaleString()}</td>`;
        });

        totalPrintedSum += dynamicRowSum;
        rowHtml += `<td class="font-weight-bold text-primary bg-light">${dynamicRowSum.toLocaleString()}</td>`;
        rowHtml += `
            <td class="text-center">
                <button type="button" class="btn btn-xs btn-outline-success font-weight-bold btn-row-download-excel px-2 py-0.5 rounded" data-time-dimension="${timeDimensionValue}" style="font-size:11px;">
                    <i class="fa fa-file-excel me-1"></i>Excel
                </button>
            </td>`;
        
        const tr = document.createElement('tr');
        tr.innerHTML = rowHtml;
        tbody.append(tr);
    });

    let footHtml = `<tr><th>Total (Jan - Dec)</th>`;
    $.each(columns, function(i, col) { footHtml += `<th>${totalsMap[col.columnKeyProperty].toLocaleString()}</th>`; });
    footHtml += `<th class="text-primary font-weight-bold bg-light">${totalPrintedSum.toLocaleString()}</th><th class="bg-light"></th></tr>`;
    tfoot.append(footHtml);
}

function renderSubProductCarouselGallery(items, commonLeafletUrl) {
    const track = $("#sliderImagesTrack").empty();
    const contextPath = window.location.pathname.substring(0, window.location.pathname.indexOf('/', 2));
    
    $.each(items, function(idx, item) {
        const cleanVolumeLabel = item.volumeSkuMeasure;
        const imageFileUrl = item.imagePath;
        const fallbackImg = `${contextPath}/includes/images/brand-placeholder.png`;
        
        const isActiveVariant = (+item.isVariantActive) === 1;
        const structuralStatusClass = isActiveVariant ? "" : "disabled-variant-card";
        const inlineOpacityStyle = isActiveVariant ? "" : "style='opacity: 0.45; filter: grayscale(1); border: 2px dashed #cbd5e1 !important; cursor: not-allowed;'";

        const html = `
            <div class="gallery-item gallery-item-clickable ${structuralStatusClass} shadow-sm border border-secondary-subtle p-2 text-center d-flex flex-column align-items-center rounded-3 cursor-pointer" 
                 ${inlineOpacityStyle} data-variant-index="${idx}">
                <img src="${imageFileUrl || fallbackImg}" onerror="this.src='${fallbackImg}'" alt="Thumbnail Frame" style="height: 100px; object-fit: contain;" class="mb-2">
                <span class="badge bg-dark px-3 py-1 rounded small w-100 font-weight-bold text-uppercase">${cleanVolumeLabel}</span>
                ${!isActiveVariant ? '<span class="text-danger font-weight-bold d-block position-absolute mt-4 bg-white px-2 py-0.5 rounded shadow-sm border" style="font-size:9px; top: 30%;">DISABLED</span>' : ''}
            </div>`;
        track.append(html);
    });

    const firstActiveCard = $(".gallery-item-clickable:not(.disabled-variant-card)").first();
    if (firstActiveCard.length > 0) {
        firstActiveCard.removeClass('border-secondary-subtle').addClass('border-primary bg-primary-subtle');
        populateAdvancedProductSpecs(firstActiveCard.data('variant-index'));
    }
}

function populateAdvancedProductSpecs(index) {
    const infoContainer = $("#divAdvancedProductSpecsTarget").empty();
    if (currentSubProductsCache.length === 0) return;

    const dataObj = currentSubProductsCache[index];
    console.log("MFG DATE => ", dataObj.mfgDate);
    console.log("EXP DATE => ", dataObj.expDate);
    // Formatting helper to ensure clean output
    const formatINR = (val) => parseFloat(val || 0).toLocaleString('en-IN', {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });

    // Map fields - ensure these match your JSON response keys exactly
    const pName = dataObj.productName;
    const pSize = dataObj.volumeSkuMeasure;
    const bNo = dataObj.productCode || 'N/A';
    const formatDateOnly = (dateVal) => {
        if (!dateVal) return 'N/A';

        const dateStr = String(dateVal).trim();

        // Already dd-MM-yyyy
        if (/^\d{2}-\d{2}-\d{4}$/.test(dateStr)) {
            return dateStr;
        }

        // yyyy-MM-dd HH:mm:ss.S
        if (dateStr.indexOf(' ') > -1) {
            const onlyDate = dateStr.split(' ')[0];

            if (/^\d{4}-\d{2}-\d{2}$/.test(onlyDate)) {
                const parts = onlyDate.split('-');
                return `${parts[2]}-${parts[1]}-${parts[0]}`;
            }
        }

        // yyyy-MM-dd
        if (/^\d{4}-\d{2}-\d{2}$/.test(dateStr)) {
            const parts = dateStr.split('-');
            return `${parts[2]}-${parts[1]}-${parts[0]}`;
        }

        return dateStr;
    };

    const mfgDate = formatDateOnly(dataObj.mfgDate);
    const expDate = formatDateOnly(dataObj.expDate);
    const mrp = formatINR(dataObj.mrp);
    const uPrice = parseFloat(dataObj.unitPrice || 0).toLocaleString('en-IN', {
        minimumFractionDigits: 3,
        maximumFractionDigits: 3
    });
    const mfgBy = dataObj.manufacturerName || "DN Solutions Hyderabad Pvt. Ltd.";
    const mktBy = dataObj.marketedBy || "DN Solutions Hyderabad Pvt. Ltd.";
    const hazard = dataObj.cautionarySymbol || "DANGER";
    const care = dataObj.customerCareDetails || "8143602769 (dharma.routhu009@gmail.com)";
//<tr class="border-bottom border-light"><td class="text-muted py-1">Marketed By</td><td class="font-weight-bold py-1 text-wrap">: ${mktBy}</td></tr>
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
                    <td class="py-1">: ${dataObj.leafletPath ? `<button type="button" class="btn btn-xs btn-outline-danger small" onclick="triggerLeafletPdfPreview('${dataObj.leafletPath}')"><i class="fa-solid fa-file-pdf me-1"></i>View Leaflet</button>` : 'N/A'}</td>
                </tr>
            </tbody>
        </table>`;
    
    infoContainer.html(html);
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

function clearWorkspaceDisplays() {
    $("#tbodyProductionDataBreakdown").html('<tr><td colspan="100%" class="text-center text-muted py-4">No records found.</td></tr>');
    $("#tfootProductionDataBreakdown, #pieLegendListContainer, #sliderImagesTrack").empty();
    $("#txtKpiTotalPrinted").text("0");
    if (trendChartInstance) trendChartInstance.destroy();
    if (pieChartInstance) pieChartInstance.destroy();
}

function triggerExcelExportRoute(gridTargetKey, optionalRowParam) {
    const activeProduct = $("#filterProduct").val();
    const activeYear = $("#filterYear").val();
    const startDt = $("#filterFromDate").val();
    const endDt = $("#filterToDate").val();
    const selectedLine = $("#filterLine").val();
    const activeLine = (!selectedLine || selectedLine === "ALL") ? "" : selectedLine;

    let urlParams =
        `targetGrid=${gridTargetKey}` +
        `&filterMode=${selectedFilterType}` +
        `&productId=${encodeURIComponent(activeProduct)}` +
        `&lineCode=${encodeURIComponent(activeLine)}` +
        `&year=${activeYear}` +
        `&fromDate=${startDt}` +
        `&toDate=${endDt}`;
  //  let urlParams = `targetGrid=${gridTargetKey}&filterMode=${selectedFilterType}&productId=${encodeURIComponent(activeProduct)}&year=${activeYear}&fromDate=${startDt}&toDate=${endDt}`;
    if(optionalRowParam) {
        urlParams += `&targetMonthRow=${encodeURIComponent(optionalRowParam)}`;
    }
    window.location.href = `../rest/dashboard/downloadExportExcelReport?${urlParams}`;
}
