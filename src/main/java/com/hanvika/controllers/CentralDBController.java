package com.hanvika.controllers;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import com.hanvika.dto.ProductDetailsDTO;
import com.hanvika.dto.ResponseDTO;
import com.hanvika.hibernate.models.CentralDB_ProductMaster;
import com.hanvika.services.CentralDBService;
import com.hanvika.utils.DateUtils;
import com.hanvika.web.services.RequestResponseLogService;

@RestController
@RequestMapping(value = "/rest/snrg")
public class CentralDBController {

	private static final Log LOG = LogFactory.getLog(CentralDBController.class);
	@Autowired
	private CentralDBService centralDBService;
	@Autowired
	private RequestResponseLogService requestResponseLogService;
	@Autowired
	private SessionFactory sessionFactory;
	@Autowired
	private Properties appConfig;

	@RequestMapping(value = "/getGenerateCodesHeader", method = RequestMethod.POST)
	public ResponseDTO getGenerateCodesHeader(HttpServletRequest request,
	        @RequestBody String jsonData) {

	    ResponseDTO resp = new ResponseDTO();

	    try {
	        resp = centralDBService.getGenerateCodesHeader(resp, jsonData);
	    } catch (Exception e) {
	        LOG.info(e.getCause(), e);
	    }

	    return resp;
	}

