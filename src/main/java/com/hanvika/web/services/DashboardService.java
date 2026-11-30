package com.hanvika.web.services;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.hibernate.SQLQuery;
import org.hibernate.ScrollMode;
import org.hibernate.ScrollableResults;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.simple.JSONValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hanvika.dto.DashBoardDTO;
import com.hanvika.dto.ResponseDTO;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.utils.ExcelUtils;
import com.hanvika.web.manager.DashBoardManager;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
@Service
public class DashboardService {
	private static final Log LOG = LogFactory.getLog(DashboardService.class);

	@Autowired
	private Properties appConfig;
	@Autowired
	private HibernateDao hibernateDao;
	@Autowired
	private DashBoardManager dashBoardManager;
//	public ResponseDTO dashboardForPrimaryPrintedCodes(ResponseDTO resp, String year) {
//
//		long totalStart = System.currentTimeMillis();
//
//		try {
//
//			List<DashBoardDTO> dashboardData = new ArrayList<>();
//			JSONObject jsonResponse = new JSONObject();
//
//			long dbStart = System.currentTimeMillis();
//
//			if (year == null || year.trim().isEmpty()) {
//				dashboardData = dashBoardManager.getDashboardForPrimaryPrintedCodes();
//			} else {
//				dashboardData = dashBoardManager.getDashboardForPrimaryPrintedCodesByYear(year);
//			}
//
//			long dbEnd = System.currentTimeMillis();
//			LOG.info("Dashboard DB Execution Time : {} ms" + (dbEnd - dbStart));
//
//			long jsonStart = System.currentTimeMillis();
//
//			jsonResponse.put("dashboardData", dashboardData);
//
//			resp.setResponse(jsonResponse.toString());
//			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
//			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
//
//			long jsonEnd = System.currentTimeMillis();
//			LOG.info("JSON Conversion Time : {} ms" + (jsonEnd - jsonStart));
//
//		} catch (Exception e) {
//			LOG.error("Error in dashboardForPrimaryPrintedCodes", e);
//			resp.setMessage("Failed to load dashboard");
//			resp.setStatusCode("500");
//		}
//
//		LOG.info("Total Dashboard API Time : {} ms" + (System.currentTimeMillis() - totalStart));
//
//		return resp;
//	}
	public ResponseDTO dashboardForPrimaryPrintedCodes(ResponseDTO resp, String year) {

	    long totalStart = System.currentTimeMillis();

	    try {
	        org.codehaus.jackson.map.ObjectMapper objectMapper =
	                new org.codehaus.jackson.map.ObjectMapper();

	        long dbStart = System.currentTimeMillis();

	        List<DashBoardDTO> dashboardData = (year == null || year.trim().isEmpty())
	                ? dashBoardManager.getDashboardForPrimaryPrintedCodes(null)
	                : dashBoardManager.getDashboardForPrimaryPrintedCodes(Integer.parseInt(year.trim()));

	        long dbEnd = System.currentTimeMillis();
	        LOG.info("Dashboard DB Execution Time : " + (dbEnd - dbStart) + " ms");

	        long jsonStart = System.currentTimeMillis();

	        Map<String, Object> responseMap = new HashMap<String, Object>();
	        responseMap.put("dashboardData", dashboardData);

	        resp.setResponse(objectMapper.writeValueAsString(responseMap));
	        resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
	        resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));

	        long jsonEnd = System.currentTimeMillis();
	        LOG.info("JSON Conversion Time : " + (jsonEnd - jsonStart) + " ms");

	    } catch (NumberFormatException e) {
	        LOG.error("Invalid year parameter", e);
	        resp.setStatusCode("400");
	        resp.setMessage("Invalid year parameter");

	    } catch (Exception e) {
	        LOG.error("Error in dashboardForPrimaryPrintedCodes", e);
	        resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	        resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	    }

	    LOG.info("Total Dashboard API Time : " + (System.currentTimeMillis() - totalStart) + " ms");

	    return resp;
	}
