package com.hanvika.controllers;

import java.sql.Timestamp;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.hanvika.dto.ResponseDTO;
import com.hanvika.services.CentralDBService;
import com.hanvika.utils.DateUtils;
import com.hanvika.web.services.RequestResponseLogService;



@RestController
@RequestMapping(value="/generate")
public class UniqueCodeGeneratorController {

	private static final Log LOG = LogFactory.getLog(UniqueCodeGeneratorController.class);
	@Autowired private CentralDBService centralDBService;
	@Autowired private RequestResponseLogService requestResponseLogService;
	
	@RequestMapping(value = "/generateUniqueCodeMaster", method = RequestMethod.POST)
	public ResponseDTO generateUniqueCodeMaster(HttpServletRequest request, @RequestBody String jsonData) {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/generateUniqueCodeMaster");
    	try
    	{
    		Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
    		resp = centralDBService.generateUniqueCodeMaster(resp,jsonData);
    		Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
    		requestResponseLogService.saveRequestResponse("/generateUniqueCodeMaster", jsonData, resp.getResponse().toString(),reqOn, respOn, resp.getStatusCode());
    	}
    	catch(Exception e)
    	{
    		LOG.info(e.getCause(), e);
    	}
    	return resp;
	}
	
	
	@RequestMapping(value = "/generateSecondaryUniqueCodeMaster", method = RequestMethod.POST)
	public ResponseDTO generateSecondaryUniqueCodeMaster(HttpServletRequest request, @RequestBody String jsonData) {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("/generateSecondaryUniqueCodeMaster");
    	try
    	{
    		Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
    		resp = centralDBService.generateSecondaryUniqueCodeMaster(resp,jsonData);
    		Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
    		requestResponseLogService.saveRequestResponse("/generateSecondaryUniqueCodeMaster", jsonData, resp.getResponse().toString(),reqOn, respOn, resp.getStatusCode());
    	}
    	catch(Exception e)
    	{
    		LOG.info(e.getCause(), e);

    	}
    	return resp;
	}
	
}
