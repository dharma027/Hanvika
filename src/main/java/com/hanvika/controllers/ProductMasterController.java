package com.hanvika.controllers;

import java.util.List;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.hanvika.dto.ResponseDTO;
import com.hanvika.services.ProductMasterService;

@RestController
@RequestMapping(value = "rest/snrg")
public class ProductMasterController {
	private static final Log LOG = LogFactory.getLog(CentralDBController.class);
	@Autowired
	private ProductMasterService productMasterService;
	@Autowired
	private Properties appConfig;
	@RequestMapping(value = "/uploadProductsDataForCentralDB", method = RequestMethod.POST)
	public ResponseDTO uploadProductsDataForCentralDB(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/uploadProductsDataForCentralDB");
		try {
			resp = productMasterService.uploadProductsDataForCentralDB(resp, jsonData);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return resp;
	}
	
	@RequestMapping(value = "/getProductsDataFromCentralDB", method = RequestMethod.GET)
	public ResponseDTO getProductsDataFromCentralDB() {
		LOG.info("Fetching getProductsDataFromCentralDB:::");
		ResponseDTO resp = new ResponseDTO();
		try {
			resp = productMasterService.getProductsDataFromCentralDB();
		} catch (Exception e) {
			LOG.error("Error in ProductsDataFromCentralDataBase", e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(null);
		}
		return resp;
	}
	
	
	@RequestMapping(value = "/updateProductSyncStatus", method = RequestMethod.POST)
	public ResponseDTO updateProductSyncStatus(@RequestBody List<Long> ids) {

	    LOG.info("updateProductSyncStatus called with ids: " + ids);

	    ResponseDTO resp = new ResponseDTO();

	    try {
	        resp = productMasterService.updateProductSyncStatus(ids);
	    } catch (Exception e) {
	        LOG.error("Error in updateProductSyncStatus", e);
	        resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	        resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	        resp.setResponse(null);
	    }

	    return resp;
	}
	
}
