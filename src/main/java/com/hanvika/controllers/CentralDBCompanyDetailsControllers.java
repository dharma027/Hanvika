package com.hanvika.controllers;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hanvika.custom.exceptionHandler.UserDefinedException;
import com.hanvika.dto.ResponseDTO;
import com.hanvika.services.CentralDBCompanyDetailsService;
import com.hanvika.services.CentralDBService;
import com.hanvika.web.services.DashboardService;

@RestController
@RequestMapping(value = "/rest/centralDB/Company") // Company
public class CentralDBCompanyDetailsControllers {

	private static final Log LOG = LogFactory.getLog(CentralDBCompanyDetailsControllers.class);
	@Autowired
	private CentralDBCompanyDetailsService companyService;
	@Autowired
	private DashboardService dashboardService;
	@Autowired
	private CentralDBService centralDBService;

	@RequestMapping(value = "/saveCompanyDetails", method = RequestMethod.POST)
	public ResponseDTO saveCompanyDetails(HttpServletRequest request, @RequestBody String jsonData)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
			LOG.info("/saveCompanyDetails");
			if(jsonData!=null)
			resp = companyService.saveCompanyDetails(request, jsonData);
			else
				throw new UserDefinedException("Invalid Data", "Please check the data");
		return resp;
	}

	@RequestMapping(value = "/getCompaniesList", method = RequestMethod.POST)
	public ResponseDTO getCompaniesList(@RequestBody String jsonData) throws JSONException {
		LOG.info("/getCompaniesList");
		ResponseDTO response = new ResponseDTO();
		try {
			response = companyService.getCompaniesList(response, jsonData);
		} catch (Exception e) {
			LOG.info(e.getStackTrace(), e);

		}
		return response;
	}

	@RequestMapping(value = "/getCompanyDatailsByCompanyId", method = RequestMethod.POST)
	public ResponseDTO getCompanyDatailsByCompanyId(@RequestBody String jsonData) throws JSONException {
		LOG.info("/getCompanyDatailsByCompanyId");
		ResponseDTO response = new ResponseDTO();
		response = companyService.getCompanyDatailsByCompanyId(response, jsonData);
		return response;
	}

	@RequestMapping(value = "/deleteCompany", method = RequestMethod.POST)
	public ResponseDTO deleteCompany(HttpServletRequest request, @RequestBody String jsonData) throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		try {
			LOG.info("/deleteCompany");
			resp = companyService.deleteCompany(request, jsonData);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/validateCompanySecureKey", method = RequestMethod.GET)
	public ResponseDTO validateCompanySecureKey(@RequestParam("SecureKey") String secureKey) throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		try {
			LOG.info("/validateCompanySecureKey");
			resp = companyService.validateCompanySecureKey(secureKey);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/getPlantsListByComapnyCode", method = RequestMethod.GET)
	public ResponseDTO getPlantsListByComapnyCode(@RequestParam("companyCode") String companyCode)
			throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		try {
			LOG.info("/getPlantsListByComapnyCode");
			resp = companyService.getPlantsListByComapnyCode(companyCode);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return resp;
	}

	@RequestMapping(value = "/getLinesByComapnyCodePlantCode", method = RequestMethod.GET)
	public ResponseDTO getLinesByComapnyCodePlantCode(@RequestParam("companyCode") String companyCode,
			@RequestParam("plantCode") String plantCode) throws JSONException {
		ResponseDTO resp = new ResponseDTO();

		try {
			LOG.info("/getLinesByComapnyCodePlantCode");
			resp = companyService.getLinesByComapnyCodePlantCode(companyCode, plantCode);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);

		}
		return resp;
	}

	@RequestMapping(value = "/getUniqueCompanies", method = RequestMethod.POST)
	public ResponseDTO getUniqueCompanies(@RequestBody(required = false) String jsonData) throws JSONException {
		LOG.info("/getUniqueCompanies");

		ResponseDTO response = new ResponseDTO();
		try {
			response = companyService.getUniqueCompanies(response, jsonData);
		} catch (Exception e) {
			LOG.info(e.getStackTrace(), e);

		}
		return response;
	}

	@RequestMapping(value = "/getUniqueCompanyCodeByCompanyName", method = RequestMethod.POST)
	public ResponseDTO getUniqueCompanyCodeByCompanyName(@RequestParam("companyName") String companyName)
			throws JSONException {
		LOG.info("/getUniqueCompanyCodeByCompanyName");

		ResponseDTO response = new ResponseDTO();
		try {
			response = companyService.getUniqueCompanyCodeByCompanyName(response, companyName);
		} catch (Exception e) {
			LOG.info(e.getStackTrace(), e);
		}
		return response;
	}

	@RequestMapping(value = "/getUniquePlantsByCompanyCode", method = RequestMethod.POST)
	public ResponseDTO getUniquePlantsByCompanyCode(@RequestParam("companyCode") String companyCode)
			throws JSONException {
		LOG.info("/getUniquePlantsByCompanyCode");
		ResponseDTO response = new ResponseDTO();
		try {
			response = companyService.getUniquePlantsByCompanyCode(response, companyCode);
		} catch (Exception e) {
			LOG.info(e.getStackTrace(), e);

		}
		return response;
	}

	@RequestMapping(value = "/getUniquePlantCodeBycompanyCodeAndPlantName", method = RequestMethod.GET)
	public ResponseDTO getUniquePlantCodeBycompanyCodeAndPlantName(@RequestParam("companyCode") String companyCode,
			@RequestParam("plantName") String plantName) throws JSONException {
		LOG.info("/getUniquePlantCodeBycompanyCodeAndPlantName");

		ResponseDTO response = new ResponseDTO();
		try {
			response = companyService.getUniquePlantCodeBycompanyCodeAndPlantName(response, companyCode, plantName);
		} catch (Exception e) {
			LOG.info(e.getStackTrace(), e);

		}
		return response;
	}

	@RequestMapping(value = "/getUniqueLineNameBycompanyCodeAndPlantName", method = RequestMethod.POST)
	public ResponseDTO getUniqueLineNameBycompanyCodeAndPlantNameAndPlantCode(
			@RequestParam("companyCode") String companyCode, @RequestParam("plantName") String plantName)
			throws JSONException {
		LOG.info("/getUniqueLineNameBycompanyCodeAndPlantName");

		ResponseDTO response = new ResponseDTO();
		try {
			response = companyService.getUniqueLineNameBycompanyCodeAndPlantName(response, companyCode, plantName);
		} catch (Exception e) {
			LOG.info(e.getStackTrace(), e);

		}
		return response;
	}

	@RequestMapping(value = "/getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName", method = RequestMethod.POST)
	public ResponseDTO getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(
			@RequestParam("companyCode") String companyCode, @RequestParam("plantName") String plantName,
			@RequestParam("lineName") String lineName) throws JSONException {
		LOG.info("/getUniqueLineCodeByPlantCodeAndCompanyNameAndcompanyCode");

		ResponseDTO response = new ResponseDTO();
		try {
			response = companyService.getUniqueLineCodeBycompanyCodeAndPlantNameAndLineName(response, companyCode,
					plantName, lineName);
		} catch (Exception e) {
			LOG.info(e.getStackTrace(), e);

		}
		return response;
	}

	// Dashboard
	@RequestMapping(value = "/getDashBoardDetails", method = RequestMethod.GET)
	public ResponseDTO getDashBoardDetails() throws JSONException {
		LOG.info("/getDashBoardDetails");
		ResponseDTO resp = new ResponseDTO();
		try {
			resp = dashboardService.getDashBoardDetails(resp);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);

		}
		return resp;
	}

	@RequestMapping(value = "/getAllYears", method = RequestMethod.GET)
	public ResponseDTO getAllYears(HttpServletRequest request) throws JSONException {
		ResponseDTO resp = new ResponseDTO();
		try {
			LOG.info("/getAllYears");
			resp = centralDBService.getAllYears(request);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);

		}
		return resp;
	}

	@RequestMapping(value = "/getDashBoardDetailsByYear", method = RequestMethod.GET)
	public ResponseDTO getDashBoardDetailsByYear(@RequestParam("year") String year) throws JSONException {
		LOG.info("/getDashBoardSecondaryDetailsByYear");

		ResponseDTO resp = new ResponseDTO();
		try {
			resp = dashboardService.getDashBoardDetailsByYear(resp, year);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);

		}
		return resp;
	}

}
