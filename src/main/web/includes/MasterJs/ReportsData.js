/**
 * Reports Dashboard Business Engine Controller Logic (Optimized for Speed)
 * Built for DN Enterprise Dashboard Ecosystem
 */

let trendChartInstance = null;
let pieChartInstance = null;

let selectedFilterType = "YEAR_WISE"; // YEAR_WISE | MONTH_WISE | DATE_WISE
let productDropdownCatalog = [];
let currentSubProductsCache = []; 

// Pagination State for All Products Summary Columns (5 products per page)
let currentGridPage = 1;
const gridPageSize = 5;
let cachedGridColumns = [];
let cachedGridRows = [];

/**
 * Universal dynamic REST base path resolver mapping directly to your working server endpoints
 */
function getRestBaseUrl() {
    const hostname = window.location.hostname;
    
    if (hostname.includes("emid.in")) {
        return "/rest/dashboard";
    }
    
    const pathname = window.location.pathname;
    const pathSegments = pathname.split('/');
    if (pathSegments.length > 1 && pathSegments[1] !== "" && pathSegments[1] !== "Pages") {
        return "/" + pathSegments[1] + "/rest/dashboard";
    }
    
    return "/rest/dashboard";
}

$(document).ready(function() {
    initializeReportsDefaultFilterState();
    loadReportsProductDropdownCatalog();
    executeReportsDataPipeline();

    // Event Bindings for Filter Mode Selections (Year Wise, Month Wise, Date Wise)
    $("#btnFilterYearWise").on('click', function() {
        $(".btn-toggle-group .btn").removeClass('active');
        $(this).addClass('active');
        $(".section-year-filter").show();
        $(".section-month-filter").hide();
        $(".section-date-filter").hide();
        selectedFilterType = "YEAR_WISE";
    });

    $("#btnFilterMonthWise").on('click', function() {
        $(".btn-toggle-group .btn").removeClass('active');
        $(this).addClass('active');
        $(".section-year-filter").hide();
        $(".section-month-filter").show();
        $(".section-date-filter").hide();
        selectedFilterType = "MONTH_WISE";
    });

    $("#btnFilterDateWise").on('click', function() {
        $(".btn-toggle-group .btn").removeClass('active');
        $(this).addClass('active');
        $(".section-year-filter").hide();
        $(".section-month-filter").hide();
        $(".section-date-filter").show();
        selectedFilterType = "DATE_WISE";
    });

    $("#btnSearchReports").on('click', function() {
        executeReportsDataPipeline();
    });

    // Reset / Clear Button Logic
    $("#btnResetReports").on('click', function() {
        $("#filterProduct").val("ALL");
        $("#filterLine").val("ALL");
        $("#filterYear").val("2026");
        $("#btnFilterYearWise").click();
        initializeReportsDefaultFilterState();
        executeReportsDataPipeline();
    });

    // Live update states when dropdowns change independently
    $("#filterProduct, #filterLine").on('change', function() {
        updateQuickDownloadCardStatesAndLabels();
    });

    // Sub-Product Variant Carousel Slider Control Logic Hooks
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

    // Handle Click Actions on Variant Cards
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

    // Handle Main KPI Download Button Click Action
    $(document).on('click', '#btnDownloadProductData', function() {
        triggerContextAwareDownload('COMPLETE');
    });

    // Handle Grid Excel Download Button Click Action
    $(document).on('click', '#btnDownloadLeftGridExcel', function() {
        triggerContextAwareDownload('COMPLETE');
    });

    // Simplified Pagination Click Handlers
    $(document).on('click', '.grid-page-btn', function() {
        const targetPage = parseInt($(this).data('page'), 10);
        if (!isNaN(targetPage)) {
            currentGridPage = targetPage;
            $("#reportsLoader").fadeIn(50);
            setTimeout(() => {
                renderReportsProductionBreakdownTableGrid(cachedGridColumns, cachedGridRows);
                $("#reportsLoader").fadeOut(50);
            }, 10);
        }
    });

    // FAST REAL-TIME CLIENT SEARCH WITH DEBOUNCE
    let searchTimeout;
    $(document).on('keyup', '#txtGridClientSearch', function() {
        clearTimeout(searchTimeout);
        const searchInputToken = $(this).val().toLowerCase().trim();
        
        searchTimeout = setTimeout(() => {
            $("#tbodyProductionDataBreakdown tr").each(function() {
                const tableRowTextContent = $(this).text().toLowerCase();
                if (tableRowTextContent.indexOf(searchInputToken) === -1) {
                    $(this).hide();
                } else {
                    $(this).show();
                }
            });
        }, 150);
    });
});

/**
 * Configure default filter state
 */
function initializeReportsDefaultFilterState() {
    const today = new Date();
    const formattedDate = today.toISOString().split('T')[0];
    $("#filterToDate").val(formattedDate);
    
    const startYearDate = new Date(today.getFullYear(), 0, 2).toISOString().split('T')[0];
    $("#filterFromDate").val(startYearDate);

    const currentYearMonth = today.toISOString().slice(0, 7);
    $("#filterMonth").val(currentYearMonth);
}

/**
 * Load Product and Line Dropdown Catalogs
 */
function loadReportsProductDropdownCatalog() {
    $.ajax({
        url: getRestBaseUrl() + "/getProductsCatalogListNew",
        type: "GET",
        dataType: "json",
        success: function(res) {
            if (!res || !res.response) return;
            const data = typeof res.response === 'string' ? JSON.parse(res.response) : res.response;

            const productDropdown = $("#filterProduct");
            productDropdown.find("option:gt(0)").remove();
            if (data.products) {
                let productOptions = "";
                $.each(data.products, function(i, obj) {
                    productOptions += `<option value="${obj.productName}">${obj.productName}</option>`;
                });
                productDropdown.append(productOptions);
            }

            const lineDropdown = $("#filterLine");
            lineDropdown.find("option:gt(0)").remove();
            if (data.lines) {
                let lineOptions = "";
                $.each(data.lines, function(i, obj) {
                    lineOptions += `<option value="${obj.lineCode}">${obj.lineCode}</option>`;
                });
                lineDropdown.append(lineOptions);
            }
            updateQuickDownloadCardStatesAndLabels();
        },
        error: function(err) {
            console.error("Error retrieving catalog dropdown list configurations for reports.", err);
        }
    });
}

