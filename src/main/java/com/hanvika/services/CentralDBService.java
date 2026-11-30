package com.hanvika.services;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.concurrent.ThreadLocalRandom;
import javax.sql.DataSource;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.codehaus.jackson.map.ObjectMapper;
import org.hibernate.Session;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.hanvika.dto.CentralDBUrlAccessUserDTO;
import com.hanvika.dto.CentralDB_ProductMasterDTO;
import com.hanvika.dto.CentralDB_UniqueCodeMasterDTO;
import com.hanvika.dto.CompanyDetailsDTO;
import com.hanvika.dto.DashBoardDTO;
import com.hanvika.dto.PrimarySecondaryMappingDataDetailsSyncDTO;
import com.hanvika.dto.PrintDataDetailsSyncDTO;
import com.hanvika.dto.ProductDetailsDTO;
import com.hanvika.dto.ProductionPlanDTO;
import com.hanvika.dto.ResponseDTO;
import com.hanvika.dto.SyncListDTO;
import com.hanvika.dto.UniqueCodesDTO;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.managers.CentralDBCompanyDetailsManager;
import com.hanvika.hibernate.managers.CentralDBSecondaryUniqueCodeLotsManager;
import com.hanvika.hibernate.managers.CentralDBSecondaryUniqueCodeMasterManager;
import com.hanvika.hibernate.managers.CentralDBUniqueCodeLotsManager;
import com.hanvika.hibernate.managers.CentralDBUniqueCodeMasterManager;
import com.hanvika.hibernate.managers.CentralDBUrlAccessUserManager;
import com.hanvika.hibernate.managers.CentralDB_ProductMasterManagers;
import com.hanvika.hibernate.managers.CentralDB_StateMasterManager;
import com.hanvika.hibernate.managers.PrimarySecondaryMappingPrintedDataDetailsSyncManager;
import com.hanvika.hibernate.managers.PrintedDataDetailsSyncManager;
import com.hanvika.hibernate.managers.SQLQueryManager;
import com.hanvika.hibernate.managers.SecondaryPrintedDataDetailsSyncManager;
import com.hanvika.hibernate.models.CentralDBCompanyDetails;
import com.hanvika.hibernate.models.CentralDBUrlAccessUser;
import com.hanvika.hibernate.models.CentralDB_ProductMaster;
import com.hanvika.hibernate.models.CentralDB_SecondaryUniqueCodeLots;
import com.hanvika.hibernate.models.CentralDB_SecondaryUniqueCodeMaster;
import com.hanvika.hibernate.models.CentralDB_StateMaster;
import com.hanvika.hibernate.models.CentralDB_UniqueCodeLots;
import com.hanvika.hibernate.models.CentralDB_UniqueCodeMaster;

import com.hanvika.hibernate.models.PrimarySecondaryMappingDataDetailsSync;
import com.hanvika.hibernate.models.PrintedDataDetailsSync;
import com.hanvika.hibernate.models.SchedulerLog;
import com.hanvika.hibernate.models.SecondaryPrintedDataDetailsSync;
import com.hanvika.utils.DateUtils;
import com.hanvika.utils.FileUtils;
import com.hanvika.utils.SFTPUtils;
import com.hanvika.utils.StringUtils;
import com.fasterxml.jackson.core.JsonProcessingException;

import au.com.bytecode.opencsv.CSVWriter;

@Service
public class CentralDBService {

	private static final Log LOG = LogFactory.getLog(CentralDBService.class);

	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;
	@Autowired
	private Properties appConfig;
	@Autowired
	private CentralDB_ProductMasterManagers centralDBProductMasterManagers;
	@Autowired
	private CentralDBUniqueCodeMasterManager centralDBUniqueCodeMasterManager;
	@Autowired
	private CentralDBCompanyDetailsManager centralDBCompanyDetailsManager;
	@Autowired
	private PrintedDataDetailsSyncManager printedDataDetailsSyncManager;
	@Autowired
	private CentralDBUniqueCodeLotsManager centralDBCompanyUniqueCodeHeaderManager;
	@Autowired
	private CentralDBSecondaryUniqueCodeLotsManager centralDBCompanySecondaryUniqueCodeHeaderManager;
	@Autowired
	private CentralDBSecondaryUniqueCodeMasterManager centralDBSecondaryUniqueCodeMasterManager;
	@Autowired
	private CentralDBUrlAccessUserManager centralDBUrlAccessUserManager;
	@Autowired
	private SecondaryPrintedDataDetailsSyncManager secondaryPrintedDataDetailsSyncManager;
	@Autowired
	private PrimarySecondaryMappingPrintedDataDetailsSyncManager primarySecondaryMappingPrintedDataDetailsSyncManager;
	@Autowired
	private SQLQueryManager sqlQueryManager;
	@Autowired
	private CentralDB_StateMasterManager stateMasterManager;
	@Autowired
	private APIService apiService;
	@Autowired
	private DataSource dataSource;

	private static final char[] ALPHANUMERIC_CHARS = "1234567890ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();

	private String generateFastRandomString14() {
		char[] chars = new char[14];
		ThreadLocalRandom random = ThreadLocalRandom.current();
		for (int i = 0; i < 14; i++) {
			chars[i] = ALPHANUMERIC_CHARS[random.nextInt(ALPHANUMERIC_CHARS.length)];
		}
		return new String(chars);
	}

	private String safeTrim(String value) {
		return (value != null) ? value.trim() : null;
	}

	/**
	 * Getting product details from Master Table
	 * 
	 * @param request
	 * @param jsonData
	 * @return
	 */
	public ResponseDTO getProductMasterDetails(HttpServletRequest request, String jsonData) {
		ResponseDTO resp = new ResponseDTO();
		try {
			CentralDB_ProductMasterDTO centralDto = new ObjectMapper().readValue(jsonData,
					CentralDB_ProductMasterDTO.class);
			if (centralDto.getSecurityKey() != null) {
				CentralDB_ProductMaster central = null;
				CentralDBCompanyDetails comp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyCode(centralDto.getCompanyCode());
				if (centralDto.getSecurityKey().equalsIgnoreCase(comp.getSecureKey())) {
					central = centralDBProductMasterManagers.getRecordWithProductAndGtin(
							centralDto.getProductName().trim(), centralDto.getGtinNumber().trim(),
							centralDto.getCompanyCode().trim());
					if (central != null) {
						centralDto.setProductName(central.getProductName());
						centralDto.setPackSize(central.getPackSize());
						centralDto.setPackUnit(central.getPackUnit());
						// centralDto.setGtinNumber(central.getGtinNumber());
						centralDto.setMrp(central.getMrp());
						centralDto.setAntidoteStatement(central.getAntidoteStatement());
						centralDto.setCautionarySymbol(central.getCautionarySymbol());
						// centralDto.setCompanyCode(central.getCompanyDetails().getCompanyId());
						// centralDto.setEfDt(DateUtils.formatFromTimestamp(central.getEffectiveFromDate(),
						// "yyyy-MM-dd"));
						centralDto.setManufacturerName(central.getManufacturerName());
						centralDto.setCustomerCareDetails(central.getCustomerCareDetails());
						centralDto.setMarketedBy(central.getMarketedBy());
						centralDto.setRegistrationNo(central.getRegistratonNumber());
					}
					resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
					resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
					resp.setResponse(centralDto);
				} else {
					resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
					resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
					resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
				}
			} else {
				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
			}
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	// @Transactional
	// public synchronized ResponseDTO uploadDataForCentralDB(ResponseDTO resp,
	// String requestJson) {
	// LOG.info("[UPLOAD_DATA] Request received: " + requestJson);
	// try {
	// SyncListDTO dtoList = new ObjectMapper().readValue(requestJson,
	// SyncListDTO.class);
	// List<String> respIds = new ArrayList<>();
	//
	// if (dtoList == null || dtoList.getSyncList().isEmpty()) {
	// LOG.warn("[UPLOAD_DATA] Empty or null sync list received.");
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Sync list is empty.");
	// return resp;
	// }
	//
	// LOG.info("[UPLOAD_DATA] SyncList Size: " + dtoList.getSyncList().size());
	//
	// CentralDBCompanyDetails cenDBcomp =
	// centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
	// dtoList.getCompanyCode(), dtoList.getPlantCode(), dtoList.getLineCode());
	//
	// if (cenDBcomp == null) {
	// LOG.error("[UPLOAD_DATA] Company details not found for given codes.");
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Company details not found.");
	// return resp;
	// }
	//
	// LOG.info("[UPLOAD_DATA] Validating security key for plant: " +
	// cenDBcomp.getPlantName());
	//
	// if (!dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
	// LOG.error("[UPLOAD_DATA] Invalid security key provided.");
	// resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// return resp;
	// }
	//
	// for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
	// try {
	// long cnt =
	// printedDataDetailsSyncManager.getRecordCountByUIDCode(prnData.getUidCode());
	// if (cnt == 0) {
	// PrintedDataDetailsSync psysc = new PrintedDataDetailsSync();
	// psysc.setActive(true);
	// psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
	// psysc.setDateOfTest(prnData.getDateOfTest());
	// psysc.setUidCode(prnData.getUidCode());
	// psysc.setSerialNumber(prnData.getSerialNo());
	// psysc.setStatus(prnData.getStatus());
	// psysc.setProductName(prnData.getProductName());
	//
	// psysc.setBatchNumber(prnData.getBatchNumber());
	// psysc.setPackSize(prnData.getPackSize());
	// psysc.setPackUnit(prnData.getPackUnit());
	// psysc.setMrp(prnData.getMrp());
	// psysc.setUnitPrice(prnData.getUnitPrice());
	// psysc.setUrl(prnData.getUrl());
	// psysc.setCustomerCode(prnData.getCustomerCode());
	// psysc.setPlantName(prnData.getPlantName());
	// psysc.setLineName(prnData.getLineName());
	// // psysc.setSkuCode(prnData.getSkuCode());
	// psysc.setUsed(prnData.getUsed());
	// psysc.setYearOfUsage(prnData.getYearOfUsage());
	// psysc.setUidBy(prnData.getUidBy());
	// psysc.setUseShortUrl(prnData.getUseShortUrl());
	// psysc.setShortUrl(prnData.getShortUrl());
	// psysc.setProductionPlanId(prnData.getProductionPlanId());
	// psysc.setUserId(prnData.getUserId());
	// psysc.setManufactureDate(prnData.getManufactureDate());
	// psysc.setExpiryDate(prnData.getExpiryDate());
	//
	// psysc.setCodesYear(prnData.getCodesYear());
	// psysc.setCompanyName(prnData.getCompanyName());
	// psysc.setLineCode(prnData.getLineCode());
	// psysc.setPlantCode(prnData.getPlantCode());
	// psysc.setPrintJobId(prnData.getPrintJobId());
	// psysc.setPrintedOn(prnData.getPrintedOn());
	// psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());
	// psysc.setPrintedUserId(prnData.getPrintedUserId());
	// psysc.setUsed(prnData.getUsed());
	// psysc.setUserId(prnData.getUserId());
	// psysc.setNoOfPackets(prnData.getNoOfPackets());
	// psysc.setUsedDate(prnData.getUsedDate());
	// psysc.setYearOfUsage(prnData.getYearofUsage());
	// psysc.setCodesYear(prnData.getCodesYear());
	// // psysc.setUsedDate(prnData.getUsedDate());
	// psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());
	// printedDataDetailsSyncManager.saveOrUpdate(psysc);
	// respIds.add(prnData.getId() + "");
	// // LOG.info("[UPLOAD_DATA] Successfully inserted UID: " +
	// prnData.getUidCode());
	// } else {
	// LOG.info("[UPLOAD_DATA] UID already exists in database: " +
	// prnData.getUidCode());
	// respIds.add(prnData.getId() + "");
	// }
	// } catch (Exception e) {
	// LOG.error("[UPLOAD_DATA] Error processing UID: " + prnData.getUidCode(), e);
	// }
	// }
	//
	// String responseIds =
	// org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
	// LOG.info("[UPLOAD_DATA] Response IDs: " + responseIds);
	//
	// resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
	// resp.setResponse(responseIds);
	// } catch (Exception e) {
	// LOG.error("[UPLOAD_DATA] Exception in method: ", e);
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
	// }
	//
	// LOG.info("[UPLOAD_DATA] Upload process completed.");
	// return resp;
	// }

	/**
	 * Saving job wise printed codes with product details in production data table
	 * 
	 * @param resp
	 * @param requestJson
	 * @return
	 */

	// @Transactional
	// public synchronized ResponseDTO syncPrintedDataToCentralDB(ResponseDTO resp,
	// String requestJson) {
	// try {
	// LOG.info("[SYNC_PRINTED_DATA] Request Received: " + requestJson);
	// SyncListDTO dtoList = new ObjectMapper().readValue(requestJson,
	// SyncListDTO.class);
	// List<String> respIds = new ArrayList<>();
	//
	// if (dtoList == null || dtoList.getSyncList() == null ||
	// dtoList.getSyncList().isEmpty()) {
	// LOG.warn("[SYNC_PRINTED_DATA] Sync list is empty.");
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Sync list is empty.");
	// return resp;
	// }
	//
	// LOG.info("[SYNC_PRINTED_DATA] Sync List Size: " +
	// dtoList.getSyncList().size());
	//
	// CentralDBCompanyDetails cenDBcomp =
	// centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
	// dtoList.getCompanyCode(), dtoList.getPlantCode(), dtoList.getLineCode());
	//
	// if (cenDBcomp == null) {
	// LOG.warn("[SYNC_PRINTED_DATA] Invalid company/plant/line code.");
	// resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// return resp;
	// }
	//
	// LOG.info("[SYNC_PRINTED_DATA] Plant Found: " + cenDBcomp.getPlantName());
	//
	// if (!dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
	// LOG.warn("[SYNC_PRINTED_DATA] Invalid Security Key for company:" +
	// dtoList.getCompanyCode());
	// resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// return resp;
	// }
	//
	// for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
	// try {
	// long cnt =
	// printedDataDetailsSyncManager.getRecordCountByUIDCode(prnData.getUidCode());
	// SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
	// SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy");
	//
	// String mfgDate = "";
	// String expDate = "";
	//
	// if (prnData.getManufactureDate() != null) {
	// Date mfg = inputFormat.parse(prnData.getManufactureDate().toString());
	// mfgDate = outputFormat.format(mfg);
	// }
	//
	// if (prnData.getExpiryDate() != null) {
	// Date exp = inputFormat.parse(prnData.getExpiryDate().toString());
	// expDate = outputFormat.format(exp);
	// }
	// if (cnt == 0) {
	// PrintedDataDetailsSync psysc = new PrintedDataDetailsSync();
	//
	// psysc.setActive(true);
	// psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
	// psysc.setDateOfTest(prnData.getDateOfTest());
	// psysc.setUidCode(prnData.getUidCode());
	// psysc.setSerialNumber(prnData.getSerialNo());
	// psysc.setStatus(prnData.getStatus());
	// psysc.setProductName(prnData.getProductName());
	//
	// psysc.setBatchNumber(prnData.getBatchNumber());
	// psysc.setPackSize(prnData.getPackSize());
	// psysc.setPackUnit(prnData.getPackUnit());
	// psysc.setMrp(prnData.getMrp());
	// psysc.setUnitPrice(prnData.getUnitPrice());
	// psysc.setUrl(prnData.getUrl());
	// psysc.setCustomerCode(prnData.getCustomerCode());
	// psysc.setPlantName(prnData.getPlantName());
	// psysc.setLineName(prnData.getLineName());
	// // psysc.setSkuCode(prnData.getSkuCode());
	// psysc.setUsed(prnData.getUsed());
	// psysc.setYearOfUsage(prnData.getYearOfUsage());
	// psysc.setUidBy(prnData.getUidBy());
	// psysc.setUseShortUrl(prnData.getUseShortUrl());
	// psysc.setShortUrl(prnData.getShortUrl());
	// psysc.setProductionPlanId(prnData.getProductionPlanId());
	// psysc.setUserId(prnData.getUserId());
	// psysc.setManufactureDate(mfgDate);// 05-03-2026
	// psysc.setExpiryDate(expDate);// 05-03-2026
	//
	// psysc.setCodesYear(prnData.getCodesYear());
	// psysc.setCompanyName(prnData.getCompanyName());
	// psysc.setLineCode(prnData.getLineCode());
	// psysc.setPlantCode(prnData.getPlantCode());
	// psysc.setPrintJobId(prnData.getPrintJobId());
	// psysc.setPrintedOn(prnData.getPrintedOn());
	// psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());
	// psysc.setPrintedUserId(prnData.getPrintedUserId());
	// psysc.setUsed(prnData.getUsed());
	// psysc.setUserId(prnData.getUserId());
	// psysc.setNoOfPackets(prnData.getNoOfPackets());
	// psysc.setUsedDate(prnData.getUsedDate());
	// psysc.setYearOfUsage(prnData.getYearofUsage());
	// psysc.setCodesYear(prnData.getCodesYear());
	// // psysc.setUsedDate(prnData.getUsedDate());
	// psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());
	// printedDataDetailsSyncManager.saveOrUpdate(psysc);
	// respIds.add(prnData.getId() + "");
	// } else {
	// LOG.info("[SYNC_PRINTED_DATA] UID already exists:" + prnData.getUidCode());
	// respIds.add(prnData.getId() + "");
	// }
	// } catch (Exception e) {
	// LOG.error("[SYNC_PRINTED_DATA] Error processing UID:" + prnData.getUidCode(),
	// e);
	// }
	// }
	//
	// String ResopnseIds =
	// org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
	// LOG.info("[SYNC_PRINTED_DATA] Response IDs:" + ResopnseIds);
	//
	// resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
	// resp.setResponse(ResopnseIds);
	// } catch (Exception e) {
	// LOG.error("[SYNC_PRINTED_DATA] Unexpected Error: ", e);
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
	// }
	// return resp;
	// }

	/**
	 * Check and update Secondary printing data
	 * 
	 * @param resp
	 * @param requestJson
	 * @return
	 */
	@Transactional
	public synchronized ResponseDTO checkAndUpdateSecondarySyncPrintedRecords(ResponseDTO resp, String requestJson) {
		try {
			LOG.info("checkAndUpdateSecondarySyncPrintedRecords_request==>" + requestJson);
			SyncListDTO dtoList = new ObjectMapper().readValue(requestJson, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();
			LOG.info("2_dtoList_request==>" + dtoList.toString());
			if (dtoList != null && dtoList.getSyncList().size() > 0) {
				CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyPlantLineCode(dtoList.getCompanyCode(), dtoList.getPlantCode(),
								dtoList.getLineCode());
				if (dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
					for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
						long cnt = secondaryPrintedDataDetailsSyncManager.getRecordCountByUIDCode(prnData.getUidCode());
						if (cnt > 0) {
							respIds.add(prnData.getId() + "");
						} else {
							SecondaryPrintedDataDetailsSync psysc = new SecondaryPrintedDataDetailsSync();
							psysc.setActive(true);
							psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());

							psysc.setMrp(prnData.getMrp());
							psysc.setUidCode(prnData.getUidCode());
							psysc.setUrl(prnData.getUrl());
							psysc.setStatus(prnData.getStatus());
							psysc.setSerialNumber(prnData.getSerialNo());

							psysc.setTotalNetWeight(prnData.getTotalNetWeight());

							psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());

							psysc.setPlantCode(prnData.getPlantCode());
							psysc.setPrintedOn(prnData.getPrintedOn());
							psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());
							psysc.setPrintJobId(prnData.getPrintJobId());
							try {
								secondaryPrintedDataDetailsSyncManager.saveOrUpdate(psysc);
								respIds.add(prnData.getId() + "");
							} catch (Exception e) {

							}
						}
					}
				} else {
					resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
					resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
					resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
					return resp;
				}
			}
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			String territoryIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
			resp.setResponse(territoryIds);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	@SuppressWarnings("unused")
	@Transactional
	public synchronized ResponseDTO uploadSecondaryDataForCentralDB(ResponseDTO resp, String requestJson) {
		try {
			LOG.info("uploadSecondaryDataForCentralDB_request==>" + requestJson);

			// Deserialize the JSON request to a SyncListDTO object
			SyncListDTO dtoList = new ObjectMapper().readValue(requestJson, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();
			LOG.info("dtoList_request==>" + dtoList.toString());

			// Check if dtoList and its SyncList are valid
			if (dtoList != null && !dtoList.getSyncList().isEmpty()) {
				// Fetch company details by company, plant, and line code
				CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyPlantLineCode(dtoList.getCompanyCode(), dtoList.getPlantCode(),
								dtoList.getLineCode());

				// Validate security key
				if (dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
					for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
						// Check if UID code already exists
						long cnt = secondaryPrintedDataDetailsSyncManager.getRecordCountByUIDCode(prnData.getUidCode());
						if (cnt == 0) {
							// Create a new SecondaryPrintedDataDetailsSync object and set the updated keys
							SecondaryPrintedDataDetailsSync psysc = new SecondaryPrintedDataDetailsSync();
							psysc.setActive(true);
							psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
							psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());
							psysc.setLineCode(prnData.getLineCode());
							// psysc.setDateOfTest(prnData.getDateOfTest());
							psysc.setMrp(prnData.getMrp());
							psysc.setUidCode(prnData.getUidCode());
							psysc.setUrl(prnData.getUrl());
							psysc.setStatus(prnData.getStatus());
							psysc.setSerialNumber(prnData.getSerialNo());
							psysc.setTotalNetWeight(prnData.getTotalNetWeight());
							psysc.setPlantCode(prnData.getPlantCode());
							psysc.setPrintedOn(prnData.getPackedOn());
							psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());
							psysc.setPrintJobId(prnData.getPrintJobId());
							psysc.setCodesYear(prnData.getCodesYear());
							psysc.setBatchNumber(prnData.getBatchNumber());

							try {
								// Save or update the data
								secondaryPrintedDataDetailsSyncManager.saveOrUpdate(psysc);
								respIds.add(prnData.getId() + "");
							} catch (Exception e) {
								LOG.error("Error while saving/updating secondary printed data: ", e);
							}
						} else {
							// UID code already exists, add to response IDs
							LOG.info("UID_Already_inserted_into_Secondary_Production_Data_Table ==> "
									+ prnData.getUidCode());
							respIds.add(prnData.getId() + "");
						}
					}
				} else {
					// Invalid security key
					resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
					resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
					resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
					return resp;
				}
			}

			// Successful response
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			String territoryIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
			LOG.info("Response_Secondary_ID's ==> " + territoryIds);
			resp.setResponse(territoryIds);
		} catch (Exception e) {
			// Handle exceptions
			LOG.error("Error in uploadSecondaryDataForCentralDB: ", e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}

		return resp;
	}

