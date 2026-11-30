// Global Chart Instances for Secondary Dashboard
let productionLineChartInstance = null;
let statusPieChartInstance = null;

$(document).ready(function() {
    getAllYears();
    dashboardForSecondaryPrintedCodes('');
});

$('body').on('change', '#year', function() {
    dashboardForSecondaryPrintedCodes($("#year").val());
});

function dashboardForSecondaryPrintedCodes(year) {
    $.ajax({
        url: "../rest/dashboard/dashboardForSecondaryPrintedCodes",
        type: "GET",
        data: { year: year || '' },
        dataType: "json",
        beforeSend: function() {
            $("#dashboardLoader").fadeIn(150);
        },
        success: function(data) {
            if (!data || data.statusCode !== "200" || !data.response) {
                handleEmptyDashboard();
                return;
            }

            let parsed = data.response;
            if (typeof parsed === 'string') {
                try {
                    parsed = JSON.parse(parsed);
                } catch (e) {
                    console.error("Failed to parse dashboard JSON response:", e);
                }
            }

            const dashboardData = parsed.dashboardData || [];

            if (dashboardData.length === 0) {
                handleEmptyDashboard();
                return;
            }

            // Clear dynamic columns and body
            $("#tableHeader tr th:gt(0)").remove();
            $("#tableBody").empty();

            let chartLabels = [];
            let genArr = [], usedArr = [], printedArr = [], pendingArr = [], unusedArr = [], inactiveArr = [];
            let totalGen = 0, totalUsed = 0, totalPrinted = 0, totalPending = 0, totalUnused = 0, totalInactive = 0;

            const headerFrag = document.createDocumentFragment();

            dashboardData.forEach(function(v) {
                const line = v.line || 'Line ' + (v.id || 'N/A');
                chartLabels.push(line);

                const g = +v.generatedCodes || 0;
                const u = +v.usedCodes || 0;
                const p = +v.printedCodes || 0;
                const pend = +v.pendingPrintCodes || 0;
                const un = +v.unUsedCodes || +v.inActiveCodes || 0;
                const inact = +v.inactiveCodes || 0;

                genArr.push(g);
                usedArr.push(u);
                printedArr.push(p);
                pendingArr.push(pend);
                unusedArr.push(un);
                inactiveArr.push(inact);

                totalGen += g;
                totalUsed += u;
                totalPrinted += p;
                totalPending += pend;
                totalUnused += un;
                totalInactive += inact;

                const th = document.createElement('th');
                th.className = 'text-center';
                th.style.minWidth = '120px';
                th.textContent = line;
                headerFrag.appendChild(th);
            });

            $("#tableHeader tr").append(headerFrag);

            // Update KPI Metric Cards
            $("#totalGenerated").text(totalGen.toLocaleString());
            $("#totalUsed").text(totalUsed.toLocaleString());
            $("#totalPrinted").text(totalPrinted.toLocaleString());
            $("#totalPending").text(totalPending.toLocaleString());
            $("#totalUnusedCodes").text(totalUnused.toLocaleString());
            $("#totalInactive").text(totalInactive.toLocaleString());

            // Build Matrix Table
            const metrics = [
                { label: 'Generated Codes', key: 'generatedCodes' },
                { label: 'Imported Codes', key: 'usedCodes' },
                { label: 'Pending Import', key: 'unUsedCodes', fallbackKey: 'inActiveCodes' },
                { label: 'Printed Codes or Consumed Codes', key: 'printedCodes' },
                { label: 'Unused Imported Codes', key: 'pendingPrintCodes' },
                { label: 'Inactive Codes', key: 'inactiveCodes' }
            ];

            const tbodyFrag = document.createDocumentFragment();
            metrics.forEach(function(m) {
                const tr = document.createElement('tr');
                const th = document.createElement('th');
                th.scope = 'row';
                th.textContent = m.label;
                tr.appendChild(th);

                dashboardData.forEach(function(row) {
                    const td = document.createElement('td');
                    td.className = 'text-center';
                    let val = +row[m.key];
                    if (isNaN(val) && m.fallbackKey) {
                        val = +row[m.fallbackKey] || 0;
                    }
                    td.textContent = (val || 0).toLocaleString();
                    tr.appendChild(td);
                });
                tbodyFrag.appendChild(tr);
            });
            $("#tableBody").append(tbodyFrag);

            // Render Charts
            buildSecondaryLineProductionChart(chartLabels, genArr, usedArr, printedArr);
            buildSecondaryStatusMixPieChart(totalUsed, totalUnused, totalInactive);
        },
        error: function(xhr, status, error) {
            console.error("Error fetching secondary dashboard data:", error);
            handleEmptyDashboard();
        },
        complete: function() {
            $("#dashboardLoader").fadeOut(150);
        }
    });
}