/**
 * Execute Reports Dashboard Data Pipeline Query with Optimized Loader
 */
function executeReportsDataPipeline() {
    const productSelection = $("#filterProduct").val();
    const selectedLine = $("#filterLine").val() || "ALL";

    const requestPayload = {
        filterMode: selectedFilterType,
        productId: productSelection,
        lineCode: selectedLine === "ALL" ? "" : selectedLine,
        year: $("#filterYear").val(),
        month: $("#filterMonth").val(),
        fromDate: $("#filterFromDate").val(),
        toDate: $("#filterToDate").val()
    };

    $("#txtGridClientSearch").val('');
    currentGridPage = 1;

    updateQuickDownloadCardStatesAndLabels();

    if (productSelection === "ALL") {
        $("#containerSingleProductHeaderInfo").hide();
        $("#cardActiveSubProducts").hide();
        $("#cardTotalProductsInfoBox").show(); 
        $("#wrapperAnalyticsVisualCharts").hide();
        
        fetchSummaryDataForAllProducts(requestPayload);
    } else {
        $("#containerSingleProductHeaderInfo").show();
        $("#cardActiveSubProducts").show();
        $("#cardTotalProductsInfoBox").hide(); 
        $("#wrapperAnalyticsVisualCharts").show();
        
        fetchMetricDetailsForSingleProduct(requestPayload);
    }
}

/**
 * Intelligent state manager: strict card activation based strictly on current filters
 */
function updateQuickDownloadCardStatesAndLabels() {
    const productVal = $("#filterProduct").val() || "ALL";
    const lineVal = $("#filterLine").val() || "ALL";

    const hasProduct = productVal !== "ALL";
    const hasLine = lineVal !== "ALL" && lineVal !== "All Lines";

    // Dim all cards by default
    $(".quick-download-card").addClass("card-disabled");

    if (!hasProduct && !hasLine) {
        // 1. Nothing selected -> ONLY Complete Report card is enabled
        $("#cardComplete").removeClass("card-disabled");
        $("#quickDownloadTitleComplete").text("Download Complete Report");
    } else if (hasProduct && !hasLine) {
        // 2. Only Product selected -> ONLY Product Wise card is enabled
        $("#cardProductWise").removeClass("card-disabled");
        $("#quickDownloadTitleProduct").text(`Download Product Wise (${productVal})`);
    } else if (!hasProduct && hasLine) {
        // 3. Only Line selected -> ONLY Line Wise card is enabled
        $("#cardLineWise").removeClass("card-disabled");
        $("#quickDownloadTitleLine").text(`Download Line Wise (${lineVal})`);
    } else if (hasProduct && hasLine) {
        // 4. Both selected -> ONLY Product & Line card is enabled
        $("#cardProductAndLine").removeClass("card-disabled");
        $("#quickDownloadTitleProductAndLine").text(`Download (${productVal} - ${lineVal})`);
    }
}

function fetchSummaryDataForAllProducts(payload) {
    $.ajax({
        url: getRestBaseUrl() + "/getAllProductsSummaryMetrics",
        type: "POST",
        data: JSON.stringify(payload),
        contentType: "application/json; charset=utf-8",
        dataType: "json",
        beforeSend: () => $("#reportsLoader").fadeIn(100),
        success: function(data) {
            if (!data || data.statusCode !== "200" || !data.response) {
                clearReportsWorkspaceDisplays();
                return;
            }
            const responseData = typeof data.response === 'string' ? JSON.parse(data.response) : data.response;
            updateReportsWorkspaceLabelsAndMeta(responseData, "ALL");
            
            cachedGridColumns = responseData.leftGridColumns || [];
            cachedGridRows = responseData.leftGridRows || [];
            currentGridPage = 1;
            
            renderReportsProductionBreakdownTableGrid(cachedGridColumns, cachedGridRows);
        },
        error: () => clearReportsWorkspaceDisplays(),
        complete: () => $("#reportsLoader").fadeOut(100)
    });
}