//	public ResponseDTO dashboardForPrimaryPrintedCodes(ResponseDTO resp, String year) {
//	    try {
//	        long startTime = System.currentTimeMillis();
//	        
//	        List<DashBoardDTO> dashboardData = new ArrayList<>();
//	        JSONObject jsonResponse = new JSONObject();
//
//	        if (year == null || year.trim().isEmpty()) {
//	            dashboardData = dashBoardManager.getDashboardForPrimaryPrintedCodes();
//	        } else {
//	            dashboardData = dashBoardManager.getDashboardForPrimaryPrintedCodesByYear(year);
//	        }
//
//	        jsonResponse.put("dashboardData", dashboardData);
//	        
//	        resp.setResponse(jsonResponse.toString());
//	        resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
//	        resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
//
//	        LOG.info("Dashboard loaded in " + (System.currentTimeMillis() - startTime) + "ms | Records: " + dashboardData.size());
//	    } catch (Exception e) {
//	        LOG.error("Error in dashboardForPrimaryPrintedCodes", e);
//	        resp.setMessage("Failed to load dashboard");
//	        resp.setStatusCode("500");
//	    }
//	    return resp;
//	}
//	
	public ResponseDTO dashboardForSecondaryPrintedCodes(ResponseDTO resp, String year) throws JSONException {
		try {
			List<DashBoardDTO> dashboardData = new ArrayList<>();
			JSONObject jsonResponse = new JSONObject();
			LOG.info("YEAR==" + year);
			if (year.trim().equalsIgnoreCase("") || year.isEmpty()) {
				dashboardData = dashBoardManager.getDashboardForSecondaryPrintedCodes();
			} else {
				dashboardData = dashBoardManager.getDashboardForSecondaryPrintedCodesByYear(year);
			}
			jsonResponse.put("dashboardData", dashboardData);
			LOG.info("Dashboard Data: " + dashboardData);
			resp.setResponse(jsonResponse.toString());
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return resp;
	}

	public ResponseDTO getAllYears(HttpServletRequest request) {

		ResponseDTO resp = new ResponseDTO();

		List<DashBoardDTO> years = dashBoardManager.getAllYears();
		if (years != null) {

			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setResponse(years);
		} else {
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
		}
		return resp;
	}

	public ResponseDTO getDashBoardDetails(ResponseDTO resp) throws JSONException {

		try {

			LOG.info("enter into try block");
			List<DashBoardDTO> plantName = dashBoardManager.getSeedcodesCodesCount();
			List<DashBoardDTO> printedCodes = dashBoardManager.printedCodes();
			JSONObject jsonResponse = new JSONObject();
			jsonResponse.put("plantNames", plantName);
			jsonResponse.put("printedCodes", printedCodes);
			resp.setResponse(jsonResponse.toString());
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return resp;
	}

	public ResponseDTO getDashBoardDetailsByYear(ResponseDTO resp, String year) throws JSONException {

		try {

			List<DashBoardDTO> plantName = new ArrayList<>();
			List<DashBoardDTO> printedCodes = new ArrayList<>();
			if (year.equalsIgnoreCase("") || year.isEmpty()) {
				plantName = dashBoardManager.getSeedcodesCodesCount();
				printedCodes = dashBoardManager.printedCodes();

			} else {
				printedCodes = dashBoardManager.getPrintedCodesCount(year);
				plantName = dashBoardManager.getyearWiseCodesForDashBoard(year);
			}
			JSONObject jsonResponse = new JSONObject();
			jsonResponse.put("printedCodes", printedCodes);
			jsonResponse.put("plantNames", plantName);
			resp.setResponse(jsonResponse.toString());
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));

		} catch (JSONException e) {
			e.printStackTrace();
		}
		return resp;
	}

	public ResponseDTO getoisPrimaryDetailsByYear(HttpServletRequest request) throws JSONException {

		ResponseDTO resp = new ResponseDTO();

		List<DashBoardDTO> generatedCodes = dashBoardManager.getAllOISPrimaryDashboardData();
		if (generatedCodes != null) {
			JSONObject jsonResponse = new JSONObject();
			jsonResponse.put("genratetCodes", generatedCodes);
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			// resp.setResponse(generatedCodes);
			resp.setResponse(JSONValue.parse(jsonResponse.toString()));

			/* resp.setResponse(jsonResponse.toString()); */

		} else {
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
		}
		return resp;
	}

	public ResponseDTO getoisSecondaryDetailsByYear(HttpServletRequest request) throws JSONException {

		ResponseDTO resp = new ResponseDTO();

		List<DashBoardDTO> generatedCodes = dashBoardManager.getAllOISSecondaryDashboardData();
		if (generatedCodes != null) {
			JSONObject jsonResponse = new JSONObject();
			jsonResponse.put("genratetCodes", generatedCodes);
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			// resp.setResponse(generatedCodes);
			resp.setResponse(JSONValue.parse(jsonResponse.toString()));

			/* resp.setResponse(jsonResponse.toString()); */

		} else {
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
		}
		return resp;
	}

	public ResponseDTO getoisPrimaryDetailsByNewYear(ResponseDTO resp, String year) throws JSONException {

		try {
			List<DashBoardDTO> genratetCodes = new ArrayList<>();
			JSONObject jsonResponse = new JSONObject();
			LOG.info("YEAR==" + year);
			if (year.trim().equalsIgnoreCase("") || year.isEmpty()) {
				genratetCodes = dashBoardManager.getAllDashboardData();
				jsonResponse.put("genratetCodes", genratetCodes);

			} else {
				genratetCodes = dashBoardManager.getPrimaryDashboardDataByNewYear(year);
				jsonResponse.put("genratetCodes", genratetCodes);
			}
			resp.setResponse(JSONValue.parse(jsonResponse.toString()));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return resp;
	}

	public ResponseDTO getoisSecondaryDetailsByNewYear(ResponseDTO resp, String year) throws JSONException {

		try {
			List<DashBoardDTO> genratetCodes = new ArrayList<>();
			JSONObject jsonResponse = new JSONObject();
			LOG.info("YEAR==" + year);
			if (year.trim().equalsIgnoreCase("") || year.isEmpty()) {
				genratetCodes = dashBoardManager.getAllDashboardData();
				jsonResponse.put("genratetCodes", genratetCodes);

			} else {
				genratetCodes = dashBoardManager.getSecondaryDashboardDataByNewYear(year);
				jsonResponse.put("genratetCodes", genratetCodes);
			}
			resp.setResponse(JSONValue.parse(jsonResponse.toString()));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
		} catch (JSONException e) {
			e.printStackTrace();
		}
		return resp;
	}

	public ResponseDTO getProductsCatalogList(HttpServletRequest request) {

		ResponseDTO resp = new ResponseDTO();

		List<DashBoardDTO> products = dashBoardManager.getProductsCatalogList();
		if (products != null) {

			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setResponse(products);
		} else {
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
		}
		return resp;
	}

//	public ResponseDTO getProductsCatalogListNew(HttpServletRequest request) {
//
//		ResponseDTO resp = new ResponseDTO();
//
//		JSONObject json = new JSONObject();
//
//		try {
//
//			json.put("products", dashBoardManager.getProductsCatalogList());
//			json.put("lines", dashBoardManager.getLinesCatalogList());
//
//			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
//			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
//			resp.setResponse(json.toString());
//
//		} catch (Exception e) {
//			LOG.error("Error", e);
//			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
//			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
//		}
//
//		return resp;
//	}
	public ResponseDTO getProductsCatalogListNew(HttpServletRequest request) {
        ResponseDTO resp = new ResponseDTO();
        JSONObject json = new JSONObject();
        try {
            Map<String, Object> catalog = dashBoardManager.getProductsAndLinesCatalog();
            json.put("products", catalog.get("products"));
            json.put("lines", catalog.get("lines"));
            resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
            resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
            resp.setResponse(json.toString());
        } catch (Exception e) {
            LOG.error("Error", e);
            resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
            resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
        }
        return resp;
    }
	@SuppressWarnings("unchecked")
	public ResponseDTO getAllProductsSummaryMetrics(String jsonRequestPayload, HttpServletRequest request) {
		ResponseDTO resp = new ResponseDTO();
		org.codehaus.jackson.map.ObjectMapper mapper = new org.codehaus.jackson.map.ObjectMapper();

		try {
			// Parse the incoming cURL JSON raw body data fields mapping
			Map<String, String> payloadMap = mapper.readValue(jsonRequestPayload, Map.class);

			String filterMode = payloadMap.get("filterMode");
			String productId = payloadMap.get("productId");
			String year = payloadMap.get("year");
			String fromDate = payloadMap.get("fromDate");
			String toDate = payloadMap.get("toDate");

			// Request execution sequence from processing manager layer
			Map<String, Object> metricsResult = dashBoardManager.getAllProductsSummaryMetrics(filterMode, productId,
					year, fromDate, toDate);

			if (metricsResult != null && !metricsResult.isEmpty()) {
				// Convert metrics output structure map to string format to comply with your JS
				// engine expectations
				String jsonResponseString = mapper.writeValueAsString(metricsResult);

				resp.setStatusCode("200");
				resp.setMessage("Metrics Summary Records Compiled Successfully.");
				resp.setResponse(jsonResponseString);
			} else {
				resp.setStatusCode("400");
				resp.setMessage("No data metadata matches compiled for current filter settings.");
				resp.setResponse(null);
			}
		} catch (Exception e) {
			LOG.error("Failed to cleanly compile execution map pipeline metrics reports: " + e.getMessage(), e);
			resp.setStatusCode("500");
			resp.setMessage("Server execution exception trace context logic failure error.");
		}

		return resp;
	}

	public ResponseDTO getSingleProductAnalyticsMetrics(String jsonRequestPayload, HttpServletRequest request) {
		ResponseDTO resp = new ResponseDTO();
		org.codehaus.jackson.map.ObjectMapper mapper = new org.codehaus.jackson.map.ObjectMapper();

		try {
			// Parse the incoming string raw JSON payload
			java.util.Map<String, String> payloadMap = mapper.readValue(jsonRequestPayload, java.util.Map.class);

			String filterMode = payloadMap.get("filterMode");
			String productId = payloadMap.get("productId"); // Contains the sub-product combo value string e.g.,
															// "SWEEPSYN 1000.00 ML"
			String year = payloadMap.get("year");
			String fromDate = payloadMap.get("fromDate");
			String toDate = payloadMap.get("toDate");

			// Forward request execution attributes directly to your safe,
			// backtick-protected native query manager
			java.util.Map<String, Object> metricsResult = dashBoardManager.getAllProductsSummaryMetrics(filterMode,
					productId, year, fromDate, toDate);

			if (metricsResult != null && !metricsResult.isEmpty()) {
				// Extract the simple product name prefix out of the combo string to show clean
				// info text labels
				String cleanProductName = productId;
				if (productId.contains(" ")) {
					cleanProductName = productId.substring(0, productId.indexOf(" "));
				}
				metricsResult.put("productName", cleanProductName);
				metricsResult.put("categoryName", "Crop Protection"); // Dynamic context or fallback string label

				// Inject mock or structured slider asset attachments matching the variant pack
				// size selection
				List<Map<String, String>> subProductsGalleryList = new java.util.ArrayList<Map<String, String>>();
				java.util.Map<String, String> variantAssetMap = new java.util.HashMap<String, String>();
				variantAssetMap.put("volumeSkuMeasure", productId.replace(cleanProductName, "").trim());
				variantAssetMap.put("imagePath", "/includes/images/brand-placeholder.png");
				subProductsGalleryList.add(variantAssetMap);
				metricsResult.put("subProductsGallery", subProductsGalleryList);

				// Serialize internal response data structure
				String jsonResponseString = mapper.writeValueAsString(metricsResult);

				resp.setStatusCode("200");
				resp.setMessage("Single Product Analysis compiled successfully.");
				resp.setResponse(jsonResponseString);
			} else {
				resp.setStatusCode("400");
				resp.setMessage("No tracking profiles compiled for single product filter context.");
				resp.setResponse(null);
			}
		} catch (Exception e) {
			LOG.error("Failed to compile single product dashboard metrics: " + e.getMessage(), e);
			resp.setStatusCode("500");
			resp.setMessage("Server execution exception trace logic failure error.");
		}

		return resp;
	}

	@SuppressWarnings("unchecked")
	public ResponseDTO getAllProductsSummaryMetricsNew(String jsonRequestPayload, HttpServletRequest request) {
		LOG.info("Entering into:::getAllProductsSummaryMetricsNew");
		ResponseDTO resp = new ResponseDTO();
		org.codehaus.jackson.map.ObjectMapper mapper = new org.codehaus.jackson.map.ObjectMapper();

		try {
			// Parse the incoming cURL JSON raw body data fields mapping
			Map<String, String> payloadMap = mapper.readValue(jsonRequestPayload, Map.class);

			String filterMode = payloadMap.get("filterMode");
			String productId = payloadMap.get("productId");
			String year = payloadMap.get("year");
			String fromDate = payloadMap.get("fromDate");
			String toDate = payloadMap.get("toDate");
			String lineCode = payloadMap.get("lineCode");
			LOG.info("lineCodeo:::" + lineCode);
			// Request execution sequence from processing manager layer
			Map<String, Object> metricsResult = dashBoardManager.getAllProductsSummaryMetricsNew(filterMode, productId,
					year, fromDate, toDate, lineCode);
			LOG.info("metricsResult:::" + metricsResult.size());
			if (metricsResult != null && !metricsResult.isEmpty()) {
				// Convert metrics output structure map to string format to comply with your JS
				// engine expectations
				String jsonResponseString = mapper.writeValueAsString(metricsResult);

				resp.setStatusCode("200");
				resp.setMessage("Metrics Summary Records Compiled Successfully.");
				resp.setResponse(jsonResponseString);
			} else {
				resp.setStatusCode("400");
				resp.setMessage("No data metadata matches compiled for current filter settings.");
				resp.setResponse(null);
			}
		} catch (Exception e) {
			LOG.error("Failed to cleanly compile execution map pipeline metrics reports: " + e.getMessage(), e);
			resp.setStatusCode("500");
			resp.setMessage("Server execution exception trace context logic failure error.");
		}

		return resp;
	}

	@SuppressWarnings("unchecked")
	public ResponseDTO getAllProductsSummaryMetrics1(String jsonRequestPayload, HttpServletRequest request) {
		ResponseDTO resp = new ResponseDTO();
		org.codehaus.jackson.map.ObjectMapper mapper = new org.codehaus.jackson.map.ObjectMapper();

		try {
			Map<String, String> payloadMap = mapper.readValue(jsonRequestPayload, Map.class);

			String filterMode = payloadMap.get("filterMode");
			String productId = payloadMap.get("productId");
			String lineCode = payloadMap.get("lineCode");
			String year = payloadMap.get("year");
			String month = payloadMap.get("month");
			String fromDate = payloadMap.get("fromDate");
			String toDate = payloadMap.get("toDate");

			// Pass lineCode along with other parameters to manager layer
			Map<String, Object> metricsResult = dashBoardManager.getAllProductsSummaryMetrics1(filterMode, productId,
					lineCode, year, month, fromDate, toDate);

			if (metricsResult != null && !metricsResult.isEmpty()) {
				String jsonResponseString = mapper.writeValueAsString(metricsResult);

				resp.setStatusCode("200");
				resp.setMessage("Metrics Summary Records Compiled Successfully.");
				resp.setResponse(jsonResponseString);
			} else {
				resp.setStatusCode("400");
				resp.setMessage("No data metadata matches compiled for current filter settings.");
				resp.setResponse(null);
			}
		} catch (Exception e) {
			LOG.error("Failed to cleanly compile execution map pipeline metrics reports: " + e.getMessage(), e);
			resp.setStatusCode("500");
			resp.setMessage("Server execution exception trace context logic failure error.");
		}

		return resp;
	}

	@SuppressWarnings("unchecked")
	public void generateAndStreamExcelReport(String targetGrid, String filterMode, String productId, String lineCode,
	        String year, String month, String fromDate, String toDate, String targetMonthRow,
	        HttpServletResponse response) {

	    Workbook workbook = null;
	    OutputStream outStream = null;

	    try {
	        Map<String, Object> reportDataMap = dashBoardManager.getExcelReportData(
	                targetGrid, filterMode, productId, lineCode, year, month, fromDate, toDate, targetMonthRow);
	        
	        workbook = new XSSFWorkbook();

	        switch (targetGrid) {
	            case "ALL_PRODUCTS_SUMMARY":
	                generateAllProductsSummaryExcel(workbook, reportDataMap);
	                break;

	            case "SINGLE_PRODUCT_SUMMARY":
	                generateSingleProductSummaryExcel(workbook, reportDataMap);
	                break;

	            case "ALL_MONTHS_GRID":
	                generateAllMonthsGridExcel(workbook, reportDataMap);
	                break;

	            case "COMPLETE_MONTH_WISE_PRODUCT":
	                generateCompleteMonthWiseProductExcel(workbook, reportDataMap);
	                break;

	            case "MONTH_ROW":
	                // Dedicated separate method for row-wise single month export
	                generateMonthRowExcel(workbook, reportDataMap, targetMonthRow);
	                break;

	            default:
	                throw new RuntimeException("Invalid Report Type : " + targetGrid);
	        }

	        response.reset();
	        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

	        String fileName = targetGrid + "_" + (targetMonthRow != null && !targetMonthRow.isEmpty() ? targetMonthRow + "_" : "") + System.currentTimeMillis() + ".xlsx";
	        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

	        outStream = response.getOutputStream();
	        workbook.write(outStream);
	        outStream.flush();

	    } catch (Exception e) {
	        LOG.error("Error while generating Excel Report", e);

	        try {
	            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
	                    "Unable to generate Excel report.");
	        } catch (Exception ex) {
	            LOG.error("Unable to send error response.", ex);
	        }

	    } finally {
	        try {
	            if (outStream != null) outStream.close();
	            if (workbook instanceof java.io.Closeable) ((java.io.Closeable) workbook).close();
	        } catch (Exception ex) {
	            LOG.error("Error while closing workbook/output stream.", ex);
	        }
	    }
	}
	@SuppressWarnings("unchecked")
	public void generateAllProductsSummaryExcel(Workbook workbook, Map<String, Object> reportDataMap) {
		 LOG.info("Entering into generateAllProductsSummaryExcel::::");
		Sheet sheet = workbook.createSheet("Primary Production Summary");
	    sheet.setFitToPage(true);

	    List<Map<String, Object>> rows = (List<Map<String, Object>>) reportDataMap.get("reportRows");
	    if (rows == null) rows = new ArrayList<>();
	    
	    // Strict backend filtering for row-wise target month clicks (e.g., March)
	    String targetGrid = (String) reportDataMap.get("targetGrid");
	    String targetMonthRow = (String) reportDataMap.get("targetMonthRow");
	    
	    if ("MONTH_ROW".equals(targetGrid) && targetMonthRow != null && !targetMonthRow.trim().isEmpty()) {
	        List<Map<String, Object>> filteredRows = new ArrayList<>();
	        for (Map<String, Object> r : rows) {
	            String monthName = r.get("monthName") != null ? String.valueOf(r.get("monthName")).trim() : "";
	            String timeDimLabel = r.get("timeDimensionLabel") != null ? String.valueOf(r.get("timeDimensionLabel")).trim() : "";
	            
	            // Match exactly against the selected row label (ignoring case)
	            if (monthName.equalsIgnoreCase(targetMonthRow) || timeDimLabel.equalsIgnoreCase(targetMonthRow)) {
	                filteredRows.add(r);
	            }
	        }
	        rows = filteredRows;
	    }

	    String fromDate = (String) reportDataMap.get("fromDate");
	    String toDate = (String) reportDataMap.get("toDate");
	    String dateRange = (fromDate != null && toDate != null) ? (fromDate + " to " + toDate) : "All Time";

	    // Styles Setup
	    CellStyle centerDataStyle = workbook.createCellStyle();
	    centerDataStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    centerDataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
	    centerDataStyle.setBorderBottom(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderTop(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderRight(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderLeft(CellStyle.BORDER_THIN);
	    
	    Font dataFont = workbook.createFont();
	    dataFont.setFontName("Calibri");
	    dataFont.setFontHeightInPoints((short) 10);
	    centerDataStyle.setFont(dataFont);

	    CellStyle leftDataStyle = workbook.createCellStyle();
	    leftDataStyle.setAlignment(CellStyle.ALIGN_LEFT);
	    leftDataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
	    leftDataStyle.setBorderBottom(CellStyle.BORDER_THIN);
	    leftDataStyle.setBorderTop(CellStyle.BORDER_THIN);
	    leftDataStyle.setBorderRight(CellStyle.BORDER_THIN);
	    leftDataStyle.setBorderLeft(CellStyle.BORDER_THIN);
	    leftDataStyle.setFont(dataFont);

	    CellStyle centerHeaderStyle = workbook.createCellStyle();
	    centerHeaderStyle.cloneStyleFrom(ExcelUtils.getCellStyle(workbook, true, 10));
	    centerHeaderStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    centerHeaderStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

	    CellStyle centerFooterStyle = workbook.createCellStyle();
	    centerFooterStyle.cloneStyleFrom(ExcelUtils.getCellStyle(workbook, true, 10));
	    centerFooterStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    centerFooterStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

	    // 1. Title Banner Row (Row 0)
	    Row titleRow = sheet.createRow(0);
	    ExcelUtils.mergeCells(workbook, sheet, titleRow, 0, "A1:H1",  
	            "DN Solutions Hyderabad Pvt Ltd - Product Wise Printed QR Codes", true);

	    // 2. Sub-Header / Date Range Row (Row 1)
	    Row dateRow = sheet.createRow(1);
	    ExcelUtils.mergeCells(workbook, sheet, dateRow, 0, "A2:H2", dateRange, true);

	    // 3. Section Banner Row (Row 2)
	    Row sectionRow = sheet.createRow(2);
	    ExcelUtils.mergeCells(workbook, sheet, sectionRow, 0, "A3:H3", "PRIMARY PRINTING", true);

	    // 4. Table Column Headers (Row 3) - 8 Columns Total
	    String[] headers = {
	        "PRODUCT_NAME", "PRODUCT_SUB_NAME(SKU)", "PRINTED_QR_CODE_COUNT_ALL_PLANT", 
	        "LINE_CODE", "MONTH", "YEAR", "TOTAL_VOLUME_ML(In Liters)", "TOTAL_VOLUME_GMS(In KGs)"
	    };
	    
	    Row headerRow = sheet.createRow(3);
	    headerRow.setHeightInPoints(24);
	    for (int i = 0; i < headers.length; i++) {
	        Cell cell = headerRow.createCell(i);
	        cell.setCellValue(headers[i]);
	        cell.setCellStyle(centerHeaderStyle);
	    }

	    // 5. Populate Data Rows starting from index 4 (Excel Row 5)
	    int startRow = 5; 
	    int rowIdx = 4;
	    for (Map<String, Object> data : rows) {
	        Row dataRow = sheet.createRow(rowIdx++);
	        
	        Cell c0 = dataRow.createCell(0);
	        c0.setCellValue(data.get("productName") != null ? String.valueOf(data.get("productName")) : "");
	        c0.setCellStyle(leftDataStyle);

	        Cell c1 = dataRow.createCell(1);
	        c1.setCellValue(data.get("subProductName") != null ? String.valueOf(data.get("subProductName")) : "");
	        c1.setCellStyle(leftDataStyle);
	        
	        long count = data.get("totalPrintedCount") != null ? ((Number) data.get("totalPrintedCount")).longValue() : 0L;
	        
	        Cell c2 = dataRow.createCell(2);
	        c2.setCellValue(count);
	        c2.setCellStyle(centerDataStyle);

	        Cell c3 = dataRow.createCell(3);
	        c3.setCellValue(data.get("lineCode") != null ? String.valueOf(data.get("lineCode")) : "");
	        c3.setCellStyle(centerDataStyle);

	        Cell c4 = dataRow.createCell(4);
	        c4.setCellValue(data.get("monthName") != null ? String.valueOf(data.get("monthName")) : "");
	        c4.setCellStyle(centerDataStyle);

	        Cell c5 = dataRow.createCell(5);
	        c5.setCellValue(data.get("codeYear") != null ? String.valueOf(data.get("codeYear")) : "");
	        c5.setCellStyle(centerDataStyle);

	        double packSize = data.get("packSize") != null ? ((Number) data.get("packSize")).doubleValue() : 0.0;
	        String packUnit = data.get("packUnit") != null ? String.valueOf(data.get("packUnit")).toUpperCase().trim() : "";

	        Cell mlVolumeCell = dataRow.createCell(6);
	        mlVolumeCell.setCellStyle(centerDataStyle);
	        
	        Cell gmsVolumeCell = dataRow.createCell(7);
	        gmsVolumeCell.setCellStyle(centerDataStyle);

	        boolean isLitersOrMl = packUnit.contains("ML") || packUnit.equals("L") || packUnit.contains("LT") || packUnit.contains("LTR") || packUnit.contains("LIT");

	        if (isLitersOrMl) {
	            if (packUnit.equals("L") || packUnit.contains("LT") || packUnit.contains("LTR") || packUnit.contains("LIT")) {
	                mlVolumeCell.setCellFormula("C" + rowIdx + " * " + packSize);
	            } else {
	                mlVolumeCell.setCellFormula("(C" + rowIdx + " * " + packSize + ") / 1000");
	            }
	            gmsVolumeCell.setCellValue("-");
	        } else {
	            if (packUnit.contains("KG")) {
	                gmsVolumeCell.setCellFormula("C" + rowIdx + " * " + packSize);
	            } else {
	                gmsVolumeCell.setCellFormula("(C" + rowIdx + " * " + packSize + ") / 1000");
	            }
	            mlVolumeCell.setCellValue("-");
	        }
	    }

	    int endRow = rowIdx; 

	    // 6. Main Table Footer Row
	    Row footerRow = sheet.createRow(rowIdx++);
	    for (int i = 0; i < 8; i++) {
	        Cell emptyCell = footerRow.createCell(i);
	        emptyCell.setCellStyle(centerFooterStyle);
	    }

	    footerRow.getCell(0).setCellFormula("\"TOTAL DISTINCT PRODUCTS = \" & SUMPRODUCT((A" + startRow + ":A" + endRow + "<>\"\")/COUNTIF(A" + startRow + ":A" + endRow + ",A" + startRow + ":A" + endRow + "))");
	    footerRow.getCell(1).setCellFormula("\"TOTAL SKUS = \" & COUNTA(B" + startRow + ":B" + endRow + ")");
	    footerRow.getCell(2).setCellFormula("\"TOTAL PRINTED QR CODES = \" & SUM(C" + startRow + ":C" + endRow + ")");
	    
	    footerRow.getCell(3).setCellValue("All Lines Active");
	    footerRow.getCell(4).setCellValue(targetMonthRow != null && !targetMonthRow.isEmpty() ? targetMonthRow : "All Months");
	    footerRow.getCell(5).setCellValue("All Years");
	    
	    footerRow.getCell(6).setCellFormula("SUM(G" + startRow + ":G" + endRow + ") & \" L\"");
	    footerRow.getCell(7).setCellFormula("SUM(H" + startRow + ":H" + endRow + ") & \" KG\"");

	    rowIdx++;

	    // 7. SUMMARY SECTION BLOCKS
	    Row summaryHeaderRow = sheet.createRow(rowIdx++);
	    ExcelUtils.mergeCells(workbook, sheet, summaryHeaderRow, 0, "A" + rowIdx + ":B" + rowIdx, "SUMMARY", true);
	    summaryHeaderRow.getCell(0).setCellStyle(centerFooterStyle);
	    summaryHeaderRow.getCell(1).setCellStyle(centerFooterStyle);

	    Row sumRow1 = sheet.createRow(rowIdx++);
	    Cell s1c0 = sumRow1.createCell(0);
	    s1c0.setCellValue("Distinct Products");
	    s1c0.setCellStyle(leftDataStyle);
	    Cell s1c1 = sumRow1.createCell(1);
	    s1c1.setCellFormula("SUMPRODUCT(1/COUNTIF(A" + startRow + ":A" + endRow + ", A" + startRow + ":A" + endRow + "))");
	    s1c1.setCellStyle(centerDataStyle);

	    Row sumRow2 = sheet.createRow(rowIdx++);
	    Cell s2c0 = sumRow2.createCell(0);
	    s2c0.setCellValue("Total Printed QR Codes");
	    s2c0.setCellStyle(leftDataStyle);
	    Cell s2c1 = sumRow2.createCell(1);
	    s2c1.setCellFormula("SUM(C" + startRow + ":C" + endRow + ")");
	    s2c1.setCellStyle(centerDataStyle);

	    Row sumRow3 = sheet.createRow(rowIdx++);
	    Cell s3c0 = sumRow3.createCell(0);
	    s3c0.setCellValue("Total Liquid Volume (All Products)");
	    s3c0.setCellStyle(leftDataStyle);
	    Cell s3c1 = sumRow3.createCell(1);
	    s3c1.setCellFormula("SUM(G" + startRow + ":G" + endRow + ") & \" L\"");
	    s3c1.setCellStyle(centerDataStyle);

	    Row sumRow4 = sheet.createRow(rowIdx++);
	    Cell s4c0 = sumRow4.createCell(0);
	    s4c0.setCellValue("Total Weight (All Products)");
	    s4c0.setCellStyle(leftDataStyle);
	    Cell s4c1 = sumRow4.createCell(1);
	    s4c1.setCellFormula("SUM(H" + startRow + ":H" + endRow + ") & \" KG\"");
	    s4c1.setCellStyle(centerDataStyle);
	}

	public void generateSingleProductSummaryExcel(Workbook workbook, Map<String, Object> reportDataMap) {
	    generateAllProductsSummaryExcel(workbook, reportDataMap);
	}

	public void generateAllMonthsGridExcel(Workbook workbook, Map<String, Object> reportDataMap) {
	    generateAllProductsSummaryExcel(workbook, reportDataMap);
	}

	public void generateCompleteMonthWiseProductExcel(Workbook workbook, Map<String, Object> reportDataMap) {
	    generateAllProductsSummaryExcel(workbook, reportDataMap);
	}
	@SuppressWarnings("unchecked")
	public void generateMonthRowExcel(Workbook workbook, Map<String, Object> reportDataMap, String targetMonthRow) {
	    LOG.info("Entering into generateMonthRowExcel method::::"+"   Target Month =  "+ targetMonthRow);
	    
	    Sheet sheet = workbook.createSheet("Production - " + (targetMonthRow != null && !targetMonthRow.isEmpty() ? targetMonthRow : "Month"));
	    sheet.setFitToPage(true);

	    List<Map<String, Object>> allRows = (List<Map<String, Object>>) reportDataMap.get("reportRows");
	    if (allRows == null) allRows = new ArrayList<>();
	    
	    List<Map<String, Object>> filteredRows = new ArrayList<>();
	    for (Map<String, Object> r : allRows) {
	        String monthName = r.get("monthName") != null ? String.valueOf(r.get("monthName")).trim() : "";
	        String timeDimLabel = r.get("timeDimensionLabel") != null ? String.valueOf(r.get("timeDimensionLabel")).trim() : "";
	        
	        boolean isMatch = false;
	        if (targetMonthRow != null && !targetMonthRow.trim().isEmpty()) {
	            String target = targetMonthRow.trim();
	            int subLen = Math.min(target.length(), 3);
	            
	            if (monthName.equalsIgnoreCase(target) || timeDimLabel.equalsIgnoreCase(target) ||
	                (!monthName.isEmpty() && monthName.toLowerCase().startsWith(target.toLowerCase().substring(0, subLen))) ||
	                (!timeDimLabel.isEmpty() && timeDimLabel.toLowerCase().startsWith(target.toLowerCase().substring(0, subLen)))) {
	                isMatch = true;
	            }
	        }
	        
	        if (isMatch) {
	            filteredRows.add(r);
	        }
	    }
	    
	    if (filteredRows.isEmpty() && targetMonthRow != null && !targetMonthRow.trim().isEmpty()) {
	        LOG.warn("Strict match for month '{}' found 0 rows. Using all available rows as fallback."+ targetMonthRow);
	        filteredRows = allRows; 
	    }

	    String dateRange = targetMonthRow != null && !targetMonthRow.isEmpty() ? "Target Month: " + targetMonthRow : "Selected Period";

	    // Styles Setup
	    CellStyle centerDataStyle = workbook.createCellStyle();
	    centerDataStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    centerDataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
	    centerDataStyle.setBorderBottom(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderTop(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderRight(CellStyle.BORDER_THIN);
	    centerDataStyle.setBorderLeft(CellStyle.BORDER_THIN);
	    
	    Font dataFont = workbook.createFont();
	    dataFont.setFontName("Calibri");
	    dataFont.setFontHeightInPoints((short) 10);
	    centerDataStyle.setFont(dataFont);

	    CellStyle leftDataStyle = workbook.createCellStyle();
	    leftDataStyle.setAlignment(CellStyle.ALIGN_LEFT);
	    leftDataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
	    leftDataStyle.setBorderBottom(CellStyle.BORDER_THIN);
	    leftDataStyle.setBorderTop(CellStyle.BORDER_THIN);
	    leftDataStyle.setBorderRight(CellStyle.BORDER_THIN);
	    leftDataStyle.setBorderLeft(CellStyle.BORDER_THIN);
	    leftDataStyle.setFont(dataFont);

	    CellStyle centerHeaderStyle = workbook.createCellStyle();
	    centerHeaderStyle.cloneStyleFrom(ExcelUtils.getCellStyle(workbook, true, 10));
	    centerHeaderStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    centerHeaderStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

	    CellStyle centerFooterStyle = workbook.createCellStyle();
	    centerFooterStyle.cloneStyleFrom(ExcelUtils.getCellStyle(workbook, true, 10));
	    centerFooterStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    centerFooterStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

	    // 1. Title Banner Row
	    Row titleRow = sheet.createRow(0);
	    ExcelUtils.mergeCells(workbook, sheet, titleRow, 0, "A1:H1",  
	            "DN Solutions Hyderabad Pvt Ltd - Product Wise Printed QR Codes (" + (targetMonthRow != null ? targetMonthRow : "") + ")", true);

	    // 2. Sub-Header / Date Range Row
	    Row dateRow = sheet.createRow(1);
	    ExcelUtils.mergeCells(workbook, sheet, dateRow, 0, "A2:H2", dateRange, true);

	    // 3. Section Banner Row
	    Row sectionRow = sheet.createRow(2);
	    ExcelUtils.mergeCells(workbook, sheet, sectionRow, 0, "A3:H3", "PRIMARY PRINTING - " + (targetMonthRow != null ? targetMonthRow.toUpperCase() : "MONTHLY EXPORT"), true);

	    // 4. Table Column Headers
	    String[] headers = {
	        "PRODUCT_NAME", "PRODUCT_SUB_NAME(SKU)", "PRINTED_QR_CODE_COUNT_ALL_PLANT", 
	        "LINE_CODE", "MONTH", "YEAR", "TOTAL_VOLUME_ML(In Liters)", "TOTAL_VOLUME_GMS(In KGs)"
	    };
	    
	    Row headerRow = sheet.createRow(3);
	    headerRow.setHeightInPoints(24);
	    for (int i = 0; i < headers.length; i++) {
	        Cell cell = headerRow.createCell(i);
	        cell.setCellValue(headers[i]);
	        cell.setCellStyle(centerHeaderStyle);
	    }

	    // 5. Populate Filtered Data Rows
	    int startRow = 5; 
	    int rowIdx = 4;
	    for (Map<String, Object> data : filteredRows) {
	        Row dataRow = sheet.createRow(rowIdx++);
	        
	        Cell c0 = dataRow.createCell(0);
	        c0.setCellValue(data.get("productName") != null ? String.valueOf(data.get("productName")) : "");
	        c0.setCellStyle(leftDataStyle);

	        Cell c1 = dataRow.createCell(1);
	        c1.setCellValue(data.get("subProductName") != null ? String.valueOf(data.get("subProductName")) : "");
	        c1.setCellStyle(leftDataStyle);
	        
	        long count = data.get("totalPrintedCount") != null ? ((Number) data.get("totalPrintedCount")).longValue() : 0L;
	        
	        Cell c2 = dataRow.createCell(2);
	        c2.setCellValue(count);
	        c2.setCellStyle(centerDataStyle);

	        Cell c3 = dataRow.createCell(3);
	        c3.setCellValue(data.get("lineCode") != null ? String.valueOf(data.get("lineCode")) : "");
	        c3.setCellStyle(centerDataStyle);

	        Cell c4 = dataRow.createCell(4);
	        c4.setCellValue(data.get("monthName") != null ? String.valueOf(data.get("monthName")) : (targetMonthRow != null ? targetMonthRow : ""));
	        c4.setCellStyle(centerDataStyle);

	        Cell c5 = dataRow.createCell(5);
	        c5.setCellValue(data.get("codeYear") != null ? String.valueOf(data.get("codeYear")) : "");
	        c5.setCellStyle(centerDataStyle);

	        double packSize = data.get("packSize") != null ? ((Number) data.get("packSize")).doubleValue() : 0.0;
	        String packUnit = data.get("packUnit") != null ? String.valueOf(data.get("packUnit")).toUpperCase().trim() : "";

	        Cell mlVolumeCell = dataRow.createCell(6);
	        mlVolumeCell.setCellStyle(centerDataStyle);
	        
	        Cell gmsVolumeCell = dataRow.createCell(7);
	        gmsVolumeCell.setCellStyle(centerDataStyle);

	        boolean isLitersOrMl = packUnit.contains("ML") || packUnit.equals("L") || packUnit.contains("LT") || packUnit.contains("LTR") || packUnit.contains("LIT");

	        if (isLitersOrMl) {
	            if (packUnit.equals("L") || packUnit.contains("LT") || packUnit.contains("LTR") || packUnit.contains("LIT")) {
	                mlVolumeCell.setCellFormula("C" + rowIdx + " * " + packSize);
	            } else {
	                mlVolumeCell.setCellFormula("(C" + rowIdx + " * " + packSize + ") / 1000");
	            }
	            gmsVolumeCell.setCellValue("-");
	        } else {
	            if (packUnit.contains("KG")) {
	                gmsVolumeCell.setCellFormula("C" + rowIdx + " * " + packSize);
	            } else {
	                gmsVolumeCell.setCellFormula("(C" + rowIdx + " * " + packSize + ") / 1000");
	            }
	            mlVolumeCell.setCellValue("-");
	        }
	    }

	    int endRow = rowIdx; 

	    // 6. Main Table Footer Row
	    Row footerRow = sheet.createRow(rowIdx++);
	    for (int i = 0; i < 8; i++) {
	        Cell emptyCell = footerRow.createCell(i);
	        emptyCell.setCellStyle(centerFooterStyle);
	    }

	    footerRow.getCell(0).setCellFormula("\"TOTAL DISTINCT PRODUCTS = \" & SUMPRODUCT((A" + startRow + ":A" + endRow + "<>\"\")/COUNTIF(A" + startRow + ":A" + endRow + ",A" + startRow + ":A" + endRow + "))");
	    footerRow.getCell(1).setCellFormula("\"TOTAL SKUS = \" & COUNTA(B" + startRow + ":B" + endRow + ")");
	    footerRow.getCell(2).setCellFormula("\"TOTAL PRINTED QR CODES = \" & SUM(C" + startRow + ":C" + endRow + ")");
	    
	    footerRow.getCell(3).setCellValue("All Lines Active");
	    footerRow.getCell(4).setCellValue(targetMonthRow != null ? targetMonthRow : "Selected Month");
	    footerRow.getCell(5).setCellValue("All Years");
	    
	    footerRow.getCell(6).setCellFormula("SUM(G" + startRow + ":G" + endRow + ") & \" L\"");
	    footerRow.getCell(7).setCellFormula("SUM(H" + startRow + ":H" + endRow + ") & \" KG\"");

	    rowIdx++; // Blank spacing row

	    // 7. SUMMARY SECTION BLOCKS (Added back to fix the missing summary block in your screenshot)
	    Row summaryHeaderRow = sheet.createRow(rowIdx++);
	    ExcelUtils.mergeCells(workbook, sheet, summaryHeaderRow, 0, "A" + rowIdx + ":B" + rowIdx, "SUMMARY", true);
	    summaryHeaderRow.getCell(0).setCellStyle(centerFooterStyle);
	    summaryHeaderRow.getCell(1).setCellStyle(centerFooterStyle);

	    // Distinct Products Row
	    Row sumRow1 = sheet.createRow(rowIdx++);
	    Cell s1c0 = sumRow1.createCell(0);
	    s1c0.setCellValue("Distinct Products");
	    s1c0.setCellStyle(leftDataStyle);
	    Cell s1c1 = sumRow1.createCell(1);
	    s1c1.setCellFormula("SUMPRODUCT(1/COUNTIF(A" + startRow + ":A" + endRow + ", A" + startRow + ":A" + endRow + "))");
	    s1c1.setCellStyle(centerDataStyle);

	    // Total Printed QR Codes Row
	    Row sumRow2 = sheet.createRow(rowIdx++);
	    Cell s2c0 = sumRow2.createCell(0);
	    s2c0.setCellValue("Total Printed QR Codes");
	    s2c0.setCellStyle(leftDataStyle);
	    Cell s2c1 = sumRow2.createCell(1);
	    s2c1.setCellFormula("SUM(C" + startRow + ":C" + endRow + ")");
	    s2c1.setCellStyle(centerDataStyle);

	    // Total Liquid Volume Row
	    Row sumRow3 = sheet.createRow(rowIdx++);
	    Cell s3c0 = sumRow3.createCell(0);
	    s3c0.setCellValue("Total Liquid Volume (All Products)");
	    s3c0.setCellStyle(leftDataStyle);
	    Cell s3c1 = sumRow3.createCell(1);
	    s3c1.setCellFormula("SUM(G" + startRow + ":G" + endRow + ") & \" L\"");
	    s3c1.setCellStyle(centerDataStyle);

	    // Total Weight Row
	    Row sumRow4 = sheet.createRow(rowIdx++);
	    Cell s4c0 = sumRow4.createCell(0);
	    s4c0.setCellValue("Total Weight (All Products)");
	    s4c0.setCellStyle(leftDataStyle);
	    Cell s4c1 = sumRow4.createCell(1);
	    s4c1.setCellFormula("SUM(H" + startRow + ":H" + endRow + ") & \" KG\"");
	    s4c1.setCellStyle(centerDataStyle);
	}
	
	// quick downloads
//	public void exportLargeDataStreaming(String productId, String lineCode, String fromDate, String toDate, HttpServletResponse response) throws Exception {
//	    
//	    SXSSFWorkbook workbook = new SXSSFWorkbook(100); // 100 rows kept in memory, rest flushed to disk
//	    workbook.setCompressTempFiles(true);
//	    
//	    // Styling definitions (created once to save memory)
//	    Font headerFont = workbook.createFont();
//	    headerFont.setFontName("Calibri");
//	    headerFont.setFontHeightInPoints((short) 10);
//	    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
//
//	    Font dataFont = workbook.createFont();
//	    dataFont.setFontName("Calibri");
//	    dataFont.setFontHeightInPoints((short) 10);
//
//	    CellStyle centerHeaderStyle = workbook.createCellStyle();
//	    centerHeaderStyle.setFont(headerFont);
//	    centerHeaderStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
//	    centerHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
//	    centerHeaderStyle.setAlignment(CellStyle.ALIGN_CENTER);
//	    centerHeaderStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
//	    centerHeaderStyle.setBorderBottom(CellStyle.BORDER_THIN);
//	    centerHeaderStyle.setBorderTop(CellStyle.BORDER_THIN);
//	    centerHeaderStyle.setBorderRight(CellStyle.BORDER_THIN);
//	    centerHeaderStyle.setBorderLeft(CellStyle.BORDER_THIN);
//
//	    CellStyle centerDataStyle = workbook.createCellStyle();
//	    centerDataStyle.setFont(dataFont);
//	    centerDataStyle.setAlignment(CellStyle.ALIGN_CENTER);
//	    centerDataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
//	    centerDataStyle.setBorderBottom(CellStyle.BORDER_THIN);
//	    centerDataStyle.setBorderTop(CellStyle.BORDER_THIN);
//	    centerDataStyle.setBorderRight(CellStyle.BORDER_THIN);
//	    centerDataStyle.setBorderLeft(CellStyle.BORDER_THIN);
//
//	    String[] headers = {
//	        "ID", "COMPANY_NAME", "PLANT_CODE", "LINE_CODE", "PACK_SIZE", "PACK_UNIT", 
//	        "BATCH_NUMBER", "MANUFACTURE_DATE", "EXPIRY_DATE", "MRP", "UNIT_PRICE", 
//	        "UID_CODE", "URL", "STATUS", "SERIAL_NUMBER", "PRINTED_CODE_SYNC_ON", 
//	        "PRINTED_ON", "LINE_NAME", "USED", "USED_DATE", "YEAR_OF_USAGE", "UID_BY", 
//	        "USE_SHORT_URL", "SHORT_URL", "PRODUCTION_PLAN_ID", "USER_ID", "NO_OF_PACKETS", "DATE_OF_TEST"
//	    };
//
//	    // Database Streaming Query Setup
//	    StringBuilder sql = new StringBuilder(
//	        "SELECT id, company_name, plant_code, line_code, " +
//	        "pack_size, pack_unit, batch_number, manufacture_date, " +
//	        "expiry_date, mrp, unit_price, uid_code, url, " +
//	        "status, serial_number, printed_code_sync_on, " +
//	        "printed_on, line_name, used, " +
//	        "used_date, year_of_usage, uid_by, use_short_url, " +
//	        "short_url, production_plan_id, user_id, " +
//	        "no_of_packets, date_of_test " +
//	        "FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE 1=1 "
//	    );
//	    
//	    boolean hasProduct = (productId != null && !"ALL".equals(productId) && !productId.isEmpty());
//	    boolean hasLine = (lineCode != null && !"ALL".equals(lineCode) && !lineCode.isEmpty());
//	    boolean hasDates = (fromDate != null && !fromDate.isEmpty() && toDate != null && !toDate.isEmpty());
//
//	    if (hasProduct) sql.append(" AND product_name = :pId ");
//	    if (hasLine) sql.append(" AND line_code = :lCode ");
//	    if (hasDates) sql.append(" AND STR_TO_DATE(printed_on, '%Y-%m-%d') BETWEEN STR_TO_DATE(:fromDate, '%Y-%m-%d') AND STR_TO_DATE(:toDate, '%Y-%m-%d') ");
//
//	    org.hibernate.Session session = hibernateDao.getCurrentSession();
//	    SQLQuery query = session.createSQLQuery(sql.toString());
//	    query.setFetchSize(10000);
//	    query.setReadOnly(true);
//
//	    if (hasProduct) query.setParameter("pId", productId);
//	    if (hasLine) query.setParameter("lCode", lineCode);
//	    if (hasDates) {
//	        query.setParameter("fromDate", fromDate);
//	        query.setParameter("toDate", toDate);
//	    }
//
//	    int sheetIndex = 1;
//	    int rowIdx = 0;
//	    int maxRowsPerSheet = 400000; // Split every 4 Lakhs records
//
//	    Sheet sheet = workbook.createSheet("Export_Part_" + sheetIndex);
//	    
//	    // Create initial header row
//	    Row headerRow = sheet.createRow(rowIdx++);
//	    headerRow.setHeightInPoints(24);
//	    for (int i = 0; i < headers.length; i++) {
//	        Cell cell = headerRow.createCell(i);
//	        cell.setCellValue(headers[i]);
//	        cell.setCellStyle(centerHeaderStyle);
//	    }
//
//	    ScrollableResults results = query.scroll(ScrollMode.FORWARD_ONLY);
//	    try {
//	        while (results.next()) {
//	            // If current sheet hits 400,000 rows, create a new sheet to continue safely
//	            if (rowIdx >= maxRowsPerSheet) {
//	                sheetIndex++;
//	                rowIdx = 0;
//	                sheet = workbook.createSheet("Export_Part_" + sheetIndex);
//	                
//	                // Re-create header row on the new sheet
//	                headerRow = sheet.createRow(rowIdx++);
//	                headerRow.setHeightInPoints(24);
//	                for (int i = 0; i < headers.length; i++) {
//	                    Cell cell = headerRow.createCell(i);
//	                    cell.setCellValue(headers[i]);
//	                    cell.setCellStyle(centerHeaderStyle);
//	                }
//	            }
//
//	            Object[] rowValues = results.get();
//	            Row dataRow = sheet.createRow(rowIdx++);
//
//	            for (int i = 0; i < rowValues.length; i++) {
//	                Cell cell = dataRow.createCell(i);
//	                Object val = rowValues[i];
//	                
//	                if (val != null) {
//	                    if (val instanceof Number) {
//	                        cell.setCellValue(((Number) val).doubleValue());
//	                    } else {
//	                        cell.setCellValue(String.valueOf(val));
//	                    }
//	                } else {
//	                    cell.setCellValue("");
//	                }
//	                cell.setCellStyle(centerDataStyle);
//	            }
//	        }
//	    } finally {
//	        results.close();
//	    }
//
//	    // Write output stream back to client browser
//	    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//	    response.setHeader("Content-Disposition", "attachment; filename=Synergy_Production_MultiSheet_Export.xlsx");
//	    
//	    workbook.write(response.getOutputStream());
//	    workbook.dispose();
//	}
	
	public void exportLargeDataStreaming(String productId, String lineCode, String fromDate, String toDate, HttpServletResponse response) {
        try {
            dashBoardManager.exportLargeDataStreaming(productId, lineCode, fromDate, toDate, response);
        } catch (Exception e) {
            LOG.error("Error executing large data streaming export in DashboardService: " + e.getMessage(), e);
            throw new RuntimeException("Failed to generate excel export report.", e);
        }
    }
//	public void exportLargeDataToExcel(String productId, String lineCode, String fromDate, String toDate, HttpServletResponse response) throws Exception {
//	    List<Map<String, Object>> rows = dashBoardManager.getAllProductionDataForExport(productId, lineCode, fromDate, toDate);
//	    if (rows == null) rows = new ArrayList<>();
//
//	    SXSSFWorkbook workbook = new SXSSFWorkbook(100);
//	    workbook.setCompressTempFiles(true);
//	    
//	    Sheet sheet = workbook.createSheet("Production Export Data");
//	    sheet.setFitToPage(true);
//
//	    String dateRange = (fromDate != null && toDate != null && !fromDate.isEmpty() && !toDate.isEmpty()) 
//	            ? (fromDate + " to " + toDate) : "All Time";
//
//	    Font headerFont = workbook.createFont();
//	    headerFont.setFontName("Calibri");
//	    headerFont.setFontHeightInPoints((short) 10);
//	    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
//
//	    Font dataFont = workbook.createFont();
//	    dataFont.setFontName("Calibri");
//	    dataFont.setFontHeightInPoints((short) 10);
//
//	    CellStyle centerHeaderStyle = workbook.createCellStyle();
//	    centerHeaderStyle.setFont(headerFont);
//	    centerHeaderStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
//	    centerHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
//	    centerHeaderStyle.setAlignment(CellStyle.ALIGN_CENTER);
//	    centerHeaderStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
//	    centerHeaderStyle.setBorderBottom(CellStyle.BORDER_THIN);
//	    centerHeaderStyle.setBorderTop(CellStyle.BORDER_THIN);
//	    centerHeaderStyle.setBorderRight(CellStyle.BORDER_THIN);
//	    centerHeaderStyle.setBorderLeft(CellStyle.BORDER_THIN);
//
//	    CellStyle centerDataStyle = workbook.createCellStyle();
//	    centerDataStyle.setFont(dataFont);
//	    centerDataStyle.setAlignment(CellStyle.ALIGN_CENTER);
//	    centerDataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
//	    centerDataStyle.setBorderBottom(CellStyle.BORDER_THIN);
//	    centerDataStyle.setBorderTop(CellStyle.BORDER_THIN);
//	    centerDataStyle.setBorderRight(CellStyle.BORDER_THIN);
//	    centerDataStyle.setBorderLeft(CellStyle.BORDER_THIN);
//
//	    CellStyle leftDataStyle = workbook.createCellStyle();
//	    leftDataStyle.setFont(dataFont);
//	    leftDataStyle.setAlignment(CellStyle.ALIGN_LEFT);
//	    leftDataStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
//	    leftDataStyle.setBorderBottom(CellStyle.BORDER_THIN);
//	    leftDataStyle.setBorderTop(CellStyle.BORDER_THIN);
//	    leftDataStyle.setBorderRight(CellStyle.BORDER_THIN);
//	    leftDataStyle.setBorderLeft(CellStyle.BORDER_THIN);
//
//	    // Title & Headers spanning updated columns count
//	    Row titleRow = sheet.createRow(0);
//	    ExcelUtils.mergeCells(workbook, sheet, titleRow, 0, "A1:AB1", 
//	            "DN Solutions Hyderabad Pvt Ltd - Comprehensive Production Data Export", true);
//
//	    Row dateRow = sheet.createRow(1);
//	    ExcelUtils.mergeCells(workbook, sheet, dateRow, 0, "A2:AB2", dateRange, true);
//
//	    Row sectionRow = sheet.createRow(2);
//	    ExcelUtils.mergeCells(workbook, sheet, sectionRow, 0, "A3:AB3", "PRIMARY PRINTING - CUSTOMIZED DATA EXPORT", true);
//
//	    String[] headers = {
//	        "ID", "COMPANY_NAME", "PLANT_CODE", "LINE_CODE", "PACK_SIZE", "PACK_UNIT", 
//	        "BATCH_NUMBER", "MANUFACTURE_DATE", "EXPIRY_DATE", "MRP", "UNIT_PRICE", 
//	        "UID_CODE", "URL", "STATUS", "SERIAL_NUMBER", "PRINTED_CODE_SYNC_ON", 
//	        "PRINTED_ON", "LINE_NAME", "USED", "USED_DATE", "YEAR_OF_USAGE", "UID_BY", 
//	        "USE_SHORT_URL", "SHORT_URL", "PRODUCTION_PLAN_ID", "USER_ID", "NO_OF_PACKETS", "DATE_OF_TEST"
//	    };
//	    
//	    Row headerRow = sheet.createRow(3);
//	    headerRow.setHeightInPoints(24);
//	    for (int i = 0; i < headers.length; i++) {
//	        Cell cell = headerRow.createCell(i);
//	        cell.setCellValue(headers[i]);
//	        cell.setCellStyle(centerHeaderStyle);
//	    }
//
//	    int rowIdx = 4;
//	    for (Map<String, Object> data : rows) {
//	        Row dataRow = sheet.createRow(rowIdx++);
//	        
//	        Object[] rowValues = {
//	            data.get("id"),
//	            data.get("companyName"),
//	            data.get("plantCode"),
//	            data.get("lineCode"),
//	            data.get("packSize"),
//	            data.get("packUnit"),
//	            data.get("batchNumber"),
//	            data.get("manufactureDate"),
//	            data.get("expiryDate"),
//	            data.get("mrp"),
//	            data.get("unitPrice"),
//	            data.get("uidCode"),
//	            data.get("url"),
//	            data.get("status"),
//	            data.get("serialNumber"),
//	            data.get("printedCodeSyncOn"),
//	            data.get("printedOn"),
//	            data.get("lineName"),
//	            data.get("used"),
//	            data.get("usedDate"),
//	            data.get("yearOfUsage"),
//	            data.get("uidBy"),
//	            data.get("useShortUrl"),
//	            data.get("shortUrl"),
//	            data.get("productionPlanId"),
//	            data.get("userId"),
//	            data.get("noOfPackets"),
//	            data.get("dateOfTest")
//	        };
//
//	        for (int i = 0; i < rowValues.length; i++) {
//	            Cell cell = dataRow.createCell(i);
//	            Object val = rowValues[i];
//	            
//	            if (val != null) {
//	                if (val instanceof Number) {
//	                    cell.setCellValue(((Number) val).doubleValue());
//	                    cell.setCellStyle(centerDataStyle);
//	                } else {
//	                    cell.setCellValue(String.valueOf(val));
//	                    cell.setCellStyle(centerDataStyle);
//	                }
//	            } else {
//	                cell.setCellValue("");
//	                cell.setCellStyle(centerDataStyle);
//	            }
//	        }
//	    }
//
//	    response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//	    response.setHeader("Content-Disposition", "attachment; filename=Synergy_Production_Complete_Data_Export.xlsx");
//	    
//	    workbook.write(response.getOutputStream());
//	    workbook.dispose();
//	}
	/**
     * Service method to fetch printing details and record data by UID Code
     */
    public Map<String, Object> findRecordByUidCode(String uidCode) {
        if (uidCode == null || uidCode.trim().isEmpty()) {
            return null;
        }
        
        // Delegate to manager layer to query CENTRAL_DB_PRIMARY_PRODUCTION_DATA table
        return dashBoardManager.getRecordByUidCode(uidCode.trim());
    }

    /**
     * Service method to fetch aggregated analytics summary metrics for charts
     */
    public Map<String, Object> getAnalyticsSummaryMetrics() {
        Map<String, Object> metrics = new HashMap<>();
        
        // Fetch trend data and line distribution breakdown from manager layer
        List<Map<String, Object>> trendList = dashBoardManager.getMonthlyProductionTrends();
        List<Map<String, Object>> lineShareList = dashBoardManager.getLineDistributionMetrics();
        
        if (trendList == null) trendList = new ArrayList<>();
        if (lineShareList == null) lineShareList = new ArrayList<>();
        
        List<String> trendLabels = new ArrayList<>();
        List<Number> trendValues = new ArrayList<>();
        for (Map<String, Object> item : trendList) {
            trendLabels.add(String.valueOf(item.get("label")));
            trendValues.add((Number) item.get("count"));
        }
        
        List<String> lineLabels = new ArrayList<>();
        List<Number> lineValues = new ArrayList<>();
        for (Map<String, Object> item : lineShareList) {
            lineLabels.add(String.valueOf(item.get("lineCode")));
            lineValues.add((Number) item.get("count"));
        }
        
        metrics.put("trendLabels", trendLabels);
        metrics.put("trendValues", trendValues);
        metrics.put("lineLabels", lineLabels);
        metrics.put("lineValues", lineValues);
        
        return metrics;
    }
}