	/**
	 * Saving Secondary printed data
	 * 
	 * @param resp
	 * @param requestJson
	 * @return
	 */
	@Transactional
	public synchronized ResponseDTO syncSecondaryPrintedDataToCentralDB(ResponseDTO resp, String requestJson) {
		try {
			LOG.info("[SYNC_SECONDARY_PRINTED_DATA] Request Received: " + requestJson);
			SyncListDTO dtoList = new ObjectMapper().readValue(requestJson, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();
			if (dtoList == null || dtoList.getSyncList() == null || dtoList.getSyncList().isEmpty()) {
				LOG.warn("[SYNC_SECONDARY_PRINTED_DATA] Sync list is empty.");
				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse("Sync list is empty.");
				return resp;
			}
			LOG.info("[SYNC_SECONDARY_PRINTED_DATA] Sync List Size: " + dtoList.getSyncList().size());
			CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
					dtoList.getCompanyCode(), dtoList.getPlantCode(), dtoList.getLineCode());
			if (cenDBcomp == null) {
				LOG.warn("[SYNC_SECONDARY_PRINTED_DATA] Invalid company/plant/line code.");
				resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
				return resp;
			}
			LOG.info("[SYNC_SECONDARY_PRINTED_DATA] Plant Found: " + cenDBcomp.getPlantName());
			if (!dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
				LOG.warn("[SYNC_SECONDARY_PRINTED_DATA] Invalid Security Key for company: " + dtoList.getCompanyCode());
				resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
				return resp;
			}

			for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
				try {
					long cnt = secondaryPrintedDataDetailsSyncManager.getRecordCountByUIDCode(prnData.getUidCode());
					if (cnt == 0) {
						SecondaryPrintedDataDetailsSync psysc = new SecondaryPrintedDataDetailsSync();
						psysc.setActive(true);
						psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
						psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());

						psysc.setCompanyName(dtoList.getCompanyCode());

						psysc.setPlantCode(prnData.getPlantCode());
						psysc.setLineCode(prnData.getLineCode());

						psysc.setCustomerCode(prnData.getCustomerCode());
						psysc.setPlantName(prnData.getPlantName());
						psysc.setLineName(prnData.getLineName());

						psysc.setPackSize(prnData.getPackSize());
						psysc.setPackUnit(prnData.getPackUnit());

						psysc.setBatchNumber(prnData.getBatchNumber());

						psysc.setManufactureDate(prnData.getManufactureDate());
						psysc.setExpiryDate(prnData.getExpiryDate());

						psysc.setMrp(prnData.getMrp());
						psysc.setUnitPrice(prnData.getUnitPrice());

						psysc.setUidCode(prnData.getUidCode());
						psysc.setUrl(prnData.getUrl());
						psysc.setStatus(prnData.getStatus());

						psysc.setSerialNumber(prnData.getSerialNo());

						psysc.setPrintedOn(prnData.getPrintedOn());
						psysc.setPrintedUserId(prnData.getUserId());

						psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());

						psysc.setPrintJobId(prnData.getPrintJobId());

						psysc.setCodesYear(prnData.getCodesYear());

						psysc.setProductName(prnData.getProductName());
						psysc.setProductCode(prnData.getProductCode());

						psysc.setUsed(prnData.getUsed());
						psysc.setUsedDate(prnData.getUsedDate());

						psysc.setYearOfUsage(prnData.getYearOfUsage());

						psysc.setProductionPlanId(prnData.getProductionPlanId());

						psysc.setUserId(prnData.getUserId());

						psysc.setNoOfPackets(prnData.getNoOfPackets());

						psysc.setNetContents(prnData.getNetContents());
						psysc.setNetWeight(prnData.getNetWeight());

						psysc.setTotalNetWeight(prnData.getTotalNetWeight());

						psysc.setNoOfUnits(prnData.getNoOfUnits());

						psysc.setTotalMrp(prnData.getTotalMrp());
						secondaryPrintedDataDetailsSyncManager.saveOrUpdate(psysc);
						respIds.add(prnData.getId() + "");
					} else {
						LOG.info("[SYNC_SECONDARY_PRINTED_DATA] UID already exists: " + prnData.getUidCode());
						respIds.add(prnData.getId() + "");
					}
				} catch (Exception e) {
					LOG.error("[SYNC_SECONDARY_PRINTED_DATA] Error processing UID: " + prnData.getUidCode(), e);
				}
			}

			String responseIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
			LOG.info("[SYNC_SECONDARY_PRINTED_DATA] Response IDs: " + responseIds);

			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse(responseIds);
		} catch (Exception e) {
			LOG.error("[SYNC_SECONDARY_PRINTED_DATA] Unexpected Error: ", e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	/**
	 * Sync up Rejected codes
	 * 
	 * @param resp
	 * @param requestJson
	 * @return
	 */
	@Transactional
	public synchronized ResponseDTO syncRejectedCodeToCentralDB(ResponseDTO resp, String requestJson) {
		try {
			LOG.info("syncRejectedCodeToCentralDB_request==>" + requestJson);
			SyncListDTO dtoList = new ObjectMapper().readValue(requestJson, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();
			List<String> rejIds = new ArrayList<>();
			if (dtoList != null && dtoList.getSyncList().size() > 0) {
				LOG.info("SIZE==>" + dtoList.getSyncList().size());
				for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
					PrintedDataDetailsSync psysc = printedDataDetailsSyncManager
							.getRecordByParamsOnScanForRejected(prnData);
					if (psysc != null) {
						rejIds.add(psysc.getId() + "");
						respIds.add(prnData.getId() + "");
					}
				}
			}
			if (rejIds.size() > 0) {
				String rejId = org.springframework.util.StringUtils.collectionToCommaDelimitedString(rejIds);
				String query = "update CENTRAL_DB_PRIMARY_PRODUCTION_DATA set STATUS = 'Rejected', REJECTED_CODE_SYNC_ON = '"
						+ DateUtils.getCurrentSystemTimestamp() + "' WHERE ID in (" + rejId + ")";
				LOG.info("REJECTED_SYNC_QUERY==>" + query);
				printedDataDetailsSyncManager.executeNativeQuery(query);
			}
			if (respIds.size() > 0) {
				String syncIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
				resp.setResponse(syncIds);
			} else {
				resp.setResponse(null);
			}
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	/**
	 * generating codes master
	 * 
	 * @param resp
	 * @param jsonData
	 * @return
	 */
	@Transactional
	public synchronized ResponseDTO generateUniqueCodeMaster(ResponseDTO resp, String jsonData) {

		LOG.info("generateUniqueCodeMaster========================================");

		long startTime = System.currentTimeMillis();

		LOG.info("generateUniqueCodeMaster START TIME : "
				+ new java.util.Date());

		LOG.info("=================================================");

		final int[] generatedCodesHolder = new int[1];
		final int[] duplicateRandomCountHolder = new int[1];
		final int[] duplicateUidCountHolder = new int[1];

		try {

			CompanyDetailsDTO reqDto = new ObjectMapper().readValue(jsonData, CompanyDetailsDTO.class);

			final CentralDBCompanyDetails company = centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
					reqDto.getCompanyId(),
					reqDto.getPlantId(),
					reqDto.getLineId());

			if (company != null) {

				CentralDB_UniqueCodeLots header = new CentralDB_UniqueCodeLots();

				header.setActive(true);
				header.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
				header.setCustomerCode(company.getCompanyId());
				header.setCustomerName(company.getCompanyName());
				header.setLineName(company.getLineName());
				header.setLineNumber(company.getLineId());
				header.setNoOfLots(reqDto.getNoOfLots());
				header.setPlantname(company.getPlantName());
				header.setPlantNumber(company.getPlantId());
				header.setYear(reqDto.getYear());

				int codesPerLot = reqDto.getNoOfCodes();
				if (codesPerLot <= 0) {
					String codesProp = appConfig.getProperty("NO_OF_CODES_FOR_LOT");
					codesPerLot = (codesProp != null && !codesProp.trim().isEmpty()) ? Integer.parseInt(codesProp.trim()) : 100000;
					reqDto.setNoOfCodes(codesPerLot);
				}

				header.setNoOfCodes(codesPerLot);
				header.setStatus("");

				centralDBCompanyUniqueCodeHeaderManager.saveOrUpdate(header);
				hibernateDao.getSession().flush();
				final Long headerId = header.getId();

				int yr = reqDto.getYear() % 100;

				final String gen = appConfig.getProperty("GENERATED_BY", "d");
				final String vn = appConfig.getProperty("VERSION_NAME", "a");
				final String vc = appConfig.getProperty("VERSION_CODE", "1");
				final String uidBy = appConfig.getProperty("UID_BY", "DN");

				Integer p = Integer.parseInt(
						company.getPlantId().substring(
								1,
								company.getPlantId().length()));

				Integer l = Integer.parseInt(
						company.getLineId().substring(
								1,
								company.getLineId().length()));

				final String str1 = StringUtils.generateStringByParams(
						yr,
						Integer.parseInt(company.getCompanyId()),
						p,
						l);

				final int totalLots = reqDto.getNoOfLots();
				final int codesPerLotFinal = codesPerLot;
				final int totalCodesToGenerate = totalLots * codesPerLotFinal;
				final int reqYear = reqDto.getYear();

				hibernateDao.getSession().doWork(new org.hibernate.jdbc.Work() {
					@Override
					public void execute(Connection conn) throws java.sql.SQLException {
						PreparedStatement psRandom = null;
						PreparedStatement psMaster = null;

						try {
							String insertRandomSql = "INSERT INTO RANDOM_NUMBER_MASTER (ACTIVE, CREATED_ON, RANDOM_NUMBER, CODES_YEAR) VALUES (1, ?, ?, ?)";
							String insertMasterSql = "INSERT INTO CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER ("
									+ "ACTIVE, CREATED_ON, CUSTOMER_NAME, CUSTOMER_CODE, SERIAL_NUMBER, "
									+ "PLANT_NAME, PLANT_NUMBER, LINE_NAME, LINE_NUMBER, LOT_NUMBER, "
									+ "YEAR, YEAR_OF_USAGE, UID_CODE, RANDOM_NUMBER, USED, "
									+ "STATUS, TYPE, VERSION, UID_BY, UNIQUE_CODE_LOTS_ID"
									+ ") VALUES (1, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, 0, ?, 'Generated', 1, ?, ?)";

							psRandom = conn.prepareStatement(insertRandomSql);
							psMaster = conn.prepareStatement(insertMasterSql);

							final int BATCH_SIZE = 2500;
							int batchCount = 0;
							Timestamp currentTimestamp = DateUtils.getCurrentSystemTimestamp();
							// Maintain run-wide case-insensitive deduplication sets for the ENTIRE generation run
							Set<String> generatedRandomsLower = new HashSet<>(totalCodesToGenerate + 16);
							Set<String> generatedUidsLower = new HashSet<>(totalCodesToGenerate + 16);

							// Pre-calculate invariant 14-char prefix components:
							// Version 1 (V1), Plant (P1..P50), Line (L1..L50), Year (2026..2100)
							char vChar = StringUtils.encodeVersion14(1);
							char pChar = StringUtils.encodePlantCode14(company.getPlantId());
							char lChar = StringUtils.encodeLineCode14(company.getLineId());
							char yChar = StringUtils.encodeYearCode14(reqYear);

							long lastTimestampSec = -1;
							String prefix6 = null;
							String currentTimeCode3 = null;

							for (int lot = 1; lot <= totalLots; lot++) {

								Long num = centralDBUniqueCodeMasterManager
										.getMaxSequenceNumberUnderCompanyYearPlantAndLine(
												company.getCompanyId(),
												reqYear,
												company.getPlantId(),
												company.getLineId());

								LOG.info("LOT_NO==>" + lot
										+ "==Max_Serial_No==>" + num);

								for (int i = 0; i < codesPerLotFinal; i++) {

									num = StringUtils.getTendigitsSequenceNumber(num);

									// Update 3-char time code and month/date prefix when second changes
									long currentSec = System.currentTimeMillis() / 1000L;
									if (currentSec != lastTimestampSec) {
										lastTimestampSec = currentSec;
										Calendar cal = Calendar.getInstance();
										char mChar = StringUtils.encodeMonthCode14(cal.get(Calendar.MONTH) + 1);
										char dChar = StringUtils.encodeDateCode14(cal.get(Calendar.DAY_OF_MONTH));
										prefix6 = "" + vChar + pChar + lChar + yChar + mChar + dChar;
										currentTimeCode3 = StringUtils.generateTimeCode3(
												cal.get(Calendar.HOUR_OF_DAY),
												cal.get(Calendar.MINUTE),
												cal.get(Calendar.SECOND));

										// Preload any existing UIDs from DB for this exact second prefix
										String secondPrefix = prefix6 + currentTimeCode3;
										try (PreparedStatement psCheck = conn.prepareStatement(
												"SELECT UID_CODE FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER WHERE UID_CODE LIKE ?")) {
											psCheck.setString(1, secondPrefix + "%");
											try (java.sql.ResultSet rs = psCheck.executeQuery()) {
												while (rs.next()) {
													String existing = rs.getString(1);
													if (existing != null) {
														generatedUidsLower.add(existing.toLowerCase());
													}
												}
											}
										} catch (Exception ignore) {}
									}

									// Generate unique 14-char random number (str2) and unique 14-char UID
									String str2;
									String uid;
									while (true) {
										str2 = generateFastRandomString14();
										String str2Lower = str2.toLowerCase();
										if (generatedRandomsLower.add(str2Lower)) {
											uid = StringUtils.generate14CharacterUidFast(prefix6, currentTimeCode3);
											String uidLower = uid.toLowerCase();
											if (generatedUidsLower.add(uidLower)) {
												break;
											} else {
												duplicateUidCountHolder[0]++;
												generatedRandomsLower.remove(str2Lower);
											}
										} else {
											duplicateRandomCountHolder[0]++;
										}
									}

									// 1. RANDOM_NUMBER_MASTER batch
									psRandom.setTimestamp(1, currentTimestamp);
									psRandom.setString(2, str2);
									psRandom.setString(3, String.valueOf(reqYear));
									psRandom.addBatch();

									// 2. CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER batch
									psMaster.setTimestamp(1, currentTimestamp);
									psMaster.setString(2, company.getCompanyName());
									psMaster.setString(3, company.getCompanyId());
									psMaster.setLong(4, num);
									psMaster.setString(5, company.getPlantName());
									psMaster.setString(6, company.getPlantId());
									psMaster.setString(7, company.getLineName());
									psMaster.setString(8, company.getLineId());
									psMaster.setInt(9, lot);
									psMaster.setInt(10, reqYear);
									psMaster.setString(11, uid);
									psMaster.setString(12, str2);
									psMaster.setString(13, "");
									psMaster.setString(14, uidBy);
									psMaster.setLong(15, headerId);
									psMaster.addBatch();

									generatedCodesHolder[0]++;
									batchCount++;

									if (generatedCodesHolder[0] <= 10 || generatedCodesHolder[0] % 10000 == 0) {
										LOG.info("Generated UID #" + generatedCodesHolder[0] + " = " + uid);
									}

									if (batchCount % BATCH_SIZE == 0) {
										psRandom.executeBatch();
										psMaster.executeBatch();
										// DO NOT clear generatedRandoms or generatedUids to maintain run-wide uniqueness
										LOG.info("Primary code generation progress: " + generatedCodesHolder[0] + " / " + totalCodesToGenerate);
									}
								}
							}

							if (batchCount % BATCH_SIZE != 0) {
								psRandom.executeBatch();
								psMaster.executeBatch();
							}
						} finally {
							if (psRandom != null) {
								try { psRandom.close(); } catch (Exception e) {}
							}
							if (psMaster != null) {
								try { psMaster.close(); } catch (Exception e) {}
							}
						}
					}
				});
			}

			int generatedCodes = generatedCodesHolder[0];

			// =========================================================
			// Response
			// =========================================================

			JSONObject json = new JSONObject();

			json.put("generatedCodes", generatedCodes);

			resp.setMessage(
					appConfig.getProperty("SUCCESS_MESSAGE"));

			resp.setStatusCode(
					appConfig.getProperty("SUCCESS_CODE"));

			resp.setResponse(json.toString());

		} catch (Exception e) {

			LOG.info(
					"Exception in generateUniqueCodeMaster",
					e);

			resp.setMessage(
					appConfig.getProperty("ERROR_MESSAGE"));

			resp.setStatusCode(
					appConfig.getProperty("ERROR_CODE"));

			resp.setResponse(
					appConfig.getProperty("ERROR_MESSAGE"));
		}

		// =========================================================
		// EXECUTION TIME
		// =========================================================

		long endTime = System.currentTimeMillis();

		LOG.info("=================================================");
		LOG.info("generateUniqueCodeMaster SUMMARY:");
		LOG.info("Total Generated Count : " + generatedCodesHolder[0]);
		LOG.info("Duplicate Random Count: " + duplicateRandomCountHolder[0]);
		LOG.info("Duplicate UID Count   : " + duplicateUidCountHolder[0]);
		LOG.info("generateUniqueCodeMaster START TIME : " + new java.util.Date(startTime));
		LOG.info("generateUniqueCodeMaster END TIME   : " + new java.util.Date(endTime));
		LOG.info("generateUniqueCodeMaster TOTAL TIME : " + (endTime - startTime) + " ms");
		LOG.info("=================================================");

		return resp;
	}

	public class RandomCodeGenerator {

		private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		private static final int CODE_LENGTH = 14;

		public String generateCode(int length) {
			StringBuilder code = new StringBuilder();
			Random random = new Random();

			for (int i = 0; i < length; i++) {
				int index = random.nextInt(CHARACTERS.length());
				code.append(CHARACTERS.charAt(index));
			}
			return code.toString();
		}

		public void main(String[] args) {
			RandomCodeGenerator generator = new RandomCodeGenerator();
			String randomCode = generator.generateCode(CODE_LENGTH);
			System.out.println("Generated Code: " + randomCode);
		}
	}

	public synchronized String generateRandomNumber1(int year) {
		try {
			String insertStatus = "";
			String randomNum = StringUtils.generateRandomStringWithLength(14);
			Long rec = sqlQueryManager.getRecordCountByRandomNumber_old(randomNum);
			if (rec > 0)
				generateRandomNumber(year);
			else {
				// String sql = " INSERT INTO RANDOM_NUMBER_MASTER
				// (ACTIVE,CREATED_ON,RANDOM_NUMBER,CODES_YEAR) VALUES (1,getDate(),'"
				// + randomNum + "','" + year + "') ";
				String sql = " INSERT INTO RANDOM_NUMBER_MASTER "
						+ "(ACTIVE,CREATED_ON,RANDOM_NUMBER,CODES_YEAR) "
						+ "VALUES (1,NOW(),'"
						+ randomNum + "','" + year + "') ";
				insertStatus = sqlQueryManager.insertGeneratedRandomNumber(sql);
				if ("Failure".equalsIgnoreCase(insertStatus))
					generateRandomNumber(year);
			}
			return randomNum;
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return null;
		}
	}

	// public synchronized String generateRandomNumber(int year) {
	//
	// try {
	//
	// String insertStatus = "";
	//
	// // Generate exactly 14 characters
	// String randomNum = StringUtils.generateRandomStringWithLengthNew(14);
	//
	// LOG.info("Generated Random Number ==> " + randomNum);
	//
	// // Check whether random number already exists
	// Long rec =
	// sqlQueryManager.getRecordCountByRandomNumber_oldNew(randomNum);
	//
	// if (rec != null && rec > 0) {
	//
	// LOG.warn(
	// "Random Number already exists ==> "
	// + randomNum
	// + " ==> Generating again");
	//
	// return generateRandomNumber(year);
	// }
	//
	// // Insert random number
	// String sql =
	// " INSERT INTO RANDOM_NUMBER_MASTER "
	// + "(ACTIVE,CREATED_ON,RANDOM_NUMBER,CODES_YEAR) "
	// + "VALUES "
	// + "(1,NOW(),'"
	// + randomNum
	// + "','"
	// + year
	// + "') ";
	//
	// LOG.info(
	// "Random Number Insert Query ==> "
	// + sql);
	//
	// insertStatus =
	// sqlQueryManager.insertGeneratedRandomNumber(sql);
	//
	// // If insert failed, generate another random number
	// if ("Failure".equalsIgnoreCase(insertStatus)) {
	//
	// LOG.warn(
	// "Random Number insert failed ==> "
	// + randomNum
	// + " ==> Generating again");
	//
	// return generateRandomNumber(year);
	// }
	//
	// LOG.info(
	// "Random Number generated successfully ==> "
	// + randomNum);
	//
	// return randomNum;
	//
	// } catch (Exception e) {
	//
	// LOG.error(
	// "Error generating random number",
	// e);
	//
	// return null;
	// }
	// }
	// WORKING
	public synchronized String generateRandomNumber(int year) {
		try {
			String insertStatus = "";
			String randomNum = StringUtils.generateRandomStringWithLength(14);
			Long rec = sqlQueryManager.getRecordCountByRandomNumber_old(randomNum);
			if (rec > 0)
				generateRandomNumber(year);
			else {
				String sql = " INSERT INTO RANDOM_NUMBER_MASTER (ACTIVE,CREATED_ON,RANDOM_NUMBER,CODES_YEAR) VALUES (1,now(),'"
						+ randomNum + "','" + year + "') ";
				insertStatus = sqlQueryManager.insertGeneratedRandomNumber(sql);
				if ("Failure".equalsIgnoreCase(insertStatus))
					generateRandomNumber(year);
			}
			return randomNum;
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return null;
		}
	}

	/**
	 * getting codes master data list
	 * 
	 * @param resp
	 * @param jsonData
	 * @return
	 */
	public ResponseDTO getGenerateCodesHeader(ResponseDTO resp, String jsonData) {

		try {

			JSONObject json = new JSONObject(jsonData);

			int pageNumber = json.optInt("pageNumber", 1);
			int pageSize = json.optInt("pageSize", 10);

			int offset = (pageNumber - 1) * pageSize;

			List<CompanyDetailsDTO> dtoList = sqlQueryManager.getGenerateCodesHeader(offset, pageSize);

			Long totalCount = sqlQueryManager.getGenerateCodesHeaderCount();

			Map<String, Object> response = new HashMap<>();
			response.put("data", dtoList);
			response.put("totalRecords", totalCount);
			response.put("pageNumber", pageNumber);
			response.put("pageSize", pageSize);
			response.put("totalPages",
					(int) Math.ceil((double) totalCount / pageSize));

			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse(response);

		} catch (Exception e) {

			LOG.info("" + e.getStackTrace(), e);

			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}

		return resp;
	}

	/**
	 * getting secondary codes master data
	 * 
	 * @param resp
	 * @param jsonData
	 * @return
	 */
	public ResponseDTO getSecondaryCodesHeader(ResponseDTO resp, String jsonData) {
		try {
			List<CompanyDetailsDTO> dtoList = new ArrayList<>();
			dtoList = sqlQueryManager.getGenerateSecondaryCodesHeader();
			dtoList.sort((CompanyDetailsDTO e1, CompanyDetailsDTO e2) -> e2.getId().intValue() - e1.getId().intValue());
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse(dtoList);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	/**
	 * getting codes from master table to import as per production plan
	 * 
	 * @param request
	 * @param jsonData
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public String importCodesForPlan(HttpServletRequest request, String jsonData) {
		String resp = "";
		try {
			LOG.info("importCodesForPlan_Request==>" + jsonData);
			ProductionPlanDTO planDto = new ObjectMapper().readValue(jsonData, ProductionPlanDTO.class);
			List<UniqueCodesDTO> codesList = new ArrayList<>();
			if (planDto != null) {
				LOG.info("COMPANYID" + planDto.getCompanyId());
				LOG.info("COMPANYCODE" + planDto.getCompanyCode());
				CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyPlantLineCode(planDto.getCompanyCode() + "", planDto.getPlantCode(),
								planDto.getLineCode());

				String filter = "";
				LOG.info("=== UID_BY ===" + planDto.getUidBy());

				if ("DN".equals(planDto.getUidBy())) {
					filter = "and uid_by = '" + planDto.getUidBy() + "' ";
				}
				LOG.info("central_DB_securekey==>" + cenDBcomp.getSecureKey() + "; request_securekey==>"
						+ planDto.getKey());

				if (planDto.getKey().equals(cenDBcomp.getSecureKey())) {

					LOG.info("ImportingCodesFor==>" + cenDBcomp.getPlantName());
					long tempCnt = planDto.getNoOfCodesToImport();
					// String sql = " select top " + tempCnt
					// + " * from CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER where ACTIVE=1 and USED =
					// 'False' and CUSTOMER_CODE = '"
					// + planDto.getCompanyCode() + "' and YEAR = " + planDto.getYear() + " and
					// PLANT_NUMBER = '"
					// + planDto.getPlantCode() + "' and LINE_NUMBER = '" + planDto.getLineCode()
					// + "' and STATUS not in ('Unused') " + filter + " ";

					String sql = "SELECT * FROM CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER WHERE ACTIVE=1 AND USED =0 AND CUSTOMER_CODE = '"
							+ planDto.getCompanyCode() + "' AND YEAR = " + planDto.getYear() + " AND PLANT_NUMBER = '"
							+ planDto.getPlantCode() + "' AND LINE_NUMBER = '" + planDto.getLineCode()
							+ "' AND STATUS NOT IN ('Unused') " + filter + " LIMIT " + tempCnt;

					LOG.info("CodesSelecting_Query==>" + sql);

					List<CentralDB_UniqueCodeMaster> centralDBUniqueCodeList = centralDBUniqueCodeMasterManager
							.findByNativeSql(sql);

					if (centralDBUniqueCodeList != null && centralDBUniqueCodeList.size() > 0) {
						LOG.info("Selected_Codes_to_Download==>" + centralDBUniqueCodeList.size());
						int year = Calendar.getInstance().get(Calendar.YEAR);
						List<String> respIds = new ArrayList<>();
						for (CentralDB_UniqueCodeMaster codes : centralDBUniqueCodeList) {
							UniqueCodesDTO dto = new UniqueCodesDTO();
							dto.setCompanyName(codes.getCustomerName());
							dto.setCompanyCode(codes.getCustomerCode());
							dto.setPlantName(codes.getPlantname());
							dto.setLineName(codes.getLineName());
							dto.setPlantCode(codes.getPlantNumber() + "");
							dto.setLineCode(codes.getLineNumber() + "");
							dto.setSerialNumber(codes.getSerialNumber());
							dto.setCodesYear(planDto.getYear());
							dto.setUid(codes.getUidCode());
							dto.setUidBy(codes.getUidBy());
							respIds.add(codes.getId() + "");
							codesList.add(dto);
						}
						if (codesList.size() > 0) {
							String ids = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
							LOG.info("Total_Downloaded_Codes==>" + codesList.size());

							centralDBUniqueCodeMasterManager.executeNativeQuery(
									"update CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER set USED=1,YEAR_OF_USAGE = " + year
											+ ",USED_DATE = '" + DateUtils.getCurrentSystemTimestamp()
											+ "',USED_BY_PLANT_CODE = '" + planDto.getPlantCode()
											+ "',USED_BY_LINE_CODE = '" + planDto.getLineCode() + "'  WHERE ID in ("
											+ ids + ")");
						}
					} else {
						LOG.info("No Codes Available");
					}
				}
			} else {
				LOG.info("Request is Empty......");
			}
			LOG.info("LASAT==>" + codesList.size());
			JSONObject jsonResponse = new JSONObject();
			jsonResponse.put("codes", codesList);
			resp = jsonResponse.toString();

		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return "";
		}
		return resp;
	}

	/**
	 * This method used for getting product details
	 * 
	 * @param resp
	 * @param reqDto
	 * @return
	 */
	public ResponseDTO getProductDetails(ResponseDTO resp, ProductDetailsDTO reqDto) {
		try {
			PrintedDataDetailsSync pdd = printedDataDetailsSyncManager.getRecordByParamsOnScan(reqDto);

			if (pdd != null) {
				ProductDetailsDTO printDto = getProductDtoObject(pdd);
				JSONObject json = new JSONObject(printDto);
				resp.setResponse(json.toString());
				resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			} else {
				resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			}
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
		}
		return resp;
	}

	/**
	 * getting product details
	 * 
	 * @param reqDto
	 * @return
	 */
	public ProductDetailsDTO getProductDetailsDto(ProductDetailsDTO reqDto) {
		ProductDetailsDTO printDto = null;
		try {
			PrintedDataDetailsSync pdd = printedDataDetailsSyncManager.getRecordByParamsOnScan(reqDto);
			if (pdd != null) {
				printDto = getProductDtoObject(pdd);
			}
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
		}
		return printDto;
	}

	public ProductDetailsDTO getProductDtoObject(PrintedDataDetailsSync pdd) {
		ProductDetailsDTO printDto = new ProductDetailsDTO();
		printDto.setBatchNumber(pdd.getBatchNumber());
		printDto.setMfgDt(pdd.getManufactureDate());
		printDto.setExpDt(pdd.getExpiryDate());

		// printDto.setGtinNumber(pdd.getGtinNumber());
		printDto.setMrp(pdd.getMrp());
		printDto.setPackSize(pdd.getPackSize());
		printDto.setPackUnit(pdd.getPackUnit());
		printDto.setSerialNumber(pdd.getSerialNumber().toString());
		printDto.setStatus(pdd.getStatus());
		printDto.setUid(pdd.getUidCode());
		CentralDB_ProductMaster prod = centralDBProductMasterManagers
				.getRecordWithProductAndGtin(pdd.getProductName().trim());
		if (prod != null) {
			printDto.setManufacturerName(prod.getManufacturerName());
			printDto.setRegistratonNumber(prod.getRegistratonNumber());
			printDto.setMarketedBy(prod.getMarketedBy());
			printDto.setAntidote(prod.getAntidoteStatement());
			printDto.setCautionarySymbol(prod.getCautionarySymbol());
			printDto.setCustomerCare(prod.getCustomerCareDetails());
		}
		return printDto;
	}

	/**
	 * Saving user details who scanned and view product details
	 * 
	 * @param request
	 * @param jsonData
	 * @return
	 */
	public ResponseDTO saveUserAccessDetails(HttpServletRequest request, String jsonData) {
		ResponseDTO resp = new ResponseDTO();
		LOG.info("Entering in to saveUserAccessDetails=====>" + jsonData);
		try {
			CentralDBUrlAccessUserDTO userDto = new ObjectMapper().readValue(jsonData, CentralDBUrlAccessUserDTO.class);
			CentralDBUrlAccessUser userAccess = new CentralDBUrlAccessUser();

			userAccess.setActive(true);
			userAccess.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
			userAccess.setName(userDto.getName());
			userAccess.setMobileNumber((userDto.getMobileNumber()));

			ResponseDTO langResp = getLanguageByState(userDto.getState());
			String language = (String) langResp.getResponse();

			userAccess.setState(userDto.getState());
			userAccess.setLanguage(language);
			userAccess.setCity(userDto.getCity());
			userAccess.setDistrict(userDto.getDistrict());
			userAccess.setPincode(userDto.getPincode());
			userAccess.setLatitude(userDto.getLatitude());
			userAccess.setLongitude(userDto.getLongitude());
			userAccess.setArea(userDto.getArea());
			userAccess.setSubDistrict(userDto.getSubDistrict());
			userAccess.setLocality(userDto.getLocality());
			userAccess.setSubLocality(userDto.getSubLocality());
			userAccess.setSubSubLocality(userDto.getSubSubLocality());
			userAccess.setVillage(userDto.getVillage());
			userAccess.setStreet(userDto.getStreet());
			userAccess.setSourceType("Web");

			userAccess.setUidCode(userDto.getUidCode());
			userAccess.setSerialNumber(userDto.getSerialNumber());
			userAccess.setUrl(userDto.getUrl());

			centralDBUrlAccessUserManager.saveOrUpdate(userAccess);
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse(appConfig.getProperty("SUCCESS_MESSAGE"));
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;

	}

	public ResponseDTO getLanguageByState(String state) {

		ResponseDTO resp = new ResponseDTO();
		if (state == null || state.trim().isEmpty()) {
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setMessage("State is empty");
			resp.setResponse("ENGLISH"); // default
			return resp;
		}

		String trimmedState = state.trim();

		try {
			CentralDB_StateMaster stateData = stateMasterManager.getLanguageByStateName(trimmedState);

			if (stateData != null) {
				String language = stateData.getLanguage();

				if (language != null && !language.trim().isEmpty()) {

					String langCode = convertToLangCode(language.trim());

					resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
					resp.setMessage("Language fetched successfully");
					resp.setResponse(langCode);

					return resp;
				}
			}

		} catch (Exception e) {
			LOG.error("Error fetching language for state: " + trimmedState, e);
		}

		resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
		resp.setMessage("Default language returned");
		resp.setResponse("ENGLISH");

		return resp;
	}

	public String convertToLangCode(String language) {

		if (language == null || language.trim().isEmpty()) {
			return "ENGLISH"; // default
		}

		switch (language.trim().toLowerCase()) {

			case "telugu":
				return "TELUGU";

			case "hindi":
				return "HINDI";

			case "tamil":
				return "TAMIL";

			case "kannada":
				return "KANNADA";

			case "marathi":
				return "MARATHI";

			case "odia":
			case "oriya": // handle both spellings
				return "ODIA";

			case "bengali":
				return "BENGALI";

			case "malayalam":
				return "MALAYALAM";

			case "gujarati":
				return "GUJARATI";

			case "punjabi":
				return "PUNJABI";

			case "english":
				return "ENGLISH";

			default:
				return "ENGLISH"; // fallback
		}
	}

	/**
	 * Updating unused codes in master as in active
	 * 
	 * @param resp
	 * @param jsonData
	 * @return
	 */
	@Transactional
	public synchronized ResponseDTO uploadUnusedDataForCentralDB(ResponseDTO resp, String jsonData) {
		try {
			LOG.info("uploadUnusedDataForCentralDB==>" + jsonData);
			SyncListDTO dtoList = new ObjectMapper().readValue(jsonData, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();
			List<String> unUsedIds = new ArrayList<>();
			LOG.info("dtoList_request==>" + dtoList.toString());
			LOG.info("dtoList_getSyncUnusedList==>" + dtoList.getSyncUnusedList());

			if (dtoList != null && dtoList.getSyncUnusedList().size() > 0) {
				CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyPlantLineCode(dtoList.getCompanyCode(), dtoList.getPlantCode(),
								dtoList.getLineCode());
				if (dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
					for (CentralDB_UniqueCodeMasterDTO prnData : dtoList.getSyncUnusedList()) {
						CentralDB_UniqueCodeMaster master = centralDBUniqueCodeMasterManager
								.getProductBasedOnCompanyUidAndYear(prnData.getCustomerCode(), prnData.getYear(),
										prnData.getUidCode());
						if (master != null) {
							// master.setStatus(prnData.getStatus());
							// centralDBUniqueCodeMasterManager.saveOrUpdate(master);
							respIds.add(prnData.getId() + "");
							unUsedIds.add(master.getId() + "");
						}
					}
				} else {
					resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
					resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
					resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
					return resp;
				}
			}
			if (unUsedIds.size() > 0) {
				String unUsdIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(unUsedIds);
				centralDBUniqueCodeMasterManager.executeNativeQuery(
						"update CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER set ACTIVE=0,STATUS='Unused' WHERE ID in ("
								+ unUsdIds + ")");
			}

			String territoryIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
			resp.setResponse(territoryIds);
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));

		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	/**
	 * Generate Secondary codes master data
	 * 
	 * @param resp
	 * @param jsonData
	 * @return
	 */
	@Transactional
	public synchronized ResponseDTO generateSecondaryUniqueCodeMaster(ResponseDTO resp, String jsonData) {
		LOG.info("generateSecondaryUniqueCodeMaster========================================");

		long startTime = System.currentTimeMillis();

		LOG.info("generateSecondaryUniqueCodeMaster START TIME : "
				+ new java.util.Date());

		LOG.info("=================================================");

		final int[] generatedCodesHolder = new int[1];
		final int[] duplicateRandomCountHolder = new int[1];
		final int[] duplicateUidCountHolder = new int[1];

		try {
			LOG.info("generateSecondaryUniqueCodeMaster_Request==>" + jsonData);
			CompanyDetailsDTO reqDto = new ObjectMapper().readValue(jsonData, CompanyDetailsDTO.class);

			final CentralDBCompanyDetails company = centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
					reqDto.getCompanyId(), reqDto.getPlantId(), reqDto.getLineId());
			if (company != null) {
				CentralDB_SecondaryUniqueCodeLots header = new CentralDB_SecondaryUniqueCodeLots();
				header.setActive(true);
				header.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
				header.setCustomerCode(company.getCompanyId());
				header.setCustomerName(company.getCompanyName());
				header.setLineName(company.getLineName());
				header.setLineNumber(company.getLineId());
				header.setNoOfLots(reqDto.getNoOfLots());
				header.setPlantname(company.getPlantName());
				header.setPlantNumber(company.getPlantId());
				header.setYear(reqDto.getYear());

				int codesPerLot = reqDto.getNoOfCodes();
				if (codesPerLot <= 0) {
					String codesProp = appConfig.getProperty("SEC_CODE_NO_OF_CODES_FOR_LOT");
					codesPerLot = (codesProp != null && !codesProp.trim().isEmpty()) ? Integer.parseInt(codesProp.trim()) : 100000;
					reqDto.setNoOfCodes(codesPerLot);
				}
				header.setNoOfCodes(codesPerLot);
				header.setStatus("");
				centralDBCompanySecondaryUniqueCodeHeaderManager.saveOrUpdate(header);
				hibernateDao.getSession().flush();
				final Long headerId = header.getId();

				int yr = reqDto.getYear() % 100;

				final String gen = appConfig.getProperty("SEC_CODE_GENERATED_BY", "d");
				final String vn = appConfig.getProperty("SEC_CODE_VERSION_NAME", "a");
				final String vc = appConfig.getProperty("SEC_CODE_VERSION_CODE", "1");
				Integer p = Integer.parseInt(company.getPlantId().substring(1, company.getPlantId().length()));
				Integer l = Integer.parseInt(company.getLineId().substring(1, company.getLineId().length()));
				final String str1 = StringUtils.generateStringByParams(yr, Integer.parseInt(company.getCompanyId()), p, l);

				final int totalLots = reqDto.getNoOfLots();
				final int codesPerLotFinal = codesPerLot;
				final int totalCodesToGenerate = totalLots * codesPerLotFinal;
				final int reqYear = reqDto.getYear();

				hibernateDao.getSession().doWork(new org.hibernate.jdbc.Work() {
					@Override
					public void execute(Connection conn) throws java.sql.SQLException {
						PreparedStatement psRandom = null;
						PreparedStatement psSecondary = null;

						try {
							String insertRandomSql = "INSERT INTO RANDOM_NUMBER_MASTER (ACTIVE, CREATED_ON, RANDOM_NUMBER, CODES_YEAR) VALUES (1, ?, ?, ?)";
							String insertSecondarySql = "INSERT INTO CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER ("
									+ "ACTIVE, CREATED_ON, CUSTOMER_NAME, CUSTOMER_CODE, SERIAL_NUMBER, "
									+ "PLANT_NAME, PLANT_NUMBER, LINE_NAME, LINE_NUMBER, LOT_NUMBER, "
									+ "YEAR, YEAR_OF_USAGE, UID_CODE, RANDOM_NUMBER, USED, "
									+ "STATUS, UNIQUE_CODE_LOTS_ID"
									+ ") VALUES (1, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, 0, ?, ?)";

							psRandom = conn.prepareStatement(insertRandomSql);
							psSecondary = conn.prepareStatement(insertSecondarySql);

							final int BATCH_SIZE = 2500;
							int batchCount = 0;
							Timestamp currentTimestamp = DateUtils.getCurrentSystemTimestamp();
							// Maintain run-wide case-insensitive deduplication sets for the ENTIRE generation run
							Set<String> generatedRandomsLower = new HashSet<>(totalCodesToGenerate + 16);
							Set<String> generatedUidsLower = new HashSet<>(totalCodesToGenerate + 16);

							// Pre-calculate invariant 14-char prefix components:
							char vChar = StringUtils.encodeVersion14(1);
							char pChar = StringUtils.encodePlantCode14(company.getPlantId());
							char lChar = StringUtils.encodeLineCode14(company.getLineId());
							char yChar = StringUtils.encodeYearCode14(reqYear);

							long lastTimestampSec = -1;
							String prefix6 = null;
							String currentTimeCode3 = null;

							for (int lot = 1; lot <= totalLots; lot++) {
								Long num = centralDBSecondaryUniqueCodeMasterManager
										.getMaxSequenceNumberUnderCompanyYearPlantAndLine(company.getCompanyId(), reqYear,
												company.getPlantId(), company.getLineId());
								LOG.info("LOT_NO==>" + lot + "==Max_Serial_No==>" + num);
								for (int i = 0; i < codesPerLotFinal; i++) {
									num = StringUtils.getTendigitsSequenceNumber(num);

									// Update 3-char time code and month/date prefix when second changes
									long currentSec = System.currentTimeMillis() / 1000L;
									if (currentSec != lastTimestampSec) {
										lastTimestampSec = currentSec;
										Calendar cal = Calendar.getInstance();
										char mChar = StringUtils.encodeMonthCode14(cal.get(Calendar.MONTH) + 1);
										char dChar = StringUtils.encodeDateCode14(cal.get(Calendar.DAY_OF_MONTH));
										prefix6 = "" + vChar + pChar + lChar + yChar + mChar + dChar;
										currentTimeCode3 = StringUtils.generateTimeCode3(
												cal.get(Calendar.HOUR_OF_DAY),
												cal.get(Calendar.MINUTE),
												cal.get(Calendar.SECOND));

										// Preload any existing UIDs from DB for this exact second prefix
										String secondPrefix = prefix6 + currentTimeCode3;
										try (PreparedStatement psCheck = conn.prepareStatement(
												"SELECT UID_CODE FROM CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER WHERE UID_CODE LIKE ?")) {
											psCheck.setString(1, secondPrefix + "%");
											try (java.sql.ResultSet rs = psCheck.executeQuery()) {
												while (rs.next()) {
													String existing = rs.getString(1);
													if (existing != null) {
														generatedUidsLower.add(existing.toLowerCase());
													}
												}
											}
										} catch (Exception ignore) {}
									}

									// Generate unique 14-char random number and 14-char UID
									String str2;
									String uid;
									while (true) {
										str2 = generateFastRandomString14();
										String str2Lower = str2.toLowerCase();
										if (generatedRandomsLower.add(str2Lower)) {
											uid = StringUtils.generate14CharacterUidFast(prefix6, currentTimeCode3);
											String uidLower = uid.toLowerCase();
											if (generatedUidsLower.add(uidLower)) {
												break;
											} else {
												duplicateUidCountHolder[0]++;
												generatedRandomsLower.remove(str2Lower);
											}
										} else {
											duplicateRandomCountHolder[0]++;
										}
									}

									// 1. RANDOM_NUMBER_MASTER batch
									psRandom.setTimestamp(1, currentTimestamp);
									psRandom.setString(2, str2);
									psRandom.setString(3, String.valueOf(reqYear));
									psRandom.addBatch();

									// 2. CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER batch
									psSecondary.setTimestamp(1, currentTimestamp);
									psSecondary.setString(2, company.getCompanyName());
									psSecondary.setString(3, company.getCompanyId());
									psSecondary.setLong(4, num);
									psSecondary.setString(5, company.getPlantName());
									psSecondary.setString(6, company.getPlantId());
									psSecondary.setString(7, company.getLineName());
									psSecondary.setString(8, company.getLineId());
									psSecondary.setInt(9, lot);
									psSecondary.setInt(10, reqYear);
									psSecondary.setString(11, uid);
									psSecondary.setString(12, str2);
									psSecondary.setString(13, "");
									psSecondary.setLong(14, headerId);
									psSecondary.addBatch();

									generatedCodesHolder[0]++;
									batchCount++;

									if (generatedCodesHolder[0] <= 10 || generatedCodesHolder[0] % 10000 == 0) {
										LOG.info("Generated SECONDARY UID #" + generatedCodesHolder[0] + " = " + uid);
									}

									if (batchCount % BATCH_SIZE == 0) {
										psRandom.executeBatch();
										psSecondary.executeBatch();
										// DO NOT clear generatedRandoms or generatedUids to maintain run-wide uniqueness
										LOG.info("Secondary code generation progress: " + generatedCodesHolder[0] + " / " + totalCodesToGenerate);
									}
								}
							}

							if (batchCount % BATCH_SIZE != 0) {
								psRandom.executeBatch();
								psSecondary.executeBatch();
							}
						} finally {
							if (psRandom != null) {
								try { psRandom.close(); } catch (Exception e) {}
							}
							if (psSecondary != null) {
								try { psSecondary.close(); } catch (Exception e) {}
							}
						}
					}
				});
			}

			int generatedCodes = generatedCodesHolder[0];

			JSONObject json = new JSONObject();
			json.put("generatedCodes", generatedCodes);
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse(json.toString());
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}

		long endTime = System.currentTimeMillis();
		LOG.info("=================================================");
		LOG.info("generateSecondaryUniqueCodeMaster SUMMARY:");
		LOG.info("Total Generated Count : " + generatedCodesHolder[0]);
		LOG.info("Duplicate Random Count: " + duplicateRandomCountHolder[0]);
		LOG.info("Duplicate UID Count   : " + duplicateUidCountHolder[0]);
		LOG.info("generateSecondaryUniqueCodeMaster START TIME : " + new java.util.Date(startTime));
		LOG.info("generateSecondaryUniqueCodeMaster END TIME   : " + new java.util.Date(endTime));
		LOG.info("generateSecondaryUniqueCodeMaster TOTAL TIME : " + (endTime - startTime) + " ms");
		LOG.info("=================================================");
		return resp;
	}

	/**
	 * getting Secondary codes to import as per production plan
	 * 
	 * @param request
	 * @param jsonData
	 * @return
	 */
	@SuppressWarnings({ "unused", "unchecked" })
	public String importSecondaryCodesForPlan(HttpServletRequest request, String jsonData) {
		String resp = "";
		try {
			LOG.info("importSecondaryCodesForPlan_Request==>" + jsonData);
			ProductionPlanDTO planDto = new ObjectMapper().readValue(jsonData, ProductionPlanDTO.class);
			LOG.info("PLANT=>" + planDto.getPlantCode() + "-" + planDto.getLineCode());
			List<UniqueCodesDTO> codesList = new ArrayList<>();
			if (planDto != null) {
				CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyPlantLineCode(planDto.getCompanyCode() + "", planDto.getPlantCode(),
								planDto.getLineCode());
				if (cenDBcomp != null) {
					if (planDto.getKey().equals(cenDBcomp.getSecureKey())) {
						long tempCnt = planDto.getNoOfCodesToImport();
						// String sql = " select top " + tempCnt
						// + " * from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER where ACTIVE=1 and
						// USED='False' and CUSTOMER_CODE='"
						// + planDto.getCompanyCode() + "' and PLANT_NUMBER='" + planDto.getPlantCode()
						// + "' and YEAR=" + planDto.getYear() + " and STATUS not in ('Unused') ";

						String sql = "SELECT * FROM CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER WHERE ACTIVE=1 AND USED =0 AND CUSTOMER_CODE = '"
								+ planDto.getCompanyCode() + "' AND YEAR = " + planDto.getYear()
								+ " AND PLANT_NUMBER = '" + planDto.getPlantCode() + "' AND LINE_NUMBER = '"
								+ planDto.getLineCode() + "' AND STATUS NOT IN ('Unused')  LIMIT " + tempCnt;

						LOG.info(" Secondary import Codes For Plan" + sql);
						List<CentralDB_SecondaryUniqueCodeMaster> centralDBUniqueCodeList = centralDBSecondaryUniqueCodeMasterManager
								.findByNativeSql(sql);
						if (centralDBUniqueCodeList != null && centralDBUniqueCodeList.size() > 0) {
							LOG.info("centralDBUniqueCodeList.size()==>" + centralDBUniqueCodeList.size());
							int year = Calendar.getInstance().get(Calendar.YEAR);
							List<String> respIds = new ArrayList<>();
							for (CentralDB_SecondaryUniqueCodeMaster codes : centralDBUniqueCodeList) {
								UniqueCodesDTO dto = new UniqueCodesDTO();
								dto.setCompanyName(codes.getCustomerName());
								dto.setCompanyCode(codes.getCustomerCode());
								dto.setPlantName(codes.getPlantname());
								dto.setLineName(codes.getLineName());
								dto.setPlantCode(codes.getPlantNumber() + "");
								dto.setLineCode(codes.getLineNumber() + "");
								dto.setSerialNumber(codes.getSerialNumber());
								dto.setUid(codes.getUidCode());
								dto.setCodesYear(planDto.getYear());
								respIds.add(codes.getId() + "");
								codesList.add(dto);
							}

							if (codesList.size() > 0) {
								String ids = org.springframework.util.StringUtils
										.collectionToCommaDelimitedString(respIds);
								centralDBSecondaryUniqueCodeMasterManager.executeNativeQuery(
										"update CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER set USED=1,YEAR_OF_USAGE="
												+ year + ",USED_DATE='" + DateUtils.getCurrentSystemTimestamp()
												+ "',USED_BY_PLANT_CODE='" + planDto.getCurrentPlantCode()
												+ "',USED_BY_LINE_CODE='" + planDto.getLineCode() + "' WHERE ID in ("
												+ ids + ")");
							}
						}
					}
				}
			} else {

			}
			LOG.info("LASAT==>" + codesList.size());
			JSONObject jsonResponse = new JSONObject();
			jsonResponse.put("codes", codesList);
			resp = jsonResponse.toString();
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return "";
		}
		return resp;
	}

	/**
	 * Saving secondary product master data
	 * 
	 * @param request
	 * @param jsonData
	 * @return
	 */
	public ResponseDTO saveSecondaryProductMasterDetails(HttpServletRequest request, String jsonData) {
		ResponseDTO resp = new ResponseDTO();
		try {
			LOG.info("jsonData==>" + jsonData);
			CentralDB_ProductMasterDTO centralDto = new ObjectMapper().readValue(jsonData,
					CentralDB_ProductMasterDTO.class);
			if (centralDto.getSecurityKey() != null) {
				CentralDB_ProductMaster central = null;
				CentralDBCompanyDetails comp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyCode(centralDto.getCompanyCode());
				if (centralDto.getSecurityKey().equalsIgnoreCase(comp.getSecureKey())) {
					central = centralDBProductMasterManagers.getRecordWithProductNameGtinAndEffectiveDate(
							centralDto.getProductName(), centralDto.getGtinNumber(), centralDto.getCompanyCode(), null
					/* centralDto.getEffectiveFromDate() */);
					if (central != null) {
						resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
						resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
						resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
						return resp;
					}
					central = new CentralDB_ProductMaster();
					central.setActive(true);
					central.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
					central.setProductName(centralDto.getProductName().trim());
					central.setPackSize(centralDto.getPackSize());
					central.setPackUnit(centralDto.getPackUnit());
					// central.setGtinNumber(centralDto.getGtinNumber().trim());
					central.setMrp(centralDto.getMrp());
					central.setManufacturerName(centralDto.getManufacturerName().trim());
					central.setRegistratonNumber(centralDto.getRegistrationNo());
					central.setCautionarySymbol(centralDto.getCautionarySymbol());
					central.setAntidoteStatement(centralDto.getAntidoteStatement());
					central.setCustomerCareDetails(centralDto.getCustomerCareDetails());
					central.setMarketedBy(centralDto.getMarketedBy());
					central.setModifiedOn(DateUtils.getCurrentSystemTimestamp());
					// central.setCompanyDetails(comp);
					// central.setEffectiveFromDate(centralDto.getEffectiveFromDate());
					centralDBProductMasterManagers.saveOrUpdate(central);
					resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
					resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
					resp.setResponse(appConfig.getProperty("SUCCESS_MESSAGE"));
				} else {
					resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
					resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
					resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
				}
			} else {
				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
			}
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	/**
	 * Updating unused secondary codes data in central as in active
	 * 
	 * @param resp
	 * @param jsonData
	 * @return
	 */
	@Transactional
	public synchronized ResponseDTO uploadSecondaryUnusedDataForCentralDB(ResponseDTO resp, String jsonData) {
		try {
			SyncListDTO dtoList = new ObjectMapper().readValue(jsonData, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();
			List<String> unUsedIds = new ArrayList<>();
			if (dtoList != null && dtoList.getSyncUnusedList().size() > 0) {
				LOG.info("dtoList_request_SIZE==>" + dtoList.getSyncUnusedList().size());
				int i = 0;
				CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyPlantLineCode(dtoList.getCompanyCode(), dtoList.getPlantCode(),
								dtoList.getLineCode());
				if (dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
					for (CentralDB_UniqueCodeMasterDTO prnData : dtoList.getSyncUnusedList()) {
						CentralDB_SecondaryUniqueCodeMaster master = centralDBSecondaryUniqueCodeMasterManager
								.getProductBasedOnCompanyUidAndYear(prnData.getCustomerCode(), prnData.getYear(),
										prnData.getUidCode());
						if (master != null) {
							respIds.add(prnData.getId() + "");
							unUsedIds.add(master.getId() + "");
							LOG.info("loop_count==>" + (i++));
						}
					}
				} else {
					resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
					resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
					resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
					return resp;
				}
			}
			if (unUsedIds.size() > 0) {
				String unUsdIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(unUsedIds);
				centralDBSecondaryUniqueCodeMasterManager.executeNativeQuery(
						"update CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER set ACTIVE=0,STATUS='Unused' WHERE ID in ("
								+ unUsdIds + ")");
			}
			String territoryIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
			LOG.info("dtoList_Response_ids==>" + territoryIds);
			resp.setResponse(territoryIds);
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));

		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	/**
	 * getting product details from master by GTIN
	 * 
	 * @param gtinValue
	 * @return
	 */
	public ProductDetailsDTO getProductDetailsFromMasterByGTIN(String gtinValue) {
		ProductDetailsDTO dto = null;
		CentralDB_ProductMaster rec = centralDBProductMasterManagers.getRecordWithProductGtin(gtinValue);
		if (rec != null) {
			dto = new ProductDetailsDTO();
			dto.setProductName(rec.getProductName());
			dto.setPackSize(rec.getPackSize());
			dto.setPackUnit(rec.getPackUnit());
			dto.setMrp(rec.getMrp());
			dto.setAntidote(rec.getAntidoteStatement());
			dto.setCustomerCare(rec.getCustomerCareDetails());
			dto.setCautionarySymbol(rec.getCautionarySymbol());
			dto.setManufacturerName(rec.getManufacturerName());
			dto.setRegistratonNumber(rec.getRegistratonNumber());
			dto.setMarketedBy(rec.getMarketedBy());

		}
		return dto;
	}

	/**
	 * Creating CSV Files and saving into File Server
	 * 
	 * @param session
	 * @param resp
	 * @param hitType
	 * @return
	 */
	@SuppressWarnings("resource")
	public ResponseDTO createCSVFilesAndSaveToFileServer(Session session, ResponseDTO resp, Timestamp reqOn,
			String hitType) {
		SchedulerLog schedulerLog = null;
		try {
			schedulerLog = apiService.saveRequestLog(reqOn, "createCSVFilesAndSaveToFileServer", hitType);
			LOG.info("/createCSVFilesAndSaveToFileServer:::SERVICE_hitType=" + hitType);
			Calendar cal = Calendar.getInstance();
			DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			cal.add(Calendar.DATE, -1);
			String previousDate = dateFormat.format(cal.getTime());
			LOG.info("=PreviousDate=>" + previousDate);
			List<PrintDataDetailsSyncDTO> plant = sqlQueryManager.getPlantDetailsByPlantCodeAndLineCode(session);
			LOG.info("=No_OF_PLANT_AND_LINES=>" + plant.size());
			if (plant.size() > 0) {
				for (int i = 0; i < plant.size(); i++) {
					LOG.info("=LOOP=" + i + "=plantCode::" + plant.get(i).getPlantCode() + "==LINE_CODE==>"
							+ plant.get(i).getLineCode());
					PrintDataDetailsSyncDTO plant1 = plant.get(i);
					String plantCode = plant1.getPlantCode();
					String lineCode = plant1.getLineCode();
					List<PrintDataDetailsSyncDTO> reportList = sqlQueryManager
							.generateCentralDBProductionDataReport(session, plantCode, lineCode, previousDate);
					LOG.info("=LOOP=" + i + "=plantCode::" + plant.get(i).getPlantCode() + "==LINE_CODE==>"
							+ plant.get(i).getLineCode() + "NO_OF_RECORDS=>" + reportList.size());
					if (reportList != null && !reportList.isEmpty() && reportList.size() > 0) {
						PrintDataDetailsSyncDTO reportList1 = reportList.get(0);
						List<PrintDataDetailsSyncDTO> serial = sqlQueryManager.getSerialNumbers(session, plantCode,
								lineCode, previousDate); // for file name
						PrintDataDetailsSyncDTO ser = serial.get(0); // for file name

						String fileName = "" + reportList1.getPlantCode() + "_" + reportList1.getLine_no() + "_"
								+ ser.getMinSerialNo() + "_" + ser.getMaxSerialNo() + ".csv"; // file name

						boolean dirCreated = FileUtils
								.createDirs(appConfig.getProperty("CSV_UPLOAD_PATH") + previousDate);
						LOG.info("=dirCreated==>" + dirCreated);
						String filePath = appConfig.getProperty("CSV_UPLOAD_PATH") + previousDate + "/" + fileName;

						CSVWriter header = new CSVWriter(new FileWriter(filePath), CSVWriter.DEFAULT_SEPARATOR,
								CSVWriter.NO_QUOTE_CHARACTER);
						String line1[] = { "c_code", "plant_code", "crop", "variety", "lot_no", "packed_on",
								"valid_up_to", "mrp_rs", "material_suffix", "net_quantity", "label_no", "delimiter",
								"line_no", "date_of_test", "treated_with", "serial" };
						header.writeNext(line1);
						header.flush();
						CSVWriter writer = new CSVWriter(new FileWriter(filePath, true));

						LOG.info("==Writing data to the csv file==");
						List<String[]> data = new ArrayList<String[]>();
						for (PrintDataDetailsSyncDTO report : reportList) {
							data.add(new String[] { (report.getUidCode() != null ? report.getUidCode() : ""),
									(report.getPlantCode() != null ? report.getPlantCode() : ""),
									(report.getCropName() != null ? report.getCropName() : ""),
									(report.getVariety() != null ? report.getVariety() : ""),
									(report.getLotNumber() != null ? report.getLotNumber() : ""),
									(report.getPackedOn() != null ? report.getPackedOn().toString() : ""),
									(report.getValidUpto() != null ? report.getValidUpto().toString() : ""),
									(report.getMrp() != null ? report.getMrp().toString() : ""),
									(report.getMaterialSuffix() != null ? report.getMaterialSuffix() : ""),
									(report.getNetWeight() != null ? report.getNetWeight().toString() : ""),
									(report.getBatchNumber() != null ? report.getBatchNumber() : ""),
									(report.getDelimiter() != null ? report.getDelimiter() : ""),
									(report.getLine_no() != null ? report.getLine_no() : ""),
									(report.getDateOfTest() != null ? report.getDateOfTest().toString() : ""),
									(report.getTreatment() != null ? report.getTreatment() : ""),
									(report.getSerialNo() != null ? report.getSerialNo().toString() : "") });
						}
						writer.writeAll(data);
						writer.close();
						writer.flush();

						String remotePath = appConfig.getProperty("CORTEVA_SEEDS_PRIMARY_CODES_CSV_PATH");
						try {
							String sftpFilePath = SFTPUtils.copyFileLocalToFileSFTPServer(filePath, remotePath,
									fileName);
							LOG.info("==AFTER_COPY==" + sftpFilePath);
						} catch (Exception e) {
							LOG.info(e.getStackTrace(), e);
							resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
							resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
							resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
						}
					}
				}
				resp.setResponse(appConfig.getProperty("SUCCESS_MESSAGE"));
				resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			}
			Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
			apiService.saveResponseLog(schedulerLog, respOn, "SUCCESS", "");
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
			Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
			apiService.saveResponseLog(schedulerLog, respOn, "FAILURE", "Error");
		}
		return resp;
	}

	public ResponseDTO getAllYears(HttpServletRequest request) {

		ResponseDTO resp = new ResponseDTO();
		List<DashBoardDTO> years = secondaryPrintedDataDetailsSyncManager.getAllYears();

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

	@Transactional
	public synchronized ResponseDTO uploadPrimarySecondaryMappingDataForCentralDB(ResponseDTO resp,
			String requestJson) {
		try {
			LOG.info("uploadPrimarySecondaryMappingDataForCentralDB_request==>" + requestJson);
			SyncListDTO dtoList = new ObjectMapper().readValue(requestJson, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();
			LOG.info("dtoList_request==>" + dtoList.toString());
			if (dtoList != null && dtoList.getSyncMappingList().size() > 0) {
				CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager
						.getCompanyDetailsByCompanyPlantLineCode(dtoList.getCompanyCode(), dtoList.getPlantCode(),
								dtoList.getLineCode());
				if (dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
					for (PrimarySecondaryMappingDataDetailsSyncDTO prnData : dtoList.getSyncMappingList()) {
						long cnt = primarySecondaryMappingPrintedDataDetailsSyncManager
								.getMappingRecordCountByUidCode(prnData.getPrimaryUidCode());
						if (cnt == 0) {
							PrimarySecondaryMappingDataDetailsSync psysc = new PrimarySecondaryMappingDataDetailsSync();
							psysc.setActive(true);

							psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
							psysc.setSecondaryCompanyName(prnData.getSecondaryCompanyName());
							psysc.setSecondaryPlantNumber(prnData.getSecondaryPlantNumber());
							psysc.setSecondaryLineNumber(prnData.getSecondaryLineNumber());
							psysc.setSecondaryUidCode(prnData.getSecondaryUidCode());
							psysc.setSecondaryGtinNumber(prnData.getSecondaryGtinNumber());
							psysc.setSecondaryBatchNumber(prnData.getSecondaryBatchNumber());
							psysc.setSecondaryLotNumber(prnData.getSecondaryLotNumber());
							psysc.setSecondaryCropName(prnData.getSecondaryCropName());
							psysc.setSecondaryVarietyName(prnData.getSecondaryVarietyName());
							psysc.setYear(prnData.getYear());
							psysc.setCategory(prnData.getCategory());
							psysc.setMarketedBy(prnData.getMarketedBy());
							psysc.setSubCategory(prnData.getSubCategory());
							psysc.setSecManufactureDate(prnData.getSecManufactureDate());
							psysc.setSecExpiryDate(prnData.getSecExpiryDate());
							psysc.setSecNetWeight(prnData.getSecNetWeight());
							psysc.setSecNetWeightUnits(prnData.getSecNetWeightUnits());
							psysc.setSecNoOfPouches(prnData.getSecNoOfPouches());

							psysc.setPrimaryUidCode(prnData.getPrimaryUidCode());
							psysc.setPrimaryVarietyName(prnData.getPrimaryVarietyName());
							psysc.setPrimaryLotNumber(prnData.getPrimaryLotNumber());
							psysc.setPrimaryManufactureDate(prnData.getPrimaryManufactureDate());
							psysc.setPrimaryLabelNumber(prnData.getPrimaryLabelNumber());
							psysc.setPrimaryPackWeight(prnData.getPrimaryPackWeight());
							psysc.setPrimaryMrp(prnData.getPrimaryMrp());

							try {
								primarySecondaryMappingPrintedDataDetailsSyncManager.saveOrUpdate(psysc);
								respIds.add(prnData.getId() + "");
							} catch (Exception e) {

							}
						} else {
							respIds.add(prnData.getId() + "");
						}
					}
				} else {
					resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
					resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
					resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
					return resp;
				}
			}
			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			String territoryIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
			resp.setResponse(territoryIds);
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}
		return resp;
	}

	public String insertQRCodeScanData(PrintDataDetailsSyncDTO prnData, String qrCodeType, String cpOrSeed,
			String tableName) {
		try {

			LOG.info("Karnataka Subsidy AliasCode ==> " + prnData.getAliasCode());
			String sQL = "", insertAliasCodeColumn = "", insertAliasCodeValue = "";
			if ("null".equalsIgnoreCase(prnData.getAliasCode()) || prnData.getAliasCode() == null
					|| "".equalsIgnoreCase(prnData.getAliasCode())) {

			} else {
				LOG.info("Karnataka Subsidy AliasCode ==> " + prnData.getAliasCode());
				insertAliasCodeColumn = ",ALIAS_CODE";
				insertAliasCodeValue = ",'" + prnData.getAliasCode() + "'";
			}

			if (("PRIMARY").equalsIgnoreCase(qrCodeType)) {
				sQL = " INSERT INTO [PRODUCTION_DATA_FOR_PRIMARY_SECONDARY_CP_AND_SEED] "
						+ "(ACTIVE,CREATED_ON,CROP_NAME,COMPANY_NAME,PLANT_CODE,LINE_CODE,EXPIRY_DATE,PACK_NET_WEIGHT,"
						+ " PACK_NET_WEIGHT_UNIT,GTIN_NUMBER,BATCH_NUMBER,MANUFACTURE_DATE,MRP,UNIT_PRICE,UID_CODE,STATUS"
						+ ",SERIAL_NUMBER,PRINTED_CODE_SYNC_ON,PRINTED_ON,PRINTED_USER_ID,PRINT_JOB_ID"
						+ ",PRINTED_PLANT_CODE,LOT_NUMBER,MATERIAL_SUFFIX,CODES_YEAR"
						+ ",QRCODE_TYPE,CP_SEED,VARIETY_NAME,PRODUCT_NAME"
						+ ",SUMMER,KHARIF,RABI,GENETIC_PURITY,GERMINATION,TOTAL_NET_WEIGHT,TREATED_TEXT"
						+ ",TREATED_WITH_DELTAMTHAIN,QR_CODE_DATA,PHYSICAL_PURITY,IS_SYNC_ACVISS,IS_SYNC,TABLE_NAME,NO_OF_UNIT"
						+ insertAliasCodeColumn.trim() + ")" + " values (1,getdate(),'" + prnData.getProductName()
						+ "','" + prnData.getCompanyName() + "','" + prnData.getPlantCode() + "'" + ",'"
						+ prnData.getLineCode() + "'" + ",'" + prnData.getExpiryDate() + "'," + prnData.getPackSize()
						+ "" + ",'" + prnData.getPackUnit() + "','" + prnData.getGtinNumber() + "','"
						+ prnData.getBatchNumber() + "'" + ",'" + prnData.getManufactureDate() + "'," + prnData.getMrp()
						+ "" + "," + prnData.getUnitPrice() + "" + ",'" + prnData.getUidCode() + "','"
						+ prnData.getStatus() + "'" + "," + prnData.getSerialNo() + ",getdate(),'"
						+ DateUtils.getTimeStampDateFromStringTimeStamp1(prnData.getPrintedOn()) + "','"
						+ prnData.getPrintedUserId() + "'" + ",'" + prnData.getPrintJobId() + "','"
						+ prnData.getPrintedPlantCode() + "','" + prnData.getLotNumber() + "','"
						+ prnData.getMaterialSuffix() + "','" + prnData.getCodesYear() + "','" + qrCodeType + "','"
						+ cpOrSeed + "','" + prnData.getVariety() + "','" + prnData.getVariety() + "','"
						+ prnData.getSummer() + "','" + prnData.getKharif() + "'" + ",'" + prnData.getRabi() + "',"
						+ prnData.getGeneticPurity() + "" + "," + prnData.getGermination() + "" + ","
						+ prnData.getTotalNetWeight() + ",'" + prnData.getTreatment() + "',"
						+ prnData.getTreatedWithDeltamthain() + "" + ",'" + prnData.getUrl() + "',"
						+ prnData.getPhysicalPurity() + ",0,1,'" + tableName + "',0" + insertAliasCodeValue.trim()
						+ ")";
			} else {
				sQL = " INSERT INTO [PRODUCTION_DATA_FOR_PRIMARY_SECONDARY_CP_AND_SEED] "
						+ "(ACTIVE,CREATED_ON,CROP_NAME,COMPANY_NAME,PLANT_CODE,LINE_CODE,PACK_NET_WEIGHT,"
						+ " PACK_NET_WEIGHT_UNIT,GTIN_NUMBER,BATCH_NUMBER,MANUFACTURE_DATE,MRP,UNIT_PRICE,UID_CODE,STATUS"
						+ ",SERIAL_NUMBER,PRINTED_CODE_SYNC_ON,PRINTED_USER_ID,PRINT_JOB_ID"
						+ ",PRINTED_PLANT_CODE,LOT_NUMBER,MATERIAL_SUFFIX,CODES_YEAR"
						+ ",QRCODE_TYPE,CP_SEED,VARIETY_NAME,PRODUCT_NAME,EXPIRY_DATE,PRINTED_ON"
						+ ",SUMMER,KHARIF,RABI,GENETIC_PURITY,GERMINATION,TOTAL_NET_WEIGHT,TREATED_TEXT"
						+ ",TREATED_WITH_DELTAMTHAIN,QR_CODE_DATA,PHYSICAL_PURITY,IS_SYNC_ACVISS,IS_SYNC,TABLE_NAME,NO_OF_UNIT)"
						+ " values (1,getdate(),'" + prnData.getCropName() + "','" + prnData.getCompanyName() + "','"
						+ prnData.getPlantCode() + "'" + ",'" + prnData.getLineCode() + "'," + prnData.getNetWeight()
						+ "" + ",'" + prnData.getNetWeightUnits() + "','" + prnData.getGtinNumber() + "','"
						+ prnData.getBatchNumber() + "'" + ",'"
						+ DateUtils.getTimeStampDateFromStringTimeStampMicroSS(prnData.getPackedOn()) + "',"
						+ prnData.getMrp() + "" + "," + prnData.getUnitPrice() + "" + ",'" + prnData.getUidCode()
						+ "','" + prnData.getStatus() + "'" + "," + prnData.getSerialNo() + ",getdate(),'"
						+ prnData.getPrintedUserId() + "'" + ",'" + prnData.getPrintJobId() + "','"
						+ prnData.getPrintedPlantCode() + "','" + prnData.getLotNo() + "'" + ",'"
						+ prnData.getMaterialSuffix() + "','" + prnData.getCodesYear() + "','" + qrCodeType + "','"
						+ cpOrSeed + "','" + prnData.getVarietyName() + "'" + ",'" + prnData.getVarietyName() + "' ,'"
						+ DateUtils.getTimeStampDateFromStringTimeStampMicroSS(prnData.getValidUpto()) + "','"
						+ prnData.getPrintedOn() + "','" + prnData.getSummer() + "','" + prnData.getKharif() + "'"
						+ ",'" + prnData.getRabi() + "'," + prnData.getGeneticPurity() + "" + ","
						+ prnData.getGermination() + "" + "," + prnData.getTotalNetWeight() + ",'"
						+ prnData.getTreatedText() + "'," + prnData.getTreatedWithDeltamthain() + "" + ",'"
						+ prnData.getQrcodeData() + "'," + prnData.getPhysicalPurity() + ",0,1,'" + tableName + "',"
						+ (prnData.getTotalNetWeight().doubleValue() / Double.parseDouble(prnData.getNetWeight()))
						+ ")";
			}

			return sqlQueryManager.insertQRCodeScanData(sQL);
		} catch (Exception e) {
			LOG.info("insertQRCodeScanData ==> " + e.getStackTrace(), e);
			return "Failure";
		}

	}

	public PrintedDataDetailsSync getProductDetailsUidCode(String uidCode) {

		PrintedDataDetailsSync dto = null;

		PrintedDataDetailsSync productDetails = printedDataDetailsSyncManager.getProductDetailsWithUidCode(uidCode);
		if (productDetails == null) {
			return null;
		}
		if (productDetails != null) {

			dto = new PrintedDataDetailsSync();

			// Company / Plant / Line
			dto.setCompanyName(productDetails.getCompanyName());
			dto.setPlantCode(productDetails.getPlantCode());
			dto.setPlantName(productDetails.getPlantName());
			dto.setLineCode(productDetails.getLineCode());
			dto.setLineName(productDetails.getLineName());

			// Product Info
			dto.setProductName(productDetails.getProductName());
			dto.setCustomerCode(productDetails.getCustomerCode());

			// Pack Info
			dto.setPackSize(productDetails.getPackSize());
			dto.setPackUnit(productDetails.getPackUnit());

			// Pricing
			dto.setMrp(productDetails.getMrp());
			dto.setUnitPrice(productDetails.getUnitPrice());

			// Batch / Manufacturing
			dto.setBatchNumber(productDetails.getBatchNumber());
			// dto.setManufactureDate(productDetails.getManufactureDate());
			// dto.setExpiryDate(productDetails.getExpiryDate());
			// dto.setDateOfTest(productDetails.getDateOfTest());
			// dto.setManufactureDate(formatToDDMMYYYY(productDetails.getManufactureDate()));
			// dto.setExpiryDate(formatToDDMMYYYY(productDetails.getExpiryDate()));
			// dto.setDateOfTest(formatToDDMMYYYY(productDetails.getDateOfTest()));
			dto.setManufactureDate(
					productDetails.getManufactureDate() != null ? formatToDDMMYYYY(productDetails.getManufactureDate())
							: null);

			dto.setExpiryDate(
					productDetails.getExpiryDate() != null ? formatToDDMMYYYY(productDetails.getExpiryDate()) : null);

			dto.setDateOfTest(
					productDetails.getDateOfTest() != null ? formatToDDMMYYYY(productDetails.getDateOfTest()) : null);
			// UID / Serial
			dto.setUidCode(productDetails.getUidCode());
			dto.setSerialNumber(productDetails.getSerialNumber());
			dto.setUidBy(productDetails.getUidBy());

			// Print Details
			dto.setPrintedOn(productDetails.getPrintedOn());
			dto.setPrintedUserId(productDetails.getPrintedUserId());
			dto.setPrintedPlantCode(productDetails.getPrintedPlantCode());
			dto.setPrintJobId(productDetails.getPrintJobId());
			dto.setCodesYear(productDetails.getCodesYear());

			// Production
			dto.setProductionPlanId(productDetails.getProductionPlanId());
			dto.setNoOfPackets(productDetails.getNoOfPackets());

			// Usage Info
			dto.setUsed(productDetails.getUsed());
			dto.setUsedDate(productDetails.getUsedDate());
			dto.setYearOfUsage(productDetails.getYearOfUsage());

			// URL Info
			dto.setUrl(productDetails.getUrl());
			dto.setShortUrl(productDetails.getShortUrl());
			dto.setUseShortUrl(productDetails.getUseShortUrl());

			// Status / Sync
			dto.setStatus(productDetails.getStatus());
			dto.setIsSync(productDetails.getIsSync());
			dto.setPrintedCodeSyncOn(productDetails.getPrintedCodeSyncOn());
		}

		return dto;
	}

	// public ResponseDTO saveProductMasterDetails(HttpServletRequest request,
	// String jsonData, MultipartFile productImage,
	// MultipartFile leafLetPDF) {
	//
	// ResponseDTO resp = new ResponseDTO();
	//
	// try {
	// LOG.info("jsonData length ==> " + (jsonData != null ? jsonData.length() :
	// 0));
	// // Deserialize JSON
	// CentralDB_ProductMasterDTO centralDto = new
	// ObjectMapper().readValue(jsonData,
	// CentralDB_ProductMasterDTO.class);
	//
	// if (centralDto.getSecurityKey() == null ||
	// centralDto.getSecurityKey().trim().isEmpty()) {
	// resp.setMessage("Security key is required");
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Security key missing");
	// return resp;
	// }
	//
	// CentralDBCompanyDetails comp = centralDBCompanyDetailsManager
	// .getCompanyDetailsByCompanyCodeAndPlantIdAndLineId(centralDto.getCompanyCode(),
	// centralDto.getPlantId(), centralDto.getLineId());
	// if (comp == null) {
	// resp.setMessage("Company/Plant/Line not found");
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Invalid configuration");
	// return resp;
	// }
	// if (!centralDto.getSecurityKey().equalsIgnoreCase(comp.getSecureKey())) {
	// resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// return resp;
	// }
	// // Duplicate check
	// boolean duplicateExists = centralDBProductMasterManagers
	// .existsByProductNameAndCompanyCodeAndEffectiveFromDate(centralDto.getProductName(),
	// centralDto.getCompanyCode(), centralDto.getEffectiveFromDate());
	//
	// if (duplicateExists) {
	// resp.setMessage("Duplicate product found");
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Product already exists with same name and effective date");
	// return resp;
	// }
	//
	// CentralDB_ProductMaster central = new CentralDB_ProductMaster();
	// central.setActive(true);
	// central.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
	// central.setProductName(safeTrim(centralDto.getProductName()));
	// central.setProductCode(safeTrim(centralDto.getProductCode()));
	// central.setProductTechnicalName(safeTrim(centralDto.getTechnicalName()));
	//
	// central.setPackSize(centralDto.getPackSize());
	// central.setPackUnit(safeTrim(centralDto.getPackUnit()));
	// central.setNoOfUnits(centralDto.getNoOfUnits());
	//
	// central.setPackingDescription(safeTrim(centralDto.getPackingDesc()));
	//
	// central.setMrp(centralDto.getMrp());
	// central.setUnitPriceInGrmMl(centralDto.getUnitPrice());
	//
	// central.setMfgDate(safeTrim(centralDto.getMfgDate()));
	// central.setExpDate(safeTrim(centralDto.getExpDate()));
	//
	// central.setManufacturerName(safeTrim(centralDto.getManufacturerName()));
	// central.setMarketedBy(safeTrim(centralDto.getMarketedBy()));
	// central.setManufactureFor(safeTrim(centralDto.getManufactureFor()));
	//
	// central.setRegistratonNumber(safeTrim(centralDto.getRegistrationNo()));
	// central.setLicNumber(safeTrim(centralDto.getLicNumber()));
	//
	// central.setCautionarySymbol(safeTrim(centralDto.getCautionarySymbol()));
	// central.setCustomerCareDetails(safeTrim(centralDto.getCustomerCareDetails()));
	// central.setAntidoteStatement(safeTrim(centralDto.getAntidoteStatement()));
	//
	// central.setEffectiveFromDate(safeTrim(centralDto.getEffectiveFromDate()));
	// central.setEffectiveToDate(safeTrim(centralDto.getEffectiveToDate()));
	// central.setPlantId(safeTrim(comp.getPlantId()));
	// central.setLineId(safeTrim(comp.getLineId()));
	// central.setCompanyName(safeTrim(comp.getCompanyName()));
	// central.setCompanyId(safeTrim(comp.getCompanyId()));
	// central.setPlantName(safeTrim(comp.getPlantName()));
	// central.setLineName(safeTrim(comp.getLineName()));
	// central.setStatus(safeTrim(centralDto.getStatus()));
	// // Base directories
	// String imageBaseDir = appConfig.getProperty("IMAGE_PATH");
	// String pdfBaseDir = appConfig.getProperty("PDF_PATH");
	// // Ensure directories exist
	// File imageDir = new File(imageBaseDir);
	// if (!imageDir.exists()) {
	// imageDir.mkdirs();
	// LOG.info("Created image directory: " + imageBaseDir);
	// }
	// File pdfDir = new File(pdfBaseDir);
	// if (!pdfDir.exists()) {
	// pdfDir.mkdirs();
	// LOG.info("Created PDF directory: " + pdfBaseDir);
	// }
	// String imagePath = null;
	// String pdfPath = null;
	//
	// // Save product image
	// if (productImage != null && !productImage.isEmpty()) {
	// String fileName = System.currentTimeMillis() + "_" +
	// productImage.getOriginalFilename();
	// String fullPath = imageBaseDir + fileName;
	// productImage.transferTo(new File(fullPath));
	// imagePath = fullPath;
	// LOG.info("Product image saved: " + fullPath);
	// }
	// // Save leaflet PDF
	// if (leafLetPDF != null && !leafLetPDF.isEmpty()) {
	// String fileName = System.currentTimeMillis() + "_" +
	// leafLetPDF.getOriginalFilename();
	// String fullPath = pdfBaseDir + fileName;
	// leafLetPDF.transferTo(new File(fullPath));
	// pdfPath = fullPath;
	// LOG.info("Leaflet PDF saved: " + fullPath);
	// }
	// // Store paths in entity (make sure these fields exist in
	// // CentralDB_ProductMaster)
	// central.setProductImagePath(imagePath);
	// central.setLeafLetPAth(pdfPath);
	// LOG.info("Entity ready to save: " + central.toString());
	// // Save to database
	// centralDBProductMasterManagers.saveOrUpdate(central);
	// resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
	// resp.setResponse("Product master details saved successfully.");
	// } catch (JsonProcessingException e) {
	// LOG.error("JSON parsing failed", e);
	// resp.setMessage("Invalid JSON format");
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("JSON error: " + e.getMessage());
	// } catch (Exception e) {
	// LOG.error("Error saving product master", e);
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Server error: " + (e.getMessage() != null ? e.getMessage()
	// : "Unknown"));
	// }
	//
	// return resp;
	// }

	public ResponseDTO saveProductMasterDetails(HttpServletRequest request, String jsonData, MultipartFile productImage,
			Map<String, MultipartFile> allFiles) {

		ResponseDTO resp = new ResponseDTO();

		try {
			LOG.info("Multipart request received - jsonData length: {}" + jsonData != null ? jsonData.length() : 0);

			// Deserialize JSON
			ObjectMapper mapper = new ObjectMapper();
			CentralDB_ProductMasterDTO centralDto = mapper.readValue(jsonData, CentralDB_ProductMasterDTO.class);

			// Security & company validation
			if (centralDto.getSecurityKey() == null || centralDto.getSecurityKey().trim().isEmpty()) {
				resp.setMessage("Security key is required");
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse("Security key missing");
				return resp;
			}

			CentralDBCompanyDetails comp = centralDBCompanyDetailsManager
					.getCompanyDetailsByCompanyCodeAndPlantIdAndLineId(centralDto.getCompanyCode(),
							centralDto.getPlantId(), centralDto.getLineId());

			if (comp == null) {
				resp.setMessage("Company/Plant/Line not found");
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse("Invalid configuration");
				return resp;
			}

			if (!centralDto.getSecurityKey().equalsIgnoreCase(comp.getSecureKey())) {
				resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
				return resp;
			}

			// Load or create product
			CentralDB_ProductMaster central = null;
			boolean isUpdate = false;
			String productCode = safeTrim(centralDto.getProductCode());

			if (productCode != null && !productCode.trim().isEmpty()) {
				central = centralDBProductMasterManagers.findByProductCode(productCode);
				if (central != null) {
					isUpdate = true;
					LOG.info("Updating existing product: {}" + productCode);
				}
			}

			if (central == null) {
				central = new CentralDB_ProductMaster();
				central.setActive(true);
				central.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
				LOG.info("Creating new product: {}" + centralDto.getProductName());
			}

			// Update common fields
			central.setProductName(safeTrim(centralDto.getProductName()));
			central.setProductCode(safeTrim(centralDto.getProductCode()));
			central.setProductTechnicalName(safeTrim(centralDto.getTechnicalName()));
			central.setPackSize(centralDto.getPackSize());
			central.setPackUnit(safeTrim(centralDto.getPackUnit()));
			central.setNoOfUnits(centralDto.getNoOfUnits());
			central.setPackingDescription(safeTrim(centralDto.getPackingDesc()));
			central.setMrp(centralDto.getMrp());
			central.setUnitPriceInGrmMl(centralDto.getUnitPrice());
			central.setMfgDate(safeTrim(centralDto.getMfgDate()));
			central.setExpDate(safeTrim(centralDto.getExpDate()));
			central.setManufacturerName(safeTrim(centralDto.getManufacturerName()));
			central.setMarketedBy(safeTrim(centralDto.getMarketedBy()));
			central.setManufactureFor(safeTrim(centralDto.getManufactureFor()));
			central.setRegistratonNumber(safeTrim(centralDto.getRegistrationNo()));
			central.setLicNumber(safeTrim(centralDto.getLicNumber()));
			central.setCautionarySymbol(safeTrim(centralDto.getCautionarySymbol()));
			central.setCustomerCareDetails(safeTrim(centralDto.getCustomerCareDetails()));
			central.setAntidoteStatement(safeTrim(centralDto.getAntidoteStatement()));
			central.setEffectiveFromDate(safeTrim(centralDto.getEffectiveFromDate()));
			central.setEffectiveToDate(safeTrim(centralDto.getEffectiveToDate()));
			central.setStatus(safeTrim(centralDto.getStatus()));

			if (!isUpdate) {
				central.setPlantId(safeTrim(comp.getPlantId()));
				central.setLineId(safeTrim(comp.getLineId()));
				central.setCompanyName(safeTrim(comp.getCompanyName()));
				central.setCompanyId(safeTrim(comp.getCompanyId()));
				central.setPlantName(safeTrim(comp.getPlantName()));
				central.setLineName(safeTrim(comp.getLineName()));
			}

			central.setModifiedOn(DateUtils.getCurrentSystemTimestamp());

			// File paths
			String imageBaseDir = appConfig.getProperty("IMAGE_PATH");
			String pdfBaseDir = appConfig.getProperty("PDF_PATH");

			LOG.info("imageBaseDir: {}" + imageBaseDir);
			LOG.info("pdfBaseDir:   {}" + pdfBaseDir);

			// Ensure directories exist
			new File(imageBaseDir).mkdirs();
			new File(pdfBaseDir).mkdirs();

			// Save product image (full path is okay here)
			String imagePath = null;
			if (productImage != null && !productImage.isEmpty()) {
				String orig = productImage.getOriginalFilename() != null ? productImage.getOriginalFilename()
						: "image.jpg";
				String filename = System.currentTimeMillis() + "_" + sanitizeFilename(orig);
				String fullPath = imageBaseDir + File.separator + filename;
				LOG.info("Product image filename:" + filename);
				LOG.info("Product image saved Path:" + fullPath);
				productImage.transferTo(new File(fullPath));
				imagePath = filename; // if needed addd full path also

			}
			central.setProductImagePath(imagePath);
			LOG.info("imagePath: {}" + imagePath != null ? imagePath : "null");

			String existing = central.getLeafLetPAth();
			Map<String, String> langToFilename = new LinkedHashMap<>();

			// Parse existing (handle both old full paths and filenames)
			if (existing != null && !existing.trim().isEmpty()) {
				for (String part : existing.split(",")) {
					part = part.trim();
					if (part.isEmpty())
						continue;

					int idx = part.indexOf(':');
					if (idx <= 0)
						continue;

					String lang = part.substring(0, idx).trim().toUpperCase();
					String value = part.substring(idx + 1).trim();

					int lastSep = Math.max(value.lastIndexOf('/'), value.lastIndexOf('\\'));
					if (lastSep >= 0) {
						value = value.substring(lastSep + 1);
					}

					langToFilename.put(lang, value);
				}
			}

			int added = 0, replaced = 0, skipped = 0;

			for (Map.Entry<String, MultipartFile> e : allFiles.entrySet()) {
				String param = e.getKey();
				MultipartFile file = e.getValue();

				if (!param.startsWith("leafletPDF_") || file == null || file.isEmpty())
					continue;

				String lang = param.substring("leafletPDF_".length()).trim().toUpperCase();

				if (!"application/pdf".equalsIgnoreCase(file.getContentType())) {
					LOG.warn("Skipping non-PDF: {}" + param);
					continue;
				}

				String origName = file.getOriginalFilename() != null ? file.getOriginalFilename() : "leaflet.pdf";

				String safeName = sanitizeFilename(origName);
				String filename = System.currentTimeMillis() + "_" + lang + "_" + safeName;
				String fullPath = pdfBaseDir + File.separator + filename;

				// Optional skip if identical
				if (langToFilename.containsKey(lang)) {
					File old = new File(pdfBaseDir, langToFilename.get(lang));
					if (old.exists() && file.getSize() == old.length()) {
						LOG.info("Identical leaflet exists for {} skipping" + lang);
						skipped++;
						continue;
					}
					// Optional: old.delete();
				}

				file.transferTo(new File(fullPath));
				LOG.info("Saved leaflet {}  {}" + lang + "," + fullPath);

				langToFilename.put(lang, filename);

				if (langToFilename.containsKey(lang))
					replaced++;
				else
					added++;
			}

			StringBuilder sb = new StringBuilder();
			langToFilename.forEach((lang, fn) -> {
				if (sb.length() > 0)
					sb.append(",");
				sb.append(lang).append(":").append(fn);
			});

			String finalValue = sb.toString();
			central.setLeafLetPAth(finalValue);

			LOG.info("Final leaflet paths saved to DB: " + (finalValue.isEmpty() ? "<empty>" : finalValue));

			LOG.info("Leaflet stats  added: " + added + ", replaced: " + replaced + ", skipped: " + skipped);
			// Save to database
			centralDBProductMasterManagers.saveOrUpdate(central);

			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse("Product " + (isUpdate ? "updated" : "created") + " successfully. Leaflets: "
					+ (added + replaced) + " (skipped: " + skipped + ")");

		} catch (JsonProcessingException e) {
			LOG.error("JSON parsing failed", e);
			resp.setMessage("Invalid JSON format");
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse("JSON error: " + e.getMessage());
		} catch (IOException e) {
			LOG.error("File save error", e);
			resp.setMessage("Failed to save file(s)");
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(e.getMessage());
		} catch (Exception e) {
			LOG.error("Error saving product master", e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse("Server error: " + e.getMessage());
		}

		return resp;
	}

	private String sanitizeFilename(String filename) {
		if (filename == null || filename.trim().isEmpty()) {
			return "unnamed";
		}
		// Replace anything that is not alphanumeric, dot, underscore, hyphen
		return filename.replaceAll("[^a-zA-Z0-9._-]", "_");
	}

	// public CentralDB_ProductMaster getProductDataByUidCodeNew(String productName,
	// String mfgDate) {
	//
	// CentralDB_ProductMaster dto = null;
	//
	// CentralDB_ProductMaster productDetails = centralDBProductMasterManagers
	// .getProductDataByProductDetailsNew(productName, mfgDate);
	// LOG.info("::::productDetails::::::::::::::::::::::::" +
	// productDetails.toString());
	//
	// if (productDetails != null) {
	//
	// dto = new CentralDB_ProductMaster();
	//
	// dto.setId(productDetails.getId());
	// dto.setActive(productDetails.getActive());
	// dto.setCreatedOn(productDetails.getCreatedOn());
	// dto.setAntidoteStatement(productDetails.getAntidoteStatement());
	// dto.setCautionarySymbol(productDetails.getCautionarySymbol());
	// dto.setCompanyName(productDetails.getCompanyName());
	// dto.setCustomerCareDetails(productDetails.getCustomerCareDetails());
	// dto.setEffectiveFromDate(productDetails.getEffectiveFromDate());
	// dto.setEffectiveToDate(productDetails.getEffectiveToDate());
	// dto.setExpDate(productDetails.getExpDate());
	// dto.setLeafLetPAth(productDetails.getLeafLetPAth());
	// dto.setLicNumber(productDetails.getLicNumber());
	// dto.setLineId(productDetails.getLineId());
	// dto.setLineName(productDetails.getLineName());
	// dto.setManufactureFor(productDetails.getManufactureFor());
	// dto.setManufacturerName(productDetails.getManufacturerName());
	// dto.setMarketedBy(productDetails.getMarketedBy());
	// dto.setMfgDate(productDetails.getMfgDate());
	// dto.setModifiedOn(productDetails.getModifiedOn());
	// dto.setMrp(productDetails.getMrp());
	// dto.setNoOfUnits(productDetails.getNoOfUnits());
	// dto.setPackSize(productDetails.getPackSize());
	// dto.setPackUnit(productDetails.getPackUnit());
	// dto.setPackingDescription(productDetails.getPackingDescription());
	// dto.setPlantId(productDetails.getPlantId());
	// dto.setPlantName(productDetails.getPlantName());
	// dto.setProductCode(productDetails.getProductCode());
	// dto.setProductImagePath(productDetails.getProductImagePath());
	// dto.setProductName(productDetails.getProductName());
	// dto.setProductTechnicalName(productDetails.getProductTechnicalName());
	// dto.setRegistratonNumber(productDetails.getRegistratonNumber());
	// dto.setStatus(productDetails.getStatus());
	// dto.setUnitPriceInGrmMl(productDetails.getUnitPriceInGrmMl());
	// }
	//
	// return dto;
	// }

	public CentralDB_ProductMaster getProductDataByUidCodeNew(String productName, BigDecimal packSize) {

		CentralDB_ProductMaster dto = null;

		CentralDB_ProductMaster productDetails = centralDBProductMasterManagers
				.getProductDataByProductDetailsNew(productName, packSize);
		LOG.info("::::productDetails::::::::::::::::::::::::" + productDetails.toString());

		if (productDetails != null) {

			dto = new CentralDB_ProductMaster();

			dto.setId(productDetails.getId());
			dto.setActive(productDetails.getActive());
			dto.setCreatedOn(productDetails.getCreatedOn());
			dto.setAntidoteStatement(productDetails.getAntidoteStatement());
			dto.setCautionarySymbol(productDetails.getCautionarySymbol());
			dto.setCompanyName(productDetails.getCompanyName());
			dto.setCustomerCareDetails(productDetails.getCustomerCareDetails());
			dto.setEffectiveFromDate(productDetails.getEffectiveFromDate());
			dto.setEffectiveToDate(productDetails.getEffectiveToDate());
			dto.setExpDate(productDetails.getExpDate());
			dto.setLeafLetPAth(productDetails.getLeafLetPAth());
			dto.setLicNumber(productDetails.getLicNumber());
			dto.setLineId(productDetails.getLineId());
			dto.setLineName(productDetails.getLineName());
			dto.setManufactureFor(productDetails.getManufactureFor());
			dto.setManufacturerName(productDetails.getManufacturerName());
			dto.setMarketedBy(productDetails.getMarketedBy());
			dto.setMfgDate(productDetails.getMfgDate());
			dto.setModifiedOn(productDetails.getModifiedOn());
			dto.setMrp(productDetails.getMrp());
			dto.setNoOfUnits(productDetails.getNoOfUnits());
			dto.setPackSize(productDetails.getPackSize());
			dto.setPackUnit(productDetails.getPackUnit());
			dto.setPackingDescription(productDetails.getPackingDescription());
			dto.setPlantId(productDetails.getPlantId());
			dto.setPlantName(productDetails.getPlantName());
			dto.setProductCode(productDetails.getProductCode());
			dto.setProductImagePath(productDetails.getProductImagePath());
			dto.setProductName(productDetails.getProductName());
			dto.setProductTechnicalName(productDetails.getProductTechnicalName());
			dto.setRegistratonNumber(productDetails.getRegistratonNumber());
			dto.setStatus(productDetails.getStatus());
			dto.setUnitPriceInGrmMl(productDetails.getUnitPriceInGrmMl());
		}

		return dto;
	}

	@Transactional(readOnly = true)
	public CentralDB_ProductMaster getProductByCode(String productCode) {
		if (productCode == null || productCode.trim().isEmpty()) {
			return null;
		}
		return centralDBProductMasterManagers.findByProductCode(productCode.trim());
	}

	@SuppressWarnings("unused")
	public ResponseDTO saveProductMasterDetailsNew(HttpServletRequest request, String jsonData,
			MultipartFile productImage, MultipartFile leafletPDF) {

		ResponseDTO resp = new ResponseDTO();

		try {
			LOG.info("Saving Product Master - Single Leaflet Mode");

			ObjectMapper mapper = new ObjectMapper();
			CentralDB_ProductMasterDTO centralDto = mapper.readValue(jsonData, CentralDB_ProductMasterDTO.class);

			// Security & Company Validation
			if (centralDto.getSecurityKey() == null || centralDto.getSecurityKey().trim().isEmpty()) {
				resp.setMessage("Security key is required");
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse("Security key missing");
				return resp;
			}

			CentralDBCompanyDetails comp = centralDBCompanyDetailsManager
					.getCompanyDetailsByCompanyCodeAndPlantIdAndLineId(centralDto.getCompanyCode(),
							centralDto.getPlantId(), centralDto.getLineId());

			if (comp == null) {
				resp.setMessage("Company/Plant/Line not found");
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				return resp;
			}

			if (!centralDto.getSecurityKey().equalsIgnoreCase(comp.getSecureKey())) {
				resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				return resp;
			}

			// Load or Create
			// CentralDB_ProductMaster central = null;
			// boolean isUpdate = false;
			// String productCode = safeTrim(centralDto.getProductCode());
			//
			// if (productCode != null && !productCode.isEmpty()) {
			// central = centralDBProductMasterManagers.findByProductCode(productCode);
			// if (central != null) isUpdate = true;
			// }
			CentralDB_ProductMaster central = null;
			boolean isUpdate = false;

			String productCode = safeTrim(centralDto.getProductCode());
			BigDecimal mrp = centralDto.getMrp(); // make sure DTO has BigDecimal

			if (productCode != null && !productCode.isEmpty() && mrp != null) {
				central = centralDBProductMasterManagers.findByProductCodeAndMRPnEW(productCode, centralDto.getMrp());

				if (central != null) {
					isUpdate = true;
				}
			}
			if (central == null) {
				central = new CentralDB_ProductMaster();
				central.setActive(true);
				central.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
			}

			// Update Fields
			central.setProductName(safeTrim(centralDto.getProductName()));
			central.setProductCode(safeTrim(centralDto.getProductCode()));
			central.setProductTechnicalName(safeTrim(centralDto.getTechnicalName()));
			central.setPackSize(centralDto.getPackSize());
			central.setPackUnit(safeTrim(centralDto.getPackUnit()));
			central.setNoOfUnits(centralDto.getNoOfUnits());
			central.setPackingDescription(safeTrim(centralDto.getPackingDesc()));
			central.setMrp(centralDto.getMrp());
			central.setUnitPriceInGrmMl(centralDto.getUnitPrice());
			central.setMfgDate(safeTrim(centralDto.getMfgDate()));
			central.setExpDate(safeTrim(centralDto.getExpDate()));
			central.setManufacturerName(safeTrim(centralDto.getManufacturerName()));
			central.setMarketedBy(safeTrim(centralDto.getMarketedBy()));
			central.setManufactureFor(safeTrim(centralDto.getManufactureFor()));
			central.setRegistratonNumber(safeTrim(centralDto.getRegistrationNo()));
			central.setLicNumber(safeTrim(centralDto.getLicNumber()));
			central.setCautionarySymbol(safeTrim(centralDto.getCautionarySymbol()));
			central.setCustomerCareDetails(safeTrim(centralDto.getCustomerCareDetails()));
			central.setAntidoteStatement(safeTrim(centralDto.getAntidoteStatement()));
			central.setEffectiveFromDate(safeTrim(centralDto.getEffectiveFromDate()));
			central.setEffectiveToDate(safeTrim(centralDto.getEffectiveToDate()));
			central.setStatus(safeTrim(centralDto.getStatus()));

			if (!isUpdate) {
				central.setPlantId(safeTrim(comp.getPlantId()));
				central.setLineId(safeTrim(comp.getLineId()));
				central.setCompanyName(safeTrim(comp.getCompanyName()));
				central.setCompanyId(safeTrim(comp.getCompanyId()));
				central.setPlantName(safeTrim(comp.getPlantName()));
				central.setLineName(safeTrim(comp.getLineName()));
			}

			central.setModifiedOn(DateUtils.getCurrentSystemTimestamp());

			// File Directories
			String imageBaseDir = appConfig.getProperty("IMAGE_PATH");
			String pdfBaseDir = appConfig.getProperty("PDF_PATH");
			new File(imageBaseDir).mkdirs();
			new File(pdfBaseDir).mkdirs();

			// ====================== Save Product Image ======================
			if (productImage != null && !productImage.isEmpty()) {
				String orig = productImage.getOriginalFilename() != null ? productImage.getOriginalFilename()
						: "image.jpg";
				String filename = System.currentTimeMillis() + "_" + sanitizeFilename(orig);
				String fullPath = imageBaseDir + File.separator + filename;

				productImage.transferTo(new File(fullPath));
				central.setProductImagePath(appConfig.getProperty("PRODUCT_IMAGE_PATH") + filename);
			}

			// ====================== Save Single Leaflet PDF ======================
			if (leafletPDF != null && !leafletPDF.isEmpty()) {
				if (!"application/pdf".equalsIgnoreCase(leafletPDF.getContentType())) {
					resp.setMessage("Only PDF files are allowed for leaflet");
					resp.setStatusCode("400");
					return resp;
				}

				String origName = leafletPDF.getOriginalFilename() != null ? leafletPDF.getOriginalFilename()
						: "leaflet.pdf";
				String safeName = sanitizeFilename(origName);
				String filename = System.currentTimeMillis() + "_leaflet_" + safeName;
				String fullPath = pdfBaseDir + File.separator + filename;

				leafletPDF.transferTo(new File(fullPath));

				// Store only filename (No Language)
				central.setLeafLetPAth(appConfig.getProperty("LEAFLET_PATH") + filename);

				LOG.info("Leaflet saved: " + filename);
			}

			// Save to Database
			centralDBProductMasterManagers.saveOrUpdate(central);

			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse("Product " + (isUpdate ? "updated" : "created") + " successfully.");

		} catch (Exception e) {
			LOG.error("Error in saveProductMasterDetails", e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse("Server error: " + e.getMessage());
		}

		return resp;
	}

	private String formatToDDMMYYYY(Object dateObj) {
		if (dateObj == null)
			return "";

		try {
			if (dateObj instanceof java.util.Date) {
				return new java.text.SimpleDateFormat("dd-MM-yyyy").format((java.util.Date) dateObj);
			}

			String dateStr = dateObj.toString();

			String[] formats = { "yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd", "dd-MM-yyyy", "yyyy/MM/dd", "dd/MM/yyyy" };

			for (String format : formats) {
				try {
					java.text.SimpleDateFormat input = new java.text.SimpleDateFormat(format);
					java.util.Date date = input.parse(dateStr);
					return new java.text.SimpleDateFormat("dd-MM-yyyy").format(date);
				} catch (Exception e) {
					// try next format
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return "";
	}

	@Transactional(readOnly = true)
	public CentralDB_ProductMaster getProductByCodeAndMRP(String productCode, String mrp) {

		if (productCode == null || productCode.trim().isEmpty()) {
			return null;
		}

		return centralDBProductMasterManagers.findByProductCodeAndMRP(productCode.trim(), mrp);
	}

	// @Transactional
	// public synchronized ResponseDTO uploadDataForCentralDB(ResponseDTO resp,
	// String requestJson) {
	//
	// LOG.info("[UPLOAD_DATA] Request received: " + requestJson);
	//
	// try {
	// SyncListDTO dtoList = new ObjectMapper().readValue(requestJson,
	// SyncListDTO.class);
	// List<String> respIds = new ArrayList<>();
	//
	// if (dtoList == null || dtoList.getSyncList().isEmpty()) {
	// LOG.warn("[UPLOAD_DATA] Empty or null sync list received.");
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Sync list is empty.");
	// return resp;
	// }
	//
	// LOG.info("[UPLOAD_DATA] SyncList Size: " + dtoList.getSyncList().size());
	//
	// CentralDBCompanyDetails cenDBcomp =
	// centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
	// dtoList.getCompanyCode(),
	// dtoList.getPlantCode(),
	// dtoList.getLineCode());
	//
	// if (cenDBcomp == null) {
	// LOG.error("[UPLOAD_DATA] Company details not found for given codes.");
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Company details not found.");
	// return resp;
	// }
	//
	// LOG.info("[UPLOAD_DATA] Validating security key for plant: " +
	// cenDBcomp.getPlantName());
	//
	// if (!dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
	// LOG.error("[UPLOAD_DATA] Invalid security key provided.");
	// resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// return resp;
	// }
	//
	// int batchSize = 500;
	// int count = 0;
	//
	// for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
	// try {
	//
	//
	// PrintedDataDetailsSync psysc = new PrintedDataDetailsSync();
	//
	// psysc.setActive(true);
	// psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
	// psysc.setDateOfTest(prnData.getDateOfTest());
	// psysc.setUidCode(prnData.getUidCode());
	// psysc.setSerialNumber(prnData.getSerialNo());
	// psysc.setStatus(prnData.getStatus());
	// psysc.setProductName(prnData.getProductName());
	//
	// psysc.setBatchNumber(prnData.getBatchNumber());
	// psysc.setPackSize(prnData.getPackSize());
	// psysc.setPackUnit(prnData.getPackUnit());
	// psysc.setMrp(prnData.getMrp());
	// psysc.setUnitPrice(prnData.getUnitPrice());
	// psysc.setUrl(prnData.getUrl());
	// psysc.setCustomerCode(prnData.getCustomerCode());
	// psysc.setPlantName(prnData.getPlantName());
	// psysc.setLineName(prnData.getLineName());
	//
	// psysc.setUsed(prnData.getUsed());
	// psysc.setYearOfUsage(prnData.getYearOfUsage());
	// psysc.setUidBy(prnData.getUidBy());
	// psysc.setUseShortUrl(prnData.getUseShortUrl());
	// psysc.setShortUrl(prnData.getShortUrl());
	// psysc.setProductionPlanId(prnData.getProductionPlanId());
	// psysc.setUserId(prnData.getUserId());
	// psysc.setManufactureDate(prnData.getManufactureDate());
	// psysc.setExpiryDate(prnData.getExpiryDate());
	//
	// psysc.setCodesYear(prnData.getCodesYear());
	// psysc.setCompanyName(prnData.getCompanyName());
	// psysc.setLineCode(prnData.getLineCode());
	// psysc.setPlantCode(prnData.getPlantCode());
	// psysc.setPrintJobId(prnData.getPrintJobId());
	// psysc.setPrintedOn(prnData.getPrintedOn());
	// psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());
	// psysc.setPrintedUserId(prnData.getPrintedUserId());
	//
	// psysc.setUsed(prnData.getUsed());
	// psysc.setUserId(prnData.getUserId());
	// psysc.setNoOfPackets(prnData.getNoOfPackets());
	// psysc.setUsedDate(prnData.getUsedDate());
	// psysc.setYearOfUsage(prnData.getYearofUsage());
	// psysc.setCodesYear(prnData.getCodesYear());
	//
	// psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());
	//
	// printedDataDetailsSyncManager.saveOrUpdate(psysc);
	//
	// respIds.add(prnData.getId() + "");
	//
	// count++;
	//
	// if (count % batchSize == 0) {
	// printedDataDetailsSyncManager.flush();
	// printedDataDetailsSyncManager.clear();
	// LOG.info("[UPLOAD_DATA] Batch flushed: " + count);
	// }
	//
	// } catch (Exception e) {
	// LOG.error("[UPLOAD_DATA] Error processing UID: " + prnData.getUidCode(), e);
	// }
	// }
	//
	// // Final flush
	// printedDataDetailsSyncManager.flush();
	// printedDataDetailsSyncManager.clear();
	//
	// String responseIds =
	// org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
	//
	// LOG.info("[UPLOAD_DATA] Response IDs: " + responseIds);
	//
	// resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
	// resp.setResponse(responseIds);
	//
	// } catch (Exception e) {
	// LOG.error("[UPLOAD_DATA] Exception in method: ", e);
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
	// }
	//
	// LOG.info("[UPLOAD_DATA] Upload process completed.");
	// return resp;
	// }
	// @Transactional
	// public synchronized ResponseDTO syncPrintedDataToCentralDB(ResponseDTO resp,
	// String requestJson) {
	//
	// try {
	// LOG.info("[SYNC_PRINTED_DATA] Request Received: " + requestJson);
	//
	// SyncListDTO dtoList = new ObjectMapper().readValue(requestJson,
	// SyncListDTO.class);
	// List<String> respIds = new ArrayList<>();
	//
	// if (dtoList == null || dtoList.getSyncList() == null ||
	// dtoList.getSyncList().isEmpty()) {
	// LOG.warn("[SYNC_PRINTED_DATA] Sync list is empty.");
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse("Sync list is empty.");
	// return resp;
	// }
	//
	// LOG.info("[SYNC_PRINTED_DATA] Sync List Size: " +
	// dtoList.getSyncList().size());
	//
	// CentralDBCompanyDetails cenDBcomp =
	// centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
	// dtoList.getCompanyCode(),
	// dtoList.getPlantCode(),
	// dtoList.getLineCode());
	//
	// if (cenDBcomp == null) {
	// LOG.warn("[SYNC_PRINTED_DATA] Invalid company/plant/line code.");
	// resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// return resp;
	// }
	//
	// LOG.info("[SYNC_PRINTED_DATA] Plant Found: " + cenDBcomp.getPlantName());
	//
	// if (!dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
	// LOG.warn("[SYNC_PRINTED_DATA] Invalid Security Key for company:" +
	// dtoList.getCompanyCode());
	// resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
	// return resp;
	// }
	//
	// SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
	// SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy");
	//
	// int batchSize = 50;
	// int count = 0;
	//
	// for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
	// try {
	//
	// String mfgDate = "";
	// String expDate = "";
	//
	// if (prnData.getManufactureDate() != null) {
	// Date mfg = inputFormat.parse(prnData.getManufactureDate().toString());
	// mfgDate = outputFormat.format(mfg);
	// }
	//
	// if (prnData.getExpiryDate() != null) {
	// Date exp = inputFormat.parse(prnData.getExpiryDate().toString());
	// expDate = outputFormat.format(exp);
	// }
	//
	// PrintedDataDetailsSync psysc = new PrintedDataDetailsSync();
	//
	// psysc.setActive(true);
	// psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
	// psysc.setDateOfTest(prnData.getDateOfTest());
	// psysc.setUidCode(prnData.getUidCode());
	// psysc.setSerialNumber(prnData.getSerialNo());
	// psysc.setStatus(prnData.getStatus());
	// psysc.setProductName(prnData.getProductName());
	//
	// psysc.setBatchNumber(prnData.getBatchNumber());
	// psysc.setPackSize(prnData.getPackSize());
	// psysc.setPackUnit(prnData.getPackUnit());
	// psysc.setMrp(prnData.getMrp());
	// psysc.setUnitPrice(prnData.getUnitPrice());
	// psysc.setUrl(prnData.getUrl());
	// psysc.setCustomerCode(prnData.getCustomerCode());
	// psysc.setPlantName(prnData.getPlantName());
	// psysc.setLineName(prnData.getLineName());
	//
	// psysc.setUsed(prnData.getUsed());
	// psysc.setYearOfUsage(prnData.getYearOfUsage());
	// psysc.setUidBy(prnData.getUidBy());
	// psysc.setUseShortUrl(prnData.getUseShortUrl());
	// psysc.setShortUrl(prnData.getShortUrl());
	// psysc.setProductionPlanId(prnData.getProductionPlanId());
	// psysc.setUserId(prnData.getUserId());
	//
	// psysc.setManufactureDate(mfgDate);
	// psysc.setExpiryDate(expDate);
	//
	// psysc.setCodesYear(prnData.getCodesYear());
	// psysc.setCompanyName(prnData.getCompanyName());
	// psysc.setLineCode(prnData.getLineCode());
	// psysc.setPlantCode(prnData.getPlantCode());
	// psysc.setPrintJobId(prnData.getPrintJobId());
	// psysc.setPrintedOn(prnData.getPrintedOn());
	// psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());
	// psysc.setPrintedUserId(prnData.getPrintedUserId());
	//
	// psysc.setUsed(prnData.getUsed());
	// psysc.setUserId(prnData.getUserId());
	// psysc.setNoOfPackets(prnData.getNoOfPackets());
	// psysc.setUsedDate(prnData.getUsedDate());
	// psysc.setYearOfUsage(prnData.getYearofUsage());
	// psysc.setCodesYear(prnData.getCodesYear());
	//
	// psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());
	//
	// printedDataDetailsSyncManager.saveOrUpdate(psysc);
	//
	// respIds.add(prnData.getId() + "");
	//
	// count++;
	//
	// if (count % batchSize == 0) {
	// printedDataDetailsSyncManager.flush();
	// printedDataDetailsSyncManager.clear();
	// LOG.info("[SYNC_PRINTED_DATA] Batch flushed: " + count);
	// }
	//
	// } catch (Exception e) {
	// LOG.error("[SYNC_PRINTED_DATA] Error processing UID:" + prnData.getUidCode(),
	// e);
	// }
	// }
	//
	// // FINAL FLUSH
	// printedDataDetailsSyncManager.flush();
	// printedDataDetailsSyncManager.clear();
	//
	// String ResopnseIds =
	// org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
	//
	// LOG.info("[SYNC_PRINTED_DATA] Response IDs:" + ResopnseIds);
	//
	// resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
	// resp.setResponse(ResopnseIds);
	//
	// } catch (Exception e) {
	// LOG.error("[SYNC_PRINTED_DATA] Unexpected Error: ", e);
	// resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	// resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	// resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
	// }
	//
	// return resp;
	// }
	@Transactional
	public synchronized ResponseDTO uploadDataForCentralDB(ResponseDTO resp, String requestJson) {

		LOG.info("[UPLOAD_DATA] Request received: " + requestJson);

		try {
			SyncListDTO dtoList = new ObjectMapper().readValue(requestJson, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();

			if (dtoList == null || dtoList.getSyncList().isEmpty()) {
				LOG.warn("[UPLOAD_DATA] Empty or null sync list received.");
				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse("Sync list is empty.");
				return resp;
			}

			LOG.info("[UPLOAD_DATA] SyncList Size: " + dtoList.getSyncList().size());

			CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
					dtoList.getCompanyCode(),
					dtoList.getPlantCode(),
					dtoList.getLineCode());

			if (cenDBcomp == null) {
				LOG.error("[UPLOAD_DATA] Company details not found for given codes.");
				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse("Company details not found.");
				return resp;
			}

			LOG.info("[UPLOAD_DATA] Validating security key for plant: " + cenDBcomp.getPlantName());

			if (!dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
				LOG.error("[UPLOAD_DATA] Invalid security key provided.");
				resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
				return resp;
			}

			int batchSize = 500;
			int count = 0;

			for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
				try {

					// OLD LOGIC: check UID
					long cnt = printedDataDetailsSyncManager
							.getRecordCountByUIDCode(prnData.getUidCode());

					if (cnt == 0) {

						PrintedDataDetailsSync psysc = new PrintedDataDetailsSync();

						psysc.setActive(true);
						psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
						psysc.setDateOfTest(prnData.getDateOfTest());
						psysc.setUidCode(prnData.getUidCode());
						psysc.setSerialNumber(prnData.getSerialNo());
						psysc.setStatus(prnData.getStatus());
						psysc.setProductName(prnData.getProductName());

						psysc.setBatchNumber(prnData.getBatchNumber());
						psysc.setPackSize(prnData.getPackSize());
						psysc.setPackUnit(prnData.getPackUnit());
						psysc.setMrp(prnData.getMrp());
						psysc.setUnitPrice(prnData.getUnitPrice());
						psysc.setUrl(prnData.getUrl());
						psysc.setCustomerCode(prnData.getCustomerCode());
						psysc.setPlantName(prnData.getPlantName());
						psysc.setLineName(prnData.getLineName());

						psysc.setUsed(prnData.getUsed());
						psysc.setYearOfUsage(prnData.getYearOfUsage());
						psysc.setUidBy(prnData.getUidBy());
						psysc.setUseShortUrl(prnData.getUseShortUrl());
						psysc.setShortUrl(prnData.getShortUrl());
						psysc.setProductionPlanId(prnData.getProductionPlanId());
						psysc.setUserId(prnData.getUserId());
						psysc.setManufactureDate(prnData.getManufactureDate());
						psysc.setExpiryDate(prnData.getExpiryDate());

						psysc.setCodesYear(prnData.getCodesYear());
						psysc.setCompanyName(prnData.getCompanyName());
						psysc.setLineCode(prnData.getLineCode());
						psysc.setPlantCode(prnData.getPlantCode());
						psysc.setPrintJobId(prnData.getPrintJobId());
						psysc.setPrintedOn(prnData.getPrintedOn());
						psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());
						psysc.setPrintedUserId(prnData.getPrintedUserId());

						psysc.setUsed(prnData.getUsed());
						psysc.setUserId(prnData.getUserId());
						psysc.setNoOfPackets(prnData.getNoOfPackets());
						psysc.setUsedDate(prnData.getUsedDate());
						psysc.setYearOfUsage(prnData.getYearofUsage());
						psysc.setCodesYear(prnData.getCodesYear());

						psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());

						printedDataDetailsSyncManager.saveOrUpdate(psysc);

					} else {
						// UID exists-- skip
						LOG.info("[UPLOAD_DATA] UID already exists, skipping: " + prnData.getUidCode());
					}

					respIds.add(prnData.getId() + "");
					count++;

					if (count % batchSize == 0) {
						printedDataDetailsSyncManager.flush();
						printedDataDetailsSyncManager.clear();
						LOG.info("[UPLOAD_DATA] Batch flushed: " + count);
					}

				} catch (Exception e) {
					LOG.error("[UPLOAD_DATA] Error processing UID: " + prnData.getUidCode(), e);
				}
			}

			printedDataDetailsSyncManager.flush();
			printedDataDetailsSyncManager.clear();

			String responseIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);

			LOG.info("[UPLOAD_DATA] Response IDs: " + responseIds);

			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse(responseIds);

		} catch (Exception e) {
			LOG.error("[UPLOAD_DATA] Exception in method: ", e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}

		LOG.info("[UPLOAD_DATA] Upload process completed.");
		return resp;
	}

	@Transactional
	public synchronized ResponseDTO syncPrintedDataToCentralDB(ResponseDTO resp, String requestJson) {

		try {
			LOG.info("[SYNC_PRINTED_DATA] Request Received: " + requestJson);

			SyncListDTO dtoList = new ObjectMapper().readValue(requestJson, SyncListDTO.class);
			List<String> respIds = new ArrayList<>();

			if (dtoList == null || dtoList.getSyncList() == null || dtoList.getSyncList().isEmpty()) {
				LOG.warn("[SYNC_PRINTED_DATA] Sync list is empty.");
				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse("Sync list is empty.");
				return resp;
			}

			LOG.info("[SYNC_PRINTED_DATA] Sync List Size: " + dtoList.getSyncList().size());

			CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
					dtoList.getCompanyCode(),
					dtoList.getPlantCode(),
					dtoList.getLineCode());

			if (cenDBcomp == null) {
				LOG.warn("[SYNC_PRINTED_DATA] Invalid company/plant/line code.");
				resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
				return resp;
			}

			LOG.info("[SYNC_PRINTED_DATA] Plant Found: " + cenDBcomp.getPlantName());

			if (!dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
				LOG.warn("[SYNC_PRINTED_DATA] Invalid Security Key for company:" + dtoList.getCompanyCode());
				resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
				return resp;
			}

			SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.S");
			SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy");

			int batchSize = 50;
			int count = 0;

			for (PrintDataDetailsSyncDTO prnData : dtoList.getSyncList()) {
				try {

					// UID CHECK (OLD BEHAVIOR)
					long cnt = printedDataDetailsSyncManager
							.getRecordCountByUIDCode(prnData.getUidCode());

					if (cnt == 0) {

						String mfgDate = "";
						String expDate = "";

						if (prnData.getManufactureDate() != null) {
							Date mfg = inputFormat.parse(prnData.getManufactureDate().toString());
							mfgDate = outputFormat.format(mfg);
						}

						if (prnData.getExpiryDate() != null) {
							Date exp = inputFormat.parse(prnData.getExpiryDate().toString());
							expDate = outputFormat.format(exp);
						}

						PrintedDataDetailsSync psysc = new PrintedDataDetailsSync();

						psysc.setActive(true);
						psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
						psysc.setDateOfTest(prnData.getDateOfTest());
						psysc.setUidCode(prnData.getUidCode());
						psysc.setSerialNumber(prnData.getSerialNo());
						psysc.setStatus(prnData.getStatus());
						psysc.setProductName(prnData.getProductName());

						psysc.setBatchNumber(prnData.getBatchNumber());
						psysc.setPackSize(prnData.getPackSize());
						psysc.setPackUnit(prnData.getPackUnit());
						psysc.setMrp(prnData.getMrp());
						psysc.setUnitPrice(prnData.getUnitPrice());
						psysc.setUrl(prnData.getUrl());
						psysc.setCustomerCode(prnData.getCustomerCode());
						psysc.setPlantName(prnData.getPlantName());
						psysc.setLineName(prnData.getLineName());

						psysc.setUsed(prnData.getUsed());
						psysc.setYearOfUsage(prnData.getYearOfUsage());
						psysc.setUidBy(prnData.getUidBy());
						psysc.setUseShortUrl(prnData.getUseShortUrl());
						psysc.setShortUrl(prnData.getShortUrl());
						psysc.setProductionPlanId(prnData.getProductionPlanId());
						psysc.setUserId(prnData.getUserId());

						psysc.setManufactureDate(mfgDate);
						psysc.setExpiryDate(expDate);

						psysc.setCodesYear(prnData.getCodesYear());
						psysc.setCompanyName(prnData.getCompanyName());
						psysc.setLineCode(prnData.getLineCode());
						psysc.setPlantCode(prnData.getPlantCode());
						psysc.setPrintJobId(prnData.getPrintJobId());
						psysc.setPrintedOn(prnData.getPrintedOn());
						psysc.setPrintedPlantCode(prnData.getPrintedPlantCode());
						psysc.setPrintedUserId(prnData.getPrintedUserId());

						psysc.setUsed(prnData.getUsed());
						psysc.setUserId(prnData.getUserId());
						psysc.setNoOfPackets(prnData.getNoOfPackets());
						psysc.setUsedDate(prnData.getUsedDate());
						psysc.setYearOfUsage(prnData.getYearofUsage());
						psysc.setCodesYear(prnData.getCodesYear());

						psysc.setPrintedCodeSyncOn(DateUtils.getCurrentSystemTimestamp());

						printedDataDetailsSyncManager.saveOrUpdate(psysc);

					} else {
						// UID EXISTS-- SKIP
						LOG.info("[SYNC_PRINTED_DATA] UID already exists, skipping: " + prnData.getUidCode());
					}

					respIds.add(prnData.getId() + "");
					count++;

					if (count % batchSize == 0) {
						printedDataDetailsSyncManager.flush();
						printedDataDetailsSyncManager.clear();
						LOG.info("[SYNC_PRINTED_DATA] Batch flushed: " + count);
					}

				} catch (Exception e) {
					LOG.error("[SYNC_PRINTED_DATA] Error processing UID:" + prnData.getUidCode(), e);
				}
			}

			printedDataDetailsSyncManager.flush();
			printedDataDetailsSyncManager.clear();

			String ResopnseIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);

			LOG.info("[SYNC_PRINTED_DATA] Response IDs:" + ResopnseIds);

			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse(ResopnseIds);

		} catch (Exception e) {
			LOG.error("[SYNC_PRINTED_DATA] Unexpected Error: ", e);
			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}

		return resp;
	}
	// @Transactional
	// public synchronized ResponseDTO generateUniqueCodeMaster(
	// ResponseDTO resp, String jsonData) {
	//
	// try {
	//
	// int generatedCodes = 0;
	//
	// CompanyDetailsDTO reqDto =
	// new ObjectMapper().readValue(jsonData, CompanyDetailsDTO.class);
	//
	// CentralDBCompanyDetails company =
	// centralDBCompanyDetailsManager
	// .getCompanyDetailsByCompanyPlantLineCode(
	// reqDto.getCompanyId(),
	// reqDto.getPlantId(),
	// reqDto.getLineId());
	//
	// if (company != null) {
	//
	// // ---------------------------------------------------------
	// // HEADER
	// // ---------------------------------------------------------
	//
	// CentralDB_UniqueCodeLots header =
	// new CentralDB_UniqueCodeLots();
	//
	// header.setActive(true);
	// header.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
	// header.setCustomerCode(company.getCompanyId());
	// header.setCustomerName(company.getCompanyName());
	// header.setLineName(company.getLineName());
	// header.setLineNumber(company.getLineId());
	// header.setNoOfLots(reqDto.getNoOfLots());
	// header.setPlantname(company.getPlantName());
	// header.setPlantNumber(company.getPlantId());
	// header.setYear(reqDto.getYear());
	//
	// reqDto.setNoOfCodes(
	// Integer.parseInt(
	// appConfig.getProperty("NO_OF_CODES_FOR_LOT")));
	//
	// header.setNoOfCodes(reqDto.getNoOfCodes());
	// header.setStatus("");
	//
	// centralDBCompanyUniqueCodeHeaderManager.saveOrUpdate(header);
	//
	//
	// // ---------------------------------------------------------
	// // COMMON VALUES - CALCULATE ONLY ONCE
	// // ---------------------------------------------------------
	//
	// int yr = reqDto.getYear() % 100;
	//
	// String gen = appConfig.getProperty("GENERATED_BY");
	// String vn = appConfig.getProperty("VERSION_NAME");
	// String vc = appConfig.getProperty("VERSION_CODE");
	//
	// Integer p = Integer.parseInt(company.getPlantId().substring(1));
	// Integer l = Integer.parseInt(company.getLineId().substring(1));
	//
	// String str1 =
	// StringUtils.generateStringByParams(
	// yr,
	// Integer.parseInt(company.getCompanyId()),
	// p,
	// l);
	//
	//
	// // ---------------------------------------------------------
	// // LOT LOOP
	// // ---------------------------------------------------------
	//
	// for (int lot = 1;
	// lot <= reqDto.getNoOfLots();
	// lot++) {
	//
	// Long num =
	// centralDBUniqueCodeMasterManager
	// .getMaxSequenceNumberUnderCompanyYearPlantAndLine(
	// company.getCompanyId(),
	// reqDto.getYear(),
	// company.getPlantId(),
	// company.getLineId());
	//
	// LOG.info(
	// "LOT_NO==>" + lot +
	// "==Max_Serial_No==>" + num);
	//
	//
	// // -----------------------------------------------------
	// // CODE LOOP
	// // -----------------------------------------------------
	//
	// for (int i = 0;
	// i < reqDto.getNoOfCodes();
	// i++) {
	//
	// CentralDB_UniqueCodeMaster unicodes =
	// new CentralDB_UniqueCodeMaster();
	//
	// unicodes.setActive(true);
	// unicodes.setCreatedOn(
	// DateUtils.getCurrentSystemTimestamp());
	//
	// unicodes.setCustomerName(
	// company.getCompanyName());
	//
	// unicodes.setCustomerCode(
	// company.getCompanyId());
	//
	// unicodes.setLineName(
	// company.getLineName());
	//
	// unicodes.setPlantname(
	// company.getPlantName());
	//
	// unicodes.setPlantNumber(
	// company.getPlantId());
	//
	// unicodes.setLineNumber(
	// company.getLineId());
	//
	//
	// // ---------------------------------------------
	// // SERIAL NUMBER
	// // ---------------------------------------------
	//
	// num =
	// StringUtils.getTendigitsSequenceNumber(num);
	//
	// unicodes.setSerialNumber(num);
	//
	//
	// unicodes.setStatus("");
	// unicodes.setType("Generated");
	// unicodes.setUsed(false);
	// unicodes.setUsedDate(null);
	// unicodes.setYearOfUsage(0);
	// unicodes.setYear(reqDto.getYear());
	//
	//
	// // ---------------------------------------------
	// // RANDOM VALUE
	// // ---------------------------------------------
	//
	// String str2 =
	// generateRandomNumber(reqDto.getYear());
	//
	// unicodes.setRandomNumber(str2);
	//
	//
	// // ---------------------------------------------
	// // UID
	// // ---------------------------------------------
	//
	// String uid =
	// StringUtils.getUIDWithDynamicKeyIndex(
	// gen,
	// vn,
	// vc,
	// str1,
	// str2);
	//
	// unicodes.setUidCode(uid);
	//
	// unicodes.setUidBy(
	// appConfig.getProperty("UID_BY"));
	//
	//
	// // ---------------------------------------------
	// // UID CHECK
	// // ---------------------------------------------
	//
	// if (centralDBUniqueCodeMasterManager
	// .getCountByUID(uid) == 0) {
	//
	// unicodes.setLotNumber(lot);
	//
	// unicodes.setUniqueCodeLots(header);
	//
	// centralDBUniqueCodeMasterManager
	// .saveOrUpdate(unicodes);
	//
	// generatedCodes++;
	//
	// }
	//
	// // ---------------------------------------------
	// // LOG ONLY OCCASIONALLY
	// // ---------------------------------------------
	//
	// if (generatedCodes % 500 == 0) {
	//
	// LOG.info(
	// "==" + company.getPlantId() +
	// "-" + company.getLineId() +
	// "=>PRIMARY==generatedCodes:::" +
	// generatedCodes);
	// }
	// }
	// }
	// }
	//
	//
	// // -------------------------------------------------------------
	// // RESPONSE
	// // -------------------------------------------------------------
	//
	// JSONObject json = new JSONObject();
	//
	// json.put("generatedCodes", generatedCodes);
	//
	// resp.setMessage(
	// appConfig.getProperty("SUCCESS_MESSAGE"));
	//
	// resp.setStatusCode(
	// appConfig.getProperty("SUCCESS_CODE"));
	//
	// resp.setResponse(json.toString());
	//
	// } catch (Exception e) {
	//
	// LOG.error(
	// "Error while generating unique codes",
	// e);
	//
	// resp.setMessage(
	// appConfig.getProperty("ERROR_MESSAGE"));
	//
	// resp.setStatusCode(
	// appConfig.getProperty("ERROR_CODE"));
	//
	// resp.setResponse(
	// appConfig.getProperty("ERROR_MESSAGE"));
	// }
	//
	// return resp;
	// }
}