function fetchMetricDetailsForSingleProduct(payload) {
    $.ajax({
        url: getRestBaseUrl() + "/getAllProductsSummaryMetrics",
        type: "POST",
        data: JSON.stringify(payload),
        contentType: "application/json; charset=utf-8",
        dataType: "json",
        beforeSend: () => $("#reportsLoader").fadeIn(100),
        success: function(data) {
            if (!data || data.statusCode !== "200" || !data.response) {
                clearReportsWorkspaceDisplays();
                return;
            }
            const responseData = typeof data.response === 'string' ? JSON.parse(data.response) : data.response;
            
            currentSubProductsCache = responseData.subProductsGallery || [];
            if (currentSubProductsCache.length === 0 && responseData.leftGridColumns) {
                currentSubProductsCache = responseData.leftGridColumns.map(col => ({
                    productName: payload.productId,
                    volumeSkuMeasure: col.columnHeaderName.replace(payload.productId, "").trim(),
                    productCode: col.columnKeyProperty,
                    isVariantActive: 1,
                    mrp: 0,
                    unitPrice: 0,
                    mfgDate: 'N/A',
                    expDate: 'N/A',
                    imagePath: null,
                    cautionarySymbol: 'CAUTION',
                    manufacturerName: 'DN Solutions Hyderabad Pvt. Ltd.'
                }));
            }

            updateReportsWorkspaceLabelsAndMeta(responseData, "SINGLE");
            renderSubProductCarouselGallery(currentSubProductsCache, responseData.leafletPath);
            
            let chartLabels = responseData.chartLabels || [];
            let trendDatasets = responseData.trendDatasets || [];
            
            if (trendDatasets.length === 0 && responseData.leftGridRows && responseData.leftGridColumns) {
                chartLabels = responseData.leftGridRows.map(r => r.timeDimensionLabel || '');
                trendDatasets = responseData.leftGridColumns.map(col => ({
                    seriesName: col.columnHeaderName,
                    dataPointsValues: responseData.leftGridRows.map(r => +r[col.columnKeyProperty] || 0)
                }));
            }

            let pieLabels = responseData.pieLabels || [];
            let pieValues = responseData.pieValues || [];
            let piePercentages = responseData.piePercentages || [];

            if (pieValues.length === 0 && responseData.leftGridColumns) {
                pieLabels = responseData.leftGridColumns.map(col => col.columnHeaderName);
                pieValues = responseData.leftGridColumns.map(col => {
                    let sum = 0;
                    $.each(responseData.leftGridRows || [], function(i, row) {
                        sum += (+row[col.columnKeyProperty] || 0);
                    });
                    return sum;
                });
                let totalSum = pieValues.reduce((a, b) => a + b, 0);
                piePercentages = pieValues.map(v => totalSum > 0 ? ((v / totalSum) * 100).toFixed(2) + "%" : "0.00%");
            }

            buildTrendBarChart(chartLabels, trendDatasets);
            buildPieContributionChart(pieLabels, pieValues, piePercentages);
            
            cachedGridColumns = responseData.leftGridColumns || [];
            cachedGridRows = responseData.leftGridRows || [];
            currentGridPage = 1;

            renderReportsProductionBreakdownTableGrid(cachedGridColumns, cachedGridRows);
            
            let totalPrints = 0;
            let totalLiters = 0;
            let totalKgs = 0;

            $.each(responseData.leftGridRows || [], function(idx, row) {
                $.each(responseData.leftGridColumns || [], function(i, col) {
                    let printCount = +row[col.columnKeyProperty] || 0;
                    totalPrints += printCount;
                    
                    let headerName = (col.columnHeaderName || "").toUpperCase();
                    let parts = headerName.split(' ');
                    let sizeVal = parseFloat(parts[parts.length - 2]) || 0;
                    let unitVal = parts[parts.length - 1] || "";

                    if (unitVal.includes("ML") || unitVal === "L" || unitVal.includes("LTR") || unitVal.includes("LT")) {
                        let volumeInLiters = unitVal.includes("ML") ? (printCount * sizeVal) / 1000 : (printCount * sizeVal);
                        totalLiters += volumeInLiters;
                    } else if (unitVal.includes("KG") || unitVal.includes("GM") || unitVal.includes("GMS")) {
                        let weightInKgs = (unitVal.includes("GM") || unitVal.includes("GMS")) ? (printCount * sizeVal) / 1000 : (printCount * sizeVal);
                        totalKgs += weightInKgs;
                    }
                });
            });

            let volParts = [];
            if (totalLiters > 0) volParts.push(`${totalLiters.toFixed(3)} L`);
            if (totalKgs > 0) volParts.push(`${totalKgs.toFixed(3)} Kgs`);
            let formattedTotalVol = volParts.join(" | ") || "0.000 Kgs";

            $("#txtKpiTotalPrinted").text(`${totalPrints.toLocaleString()} Prints (${formattedTotalVol})`);
        },
        error: () => clearReportsWorkspaceDisplays(),
        complete: () => $("#reportsLoader").fadeOut(100)
    });
}

