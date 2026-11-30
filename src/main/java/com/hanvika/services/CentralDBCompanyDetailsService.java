package com.hanvika.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hanvika.dto.CompanyDetailsDTO;
import com.hanvika.dto.CompanyNameDTO;
import com.hanvika.dto.DropDownDTO;
import com.hanvika.dto.ResponseDTO;
import com.hanvika.hibernate.managers.CentralDBCompanyDetailsManager;
import com.hanvika.hibernate.managers.CentralDB_ProductMasterManagers;
import com.hanvika.hibernate.managers.SQLQueryManager;
import com.hanvika.hibernate.models.CentralDBCompanyDetails;
import com.hanvika.utils.DateUtils;
import com.hanvika.utils.StringEncryptionDecryption;

@Service
public class CentralDBCompanyDetailsService {
	
    private static final Log LOG  = LogFactory.getLog(CentralDBCompanyDetailsService.class);

	@Autowired private Properties appConfig;
	@Autowired private CentralDBCompanyDetailsManager centralDBCompanyDetailsManager;
	@Autowired private CentralDB_ProductMasterManagers centralDB_ProductMasterManagers;
	@Autowired private SQLQueryManager sqlQureyManager;
	
	/**
	 * Saving Company, Plant and Line details
	 * @param request
	 * @param jsonData
	 * @return
	 */
	public ResponseDTO saveCompanyDetails(HttpServletRequest request, String jsonData) {
		ResponseDTO resp = new ResponseDTO();

		try
		{
			LOG.info("Entering into saveCompanyDetails");
			CompanyDetailsDTO companyDto = new ObjectMapper().readValue(jsonData, CompanyDetailsDTO.class);
			CentralDBCompanyDetails company =null;
			if(companyDto!=null)
			{
				if(companyDto.getId()>0) {
					company = centralDBCompanyDetailsManager.get(companyDto.getId());
					company.setModifiedOn(DateUtils.getCurrentSystemTimestamp());
					resp.setMessage(appConfig.getProperty("UPDATE_SUCCESS_MESSAGE"));
					resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
					resp.setResponse(appConfig.getProperty("UPDATE_SUCCESS_MESSAGE"));
				}
				else {
					company = new CentralDBCompanyDetails();
					company.setCreatedon(DateUtils.getCurrentSystemTimestamp());
					//company.setSecureKey(StringEncryptionDecryption.encrypt(companyDto.getSecureKey()));
					company.setSecureKey(companyDto.getSecureKey());
					resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
					resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
					resp.setResponse(appConfig.getProperty("SUCCESS_MESSAGE"));
				}
				company.setActive(true);
				company.setCompanyName(companyDto.getCompanyName());
				company.setCompanyId(companyDto.getCompanyId());
				company.setPlantName(companyDto.getPlantName());
				company.setPlantId(companyDto.getPlantId());
				company.setLineName(companyDto.getLineName());
				company.setLineId(companyDto.getLineId());
				company.setModifiedOn(companyDto.getModifiedOn());
				company.setStatus(companyDto.getStatus());
				centralDBCompanyDetailsManager.saveOrUpdate(company);
				
			}
			
		}catch(Exception e)
		{
			LOG.info(""+e.getStackTrace(),e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));

		}
		return resp;
	}

	/**
	 * Getting company details as list
	 * @param response
	 * @param jsonData
	 * @return
	 * @throws JSONException
	 */
	public ResponseDTO getCompaniesList(ResponseDTO response, String jsonData) throws JSONException {
	  	try
	  	{
			List<CentralDBCompanyDetails> companyDetails = centralDBCompanyDetailsManager.getActiveCompanies();
			List<CompanyDetailsDTO> dtoList = new ArrayList<>();
			if(companyDetails!=null && companyDetails.size()>0)
			{
				for(CentralDBCompanyDetails comp:companyDetails)
				{
					CompanyDetailsDTO cdDTO = new CompanyDetailsDTO();
					cdDTO.setId(comp.getId());
			  		cdDTO.setCompanyId(comp.getCompanyId() !=null? comp.getCompanyId() :"");
			  		cdDTO.setCompanyName(comp.getCompanyName() !=null? comp.getCompanyName() :"");
			  		cdDTO.setSecureKey(comp.getSecureKey() !=null? comp.getSecureKey() :"");
			  		cdDTO.setPlantName(comp.getPlantName() !=null? comp.getPlantName() :"");
			  		cdDTO.setPlantId(comp.getPlantId() !=null? comp.getPlantId() :"");
			  		cdDTO.setLineName(comp.getLineName() !=null? comp.getLineName() :"");
			  		cdDTO.setLineId(comp.getLineId() !=null? comp.getLineId() :"");
			  		cdDTO.setModifiedOn(DateUtils.getCurrentSystemTimestamp());
			  		dtoList.add(cdDTO);
				}
			}
			response.setResponse(dtoList);
			response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			response.setMessage(appConfig.getProperty("SUCCESS"));
	  	}catch (Exception e) {
	  		response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setMessage(appConfig.getProperty("OOPS_MESSAGE"));
			LOG.info(""+e.getStackTrace(),e);
		}
		return response;
	}
	
	/**
	 * get company details by company id
	 * @param response
	 * @param jsonData
	 * @return
	 * @throws JSONException
	 */
	public ResponseDTO getCompanyDatailsByCompanyId(ResponseDTO response, String jsonData) throws JSONException {
	  	JSONObject jsonObject = new JSONObject(jsonData);
	  	try
	  	{
		  	String companyCode = jsonObject.getString("companyId");
		  	CentralDBCompanyDetails CompanyDetails = null;

		  	CompanyDetails=getCompanyDetailsByCompanyCode(companyCode);
			CompanyDetailsDTO cdDTO = new CompanyDetailsDTO();
		  	if(CompanyDetails != null) {
		  		cdDTO.setCompanyId(CompanyDetails.getCompanyId() !=null? CompanyDetails.getCompanyId() :"");
		  		cdDTO.setCompanyName(CompanyDetails.getCompanyName() !=null? CompanyDetails.getCompanyName() :"");
		  		cdDTO.setSecureKey(CompanyDetails.getSecureKey() !=null? CompanyDetails.getSecureKey() :"");
		  		cdDTO.setPlantName(CompanyDetails.getPlantName() !=null? CompanyDetails.getPlantName() :"");
		  		cdDTO.setPlantId(CompanyDetails.getPlantId() !=null? CompanyDetails.getPlantId() :"");
		  		cdDTO.setLineName(CompanyDetails.getLineName() !=null? CompanyDetails.getLineName() :"");
		  		cdDTO.setLineId(CompanyDetails.getLineId() !=null? CompanyDetails.getLineId() :"");
		  		cdDTO.setModifiedOn(DateUtils.getCurrentSystemTimestamp());
		  	}
		  	response.setResponse(cdDTO);
		  	response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			response.setMessage(appConfig.getProperty("SUCCESS"));
	  	}catch (Exception e) {
	  		response.setResponse(appConfig.getProperty("OOPS_MESSAGE"));
	  		response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setMessage(appConfig.getProperty("OOPS_MESSAGE"));
			LOG.info(""+e.getStackTrace(),e);
		}
	  	return response;
	}

	private CentralDBCompanyDetails getCompanyDetailsByCompanyCode(String companyCode) {
		
		try 
    	{
    		 return centralDBCompanyDetailsManager.getCompanyDetailsByCompanyCode(companyCode);
		} catch (Exception e) {
			 LOG.info(e.getCause(), e);
			 return null;
		}		
	}
	
	/**
	 * In activate Company
	 * @param request
	 * @param jsonData
	 * @return
	 */
	public ResponseDTO deleteCompany(HttpServletRequest request, String jsonData) {
		ResponseDTO resp = new ResponseDTO();
		try
		{
			JSONObject mainData = new JSONObject(jsonData);
			long id = mainData.getLong("id");
			Long cnt = centralDB_ProductMasterManagers.getRecordCountWithCompanyId(id);
			if(cnt>0) {
				resp.setMessage(appConfig.getProperty("CAN_NOT_DELETE"));
				resp.setStatusCode(appConfig.getProperty("CAN_NOT_DELETE_CODE"));
				resp.setResponse(appConfig.getProperty("CAN_NOT_DELETE"));
			}
			else {
				CentralDBCompanyDetails prod = centralDBCompanyDetailsManager.get(id);
				prod.setModifiedOn(DateUtils.getCurrentSystemTimestamp());
				prod.setActive(false);
				centralDBCompanyDetailsManager.saveOrUpdate(prod);
				
				resp.setMessage(appConfig.getProperty("SUCCESS"));
				resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
				resp.setResponse(appConfig.getProperty("DELETE_SUCCESS"));
			}
		}
		catch(Exception e)
		{
			LOG.info(""+e.getStackTrace(),e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	/**
	 * validating company security key
	 * @param secureKey
	 * @return
	 */
	@SuppressWarnings({ "unlikely-arg-type", "rawtypes" })
	public ResponseDTO validateCompanySecureKey(String secureKey) {

		ResponseDTO resp = new ResponseDTO();

		List SecureKey = centralDBCompanyDetailsManager.validateCompanySecureKey(StringEncryptionDecryption.encrypt(secureKey));
		LOG.info("SecureKey====> "+SecureKey);

		if(SecureKey.equals(""))
		{
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			//resp.setResponse(secureKey);
			
		}else
		{
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
		}
		
		
		return resp;
	}

	/**
	 * getting plants details as list from master data
	 * @param companyCode
	 * @return
	 */
	public ResponseDTO getPlantsListByComapnyCode(String companyCode) {

		ResponseDTO resp = new ResponseDTO();
		List<DropDownDTO> plants=sqlQureyManager.getPlantsListByComapnyCode(companyCode);

		if(plants!=null) {
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setResponse(plants);
		}
		else {
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
		}
		return resp;
	}

	/**
	 * getting line details by company and plant code
	 * @param companyCode
	 * @param plantCode
	 * @return
	 */
	public ResponseDTO getLinesByComapnyCodePlantCode(String companyCode,String plantCode) {

		ResponseDTO resp = new ResponseDTO();
		List<DropDownDTO> lines=sqlQureyManager.getLinesByComapnyCodePlantCode(companyCode,plantCode);

		if(lines!=null) {
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setResponse(lines);
		}
		else {
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
		}
		return resp;
	}

	/**
	 * Getting unique Company details
	 * @param response
	 * @param jsonData
	 * @return
	 * @throws JSONException
	 */
	public ResponseDTO getUniqueCompanies(ResponseDTO response, String jsonData) throws JSONException {
		try {
			List<CompanyNameDTO> companyDetails = centralDBCompanyDetailsManager.getUniqueCompanies();
			List<CompanyNameDTO> dtoList = new ArrayList<>();
			if (companyDetails != null && companyDetails.size() > 0) {
				for (CompanyNameDTO comp : companyDetails) {
					CompanyNameDTO cdDTO = new CompanyNameDTO();
					cdDTO.setCompanyName(comp.getCompanyName() != null ? comp.getCompanyName() : "");
					dtoList.add(cdDTO);
				}
			}
			response.setResponse(dtoList);
			response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			response.setMessage(appConfig.getProperty("SUCCESS"));
		} catch (Exception e) {
			response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setMessage(appConfig.getProperty("OOPS_MESSAGE"));
			LOG.info("" + e.getStackTrace(), e);
		}
		return response;
	}

	/**
	 * getting company code using company name from Master table
	 * @param response
	 * @param companyName
	 * @return
	 * @throws JSONException
	 */
	public ResponseDTO getUniqueCompanyCodeByCompanyName(ResponseDTO response, String companyName) throws JSONException {
		try {
			List<CompanyNameDTO> companyDetails = centralDBCompanyDetailsManager.getUniqueCompanyCodeByCompanyName(companyName);
			List<CompanyNameDTO> dtoList = new ArrayList<>();
			if (companyDetails != null && companyDetails.size() > 0) 
			{
				for (CompanyNameDTO comp : companyDetails) {
					CompanyNameDTO cdDTO = new CompanyNameDTO();
					cdDTO.setCompanyCode(comp.getCompanyCode() != null ? comp.getCompanyCode() : "");
					dtoList.add(cdDTO);
				}
			}
			response.setResponse(dtoList);
			response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			response.setMessage(appConfig.getProperty("SUCCESS"));
		} 
		catch (Exception e) {
			response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setMessage(appConfig.getProperty("OOPS_MESSAGE"));
			LOG.info("" + e.getStackTrace(), e);
		}
		return response;
	}
	/**
	 * getting plants list using company code
	 * @param response
	 * @param companyCode
	 * @return
	 * @throws JSONException
	 */
	public ResponseDTO getUniquePlantsByCompanyCode(ResponseDTO response, String companyCode) throws JSONException {
		try {
			List<CompanyNameDTO> companyDetails = centralDBCompanyDetailsManager.getUniquePlantsByCompanyCode(companyCode);
			List<CompanyNameDTO> dtoList = new ArrayList<>();
			if (companyDetails != null && companyDetails.size() > 0) 
			{
				for (CompanyNameDTO comp : companyDetails) {
					CompanyNameDTO cdDTO = new CompanyNameDTO();
					cdDTO.setPlantName(comp.getPlantName() != null ? comp.getPlantName() : "");
					dtoList.add(cdDTO);
				}
			}
			response.setResponse(dtoList);
			response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			response.setMessage(appConfig.getProperty("SUCCESS"));
		} 
		catch (Exception e) {
			response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setMessage(appConfig.getProperty("OOPS_MESSAGE"));
			LOG.info("" + e.getStackTrace(), e);
		}
		return response;
	}
	/**
	 * getting unique plant code using company and plant name
	 * @param response
	 * @param companyCode
	 * @param plantName
	 * @return
	 * @throws JSONException
	 */
	public ResponseDTO getUniquePlantCodeBycompanyCodeAndPlantName(ResponseDTO response,String companyCode,String plantName) throws JSONException {
		try {
			CentralDBCompanyDetails companyDetails = centralDBCompanyDetailsManager.getUniquePlantCodesBycompanyCodePlantName(companyCode,plantName);		
					CompanyNameDTO cdDTO = new CompanyNameDTO();
					cdDTO.setPlantCode(companyDetails.getPlantId() != null ? companyDetails.getPlantId() : "");						
			response.setResponse(cdDTO);
			response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			response.setMessage(appConfig.getProperty("SUCCESS"));
		} 
		catch (Exception e) {
			response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setMessage(appConfig.getProperty("OOPS_MESSAGE"));
			LOG.info("" + e.getStackTrace(), e);
		}
		return response;
	}	
	
	/**
	 * getting unique line name using company code and plant name
	 * @param response
	 * @param companyCode
	 * @param plantName
	 * @return
	 * @throws JSONException
	 */
	public ResponseDTO getUniqueLineNameBycompanyCodeAndPlantName(ResponseDTO response,String companyCode,String plantName) throws JSONException {
		try {
			List<CompanyNameDTO> companyDetails = centralDBCompanyDetailsManager.getUniqueLineNameBycompanyCodeAndPlantName(companyCode,plantName);
			List<CompanyNameDTO> dtoList = new ArrayList<>();
			if (companyDetails != null && companyDetails.size() > 0) 
			{
				for (CompanyNameDTO comp : companyDetails) {
					CompanyNameDTO cdDTO = new CompanyNameDTO();
					cdDTO.setLineName(comp.getLineName() != null ? comp.getLineName() : "");
					dtoList.add(cdDTO);
				}
			}
			response.setResponse(dtoList);
			response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			response.setMessage(appConfig.getProperty("SUCCESS"));
		} 
		catch (Exception e) {
			response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setMessage(appConfig.getProperty("OOPS_MESSAGE"));
			LOG.info("" + e.getStackTrace(), e);
		}
		return response;
	}
	
	/**
	 * getting unique line code using company code and plant name line name
	 * @param response
	 * @param companyCode
	 * @param plantName
	 * @param lineName
	 * @return
	 * @throws JSONException
	 */
	public ResponseDTO getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(ResponseDTO response,String companyCode,String plantName,String lineName) throws JSONException {
		try {
			CentralDBCompanyDetails companyDetails = centralDBCompanyDetailsManager.getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(companyCode,plantName,lineName);		
					CompanyNameDTO cdDTO = new CompanyNameDTO();
					cdDTO.setLineCode(companyDetails.getLineId() != null ? companyDetails.getLineId() : "");						
			response.setResponse(cdDTO);
			response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			response.setMessage(appConfig.getProperty("SUCCESS"));
		} catch (Exception e) {
			response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setMessage(appConfig.getProperty("OOPS_MESSAGE"));
			LOG.info("" + e.getStackTrace(), e);
		}
		return response;
	}

}
