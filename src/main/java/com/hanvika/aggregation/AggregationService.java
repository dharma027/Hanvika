package com.hanvika.aggregation;

import java.sql.Savepoint;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.hanvika.dto.ResponseDTO;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.managers.CentralDBCompanyDetailsManager;
import com.hanvika.hibernate.managers.PrintedDataDetailsSyncManager;
import com.hanvika.hibernate.models.CentralDBCompanyDetails;
import com.hanvika.hibernate.models.PrintedDataDetailsSync;
import com.hanvika.utils.DateUtils;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class AggregationService {

	private static final Log LOG = LogFactory.getLog(AggregationService.class);

	@Autowired
	private AggregationManager aggregationManager;
	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;
	@Autowired
	private Properties appConfig;
	@Autowired
	private CentralDBCompanyDetailsManager centralDBCompanyDetailsManager;
	@Autowired
	private PrintedDataDetailsSyncManager printedDataDetailsSyncManager;
	@Autowired
	private AggregationRequestResponseLogManager aggregationRequestResponseLogManager;
	
	@Transactional
	public ResponseDTO validatingPrimaryUidCode(ResponseDTO resp, String requestJson) {
	    LOG.info("[VALIDATE_PRIMARY] Request Received: " + requestJson);
	    try {
	        JSONObject jsonObj = new JSONObject(requestJson);
	        String uidCode = jsonObj.getString("uid");
	        LOG.info("[VALIDATE_PRIMARY] UID Received: " + uidCode);
	        PrintedDataDetailsSync printedData =printedDataDetailsSyncManager.getProductDetailsWithUidCode(uidCode);
	        if (printedData == null) {
	            resp.setStatusCode("404");
	            resp.setMessage("FAILED");
	            JSONObject response = new JSONObject();
	            response.put("success", false);
	            response.put("valid", false);
	            response.put("uid_code", uidCode);
	            response.put("message", "Primary UID not found");
	            resp.setResponse(response.toString());
	            return resp;
	        }
	        JSONObject response = new JSONObject();
	        response.put("success", true);
	        response.put("valid", true);
	        response.put("uid_code", printedData.getUidCode());
	        response.put("product_name", printedData.getProductName());
	        response.put("batch_number", printedData.getBatchNumber());
	       // response.put("gtin_number", printedData.getGtinNumber());
	        response.put("serial_number", printedData.getSerialNumber());
	        response.put("status", printedData.getStatus());
	        response.put("message", "Primary is valid and available for aggregation");
	        resp.setStatusCode("200");
	        resp.setMessage("SUCCESS");
	        resp.setResponse(response.toString());
	    } catch (Exception e) {
	        LOG.error("[VALIDATE_PRIMARY] Exception occurred", e);
	        resp.setStatusCode("500");
	        resp.setMessage("ERROR");
	        resp.setResponse("Error while validating UID");
	    }
	    return resp;
	}
	
	public ResponseDTO processAggregationOperation(ResponseDTO resp, String requestJson) {
	    AggregationRequestResponseLog log = new AggregationRequestResponseLog();
	    try {

	        log.setRequestAPI("/api/aggregation/aggregate");
	        log.setRequest(requestJson);
	        log.setRequestedOn(DateUtils.getCurrentSystemTimestamp());

	        JSONObject requestObj = new JSONObject(requestJson);

	        String userId = requestObj.optString("userId");
	        String userName = requestObj.optString("userName");

	        log.setRequestedUserId(userId);
	        log.setRequestedUserName(userName);

	        JSONArray operations = requestObj.getJSONArray("operations");

	        JSONObject op = operations.getJSONObject(0);

	        String type = op.optString("type");

	        LOG.info("[AGG_SERVICE] Operation type : " + type);

	        log.setOperationType(type);

	        /* ------------------------------
	           Extract secondary UID
	        --------------------------------*/

	        String secondaryQR = op.optString("secondaryQR");

	        if (secondaryQR != null && !secondaryQR.isEmpty()) {

	            String[] parts = secondaryQR.split("/");

	            String secondaryUid = parts[0];

	            log.setSecondaryUid(secondaryUid);
	        }

	        /* ------------------------------
	           Total records
	        --------------------------------*/

	        JSONArray primaryQRs = op.optJSONArray("primaryQRs");

	        if (primaryQRs != null) {

	            log.setTotalRecords(primaryQRs.length());
	        }

	        /* ------------------------------
	           Route operation
	        --------------------------------*/

	        if ("aggregate".equalsIgnoreCase(type)) {

	            LOG.info("[AGG_SERVICE] Routing to AGGREGATE logic");

	            resp = aggregationData(resp, requestJson);

	        }
	        else if ("reaggregate".equalsIgnoreCase(type)) {

	            LOG.info("[AGG_SERVICE] Routing to REAGGREGATE logic");

	            resp = reaggregateData(resp, requestJson);

	        }
	        else {

	            LOG.warn("[AGG_SERVICE] Invalid operation type : " + type);

	            resp.setStatusCode("400");
	            resp.setMessage("FAILED");
	            resp.setResponse("Invalid operation type: " + type);
	        }

	        /* ------------------------------
	           Extract success & failed count
	        --------------------------------*/

	        if (resp.getResponse() != null) {

	            JSONObject responseObj = new JSONObject(resp.getResponse().toString());

	            JSONObject summary = responseObj.optJSONObject("summary");

	            if (summary != null) {

	                log.setSuccessCount(summary.optInt("successful_operations"));
	                log.setFailedCount(summary.optInt("failed_operations"));
	            }
	        }

	        log.setResponse(resp.getResponse() != null ? resp.getResponse().toString() : null);
	        log.setResponseStatus(resp.getStatusCode());

	    }
	    catch (Exception e) {

	        LOG.error("[AGG_SERVICE] Error determining operation type", e);

	        resp.setStatusCode("500");
	        resp.setMessage("ERROR");
	        resp.setResponse("Operation detection failed");

	        log.setResponse("Operation detection failed");
	        log.setResponseStatus("ERROR");
	    }
	    finally {

	        log.setResponseOn(DateUtils.getCurrentSystemTimestamp());

	        aggregationRequestResponseLogManager.saveOrUpdate(log);

	        LOG.info("[API_LOG] Aggregation request/response saved successfully");
	    }

	    return resp;
	}

	@Transactional
	public synchronized ResponseDTO uploadAggregationData(ResponseDTO resp, String requestJson) {

		LOG.info("[AGG_SYNC] Request received: " + requestJson); 

		try {

			AggregationListDTO dtoList = new ObjectMapper().readValue(requestJson, AggregationListDTO.class);

			List<String> respIds = new ArrayList<>();

			if (dtoList == null || dtoList.getAggregationList().isEmpty()) {

				LOG.warn("[AGG_SYNC] Aggregation list is empty");

				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
				resp.setResponse("Aggregation list is empty");

				return resp;
			}

			LOG.info("[AGG_SYNC] Aggregation Count: " + dtoList.getAggregationList().size());
			
			
			CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
					dtoList.getCompanyCode(), dtoList.getPlantCode(), dtoList.getLineCode());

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

			for (AggregationDto agg : dtoList.getAggregationList()) {

				try {

					long cnt = aggregationManager.getRecordCountBySecondaryUID(agg.getSecondaryUidCode());
					if (cnt == 0) {
						PrimarySecondaryAggregationData entity = new PrimarySecondaryAggregationData();
						entity.setActive(true);
						entity.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
						entity.setAggregationSessionId(agg.getAggregationSessionId());
						entity.setPrimaryUidCode(agg.getPrimaryUidCode());
						entity.setSecondaryUidCode(agg.getSecondaryUidCode());
						entity.setLinkedByUserId(agg.getLinkedByUserId());
						entity.setLinkedByUserName(agg.getLinkedByUserName());
						entity.setVerificationMethod(agg.getVerificationMethod());
						entity.setIsVerified(agg.getIsVerified());
						entity.setIsActive(true);
						entity.setIsSync(false);
						entity.setLinkedAt(DateUtils.getCurrentSystemTimestamp());
						entity.setCreatedAt(DateUtils.getCurrentSystemTimestamp());
						entity.setUpdatedAt(DateUtils.getCurrentSystemTimestamp());

						entity.setSyncStatus("PENDING");

						aggregationManager.saveOrUpdate(entity);

						respIds.add(agg.getId() + "");

					} else {

						LOG.info("[AGG_SYNC] Secondary UID already exists: " + agg.getSecondaryUidCode());

						respIds.add(agg.getId() + "");
					}

				} catch (Exception e) {

					LOG.error("[AGG_SYNC] Error processing Secondary UID: " + agg.getSecondaryUidCode(), e);
				}
			}

			String responseIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);

			LOG.info("[AGG_SYNC] Response IDs: " + responseIds);

			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
			resp.setResponse(responseIds);

		} catch (Exception e) {

			LOG.error("[AGG_SYNC] Exception occurred", e);

			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
		}

		LOG.info("[AGG_SYNC] Aggregation upload completed");

		return resp;
	}
	
	@Transactional
	public synchronized ResponseDTO aggregationData(ResponseDTO resp, String requestJson) {

	    LOG.info("[AGG_SYNC] ===== Aggregation Sync Started =====");

	    JSONObject finalResponse = new JSONObject();
	    JSONArray aggregationResults = new JSONArray();

	    int successOperations = 0;
	    int failedOperations = 0;

	    try {

	        LOG.info("[AGG_SYNC] Parsing request payload");

	        JSONObject requestObj = new JSONObject(requestJson);
	        JSONArray operations = requestObj.getJSONArray("operations");

	        String userId = requestObj.getString("userId");
	        String userName = requestObj.getString("userName");

	        LOG.info("[AGG_SYNC] User : " + userName + " (" + userId + ")");
	        LOG.info("[AGG_SYNC] Total operations received : " + operations.length());

	        for (int i = 0; i < operations.length(); i++) {

	            JSONObject op = operations.getJSONObject(i);

	            String operationId = op.getString("id");
	            String type = op.getString("type");

	            String secondaryQR = op.getString("secondaryQR");
	            JSONArray primaryQRs = op.getJSONArray("primaryQRs");

	            LOG.info("[AGG_SYNC] ---------------------------------------------");
	            LOG.info("[AGG_SYNC] Processing Operation #" + (i + 1));
	            LOG.info("[AGG_SYNC] Operation ID : " + operationId);
	            LOG.info("[AGG_SYNC] Operation Type : " + type);
	            LOG.info("[AGG_SYNC] Total Primary QR received : " + primaryQRs.length());

	            JSONObject result = new JSONObject();
	            result.put("operation_index", i + 1);
	            result.put("id", operationId);
	            result.put("type", type);

	            try {

	                /* --------------------------
	                   Parse Secondary QR
	                --------------------------- */

	                LOG.info("[AGG_SYNC] Parsing secondary QR");

	                String[] secParts = secondaryQR.split("/");

	                String secondaryUid = secParts[0];
	                String productCodeSecondary = secParts[1];
	                String batchNumber = secParts[3];
	                int capacity = Integer.parseInt(secParts[6]);

	                LOG.info("[AGG_SYNC] Secondary UID : " + secondaryUid);
	                LOG.info("[AGG_SYNC] Product Code : " + productCodeSecondary);
	                LOG.info("[AGG_SYNC] Batch Number : " + batchNumber);
	                LOG.info("[AGG_SYNC] Capacity : " + capacity);

	                long currentCount = aggregationManager.getActiveLinksCount(secondaryUid);

	                LOG.info("[AGG_SYNC] Existing linked primary count : " + currentCount);

	                int incomingCount = primaryQRs.length();

	                if ((currentCount + incomingCount) > capacity) {

	                    LOG.warn("[AGG_SYNC] Capacity exceeded. Current=" + currentCount +
	                            " Incoming=" + incomingCount + " Capacity=" + capacity);

	                    result.put("success", false);
	                    result.put("message", "Capacity exceeded");

	                    aggregationResults.put(result);
	                    failedOperations++;

	                    continue;
	                }

	                JSONArray successList = new JSONArray();
	                JSONArray failedList = new JSONArray();

	                Session session = hibernateDao.getCurrentSession();

	                for (int j = 0; j < primaryQRs.length(); j++) {

	                    String primaryUrl = primaryQRs.getString(j);

	                    Savepoint sp = session.doReturningWork(conn -> conn.setSavepoint());

	                    try {
	                    	//https://dntech.in/hnvk?id=sa1Nvl6PMwCR6lPaa0zyX6sC:FG109-20-0500:CF4G5H5656:03012024:02012026
	                        if (!primaryUrl.contains("id=")) {
	                            throw new Exception("Invalid QR format");
	                        }

	                        String qrPart = primaryUrl.split("id=")[1];
	                        String[] parts = qrPart.split(":");

	                        if (parts.length < 3) {
	                            throw new Exception("Invalid primary QR structure");
	                        }

	                        String uid = parts[0];
	                        String productCode = parts[1];
	                        String primaryBatch = parts[2];

	                        LOG.info("[AGG_SYNC] Validating Primary UID : " + uid);

	                        if (!productCode.equals(productCodeSecondary)) {
	                            throw new Exception("Product code mismatch");
	                        }

	                        if (!primaryBatch.equals(batchNumber)) {
	                            throw new Exception("Batch mismatch");
	                        }

	                        PrimarySecondaryAggregationData entity = new PrimarySecondaryAggregationData();

	                        entity.setPrimaryUidCode(uid);
	                        entity.setSecondaryUidCode(secondaryUid);
	                        entity.setLinkedByUserId(userId);
	                        entity.setLinkedByUserName(userName);
	                        entity.setActive(true);
	                        entity.setIsActive(true);
	                        entity.setIsSync(false);
	                        entity.setSyncStatus("pending");
	                        entity.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
	                        entity.setLinkedAt(DateUtils.getCurrentSystemTimestamp());
	                        entity.setCreatedAt(DateUtils.getCurrentSystemTimestamp());
	                        entity.setUpdatedAt(DateUtils.getCurrentSystemTimestamp());
	                        entity.setAggregationSessionId("AGG-" + System.currentTimeMillis() + "-0");
	                        entity.setVerificationMethod("OFFLINE");

	                        aggregationManager.saveOrUpdate(entity);

	                        JSONObject successObj = new JSONObject();
	                        successObj.put("uid", uid);
	                        successObj.put("link_id", entity.getId());

	                        successList.put(successObj);

	                        LOG.info("[AGG_SYNC] Primary UID linked successfully : " + uid);

	                    } catch (Exception e) {

	                        session.doWork(conn -> conn.rollback(sp));

	                        JSONObject failObj = new JSONObject();
	                        failObj.put("uid", primaryUrl);
	                        failObj.put("error", e.getMessage());

	                        failedList.put(failObj);

	                        LOG.error("[AGG_SYNC] Failed linking Primary QR : " + primaryUrl +
	                                " Reason : " + e.getMessage());
	                    }

	                    /* Flush session for large batches */
	                    if (j % 50 == 0) {
	                        session.flush();
	                        session.clear();
	                        LOG.info("[AGG_SYNC] Hibernate session flushed after " + j + " records");
	                    }
	                }

	                int successCount = successList.length();
	                int failedCount = failedList.length();

	                long newCount = aggregationManager.getActiveLinksCount(secondaryUid);

	                LOG.info("[AGG_SYNC] Operation Summary -> Success:" + successCount + " Failed:" + failedCount);

	                result.put("success", true);
	                result.put("secondary_uid", secondaryUid);
	                result.put("session_id", "AGG-" + System.currentTimeMillis() + "-0");
	                result.put("requested", primaryQRs.length());
	                result.put("successful", successCount);
	                result.put("failed", failedCount);
	                result.put("current_count", newCount);
	                result.put("capacity", capacity);
	                result.put("remaining", capacity - newCount);

	                if (newCount == capacity) {
	                    result.put("status", "FULL");
	                } else {
	                    result.put("status", "PARTIAL");
	                }

	                JSONObject details = new JSONObject();
	                details.put("success", successList);
	                details.put("failed", failedList);

	                result.put("details", details);

	                aggregationResults.put(result);

	                successOperations++;

	            } catch (Exception e) {

	                LOG.error("[AGG_SYNC] Operation failed. OperationId=" + operationId, e);

	                result.put("success", false);
	                result.put("message", e.getMessage());

	                aggregationResults.put(result);

	                failedOperations++;
	            }
	        }

	        JSONObject summary = new JSONObject();
	        summary.put("total_operations", operations.length());
	        summary.put("successful_operations", successOperations);
	        summary.put("failed_operations", failedOperations);

	        JSONObject data = new JSONObject();
	        data.put("aggregations", aggregationResults);

	        finalResponse.put("success", true);
	        finalResponse.put("message",
	                "Processed " + operations.length() + " operations: "
	                        + successOperations + " successful, "
	                        + failedOperations + " failed");

	        finalResponse.put("data", data);
	        finalResponse.put("summary", summary);

	        resp.setStatusCode("200");
	        resp.setMessage("SUCCESS");
	        resp.setResponse(finalResponse.toString());

	        LOG.info("[AGG_SYNC] Aggregation Sync Completed Successfully");

	    } catch (Exception e) {

	        LOG.error("[AGG_SYNC] Unexpected error during aggregation processing", e);

	        resp.setStatusCode("500");
	        resp.setMessage("ERROR");
	        resp.setResponse("Aggregation processing failed");
	    }

	    LOG.info("[AGG_SYNC] ===== Aggregation Sync End =====");

	    return resp;
	}
	@Transactional
	public synchronized ResponseDTO reaggregateData(ResponseDTO resp, String requestJson) {

	    LOG.info("[REAGG] Request received: " + requestJson);

	    JSONObject finalResponse = new JSONObject();
	    JSONArray results = new JSONArray();

	    try {

	        JSONObject requestObj = new JSONObject(requestJson);

	        JSONArray operations = requestObj.getJSONArray("operations");

	        String userId = requestObj.getString("userId");
	        String userName = requestObj.getString("userName");

	        LOG.info("[REAGG] Total operations: " + operations.length());

	        for (int i = 0; i < operations.length(); i++) {

	            JSONObject op = operations.getJSONObject(i);

	            String operationId = op.getString("id");
	            String secondaryQR = op.getString("secondaryQR");
	            JSONArray primaryQRs = op.getJSONArray("primaryQRs");

	            LOG.info("[REAGG] Processing operation: " + operationId);

	            String[] secParts = secondaryQR.split("/");

	            String newSecondaryUid = secParts[0];
	            String productCodeSecondary = secParts[1];
	            String batchNumber = secParts[3];
	            int capacity = Integer.parseInt(secParts[6]);

	            long currentCount = aggregationManager.getActiveLinksCount(newSecondaryUid);

	            int incomingCount = primaryQRs.length();

	            if ((currentCount + incomingCount) > capacity) {

	                LOG.warn("[REAGG] Capacity exceeded for secondary UID: " + newSecondaryUid);

	                JSONObject result = new JSONObject();
	                result.put("id", operationId);
	                result.put("success", false);
	                result.put("message", "Capacity exceeded");

	                results.put(result);
	                continue;
	            }

	            JSONArray successList = new JSONArray();
	            JSONArray failedList = new JSONArray();

	            Session session = hibernateDao.getCurrentSession();

	            int delinked = 0;
	            int relinked = 0;

	            for (int j = 0; j < primaryQRs.length(); j++) {

	                String primaryUrl = primaryQRs.getString(j);

	                Savepoint sp = session.doReturningWork(conn -> conn.setSavepoint());

	                try {

	                    String qrPart = primaryUrl.split("id=")[1];
	                    String[] parts = qrPart.split(":");

	                    String uid = parts[0];
	                    String productCode = parts[1];
	                    String primaryBatch = parts[2];

	                    if (!productCode.equals(productCodeSecondary))
	                        throw new Exception("Product code mismatch");

	                    if (!primaryBatch.equals(batchNumber))
	                        throw new Exception("Batch mismatch");

	                    /* -------------------------
	                       DELINK OLD BAG
	                    -------------------------- */

	                    PrimarySecondaryAggregationData oldLink =aggregationManager.getRecordByPrimaryUID(uid);

	                    if (oldLink != null) {

	                        oldLink.setIsActive(false);
	                        oldLink.setDelinkedAt(DateUtils.getCurrentSystemTimestamp());

	                        aggregationManager.saveOrUpdate(oldLink);

	                        delinked++;
	                    }

	                    /* -------------------------
	                       RELINK TO NEW BAG
	                    -------------------------- */

	                    PrimarySecondaryAggregationData newLink = new PrimarySecondaryAggregationData();

	                    newLink.setPrimaryUidCode(uid);
	                    newLink.setSecondaryUidCode(newSecondaryUid);
	                    newLink.setLinkedByUserId(userId);
	                    newLink.setLinkedByUserName(userName);
	                    newLink.setActive(true);
	                    newLink.setIsActive(true);
	                    newLink.setIsSync(false);
	                    newLink.setSyncStatus("pending");
	                    newLink.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
	                    newLink.setLinkedAt(DateUtils.getCurrentSystemTimestamp());
	                    newLink.setCreatedAt(DateUtils.getCurrentSystemTimestamp());
	                    newLink.setUpdatedAt(DateUtils.getCurrentSystemTimestamp());
	                    newLink.setAggregationSessionId("REAGG-" + System.currentTimeMillis() + "-0");
	                    newLink.setVerificationMethod("OFFLINE_REAGG");

	                    aggregationManager.saveOrUpdate(newLink);

	                    relinked++;

	                    JSONObject successObj = new JSONObject();
	                    successObj.put("uid", uid);
	                    successObj.put("link_id", newLink.getId());

	                    successList.put(successObj);

	                    LOG.info("[REAGG] UID relinked: " + uid);

	                } catch (Exception e) {

	                    session.doWork(conn -> conn.rollback(sp));

	                    JSONObject failObj = new JSONObject();
	                    failObj.put("uid", primaryUrl);
	                    failObj.put("error", e.getMessage());

	                    failedList.put(failObj);

	                    LOG.error("[REAGG] Failed reaggregate: " + primaryUrl + " Reason: " + e.getMessage());
	                }

	                if (j % 50 == 0) {

	                    session.flush();
	                    session.clear();

	                    LOG.info("[REAGG] Hibernate session flushed after " + j + " records");
	                }
	            }

	            long newCount = aggregationManager.getActiveLinksCount(newSecondaryUid);

	            JSONObject result = new JSONObject();

	            result.put("id", operationId);
	            result.put("success", true);
	            result.put("secondary_uid", newSecondaryUid);
	            result.put("delinked", delinked);
	            result.put("relinked", relinked);
	            result.put("failed", failedList.length());
	            result.put("current_count", newCount);
	            result.put("capacity", capacity);
	            result.put("remaining", capacity - newCount);

	            JSONObject details = new JSONObject();
	            details.put("success", successList);
	            details.put("failed", failedList);

	            result.put("details", details);

	            results.put(result);
	        }

	        finalResponse.put("success", true);
	        finalResponse.put("data", results);

	        resp.setStatusCode("200");
	        resp.setMessage("SUCCESS");
	        resp.setResponse(finalResponse.toString());

	    } catch (Exception e) {

	        LOG.error("[REAGG] Error processing reaggregation", e);

	        resp.setStatusCode("500");
	        resp.setMessage("ERROR");
	        resp.setResponse("Reaggregation failed");
	    }

	    return resp;
	}
	@Transactional
	public ResponseDTO validateBagCompleteness(ResponseDTO resp, String requestJson) {

	    LOG.info("[VALIDATE] Request received : " + requestJson);

	    JSONObject finalResponse = new JSONObject();
	    JSONArray results = new JSONArray();

	    try {

	        JSONObject requestObj = new JSONObject(requestJson);

	        JSONArray secondaryQRs = requestObj.getJSONArray("secondaryQRs");

	        LOG.info("[VALIDATE] Total bags received : " + secondaryQRs.length());

	        for (int i = 0; i < secondaryQRs.length(); i++) {

	            String secondaryQR = secondaryQRs.getString(i);

	            JSONObject result = new JSONObject();

	            try {

	                LOG.info("[VALIDATE] Processing bag QR : " + secondaryQR);

	                /* Parse Secondary QR */

	                String[] parts = secondaryQR.split("/");

	                String secondaryUid = parts[0];
	                int capacity = Integer.parseInt(parts[6]);

	                LOG.info("[VALIDATE] Secondary UID : " + secondaryUid);
	                LOG.info("[VALIDATE] Capacity : " + capacity);

	                /* Count linked primaries */

	                long currentCount = aggregationManager.getActiveLinksCount(secondaryUid);

	                LOG.info("[VALIDATE] Current linked primaries : " + currentCount);

	                result.put("secondary_uid", secondaryUid);
	                result.put("required", capacity);
	                result.put("current", currentCount);
	                result.put("remaining", capacity - currentCount);

	                if (currentCount == capacity) {

	                    result.put("valid", true);
	                    result.put("status", "COMPLETE");

	                    LOG.info("[VALIDATE] Bag is COMPLETE : " + secondaryUid);

	                } else {

	                    result.put("valid", false);
	                    result.put("status", "INCOMPLETE");

	                    LOG.info("[VALIDATE] Bag is INCOMPLETE : " + secondaryUid);
	                }

	                result.put("success", true);

	            } catch (Exception e) {

	                LOG.error("[VALIDATE] Error processing QR : " + secondaryQR, e);

	                result.put("success", false);
	                result.put("error", "Invalid QR format");
	            }

	            results.put(result);
	        }

	        finalResponse.put("success", true);
	        finalResponse.put("bags", results);

	        resp.setStatusCode("200");
	        resp.setMessage("SUCCESS");
	        resp.setResponse(finalResponse.toString());

	        LOG.info("[VALIDATE] Bag validation completed");

	    } catch (Exception e) {

	        LOG.error("[VALIDATE] Unexpected error", e);

	        resp.setStatusCode("500");
	        resp.setMessage("ERROR");
	        resp.setResponse("Validation failed");
	    }

	    return resp;
	}
	
	@Transactional(readOnly = true)
	public ResponseDTO searchSecondaryBag(ResponseDTO resp, String secondaryUid) {

	    LOG.info("[SEARCH_SECONDARY] Fetching bag details for UID : " + secondaryUid);

	    JSONObject response = new JSONObject();

	    try {

	        List<PrimarySecondaryAggregationData> list = aggregationManager.getActiveLinksBySecondaryUid(secondaryUid);

	        if (list == null || list.isEmpty()) {

	            LOG.warn("[SEARCH_SECONDARY] No bag found for UID : " + secondaryUid);

	            resp.setStatusCode("404");
	            resp.setMessage("NOT_FOUND");
	            resp.setResponse("Secondary UID not found");

	            return resp;
	        }

	        JSONArray primaries = new JSONArray();

	        Timestamp firstLinked = null;
	        Timestamp lastLinked = null;

	        for (PrimarySecondaryAggregationData data : list) {

	            JSONObject obj = new JSONObject();

	            obj.put("uid", data.getPrimaryUidCode());
	            obj.put("linked_at", data.getLinkedAt());

	            primaries.put(obj);

	            if (firstLinked == null || data.getLinkedAt().before(firstLinked))
	                firstLinked = data.getLinkedAt();

	            if (lastLinked == null || data.getLinkedAt().after(lastLinked))
	                lastLinked = data.getLinkedAt();
	        }

	        long currentCount = list.size();

	        String secondaryQR = aggregationManager.getProductDetailsWithUidCode(secondaryUid);

	        String[] parts = secondaryQR.split("/");

	        String productName = parts[2];
	        String batchNumber = parts[3];
	        int capacity = Integer.parseInt(parts[6]);

	        JSONObject bag = new JSONObject();

	        bag.put("secondary_uid", secondaryUid);
	        bag.put("product_name", productName);
	        bag.put("batch_number", batchNumber);
	        bag.put("capacity", capacity);
	        bag.put("current_count", currentCount);
	        bag.put("remaining", capacity - currentCount);

	        if (currentCount == capacity)
	            bag.put("status", "FULL");
	        else
	            bag.put("status", "PARTIAL");

	        bag.put("first_linked", firstLinked);
	        bag.put("last_linked", lastLinked);

	        bag.put("primaries", primaries);

	        response.put("bag", bag);
	        response.put("success", true);

	        resp.setStatusCode("200");
	        resp.setMessage("SUCCESS");
	        resp.setResponse(response.toString());

	        LOG.info("[SEARCH_SECONDARY] Bag search completed successfully");

	    } catch (Exception e) {

	        LOG.error("[SEARCH_SECONDARY] Error fetching bag details", e);

	        resp.setStatusCode("500");
	        resp.setMessage("ERROR");
	        resp.setResponse("Search secondary failed");
	    }

	    return resp;
	}
}