function updateReportsWorkspaceLabelsAndMeta(res, mode) {
    $("#txtMetaTotalProducts").text(res.metaTotalProducts || "53");
    
    let totalLinesUsed = res.metaTotalLinesUsed || "0";
    let lineCodesArr = res.metaLineCodesList || res.linesUsedList || [];
    
    if (lineCodesArr.length === 0 && (res.leftGridColumns || res.leftGridRows)) {
        let detectedLines = new Set();
        $.each(res.leftGridColumns || [], function(i, col) {
            let header = (col.columnHeaderName || "").toUpperCase();
            let key = (col.columnKeyProperty || "").toUpperCase();
            let match = (header + " " + key).match(/\b(L\d+)\b/g);
            if (match) {
                match.forEach(m => detectedLines.add(m));
            }
        });
        if (detectedLines.size > 0) {
            lineCodesArr = Array.from(detectedLines);
        }
    }

    if (lineCodesArr.length > 0) {
        let formattedLineStr = totalLinesUsed;
        if (lineCodesArr.length === 1) {
            formattedLineStr = `${totalLinesUsed} (${lineCodesArr[0]})`;
        } else if (lineCodesArr.length === 2) {
            formattedLineStr = `${totalLinesUsed} (${lineCodesArr[0]} & ${lineCodesArr[1]})`;
        } else if (lineCodesArr.length > 2) {
            let lastLine = lineCodesArr[lineCodesArr.length - 1];
            let otherLines = lineCodesArr.slice(0, lineCodesArr.length - 1);
            formattedLineStr = `${totalLinesUsed} (${otherLines.join(', ')} & ${lastLine})`;
        }
        $("#txtMetaTotalLines").text(formattedLineStr);
    } else {
        let activeLineFilter = $("#filterLine").val();
        if (activeLineFilter && activeLineFilter !== "ALL") {
            $("#txtMetaTotalLines").text(`${totalLinesUsed} (${activeLineFilter})`);
        } else {
            $("#txtMetaTotalLines").text(totalLinesUsed);
        }
    }

    let activeSubCount = res.metaActiveSubProductsCount || currentSubProductsCache.length || "0";
    $("#txtMetaActiveSubProducts").text(activeSubCount);

    const chosenProductName = $("#filterProduct option:selected").text();
    const chosenLineCode = $("#filterLine").val();
    const hasSpecificLine = chosenLineCode && chosenLineCode !== "ALL";

    let filterModeText = "Year Wise";
    if (selectedFilterType === "MONTH_WISE") filterModeText = "Month Wise";
    if (selectedFilterType === "DATE_WISE") filterModeText = "Date Wise";

    if (mode === "ALL") {
        if (hasSpecificLine) {
            $("#lblSummaryTitle").text(`All Products Summary (Line: ${chosenLineCode} - ${filterModeText})`);
            $("#lblKpiPrintedTitle").text(`Total Volume (${chosenLineCode})`);
            $("#btnDownloadProductData").html(`<i class="fa fa-download me-1"></i> Download Data for ${chosenLineCode}`);
            $("#btnDownloadLeftGridExcel").html(`<i class="fa fa-file-excel me-1"></i> Download Data for ${chosenLineCode}`);
            $("#lblLeftGridTableTitle").html(`<i class="fa fa-table me-2 text-primary"></i>ALL PRODUCTS PRODUCTION DATA [LINE: ${chosenLineCode}]`);
        } else {
            $("#lblSummaryTitle").text(`All Products Summary (${filterModeText})`);
            $("#lblKpiPrintedTitle").text("Total Printed & Volume (All Products)");
            $("#btnDownloadProductData").html(`<i class="fa fa-download me-1"></i> Download All Products Data`);
            $("#btnDownloadLeftGridExcel").html(`<i class="fa fa-file-excel me-1"></i> Download All Data`);
            $("#lblLeftGridTableTitle").html(`<i class="fa fa-table me-2 text-primary"></i>PRODUCTION DATA SUMMARY GRID (${filterModeText.toUpperCase()})`);
        }
        
        let totalPrints = (+res.kpiTotalPrintedValue || 0);
        let totalLitersAll = 0;
        let totalKgsAll = 0;

        $.each(res.leftGridRows || [], function(idx, row) {
            $.each(res.leftGridColumns || [], function(i, col) {
                let printCount = +row[col.columnKeyProperty] || 0;
                let headerName = (col.columnHeaderName || "").toUpperCase();
                let parts = headerName.split(' ');
                let sizeVal = parseFloat(parts[parts.length - 2]) || 0;
                let unitVal = parts[parts.length - 1] || "";

                if (unitVal.includes("ML") || unitVal === "L" || unitVal.includes("LTR") || unitVal.includes("LT")) {
                    totalLitersAll += unitVal.includes("ML") ? (printCount * sizeVal) / 1000 : (printCount * sizeVal);
                } else if (unitVal.includes("KG") || unitVal.includes("GM") || unitVal.includes("GMS")) {
                    totalKgsAll += (unitVal.includes("GM") || unitVal.includes("GMS")) ? (printCount * sizeVal) / 1000 : (printCount * sizeVal);
                }
            });
        });

        let allVolParts = [];
        if (totalLitersAll > 0) allVolParts.push(`${totalLitersAll.toFixed(3)} L`);
        if (totalKgsAll > 0) allVolParts.push(`${totalKgsAll.toFixed(3)} Kgs`);
        let formattedAllVol = allVolParts.join(" | ") || "0.000 Kgs";

        $("#txtKpiTotalPrinted").text(`${totalPrints.toLocaleString()} Prints (${formattedAllVol})`);

    } else {
        if (hasSpecificLine) {
            $("#lblSummaryTitle").text(`${chosenProductName} Performance Summary (${chosenLineCode} - ${filterModeText})`);
            $("#lblKpiPrintedTitle").text(`Total Prints & Volume (${chosenLineCode})`);
            $("#btnDownloadProductData").html(`<i class="fa fa-download me-1"></i> Download Data for ${chosenLineCode}`);
            $("#btnDownloadLeftGridExcel").html(`<i class="fa fa-file-excel me-1"></i> Download Data for ${chosenLineCode}`);
            $("#lblLeftGridTableTitle").html(`<i class="fa fa-table me-2 text-primary"></i>PRODUCTION DATA - ${chosenProductName} [${chosenLineCode}]`);
        } else {
            $("#lblSummaryTitle").text(`${chosenProductName} Performance Summary (${filterModeText})`);
            $("#lblKpiPrintedTitle").text(`Total Prints & Volume (${chosenProductName})`);
            $("#btnDownloadProductData").html(`<i class="fa fa-download me-1"></i> Download Complete Product Data`);
            $("#btnDownloadLeftGridExcel").html(`<i class="fa fa-file-excel me-1"></i> Download Complete Data`);
            $("#lblLeftGridTableTitle").html(`<i class="fa fa-table me-2 text-primary"></i>PRODUCTION DATA - ${chosenProductName}`);
        }
        $("#lblTrendChartTitle").html(`<i class="fa fa-chart-bar me-2 text-primary"></i>Trend Analysis (${filterModeText})`);
        $("#lblPieChartTitle").html(`<i class="fa fa-chart-pie me-2 text-success"></i>Variant Performance Split`);
    }
}

