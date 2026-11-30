package com.hanvika.web.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hanvika.dto.ResponseDTO;
import com.hanvika.web.services.DashboardService;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/rest/dashboard")
public class DashboardController {
	private static final Log LOG = LogFactory.getLog(DashboardController.class);
	@Autowired
	private DashboardService dashboardService;

//	@RequestMapping(value = "/dashboardForPrimaryPrintedCodes", method = RequestMethod.GET)
//	public ResponseDTO dashboardForPrimaryPrintedCodes(@RequestParam("year") String year) {
//	    LOG.info("/dashboardForPrimaryPrintedCodes called with year: " + year);
//	    ResponseDTO resp = new ResponseDTO();
//	    try {
//	        resp = dashboardService.dashboardForPrimaryPrintedCodes(resp, year);
//	    } catch (Exception e) {
//	        LOG.error("Error in dashboardForPrimaryPrintedCodes", e);
//	        resp.setMessage("Error loading dashboard");
//	        resp.setStatusCode("500");
//	    }
//	    return resp;
//	}
	@RequestMapping(value = "/dashboardForPrimaryPrintedCodes", method = RequestMethod.GET)
	public ResponseDTO dashboardForPrimaryPrintedCodes(@RequestParam(value = "year", required = false) String year) {

	    LOG.info("/dashboardForPrimaryPrintedCodes called with year: "+ year);
	    ResponseDTO resp = new ResponseDTO();

	    try {
	        resp = dashboardService.dashboardForPrimaryPrintedCodes(resp, year);
	    } catch (Exception e) {
	        LOG.error("Error in dashboardForPrimaryPrintedCodes", e);
	        resp.setMessage("Error loading dashboard");
	        resp.setStatusCode("500");
	    }
	    return resp;
	}
	@RequestMapping(value = "/dashboardForSecondaryPrintedCodes", method = RequestMethod.GET)
	public ResponseDTO dashboardForSecondaryPrintedCodes(@RequestParam("year") String year) throws JSONException {
		LOG.info("/dashboardForSecondaryPrintedCodes");
		ResponseDTO resp = new ResponseDTO();
		try {
			resp = dashboardService.dashboardForSecondaryPrintedCodes(resp, year);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return resp;
	}


	 @RequestMapping(value = "/oisForPrimaryPrintingByYear", method = RequestMethod.GET)
	    public ResponseDTO oisForPrimaryPrintingByYear(HttpServletRequest request) throws JSONException {
	    	LOG.info("/oisForPrimaryPrintingByYear");
	    	ResponseDTO resp = new ResponseDTO();
	    	try {
	    		resp = dashboardService.getoisPrimaryDetailsByYear(request);
	    	} catch (Exception e) {
	    		LOG.info("" + e.getStackTrace(), e);
	    	}
	    	return resp;
	    }
	    @RequestMapping(value = "/oisForSecondaryPrintingByYear", method = RequestMethod.GET)
	    public ResponseDTO oisForSecondaryPrintingByYear(HttpServletRequest request) throws JSONException {
	    	LOG.info("/oisForPrimaryPrintingByYear");
	    	ResponseDTO resp = new ResponseDTO();
	    	try {
	    		resp = dashboardService.getoisSecondaryDetailsByYear(request);
	    	} catch (Exception e) {
	    		LOG.info("" + e.getStackTrace(), e);
	    	}
	    	return resp;
	    }
	    @RequestMapping(value = "/oisForPrimaryPrintingByNewYear", method = RequestMethod.GET)
	    public ResponseDTO oisForPrimaryPrintingByNewYear(@RequestParam("year") String year) throws JSONException {
	    	LOG.info("/oisForPrimaryPrintingByNewYear");
	    	ResponseDTO resp = new ResponseDTO();
	    	try {
	    		resp = dashboardService.getoisPrimaryDetailsByNewYear(resp, year);
	    	} catch (Exception e) {
	    		LOG.info("" + e.getStackTrace(), e);
	    	}
	    	return resp;
	    }
	    @RequestMapping(value = "/oisForSecondaryPrintingByNewYear", method = RequestMethod.GET)
	    public ResponseDTO oisForSecondaryPrintingByNewYear(@RequestParam("year") String year) throws JSONException {
	    	LOG.info("/oisForSecondaryPrintingByNewYear");
	    	ResponseDTO resp = new ResponseDTO();
	    	try {
	    		resp = dashboardService.getoisSecondaryDetailsByNewYear(resp, year);
	    	} catch (Exception e) {
	    		LOG.info("" + e.getStackTrace(), e);
	    	}
	    	return resp;
	    }
	    
		@RequestMapping(value = "/getAllYears", method = RequestMethod.GET)
		public ResponseDTO getAllYears(HttpServletRequest request) throws JSONException {
			LOG.info("/getAllYears");
			ResponseDTO resp = new ResponseDTO();
			try {
				resp = dashboardService.getAllYears(request);
			} catch (Exception e) {
				LOG.info("" + e.getStackTrace(), e);
			}
			return resp;
		}
		
		@RequestMapping(value = "/getProductsCatalogList", method = RequestMethod.GET)
		public ResponseDTO getProductsCatalogList(HttpServletRequest request) throws JSONException {
			LOG.info("/getProductsCatalogList");
			ResponseDTO resp = new ResponseDTO();
			try {
				resp = dashboardService.getProductsCatalogList(request);
			} catch (Exception e) {
				LOG.info("" + e.getStackTrace(), e);
			}
			return resp;
		}
		@RequestMapping(value = "/getProductsCatalogListNew", method = RequestMethod.GET)
		public ResponseDTO getProductsCatalogListNew(HttpServletRequest request) throws JSONException {
			LOG.info("/getProductsCatalogListNew");
			ResponseDTO resp = new ResponseDTO();
			try {
				resp = dashboardService.getProductsCatalogListNew(request);
			} catch (Exception e) {
				LOG.info("" + e.getStackTrace(), e);
			}
			return resp;
		}
		
		
		@RequestMapping(value = "/getAllProductsSummaryMetrics", method = RequestMethod.POST)
		public ResponseDTO getAllProductsSummaryMetrics(@RequestBody String jsonRequestPayload, HttpServletRequest request) throws JSONException {
		    LOG.info("Invoking /getAllProductsSummaryMetrics endpoint pipeline payload processing.");
		    ResponseDTO resp = new ResponseDTO();
		    try {
		        resp = dashboardService.getAllProductsSummaryMetrics1(jsonRequestPayload, request);
		    } catch (Exception e) {
		        LOG.error("Exception encountered in /getAllProductsSummaryMetrics endpoint route: " + e.getMessage(), e);
		        resp.setStatusCode("500");
		        resp.setMessage("Internal Server Exception Context Error");
		    }
		    return resp;
		}
		@RequestMapping(value = "/getSingleProductAnalyticsMetrics", method = RequestMethod.POST)
		public ResponseDTO getSingleProductAnalyticsMetrics(@RequestBody String jsonRequestPayload, HttpServletRequest request) throws JSONException {
		    LOG.info("Invoking /getSingleProductAnalyticsMetrics endpoint pipeline payload processing.");
		    ResponseDTO resp = new ResponseDTO();
		    try {
		        resp = dashboardService.getSingleProductAnalyticsMetrics(jsonRequestPayload, request);
		    } catch (Exception e) {
		        LOG.error("Exception encountered in /getSingleProductAnalyticsMetrics endpoint route: " + e.getMessage(), e);
		        resp.setStatusCode("500");
		        resp.setMessage("Internal Server Exception Context Error");
		    }
		    return resp;
		}
		
		@RequestMapping(value = "/getAllProductsSummaryMetricsNew", method = RequestMethod.POST)
		public ResponseDTO getAllProductsSummaryMetricsNew(@RequestBody String jsonRequestPayload, HttpServletRequest request) throws JSONException {
		    LOG.info("getAllProductsSummaryMetricsNew.");
		    ResponseDTO resp = new ResponseDTO();
		    try {
		        resp = dashboardService.getAllProductsSummaryMetricsNew(jsonRequestPayload, request);
		    } catch (Exception e) {
		        LOG.error("Exception encountered in /getAllProductsSummaryMetricsNew endpoint route: " + e.getMessage(), e);
		        resp.setStatusCode("500");
		        resp.setMessage("Internal Server Exception Context Error");
		    }
		    return resp;
		}
		@RequestMapping(value = "/getAllProductsSummaryMetrics1", method = RequestMethod.POST)
		public ResponseDTO getAllProductsSummaryMetrics1(@RequestBody String jsonRequestPayload, HttpServletRequest request) throws JSONException {
		    LOG.info("Invoking /getAllProductsSummaryMetrics endpoint pipeline payload processing.");
		    ResponseDTO resp = new ResponseDTO();
		    try {
		        resp = dashboardService.getAllProductsSummaryMetrics1(jsonRequestPayload, request);
		    } catch (Exception e) {
		        LOG.error("Exception encountered in /getAllProductsSummaryMetrics endpoint route: " + e.getMessage(), e);
		        resp.setStatusCode("500");
		        resp.setMessage("Internal Server Exception Context Error");
		    }
		    return resp;
		}
//		@RequestMapping(value = "/downloadExportExcelReport", method = RequestMethod.GET)
//		public void downloadExportExcelReport(
//		        @RequestParam("targetGrid") String targetGrid,
//		        @RequestParam("filterMode") String filterMode,
//		        @RequestParam("productId") String productId,
//		        @RequestParam(value = "lineCode", required = false, defaultValue = "") String lineCode,
//		        @RequestParam(value = "year", required = false, defaultValue = "") String year,
//		        @RequestParam(value = "month", required = false, defaultValue = "") String month,
//		        @RequestParam(value = "fromDate", required = false, defaultValue = "") String fromDate,
//		        @RequestParam(value = "toDate", required = false, defaultValue = "") String toDate,
//		        @RequestParam(value = "targetMonthRow", required = false, defaultValue = "") String targetMonthRow,
//		        HttpServletRequest request,
//		        HttpServletResponse response) {
//
//			LOG.info("=========================================================");
//		    LOG.info("Excel Report Download Request Received");
//		    LOG.info("Target Grid      : {}"+ targetGrid);
//		    LOG.info("Filter Mode      : {}"+ filterMode);
//		    LOG.info("Product          : {}"+ productId);
//		    LOG.info("Line             : {}"+ lineCode);
//		    LOG.info("Year             : {}"+ year);
//		    LOG.info("Month            : {}"+ month);
//		    LOG.info("From Date        : {}"+ fromDate);
//		    LOG.info("To Date          : {}"+ toDate);
//		    LOG.info("Target Month Row : {}"+ targetMonthRow);
//		    LOG.info("=========================================================");
//
//		    try {
//		        dashboardService.generateAndStreamExcelReport(targetGrid, filterMode, productId, lineCode, year, month, fromDate, toDate, targetMonthRow, response);
//
//		    } catch (Exception e) {
//		        LOG.error("Error while generating Excel Report", e);
//
//		        try {
//		            response.reset();
//		            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to generate Excel Report.");
//		        } catch (Exception ex) {
//		            LOG.error("Unable to send error response.", ex);
//		        }
//		    }
//		}
		@RequestMapping(value = "/downloadFullDataExport", method = RequestMethod.GET)
		public void downloadFullDataExport(
		        @RequestParam("productId") String productId,
		        @RequestParam(value = "lineCode", defaultValue = "") String lineCode,
		        @RequestParam("fromDate") String fromDate,
		        @RequestParam("toDate") String toDate,
		        HttpServletResponse response) {
		    
		    try {
		        dashboardService.exportLargeDataStreaming(productId, lineCode, fromDate, toDate, response);
		    } catch (Exception e) {
		        LOG.error("Data Export Error for Large Dataset: ", e);
		    }
		}	
//		@RequestMapping(value = "/downloadFullDataExport", method = RequestMethod.GET)
//		public void downloadFullDataExport(
//		        @RequestParam("productId") String productId,
//		        @RequestParam(value = "lineCode", defaultValue = "") String lineCode,
//		        @RequestParam("fromDate") String fromDate,
//		        @RequestParam("toDate") String toDate,
//		        HttpServletResponse response) {
//		    
//		    try {
//		        dashboardService.exportLargeDataToExcel(productId, lineCode, fromDate, toDate, response);
//		    } catch (Exception e) {
//		        LOG.error("Data Export Error: ", e);
//		    }
//		}
		@RequestMapping(value = "/downloadExportExcelReport", method = RequestMethod.GET)
		public void downloadExportExcelReport(
		        @RequestParam("targetGrid") String targetGrid,
		        @RequestParam("filterMode") String filterMode,
		        @RequestParam("productId") String productId,
		        @RequestParam(value = "lineCode", required = false, defaultValue = "") String lineCode,
		        @RequestParam(value = "year", required = false, defaultValue = "") String year,
		        @RequestParam(value = "month", required = false, defaultValue = "") String month,
		        @RequestParam(value = "fromDate", required = false, defaultValue = "") String fromDate,
		        @RequestParam(value = "toDate", required = false, defaultValue = "") String toDate,
		        @RequestParam(value = "targetMonthRow", required = false, defaultValue = "") String targetMonthRow,
		        HttpServletRequest request,
		        HttpServletResponse response) {

		    LOG.info("=========================================================");
		    LOG.info("Excel Report Download Request Received");
		    LOG.info("Target Grid      : {}"+ targetGrid);
		    LOG.info("Filter Mode      : {}"+ filterMode);
		    LOG.info("Product          : {}"+ productId);
		    LOG.info("Line             : {}"+ lineCode);
		    LOG.info("Year             : {}"+ year);
		    LOG.info("Month            : {}"+ month);
		    LOG.info("From Date        : {}"+ fromDate);
		    LOG.info("To Date          : {}"+ toDate);
		    LOG.info("Target Month Row : {}"+ targetMonthRow);
		    LOG.info("=========================================================");

		    try {
		        dashboardService.generateAndStreamExcelReport(targetGrid, filterMode, productId, lineCode, year, month, fromDate, toDate, targetMonthRow, response);

		    } catch (Exception e) {
		        LOG.error("Error while generating Excel Report", e);

		        try {
		            response.reset();
		            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to generate Excel Report.");
		        } catch (Exception ex) {
		            LOG.error("Unable to send error response.", ex);
		        }
		    }
		}
		/**
	     * REST API to fetch printing details and record data by scanning or entering a UID Code
	     */
	    @RequestMapping(value = "/getRecordByUidCode", method = RequestMethod.GET)
	    public ResponseDTO getRecordByUidCode(@RequestParam("uidCode") String uidCode) {
	        LOG.info("REST Request received for UID lookup:"+ uidCode);
	        ResponseDTO responseDTO = new ResponseDTO();
	        
	        try {
	            Map<String, Object> recordData = dashboardService.findRecordByUidCode(uidCode);
	            if (recordData != null && !recordData.isEmpty()) {
	                responseDTO.setStatusCode("200");
	                responseDTO.setMessage("Success");
	                responseDTO.setResponse(recordData);
	            } else {
	                responseDTO.setStatusCode("404");
	                responseDTO.setMessage("Record not found for UID: " + uidCode);
	                responseDTO.setResponse(null);
	            }
	        } catch (Exception e) {
	            LOG.error("Error looking up record by UID code: {}"+ uidCode+","+ e);
	            responseDTO.setStatusCode("500");
	            responseDTO.setMessage("Error processing request");
	            responseDTO.setResponse(null);
	        }
	        
	        return responseDTO;
	    }

	    /**
	     * REST API to fetch summary metrics and trend data for the Analytics charts
	     */
	    @RequestMapping(value = "/getAnalyticsMetricsSummary", method = RequestMethod.GET)
	    public ResponseDTO getAnalyticsMetricsSummary() {
	        LOG.info("REST Request received for Analytics summary metrics.");
	        ResponseDTO responseDTO = new ResponseDTO();
	        
	        try {
	            Map<String, Object> metricsData = dashboardService.getAnalyticsSummaryMetrics();
	            responseDTO.setStatusCode("200");
	            responseDTO.setMessage("Success");
	            responseDTO.setResponse(metricsData);
	        } catch (Exception e) {
	            LOG.error("Error retrieving analytics summary metrics", e);
	            responseDTO.setStatusCode("500");
	            responseDTO.setMessage("Error processing analytics metrics");
	            responseDTO.setResponse(null);
	        }
	        
	        return responseDTO;
	    }
		
}