function handleEmptyDashboard() {
    $("#tableHeader tr th:gt(0)").remove();
    $("#tableBody").html('<tr><td colspan="100%" class="text-center text-muted py-4">No secondary code data available for the selected period.</td></tr>');
    $("#totalGenerated, #totalUsed, #totalPrinted, #totalPending, #totalUnusedCodes, #totalInactive").text('0');
    destroyCharts();
}

function getAllYears() {
    $.ajax({
        url: "../rest/dashboard/getAllYears",
        type: "GET",
        dataType: "json",
        success: function(resp) {
            if (!resp || !resp.response) return;
            const selectMenu = $('#year');
            selectMenu.find('option:gt(0)').remove();
            $.each(resp.response, function(i, v) {
                if (v.year) {
                    selectMenu.append('<option value="' + v.year + '">' + v.year + '</option>');
                }
            });
        },
        error: function(xhr, status, error) {
            console.error("Error loading production years:", error);
        }
    });
}

function buildSecondaryLineProductionChart(labels, genData, usedData, printData) {
    if (productionLineChartInstance !== null) {
        productionLineChartInstance.destroy();
    }

    const canvas = document.getElementById('lineProductionChart');
    if (!canvas) return;
    const ctx = canvas.getContext('2d');

    productionLineChartInstance = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: labels,
            datasets: [
                { label: 'Generated', data: genData, backgroundColor: '#094074', borderRadius: 6 },
                { label: 'Imported', data: usedData, backgroundColor: '#3aa935', borderRadius: 6 },
                { label: 'Consumed', data: printData, backgroundColor: '#06b6d4', borderRadius: 6 }
            ]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            animation: labels.length > 10 ? false : { duration: 1000 },
            plugins: {
                legend: { position: 'top', labels: { font: { family: 'Plus Jakarta Sans', weight: '500' } } }
            },
            scales: {
                y: { grid: { color: '#e2e8f0' }, ticks: { font: { family: 'Plus Jakarta Sans' } } },
                x: { grid: { display: false }, ticks: { font: { family: 'Plus Jakarta Sans', weight: '600' } } }
            }
        }
    });
}

function buildSecondaryStatusMixPieChart(used, unused, inactive) {
    if (statusPieChartInstance !== null) {
        statusPieChartInstance.destroy();
    }

    const canvas = document.getElementById('statusMixPieChart');
    if (!canvas) return;
    const ctx = canvas.getContext('2d');

    statusPieChartInstance = new Chart(ctx, {
        type: 'doughnut',
        data: {
            labels: ['Imported Codes', 'Pending Import Count', 'Inactive Codes'],
            datasets: [{
                data: [used, unused, inactive],
                backgroundColor: ['#3aa935', '#f59e0b', '#ef4444'],
                borderWidth: 2,
                hoverOffset: 4
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: { position: 'bottom', labels: { font: { family: 'Plus Jakarta Sans', weight: '500' }, padding: 20 } }
            },
            cutout: '70%'
        }
    });
}

function destroyCharts() {
    if (productionLineChartInstance !== null) {
        productionLineChartInstance.destroy();
        productionLineChartInstance = null;
    }
    if (statusPieChartInstance !== null) {
        statusPieChartInstance.destroy();
        statusPieChartInstance = null;
    }
}