function buildTrendBarChart(labels, datasetsArray) {
    if (trendChartInstance !== null) trendChartInstance.destroy();
    const formattedDatasets = [];
    const colorPalette = ['#0ea5e9', '#10b981', '#f59e0b', '#ef4444', '#8b5cf6', '#ec4899'];

    $.each(datasetsArray, function(idx, item) {
        const rawCounts = item.dataPointsValues || [];
        const seriesName = item.seriesName || "";
        
        const seriesTotalCount = rawCounts.reduce((a, b) => a + b, 0);

        let parts = seriesName.split(' ');
        let sizeVal = parseFloat(parts[parts.length - 2]) || 0;
        let unitVal = parts[parts.length - 1] || "";

        let volLegendStr = "";
        if (seriesTotalCount > 0 && sizeVal > 0) {
            if (unitVal.includes("ML") || unitVal === "L" || unitVal.includes("LTR") || unitVal.includes("LT")) {
                let liters = unitVal.includes("ML") ? (seriesTotalCount * sizeVal) / 1000 : (seriesTotalCount * sizeVal);
                volLegendStr = ` | Total Volume: ${liters.toFixed(3)} L`;
            } else if (unitVal.includes("KG") || unitVal.includes("GM") || unitVal.includes("GMS")) {
                let kgs = (unitVal.includes("GM") || unitVal.includes("GMS")) ? (seriesTotalCount * sizeVal) / 1000 : (seriesTotalCount * sizeVal);
                volLegendStr = ` | Total Volume: ${kgs.toFixed(3)} Kgs`;
            }
        }

        formattedDatasets.push({
            label: seriesName + volLegendStr,
            data: rawCounts,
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
            plugins: {
                legend: { 
                    position: 'top', 
                    labels: { font: { family: 'Plus Jakarta Sans', size: 11, weight: '600' } } 
                },
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            let count = context.raw || 0;
                            let fullDatasetLabel = context.dataset.label || "";
                            let cleanSeriesName = fullDatasetLabel.split(' — ')[0];
                            
                            let parts = cleanSeriesName.split(' ');
                            let sizeVal = parseFloat(parts[parts.length - 2]) || 0;
                            let unitVal = parts[parts.length - 1] || "";

                            let volStr = "";
                            if (count > 0 && sizeVal > 0) {
                                if (unitVal.includes("ML") || unitVal === "L" || unitVal.includes("LTR") || unitVal.includes("LT")) {
                                    let liters = unitVal.includes("ML") ? (count * sizeVal) / 1000 : (count * sizeVal);
                                    volStr = ` (${liters.toFixed(3)} L)`;
                                } else if (unitVal.includes("KG") || unitVal.includes("GM") || unitVal.includes("GMS")) {
                                    let kgs = (unitVal.includes("GM") || unitVal.includes("GMS")) ? (count * sizeVal) / 1000 : (count * sizeVal);
                                    volStr = ` (${kgs.toFixed(3)} Kgs)`;
                                }
                            }
                            return `${cleanSeriesName}: ${count.toLocaleString()} Prints${volStr}`;
                        }
                    }
                }
            },
            scales: {
                y: { 
                    grid: { color: '#f1f5f9' }, 
                    ticks: { font: { family: 'Plus Jakarta Sans', size: 10 } } 
                },
                x: { grid: { display: false }, ticks: { font: { family: 'Plus Jakarta Sans', size: 10, weight: '500' } } }
            }
        }
    });
}

function buildPieContributionChart(labels, values, percentages) {
    if (pieChartInstance !== null) pieChartInstance.destroy();
    const colorsList = ['#0ea5e9', '#10b981', '#f59e0b', '#ef4444', '#8b5cf6', '#ec4899'];
    
    const totalCountSum = (values || []).reduce((a, b) => a + b, 0);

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
        options: { 
            responsive: true, 
            maintainAspectRatio: false, 
            plugins: { 
                legend: { display: false },
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            let count = context.raw || 0;
                            let lbl = context.label || "";
                            let pct = totalCountSum > 0 ? ((count / totalCountSum) * 100).toFixed(2) + "%" : "0.00%";
                            
                            let parts = lbl.split(' ');
                            let sizeVal = parseFloat(parts[parts.length - 2]) || 0;
                            let unitVal = parts[parts.length - 1] || "";

                            let volStr = "";
                            if (count > 0 && sizeVal > 0) {
                                if (unitVal.includes("ML") || unitVal === "L" || unitVal.includes("LTR") || unitVal.includes("LT")) {
                                    let liters = unitVal.includes("ML") ? (count * sizeVal) / 1000 : (count * sizeVal);
                                    volStr = ` (${liters.toFixed(3)} L)`;
                                } else if (unitVal.includes("KG") || unitVal.includes("GM") || unitVal.includes("GMS")) {
                                    let kgs = (unitVal.includes("GM") || unitVal.includes("GMS")) ? (count * sizeVal) / 1000 : (count * sizeVal);
                                    volStr = ` (${kgs.toFixed(3)} Kgs)`;
                                }
                            }
                            return `${lbl}: ${count.toLocaleString()} Prints${volStr} [${pct}]`;
                        }
                    }
                }
            }, 
            cutout: '70%' 
        }
    });

    const legendContainer = $("#pieLegendListContainer").empty();
    let legendHtml = `<table class="table table-borderless table-sm m-0 small w-100"><tbody>`;
    
    let totalLitersSum = 0;
    let totalKgsSum = 0;

    $.each(labels, function(i, lbl) {
        const color = colorsList[i] || '#cbd5e1';
        const cnt = values[i] || 0;
        const pct = percentages[i] || "0.00%";
        
        let parts = lbl.split(' ');
        let sizeVal = parseFloat(parts[parts.length - 2]) || 0;
        let unitVal = parts[parts.length - 1] || "";

        let itemVolStr = "";
        if (cnt > 0 && sizeVal > 0) {
            if (unitVal.includes("ML") || unitVal === "L" || unitVal.includes("LTR") || unitVal.includes("LT")) {
                let liters = unitVal.includes("ML") ? (cnt * sizeVal) / 1000 : (cnt * sizeVal);
                totalLitersSum += liters;
                itemVolStr = ` (${liters.toFixed(3)} L)`;
            } else if (unitVal.includes("KG") || unitVal.includes("GM") || unitVal.includes("GMS")) {
                let kgs = (unitVal.includes("GM") || unitVal.includes("GMS")) ? (cnt * sizeVal) / 1000 : (cnt * sizeVal);
                totalKgsSum += kgs;
                itemVolStr = ` (${kgs.toFixed(3)} Kgs)`;
            }
        }
        
        legendHtml += `
            <tr style="border-bottom: 1px dashed #f1f5f9;">
                <td><i class="fa fa-circle me-2" style="color: ${color}; font-size: 9px; vertical-align:middle;"></i><span class="font-weight-bold text-dark">${lbl}</span></td>
                <td class="text-end font-weight-bold text-secondary">${cnt.toLocaleString()} Prints${itemVolStr}</td>
                <td class="text-end font-weight-bold text-primary" width="20%">(${pct})</td>
            </tr>`;
    });
    
    let sumVolParts = [];
    if (totalLitersSum > 0) sumVolParts.push(`${totalLitersSum.toFixed(3)} L`);
    if (totalKgsSum > 0) sumVolParts.push(`${totalKgsSum.toFixed(3)} Kgs`);
    let totalCombinedVolStr = sumVolParts.join(" | ") || "0.000";

    legendHtml += `</tbody></table><div class="text-end font-weight-bold mt-2 small text-dark pr-2">Total Volume: ${totalCountSum.toLocaleString()} Prints (${totalCombinedVolStr})</div>`;
    legendContainer.append(legendHtml);
}