	@RequestMapping(value = "/getSecondaryCodesHeader", method = RequestMethod.POST)
	public ResponseDTO getSecondaryCodesHeader(HttpServletRequest request, @RequestBody(required = false) String jsonData) {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/getSecondaryCodesHeader_jsonData" + jsonData);
		try {
			resp = centralDBService.getSecondaryCodesHeader(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

//	@RequestMapping(value = "/saveProductMasterDetails", method = RequestMethod.POST)
//	public ResponseDTO saveProductMasterDetails(HttpServletRequest request, @RequestBody String jsonData)
//			throws JSONException {
//		ResponseDTO resp = new ResponseDTO();
//		try {
//			LOG.info("/saveProductMasterDetails");
//			Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
//			resp = centralDBService.saveProductMasterDetails(request, jsonData);
//			LOG.info("resp:::"+resp.toString());
//			Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
//			LOG.info("respOn::"+respOn);
//			requestResponseLogService.saveRequestResponse("/saveProductMasterDetails", jsonData,
//					resp.getResponse().toString(), reqOn, respOn, resp.getStatusCode());
//		} catch (Exception e) {
//			LOG.info("" + e.getStackTrace(), e);
//		}
//		return resp;
//	}

	@RequestMapping(value = "/getProductMasterDetails", method = RequestMethod.POST)
	public ResponseDTO getProductMasterDetails(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		try {
			LOG.info("/getProductMasterDetails");
			Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
			resp = centralDBService.getProductMasterDetails(request, jsonData);
			Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
			requestResponseLogService.saveRequestResponse("/getProductMasterDetails", jsonData,
					resp.getResponse().toString(), reqOn, respOn, resp.getStatusCode());
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/uploadDataForCentralDB", method = RequestMethod.POST)
	public ResponseDTO uploadDataForCentralDB(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/uploadDataForCentralDB");
		try {
			resp = centralDBService.uploadDataForCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/syncPrintedDataToCentralDB", method = RequestMethod.POST)
	public ResponseDTO syncPrintedDataToCentralDB(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/syncPrintedDataToCentralDB");
		try {
			resp = centralDBService.syncPrintedDataToCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/syncRejectedCodeToCentralDB", method = RequestMethod.POST)
	public ResponseDTO syncRejectedCodeToCentralDB(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/syncRejectedCodeToCentralDB");
		try {
			resp = centralDBService.syncRejectedCodeToCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/importCodesForPlan", method = RequestMethod.POST)
	public String importCodesForPlan(HttpServletRequest request, @RequestBody String jsonData) throws JSONException {
		String resp = "";
		try {
			LOG.info("/importCodesForPlan");
			Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
			resp = centralDBService.importCodesForPlan(request, jsonData);
			Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
			requestResponseLogService.saveRequestResponse("/importCodesForPlan", jsonData, "", reqOn, respOn, "");
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/getProductDetails/{gtinKey}/{gtinValue}/{batchKey}/{batchNumberValue}/{serialKey}/{serialNumberValue}", method = RequestMethod.GET)
	public ResponseDTO getProductDetails(@PathVariable String gtinKey, @PathVariable String gtinValue,
			@PathVariable String batchKey, @PathVariable String batchNumberValue, @PathVariable String serialKey,
			@PathVariable String serialNumberValue, @RequestParam("11") String mfgDt, @RequestParam("17") String expDt,
			@RequestParam("91") String uid) throws JSONException {
		LOG.info("/gtinKey==>" + gtinKey);
		LOG.info("/gtinValue==>" + gtinValue);
		LOG.info("/batchKey==>" + batchKey);
		LOG.info("/batchNumberValue==>" + batchNumberValue);
		LOG.info("/serialKey==>" + serialKey);
		LOG.info("/serialNumberValue==>" + serialNumberValue);
		LOG.info("/mfdDt==>" + mfgDt);
		LOG.info("/expDt==>" + expDt);
		LOG.info("/uid==>" + uid);

		ResponseDTO prdto = new ResponseDTO();

		ProductDetailsDTO printDto = new ProductDetailsDTO();
		printDto.setGtinNumber(gtinValue);
		printDto.setBatchNumber(batchNumberValue);
		printDto.setSerialNumber(serialNumberValue);
		printDto.setMfgDt(mfgDt);
		printDto.setExpDt(expDt);
		printDto.setUid(uid);
		prdto = centralDBService.getProductDetails(prdto, printDto);
		return prdto;
	}

	@RequestMapping(value = "/saveUserAccessDetails", method = RequestMethod.POST)
	public ResponseDTO saveUserAccessDetails(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		try {
			LOG.info("/saveUserAccessDetails.......");
			resp = centralDBService.saveUserAccessDetails(request, jsonData);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/uploadUnusedDataForCentralDB", method = RequestMethod.POST)
	public ResponseDTO uploadUnusedDataForCentralDB(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/uploadUnusedDataForCentralDB");
		try {
			resp = centralDBService.uploadUnusedDataForCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/importSecondaryCodesForPlan", method = RequestMethod.POST)
	public String importSecondaryCodesForPlan(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		String resp = "";
		try {
			LOG.info("/importSecondaryCodesForPlan");
			resp = centralDBService.importSecondaryCodesForPlan(request, jsonData);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/checkAndUpdateSecondarySyncPrintedRecords", method = RequestMethod.POST)
	public ResponseDTO checkAndUpdateSecondarySyncPrintedRecords(HttpServletRequest request,
			@RequestBody String jsonData) throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/checkAndUpdateSecondarySyncPrintedRecords");
		try {
			resp = centralDBService.checkAndUpdateSecondarySyncPrintedRecords(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

///Secondary  manual sync job wise
	@RequestMapping(value = "/syncSecondaryPrintedDataToCentralDB", method = RequestMethod.POST)
	public ResponseDTO syncSecondaryPrintedDataToCentralDB(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/syncSecondaryPrintedDataToCentralDB");
		try {
			resp = centralDBService.syncSecondaryPrintedDataToCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

	// Secondary manual sync for bulk
	@RequestMapping(value = "/uploadSecondaryDataForCentralDB", method = RequestMethod.POST)
	public ResponseDTO uploadSecondaryDataForCentralDB(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/uploadSecondaryDataForCentralDB");
		try {
			resp = centralDBService.uploadSecondaryDataForCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/uploadSecondaryUnusedDataForCentralDB", method = RequestMethod.POST)
	public ResponseDTO uploadSecondaryUnusedDataForCentralDB(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/uploadSecondaryUnusedDataForCentralDB");
		try {
			resp = centralDBService.uploadSecondaryUnusedDataForCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/createCSVFilesAndSaveToFileServer")
	public ResponseDTO createCSVFile(HttpServletRequest request) {
		Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
		LOG.info("/createCSVFilesAndSaveToFileServer");
		Session session = sessionFactory.openSession();
		ResponseDTO reponse = new ResponseDTO();
		reponse = centralDBService.createCSVFilesAndSaveToFileServer(session, reponse, reqOn, "Manual");
		LOG.info("==CSV_FILES_CREATED_COMPLETED==");
		return reponse;
	}

//created by ravikumar on 28-04-2023
	@RequestMapping(value = "/uploadPrimarySecondaryMappingDataForCentralDB", method = RequestMethod.POST)
	public ResponseDTO uploadPrimarySecondaryMappingDataForCentralDB(HttpServletRequest request,
			@RequestBody String jsonData) throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/uploadPrimarySecondaryMappingDataForCentralDB");
		try {
			resp = centralDBService.uploadPrimarySecondaryMappingDataForCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}

//	@RequestMapping(value = "/saveProductMasterDetails",method = RequestMethod.POST,consumes = "multipart/form-data")
//	public ResponseDTO saveProductMasterDetails(HttpServletRequest request,
//	        @RequestParam String jsonData,
//	        @RequestParam(value = "productImage", required = false) MultipartFile productImage,
//	        @RequestParam(value = "leafLetPDF", required = false) MultipartFile leafLetPDF) {
//	    ResponseDTO resp = new ResponseDTO();
//	    try {
//	        LOG.info("Multipart request received");
//	        if (jsonData == null || jsonData.trim().isEmpty()) {
//	            resp.setMessage("JSON data is required");
//	            resp.setStatusCode("400");
//	            resp.setResponse("Missing jsonData");
//	            return resp;
//	        }
//	        // Optional: Validate image
//	        if (productImage != null && !productImage.isEmpty()) {
//	            if (!productImage.getContentType().startsWith("image/")) {
//	                resp.setMessage("Only image files allowed");
//	                resp.setStatusCode("400");
//	                return resp;
//	            }
//	        }
//	        // Optional: Validate PDF
//	        if (leafLetPDF != null && !leafLetPDF.isEmpty()) {
//	            if (!"application/pdf".equalsIgnoreCase(leafLetPDF.getContentType())) {
//	                resp.setMessage("Only PDF files allowed");
//	                resp.setStatusCode("400");
//	                return resp;
//	            }
//	        }
//	        resp = centralDBService.saveProductMasterDetails(request,jsonData,productImage,leafLetPDF);
//	    } catch (Exception e) {
//	        LOG.error("Error in controller", e);
//	        resp.setMessage("Internal server error");
//	        resp.setStatusCode("500");
//	        resp.setResponse(e.getMessage());
//	    }
//	    return resp;
//	}
	@RequestMapping(value = "/saveProductMasterDetails", method = RequestMethod.POST, consumes = "multipart/form-data")
	public ResponseDTO saveProductMasterDetails(HttpServletRequest request, @RequestParam("jsonData") String jsonData) {

		ResponseDTO resp = new ResponseDTO();

		if (jsonData == null || jsonData.trim().isEmpty()) {
			resp.setMessage("JSON data is required");
			resp.setStatusCode("400");
			resp.setResponse("Missing jsonData");
			return resp;
		}

		if (!(request instanceof MultipartHttpServletRequest)) {
			LOG.error("Request is not multipart - possible configuration issue");
			resp.setMessage("Invalid request format");
			resp.setStatusCode("400");
			return resp;
		}

		MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;

		// Product image (optional)
		MultipartFile productImage = multipartRequest.getFile("productImage");

		// Collect ONLY leaflet PDFs (ignore any other unexpected files)
		Map<String, MultipartFile> leafletFiles = new LinkedHashMap<>();
		multipartRequest.getFileMap().forEach((paramName, file) -> {
			if (paramName != null && paramName.startsWith("leafletPDF_") && file != null && !file.isEmpty()) {
				leafletFiles.put(paramName, file);
			}
		});

		LOG.info("Received leaflet files count:" + leafletFiles.size());

		// Validate product image content type if present
		if (productImage != null && !productImage.isEmpty()) {
			String contentType = productImage.getContentType();
			if (contentType == null || !contentType.toLowerCase().startsWith("image/")) {
				resp.setMessage("Invalid file type for productImage - only images allowed");
				resp.setStatusCode("400");
				return resp;
			}
		}

		// Delegate to service layer
		return centralDBService.saveProductMasterDetails(request, jsonData, productImage, leafletFiles);
	}

	@RequestMapping(value = "/getProductByCode", method = RequestMethod.GET)
	public ResponseDTO getProductByCode(@RequestParam("productCode") String productCode) {

		ResponseDTO response = new ResponseDTO();

		if (productCode == null || productCode.trim().isEmpty()) {
			response.setStatusCode("400");
			response.setMessage("Product code is required");
			response.setResponse(null);
			return response;
		}

		try {
			CentralDB_ProductMaster product = centralDBService.getProductByCode(productCode.trim());

			if (product == null) {
				response.setStatusCode("404");
				response.setMessage("Product not found");
				response.setResponse(null);
			} else {

				response.setStatusCode("200");
				response.setMessage("Success");
				response.setResponse(product); // or dto
			}
		} catch (Exception e) {
			LOG.error("Error fetching product by code: {}" + productCode, e);
			response.setStatusCode("500");
			response.setMessage("Server error");
			response.setResponse(e.getMessage());
		}

		return response;
	}
	@RequestMapping(value = "/getProductByCodeAndMRP", method = RequestMethod.GET)
	public ResponseDTO getProductByCodeAndMRP(
	        @RequestParam("productCode") String productCode,
	        @RequestParam("mrp") String mrp) {

	    ResponseDTO response = new ResponseDTO();

	    if (productCode == null || productCode.trim().isEmpty()) {
	        response.setStatusCode("400");
	        response.setMessage("Product code is required");
	        return response;
	    }

	    try {
	        CentralDB_ProductMaster product =
	                centralDBService.getProductByCodeAndMRP(productCode.trim(), mrp);

	        if (product == null) {
	            response.setStatusCode("404");
	            response.setMessage("Product not found");
	        } else {
	            response.setStatusCode("200");
	            response.setMessage("Success");
	            response.setResponse(product);
	        }

	    } catch (Exception e) {
	        LOG.error("Error fetching product by code & MRP: {}"+ productCode, e);
	        response.setStatusCode("500");
	        response.setMessage("Server error");
	        response.setResponse(e.getMessage());
	    }

	    return response;
	}
//	@RequestMapping(value = "/getLeafletByLanguage", method = RequestMethod.POST)
//	public ResponseDTO getLeafletByLanguage(@RequestBody LeafletRequestDTO request) {
//		ResponseDTO response = new ResponseDTO();
//
//		try {
//			// 1. Validation
//			if (request.getProductCode() == null || request.getProductCode().trim().isEmpty()
//					|| request.getLanguage() == null || request.getLanguage().trim().isEmpty()) {
//				response.setStatusCode("400");
//				response.setMessage("ProductCode and Language are required");
//				return response;
//			}
//
//			String productCode = request.getProductCode().trim();
//			String requestedLang = request.getLanguage().trim().toUpperCase();
//
//			// 2. Fetch product
//			CentralDB_ProductMaster product = centralDBService.getProductByCode(productCode);
//			if (product == null) {
//				response.setStatusCode("404");
//				response.setMessage("Product not found for ProductCode: " + productCode);
//				return response;
//			}
//
//			String leafletPaths = product.getLeafLetPAth();
//			if (leafletPaths == null || leafletPaths.trim().isEmpty()) {
//				response.setStatusCode("404");
//				response.setMessage("No leaflets available for this product");
//				return response;
//			}
//
//			// 3. Find matching language path
//			// Example input:
//			// ENGLISH:D:/TEST/.../pdf/\1772718893074_ENGLISH_Poison
//			// Symbol.pdf,MARATHI:D:/TEST/.../pdf/\1772718893084_MARATHI_System_Diagrams.pdf
//			String leafletFilePath = null;
//			String[] entries = leafletPaths.split(",");
//
//			for (String entry : entries) {
//				entry = entry.trim();
//				if (entry.isEmpty())
//					continue;
//
//				// Split only on first ":" to handle paths that might contain ":"
//				int colonIndex = entry.indexOf(":");
//				if (colonIndex == -1)
//					continue;
//
//				String lang = entry.substring(0, colonIndex).trim().toUpperCase();
//				String path = entry.substring(colonIndex + 1).trim();
//
//				if (lang.equals(requestedLang)) {
//					leafletFilePath = path;
//					break;
//				}
//			}
//
//			if (leafletFilePath == null) {
//				response.setStatusCode("404");
//				response.setMessage("Leaflet not available for language: " + requestedLang);
//				return response;
//			}
//
//			// 4. Convert server path to something usable by frontend
//			// Option A: Return web-accessible URL (recommended for <iframe>)
//			String leafletWebUrl = convertToWebAccessibleUrl(leafletFilePath);
//
//			// Option B: Return base64 (only if URL doesn't work - large files can be slow)
//			// String base64Pdf = convertFileToBase64(leafletFilePath);
//
//			// 5. Prepare response
//			Map<String, Object> result = new HashMap<>();
//			result.put("leafletUrl", leafletWebUrl); // frontend uses this in iframe src
//			// result.put("base64", base64Pdf); // alternative - uncomment if needed
//			result.put("language", requestedLang); // optional - for display
//			result.put("fileName", extractFileName(leafletFilePath)); // optional
//
//			response.setStatusCode("200");
//			response.setMessage("Success");
//			response.setResponse(result);
//
//		} catch (Exception e) {
//			LOG.error("Error fetching leaflet for productCode: {}, language: {}" + request.getProductCode() + ","
//					+ request.getLanguage() + "," + e);
//			response.setStatusCode("500");
//			response.setMessage("Server error: " + e.getMessage());
//		}
//
//		return response;
//	}
//	@RequestMapping(value = "/getAllLeafletsByProduct", method = RequestMethod.POST)
//	public ResponseDTO getAllLeafletsByProduct(@RequestBody Map<String, String> requestBody) {
//		ResponseDTO response = new ResponseDTO();
//		try {
//			// 1. Validate input
//			String productCode = requestBody != null ? requestBody.get("productCode") : null;
//			if (productCode == null || productCode.trim().isEmpty()) {
//				response.setStatusCode("400");
//				response.setMessage("productCode is required");
//				return response;
//			}
//
//			productCode = productCode.trim();
//
//			// 2. Fetch product
//			CentralDB_ProductMaster product = centralDBService.getProductByCode(productCode);
//			if (product == null) {
//				response.setStatusCode("404");
//				response.setMessage("Product not found for ProductCode: " + productCode);
//				return response;
//			}
//
//			String leafletPaths = product.getLeafLetPAth();
//			if (leafletPaths == null || leafletPaths.trim().isEmpty()) {
//				response.setStatusCode("404");
//				response.setMessage("No leaflets available for this product");
//				return response;
//			}
//
//			// 3. Parse all leaflet entries and build list
//			List<Map<String, String>> leafletList = new ArrayList<>();
//			String[] entries = leafletPaths.split(",");
//			for (String entry : entries) {
//				entry = entry.trim();
//				if (entry.isEmpty())
//					continue;
//
//				int colonIndex = entry.indexOf(":");
//				if (colonIndex <= 0)
//					continue;
//
//				String lang = entry.substring(0, colonIndex).trim().toUpperCase();
//				String storedValue = entry.substring(colonIndex + 1).trim();
//
//				// Extract only filename (remove path/backslashes if present)
//				String filename = storedValue;
//				int lastSep = Math.max(storedValue.lastIndexOf('/'), storedValue.lastIndexOf('\\'));
//				if (lastSep >= 0) {
//					filename = storedValue.substring(lastSep + 1);
//				}
//
//				// Construct web URL
//				String pdfBaseUrl = appConfig.getProperty("PDF_ACCESS_URL", "https://dntech.in/ProductLeafLetPdfs/");
//				String leafletWebUrl = pdfBaseUrl + filename;
//
//				// Build response item
//				Map<String, String> item = new HashMap<>();
//				item.put("language", lang);
//				item.put("fileName", filename);
//				item.put("leafletUrl", leafletWebUrl);
//
//				leafletList.add(item);
//			}
//
//			if (leafletList.isEmpty()) {
//				response.setStatusCode("404");
//				response.setMessage("No valid leaflets found");
//				return response;
//			}
//
//			// 4. Final response
//			response.setStatusCode("200");
//			response.setMessage("Success");
//			response.setResponse(leafletList);
//
//			LOG.info("Returned " + leafletList.size() + " leaflets for productCode: " + productCode);
//
//		} catch (Exception e) {
//
//			String productCodeVal = requestBody != null ? String.valueOf(requestBody.get("productCode")) : "unknown";
//
//			LOG.error("Error fetching all leaflets for productCode: " + productCodeVal, e);
//
//			response.setStatusCode("500");
//			response.setMessage("Server error: " + e.getMessage());
//		}
//
//		return response;
//	}
	@RequestMapping(value = "/getAllLeafletsByProduct", method = RequestMethod.POST)
	public ResponseDTO getAllLeafletsByProduct(@RequestBody Map<String, String> requestBody) {

	    ResponseDTO response = new ResponseDTO();

	    try {
	        // 1. Validate input
	        String productCode = requestBody != null ? requestBody.get("productCode") : null;
	        String state = requestBody != null ? requestBody.get("state") : null;

	        if (productCode == null || productCode.trim().isEmpty()) {
	            response.setStatusCode("400");
	            response.setMessage("productCode is required");
	            return response;
	        }

	        productCode = productCode.trim();

	        // 2. Get preferred language from state
	        ResponseDTO langResp = centralDBService.getLanguageByState(state);
	        String preferredLang = (String) langResp.getResponse(); // TE, HI, etc.

	        // 3. Fetch product
	        CentralDB_ProductMaster product = centralDBService.getProductByCode(productCode);
	        if (product == null) {
	            response.setStatusCode("404");
	            response.setMessage("Product not found for ProductCode: " + productCode);
	            return response;
	        }

	        String leafletPaths = product.getLeafLetPAth();
	        if (leafletPaths == null || leafletPaths.trim().isEmpty()) {
	            response.setStatusCode("404");
	            response.setMessage("No leaflets available for this product");
	            return response;
	        }

	        // 4. Parse leaflets
	        List<Map<String, String>> leafletList = new ArrayList<>();
	        String[] entries = leafletPaths.split(",");

	        for (String entry : entries) {
	            entry = entry.trim();
	            if (entry.isEmpty()) continue;

	            int colonIndex = entry.indexOf(":");
	            if (colonIndex <= 0) continue;

	            String langName = entry.substring(0, colonIndex).trim();
	            String langCode = centralDBService.convertToLangCode(langName); // TE, HI etc.

	            String storedValue = entry.substring(colonIndex + 1).trim();

	            String filename = storedValue;
	            int lastSep = Math.max(storedValue.lastIndexOf('/'), storedValue.lastIndexOf('\\'));
	            if (lastSep >= 0) {
	                filename = storedValue.substring(lastSep + 1);
	            }

	            String pdfBaseUrl = appConfig.getProperty("PDF_ACCESS_URL",
	                    "https://dntech.in/ProductLeafLetPdfs/");
	            String leafletWebUrl = pdfBaseUrl + filename;

	            Map<String, String> item = new HashMap<>();
	            item.put("language", langCode); // TE, HI
	            item.put("fileName", filename);
	            item.put("leafletUrl", leafletWebUrl);

	            leafletList.add(item);
	        }

	        if (leafletList.isEmpty()) {
	            response.setStatusCode("404");
	            response.setMessage("No valid leaflets found");
	            return response;
	        }

	        final String prefLang = preferredLang;

	        leafletList.sort((a, b) -> {

	            String langA = a.get("language");
	            String langB = b.get("language");

	            if (langA.equals(prefLang)) return -1;
	            if (langB.equals(prefLang)) return 1;

	            if (!"HI".equals(prefLang)) {
	                if (langA.equals("HI")) return -1;
	                if (langB.equals("HI")) return 1;
	            }

	            return 0;
	        });

	        // 6. Final response
	        response.setStatusCode("200");
	        response.setMessage("Success");
	        response.setResponse(leafletList);

	        LOG.info("Returned " + leafletList.size() + " leaflets for productCode: " + productCode);

	    } catch (Exception e) {

	        String productCodeVal = requestBody != null
	                ? String.valueOf(requestBody.get("productCode"))
	                : "unknown";

	        LOG.error("Error fetching all leaflets for productCode: " + productCodeVal, e);

	        response.setStatusCode("500");
	        response.setMessage("Server error: " + e.getMessage());
	    }

	    return response;
	}
	
	@RequestMapping(value = "/getAllLeafletsByProductNew", method = RequestMethod.POST)
	public ResponseDTO getAllLeafletsByProductNew(@RequestBody Map<String, String> requestBody) {
	    ResponseDTO response = new ResponseDTO();
	    try {
	        String productCode = requestBody != null ? requestBody.get("productCode") : null;
	        
	        if (productCode == null || productCode.trim().isEmpty()) {
	            response.setStatusCode("400");
	            response.setMessage("productCode is required");
	            return response;
	        }

	        productCode = productCode.trim();

	        CentralDB_ProductMaster product = centralDBService.getProductByCode(productCode);
	        if (product == null) {
	            response.setStatusCode("404");
	            response.setMessage("Product not found for ProductCode: " + productCode);
	            return response;
	        }

	        String leafletPath = product.getLeafLetPAth();
	        if (leafletPath == null || leafletPath.trim().isEmpty()) {
	            response.setStatusCode("404");
	            response.setMessage("No leaflet available for this product");
	            return response;
	        }

	        // Clean filename
	        String filename = leafletPath;
	        int lastSep = Math.max(leafletPath.lastIndexOf('/'), leafletPath.lastIndexOf('\\'));
	        if (lastSep >= 0) {
	            filename = leafletPath.substring(lastSep + 1);
	        }

	        String pdfBaseUrl = appConfig.getProperty("PDF_ACCESS_URL", 
	                            "https://dntech.in/ProductLeafLetPdfs/");

	        String leafletWebUrl = pdfBaseUrl + filename;

	        // Return as single item list (for compatibility)
	        Map<String, String> leafletItem = new HashMap<>();
	        leafletItem.put("language", "EN");           // or "Default"
	        leafletItem.put("fileName", filename);
	        leafletItem.put("leafletUrl", leafletWebUrl);

	        List<Map<String, String>> leafletList = new ArrayList<>();
	        leafletList.add(leafletItem);

	        response.setStatusCode("200");
	        response.setMessage("Success");
	        response.setResponse(leafletList);

	        LOG.info("Returned 1 leaflet for productCode: " + productCode);

	    } catch (Exception e) {
	        LOG.error("Error fetching leaflet for productCode: " + requestBody.get("productCode"), e);
	        response.setStatusCode("500");
	        response.setMessage("Server error: " + e.getMessage());
	    }
	    return response;
	}
	
	/**
	 * Convert physical file path to web-accessible URL Example:
	 * D:/TEST/.../pdf/\1772718893074_ENGLISH_Poison Symbol.pdf Ã¢â€ â€™
	 * /synergyQrCodeGen/includes/pdf/1772718893074_ENGLISH_Poison Symbol.pdf
	 */
	private String convertToWebAccessibleUrl(String serverPath) {
		// Adjust these paths based on your actual static resource mapping
		String contextPath = appConfig.getProperty("PDF_ACCESS_URL"); // your app context

		// Extract just the filename (remove drive + folders)
		String fileName = serverPath.replaceAll("^[a-zA-Z]:[/\\\\]+", "") // remove D:/
				.replaceAll(".*[/\\\\]pdf[/\\\\]", ""); // keep only after last pdf/
		String fileUrl = contextPath + fileName;
		LOG.info("fileUrl:::" + fileUrl);
		return fileUrl;
	}

	/**
	 * Extract filename from full path (used for display or logging)
	 */
	private String extractFileName(String path) {
		if (path == null)
			return "unknown.pdf";
		int lastSep = Math.max(path.lastIndexOf('/'), path.lastIndexOf('\\'));
		return lastSep >= 0 ? path.substring(lastSep + 1) : path;
	}
	@RequestMapping(value = "/saveProductMasterDetailsNew", method = RequestMethod.POST, consumes = "multipart/form-data")
	public ResponseDTO saveProductMasterDetailsNew(HttpServletRequest request,
	        @RequestParam("jsonData") String jsonData) {

	    ResponseDTO resp = new ResponseDTO();

	    if (jsonData == null || jsonData.trim().isEmpty()) {
	        resp.setMessage("JSON data is required");
	        resp.setStatusCode("400");
	        resp.setResponse("Missing jsonData");
	        return resp;
	    }

	    MultipartHttpServletRequest multipartRequest = (MultipartHttpServletRequest) request;

	    // Get single files
	    MultipartFile productImage = multipartRequest.getFile("productImage");
	    MultipartFile leafletPDF = multipartRequest.getFile("leafletPDF");   // Single file only

	    // Delegate to service
	    return centralDBService.saveProductMasterDetailsNew(request, jsonData, productImage, leafletPDF);
	}
}