function renderReportsProductionBreakdownTableGrid(columns, rows) {
    const thead = $("#theadProductionDataBreakdown").empty();
    const tbody = $("#tbodyProductionDataBreakdown").empty();
    const tfoot = $("#tfootProductionDataBreakdown").empty();

    $("#gridPaginationContainer").remove();

    if (!columns || columns.length === 0) {
        thead.append(`<tr><th>Time Dimension</th><th class="bg-light font-weight-bold text-primary">Total Printed</th><th class="bg-light font-weight-bold text-success">Calculated Volume</th><th class="text-center" width="10%">Actions</th></tr>`);
        tbody.html(`<tr><td colspan="4" class="text-center py-4 text-muted">No data logs available matching selections.</td></tr>`);
        return;
    }

    const totalPages = Math.ceil(columns.length / gridPageSize);
    if (currentGridPage > totalPages) currentGridPage = totalPages || 1;
    if (currentGridPage < 1) currentGridPage = 1;
    
    const startIndex = (currentGridPage - 1) * gridPageSize;
    const endIndex = startIndex + gridPageSize;
    const paginatedColumns = columns.slice(startIndex, endIndex);

    let headHtml = `<tr><th>Time Dimension</th>`;
    $.each(paginatedColumns, function(i, col) { 
        headHtml += `<th title="${col.columnHeaderName}">${col.columnHeaderName}</th>`; 
    });
    headHtml += `<th class="bg-light font-weight-bold text-primary">Total Printed</th>`;
    headHtml += `<th class="bg-light font-weight-bold text-success">Calculated Volume</th>`;
    headHtml += `<th class="text-center" width="10%">Actions</th></tr>`;
    thead.append(headHtml);

    if (!rows || rows.length === 0) {
        tbody.html(`<tr><td colspan="${paginatedColumns.length + 4}" class="text-center py-4 text-muted">No data logs available matching selections.</td></tr>`);
        return;
    }

    const totalsMap = {};
    $.each(paginatedColumns, function(i, col) { totalsMap[col.columnKeyProperty] = 0; });
    let totalPrintedSum = 0;
    let totalLitersSum = 0;
    let totalKgsSum = 0;

    let rowsHtmlBuffer = "";
    $.each(rows, function(idx, r) {
        const timeDimensionValue = r.timeDimensionLabel || '--';
        let rowHtml = `<td class="font-weight-bold text-dark">${timeDimensionValue}</td>`;
        
        let dynamicRowSum = 0;
        let rowLiters = 0;
        let rowKgs = 0;

        $.each(paginatedColumns, function(i, col) {
            const val = +r[col.columnKeyProperty] || 0;
            dynamicRowSum += val;
            totalsMap[col.columnKeyProperty] += val;
            rowHtml += `<td>${val.toLocaleString()}</td>`;

            let headerName = (col.columnHeaderName || "").toUpperCase();
            let parts = headerName.split(' ');
            let sizeVal = parseFloat(parts[parts.length - 2]) || 0;
            let unitVal = parts[parts.length - 1] || "";

            if (unitVal.includes("ML") || unitVal === "L" || unitVal.includes("LTR") || unitVal.includes("LT")) {
                rowLiters += unitVal.includes("ML") ? (val * sizeVal) / 1000 : (val * sizeVal);
            } else if (unitVal.includes("KG") || unitVal.includes("GM") || unitVal.includes("GMS")) {
                rowKgs += (unitVal.includes("GM") || unitVal.includes("GMS")) ? (val * sizeVal) / 1000 : (val * sizeVal);
            }
        });

        totalPrintedSum += dynamicRowSum;
        totalLitersSum += rowLiters;
        totalKgsSum += rowKgs;

        let rowVolParts = [];
        if (rowLiters > 0) rowVolParts.push(`${rowLiters.toFixed(3)} L`);
        if (rowKgs > 0) rowVolParts.push(`${rowKgs.toFixed(3)} Kgs`);
        let formattedVolume = rowVolParts.join(" | ") || "0.000";

        rowHtml += `<td class="font-weight-bold text-primary bg-light">${dynamicRowSum.toLocaleString()}</td>`;
        rowHtml += `<td class="font-weight-bold text-success bg-light">${formattedVolume}</td>`;
        rowHtml += `
            <td class="text-center">
                <button type="button" class="btn btn-xs btn-outline-success font-weight-bold btn-row-download-excel px-2 py-0.5 rounded" data-time-dimension="${timeDimensionValue}" style="font-size:11px;">
                    <i class="fa fa-file-excel me-1"></i>Excel
                </button>
            </td>`;
        
        rowsHtmlBuffer += `<tr>${rowHtml}</tr>`;
    });
    tbody.html(rowsHtmlBuffer);

    let totalVolParts = [];
    if (totalLitersSum > 0) totalVolParts.push(`${totalLitersSum.toFixed(3)} L`);
    if (totalKgsSum > 0) totalVolParts.push(`${totalKgsSum.toFixed(3)} Kgs`);
    let totalFormattedVolume = totalVolParts.join(" | ") || "0.000";

    let footHtml = `<tr><th>TOTAL</th>`;
    $.each(paginatedColumns, function(i, col) { 
        footHtml += `<th>${totalsMap[col.columnKeyProperty].toLocaleString()}</th>`; 
    });
    footHtml += `<th class="text-primary font-weight-bold bg-light">${totalPrintedSum.toLocaleString()}</th>`;
    footHtml += `<th class="text-success font-weight-bold bg-light">${totalFormattedVolume}</th>`;
    footHtml += `<th class="bg-light"></th></tr>`;
    tfoot.append(footHtml);

    let grandTotalLiters = 0;
    let grandTotalKgs = 0;

    $.each(rows, function(idx, r) {
        $.each(columns, function(i, col) {
            const val = +r[col.columnKeyProperty] || 0;
            let headerName = (col.columnHeaderName || "").toUpperCase();
            let parts = headerName.split(' ');
            let sizeVal = parseFloat(parts[parts.length - 2]) || 0;
            let unitVal = parts[parts.length - 1] || "";

            if (unitVal.includes("ML") || unitVal === "L" || unitVal.includes("LTR") || unitVal.includes("LT")) {
                grandTotalLiters += unitVal.includes("ML") ? (val * sizeVal) / 1000 : (val * sizeVal);
            } else if (unitVal.includes("KG") || unitVal.includes("GM") || unitVal.includes("GMS")) {
                grandTotalKgs += (unitVal.includes("GM") || unitVal.includes("GMS")) ? (val * sizeVal) / 1000 : (val * sizeVal);
            }
        });
    });

    let grandVolParts = [];
    if (grandTotalLiters > 0) grandVolParts.push(`${grandTotalLiters.toFixed(3)} L`);
    if (grandTotalKgs > 0) grandVolParts.push(`${grandTotalKgs.toFixed(3)} Kgs`);
    let formattedGrandVolume = grandVolParts.join(" | ") || "0.000 Kgs";

    if (totalPages > 1 || columns.length > 0) {
        let paginationHtml = `
            <div id="gridPaginationContainer" class="d-flex justify-content-between align-items-center mt-3 pt-2 border-top px-2 flex-wrap gap-2">
                <small class="text-muted font-weight-bold">
                    Showing products <strong>${startIndex + 1}</strong> to <strong>${Math.min(endIndex, columns.length)}</strong> of <strong>${columns.length}</strong> products 
                    <span class="text-success ms-2">| Total Volume: <strong>${formattedGrandVolume}</strong></span>
                </small>
                <div class="d-flex align-items-center gap-2">
                    <button type="button" class="btn btn-outline-secondary btn-sm grid-page-btn px-3 font-weight-bold" data-page="1" ${currentGridPage === 1 ? 'disabled style="opacity: 0.5; cursor: not-allowed;"' : ''}>
                        <i class="fa fa-angle-double-left me-1"></i> First
                    </button>
                    <button type="button" class="btn btn-outline-primary btn-sm grid-page-btn px-3 font-weight-bold" data-page="${currentGridPage - 1}" ${currentGridPage === 1 ? 'disabled style="opacity: 0.5; cursor: not-allowed;"' : ''}>
                        <i class="fa fa-angle-left me-1"></i> Previous
                    </button>
                    
                    <span class="px-3 py-1 bg-light border rounded text-dark font-weight-bold small">
                        Page <strong>${currentGridPage}</strong> of <strong>${totalPages || 1}</strong>
                    </span>

                    <button type="button" class="btn btn-outline-primary btn-sm grid-page-btn px-3 font-weight-bold" data-page="${currentGridPage + 1}" ${currentGridPage === totalPages || totalPages === 0 ? 'disabled style="opacity: 0.5; cursor: not-allowed;"' : ''}>
                        Next <i class="fa fa-angle-right ms-1"></i>
                    </button>
                    <button type="button" class="btn btn-outline-secondary btn-sm grid-page-btn px-3 font-weight-bold" data-page="${totalPages}" ${currentGridPage === totalPages || totalPages === 0 ? 'disabled style="opacity: 0.5; cursor: not-allowed;"' : ''}>
                        Last <i class="fa fa-angle-double-right ms-1"></i>
                    </button>
                </div>
            </div>`;
        
        $("#wrapperProductionSummaryTableContainer .glass-card").append(paginationHtml);
    }
}

function renderSubProductCarouselGallery(items, commonLeafletUrl) {
    const track = $("#sliderImagesTrack").empty();
    
    $.each(items, function(idx, item) {
        const cleanVolumeLabel = item.volumeSkuMeasure;
        const imageFileUrl = item.imagePath;
        const fallbackImg = "data:image/svg+xml;charset=UTF-8,%3Csvg xmlns='http://www.w3.org/2000/svg' width='100' height='100' viewBox='0 0 24 24' fill='none' stroke='%23cbd5e1' stroke-width='1.5'%3E%3Crect width='18' height='18' x='3' y='3' rx='2' ry='2'/%3E%3Ccircle cx='9' cy='9' r='2'/%3E%3Cpath d='m21 15-3.086-3.086a2 2 0 0 0-2.828 0L6 21'/%3E%3C/svg%3E";
        const isActiveVariant = (+item.isVariantActive) === 1;
        const structuralStatusClass = isActiveVariant ? "" : "disabled-variant-card";
        const inlineOpacityStyle = isActiveVariant ? "" : "style='opacity: 0.45; filter: grayscale(1); border: 2px dashed #cbd5e1 !important; cursor: not-allowed;'";

        const html = `
            <div class="gallery-item gallery-item-clickable ${structuralStatusClass} shadow-sm border border-secondary-subtle p-2 text-center d-flex flex-column align-items-center rounded-3 cursor-pointer" 
                 ${inlineOpacityStyle} data-variant-index="${idx}">
                <img src="${imageFileUrl || fallbackImg}" onerror="this.src='${fallbackImg}'" alt="Thumbnail" style="height: 100px; object-fit: contain;" class="mb-2">
                <span class="badge bg-dark px-3 py-1 rounded small w-100 font-weight-bold text-uppercase">${cleanVolumeLabel}</span>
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
    const formatINR = (val) => parseFloat(val || 0).toLocaleString('en-IN', { minimumFractionDigits: 2, maximumFractionDigits: 2 });

    const pName = dataObj.productName;
    const pSize = dataObj.volumeSkuMeasure;
    const bNo = dataObj.productCode || 'N/A';
    const hazard = dataObj.cautionarySymbol || 'Caution';
    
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

    const mfgDate = formatDateOnly(dataObj.mfgDate);
    const expDate = formatDateOnly(dataObj.expDate);
    const mrp = formatINR(dataObj.mrp);
    const uPrice = parseFloat(dataObj.unitPrice || 0).toLocaleString('en-IN', { minimumFractionDigits: 3, maximumFractionDigits: 3 });
    const mfgBy = dataObj.manufacturerName || "DN Solutions Hyderabad Pvt. Ltd.";
    const care = dataObj.customerCareDetails || "8143602769 (dharma.routhu009@gmail.com)";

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
             style="position: fixed; top:0; left:0; width:100%; height:100%; background: rgba(15, 23, 42, 0.4); backdrop-filter: blur(8px); z-index: 10000; display: flex; align-items: center; justify-content: center; padding: 2rem;">
            <div class="modal-card shadow-lg bg-white rounded-3 overflow-hidden d-flex flex-column" style="width: 85%; height: 90%; max-width: 1100px;">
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

function clearReportsWorkspaceDisplays() {
    $("#tbodyProductionDataBreakdown").html('<tr><td colspan="100%" class="text-center text-muted py-4">No records found.</td></tr>');
    $("#tfootProductionDataBreakdown, #pieLegendListContainer, #sliderImagesTrack, #gridPaginationContainer").empty();
    $("#txtKpiTotalPrinted").text("0");
    if (trendChartInstance) trendChartInstance.destroy();
    if (pieChartInstance) pieChartInstance.destroy();
}

/**
 * Comprehensive Excel Export Route Builder
 */
function triggerExcelExportRoute(gridTargetKey, optionalRowParam) {
    const activeProduct = $("#filterProduct").val();
    const activeYear = $("#filterYear").val();
    const activeMonth = $("#filterMonth").val();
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
        `&month=${activeMonth}` +
        `&fromDate=${startDt}` +
        `&toDate=${endDt}`;
        
    if(optionalRowParam) {
        urlParams += `&targetMonthRow=${encodeURIComponent(optionalRowParam)}`;
    }
    
    const targetUrl = getRestBaseUrl() + `/downloadExportExcelReport?${urlParams}`;

    if (typeof $("#reportsLoader").fadeIn === "function") {
        $("#reportsLoader").fadeIn(100);
    }

    $.ajax({
        url: targetUrl,
        type: "GET",
        xhrFields: { responseType: "blob" },
        success: function(blob, status, xhr) {
            let filename = "Synergy_Product_Summary.xlsx";
            const disposition = xhr.getResponseHeader("Content-Disposition");
            if (disposition && disposition.indexOf("attachment") !== -1) {
                const filenameRegex = /filename[^;=\n]*=((['"]).*?\2|[^;\n]*)/;
                const matches = filenameRegex.exec(disposition);
                if (matches != null && matches[1]) {
                    filename = matches[1].replace(/['"]/g, "");
                }
            }

            const downloadUrl = window.URL.createObjectURL(blob);
            const a = document.createElement("a");
            a.href = downloadUrl;
            a.download = filename;
            document.body.appendChild(a);
            a.click();
            window.URL.revokeObjectURL(downloadUrl);
            a.remove();
        },
        error: function(err) {
            console.error("Failed to download Excel report:", err);
            window.location.href = targetUrl;
        },
        complete: function() {
            if (typeof $("#reportsLoader").fadeOut === "function") {
                $("#reportsLoader").fadeOut(100);
            }
        }
    });
}

/**
 * Context-Aware Quick Download Handler (Sends appropriate export type and filter criteria)
 */
function triggerContextAwareDownload(defaultType) {
    let activeProduct = $("#filterProduct").val() || "ALL";
    let selectedLine = $("#filterLine").val();
    let activeLine = (!selectedLine || selectedLine === "ALL") ? "" : selectedLine;
    
    const activeYear = $("#filterYear").val() || "";
    const activeMonth = $("#filterMonth").val() || "";
    const startDt = $("#filterFromDate").val() || "";
    const endDt = $("#filterToDate").val() || "";

    // Strictly align parameters to match user's explicit selection context
    let exportType = defaultType;
    if (exportType === 'COMPLETE') {
        activeProduct = "ALL";
        activeLine = "";
    } else if (exportType === 'PRODUCT_WISE') {
        activeLine = ""; // Clear line parameter so it doesn't skew line-1 discrepancies
    } else if (exportType === 'LINE_WISE') {
        activeProduct = "ALL"; // Clear product parameter so it fetches line-wide aggregate correctly
    }

    let urlParams =
        "type=" + encodeURIComponent(exportType) +
        "&productId=" + encodeURIComponent(activeProduct) +
        "&lineCode=" + encodeURIComponent(activeLine) +
        "&year=" + encodeURIComponent(activeYear) +
        "&month=" + encodeURIComponent(activeMonth) +
        "&fromDate=" + encodeURIComponent(startDt) +
        "&toDate=" + encodeURIComponent(endDt);

    const targetUrl = getRestBaseUrl() + "/downloadFullDataExport?" + urlParams;

    if (typeof $("#reportsLoader").fadeIn === "function") {
        $("#reportsLoader").fadeIn(100);
    }

    $.ajax({
        url: targetUrl,
        type: "GET",
        xhrFields: { responseType: "blob" },
        success: function(blob, status, xhr) {
            let filename = "Synergy_Enterprise_Report.xlsx";

            const disposition = xhr.getResponseHeader("Content-Disposition");
            if (disposition && disposition.indexOf("attachment") !== -1) {
                const filenameRegex = /filename[^;=\n]*=((['"]).*?\2|[^;\n]*)/;
                const matches = filenameRegex.exec(disposition);
                if (matches != null && matches[1]) {
                    filename = matches[1].replace(/['"]/g, "");
                }
            }

            const downloadUrl = window.URL.createObjectURL(blob);
            const a = document.createElement("a");
            a.href = downloadUrl;
            a.download = filename;
            document.body.appendChild(a);
            a.click();
            window.URL.revokeObjectURL(downloadUrl);
            a.remove();
        },
        error: function(err) {
            console.error("Failed to export report:", err);
            window.location.href = targetUrl;
        },
        complete: function() {
            if (typeof $("#reportsLoader").fadeOut === "function") {
                $("#reportsLoader").fadeOut(100);
            }
        }
    });
}
