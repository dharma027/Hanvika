package com.hanvika.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import com.hanvika.dto.ProductsDTO;
import com.hanvika.dto.ResponseDTO;
import com.hanvika.dto.SyncProductListDTO;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.managers.CentralDBCompanyDetailsManager;
import com.hanvika.hibernate.managers.ProductMasterManager;
import com.hanvika.hibernate.models.CentralDBCompanyDetails;
import com.hanvika.hibernate.models.ProductMaster;
import com.hanvika.utils.DateUtils;

@Service
public class ProductMasterService {

	private static final Log LOG = LogFactory.getLog(ProductMasterService.class);

	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;
	@Autowired
	private Properties appConfig;
	@Autowired
	private CentralDBCompanyDetailsManager centralDBCompanyDetailsManager;
	@Autowired
	private ProductMasterManager productMasterManager;

//	@Transactional
//	public synchronized ResponseDTO uploadProductsDataForCentralDB(ResponseDTO resp, String requestJson) {
//
//		LOG.info("[uploadProductsDataForCentralDB] Request received: " + requestJson);
//
//		try {
//			SyncProductListDTO dtoList = new ObjectMapper().readValue(requestJson, SyncProductListDTO.class);
//			List<String> respIds = new ArrayList<>();
//
//			if (dtoList == null || dtoList.getSyncList().isEmpty()) {
//				LOG.warn("[uploadProductsDataForCentralDB] Empty or null sync list received.");
//				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
//				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
//				resp.setResponse("Sync list is empty.");
//				return resp;
//			}
//
//			LOG.info("[uploadProductsDataForCentralDB] SyncList Size: " + dtoList.getSyncList().size());
//
//			CentralDBCompanyDetails cenDBcomp = centralDBCompanyDetailsManager.getCompanyDetailsByCompanyPlantLineCode(
//					dtoList.getCompanyCode(), dtoList.getPlantCode(), dtoList.getLineCode());
//
//			if (cenDBcomp == null) {
//				LOG.error("[uploadProductsDataForCentralDB] Company details not found for given codes.");
//				resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
//				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
//				resp.setResponse("Company details not found.");
//				return resp;
//			}
//
//			LOG.info("[uploadProductsDataForCentralDB] Validating security key for plant: " + cenDBcomp.getPlantName());
//
//			if (!dtoList.getSecurityKey().equalsIgnoreCase(cenDBcomp.getSecureKey())) {
//				LOG.error("[uploadProductsDataForCentralDB] Invalid security key provided.");
//				resp.setMessage(appConfig.getProperty("INVALID_SECURITY_KEY"));
//				resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
//				resp.setResponse(appConfig.getProperty("INVALID_SECURITY_KEY"));
//				return resp;
//			}
//
//			int batchSize = 500;
//			int count = 0;
//
//			for (ProductsDTO prnData : dtoList.getSyncList()) {
//				try {
//
//					long cnt = productMasterManager.getRecordCountByProductCode(prnData.getProductCode(),prnData.getPackSize(),
//							prnData.getMrp(),prnData.getUnitPrice());
//					if (cnt == 0) {
//						ProductMaster psysc = new ProductMaster();
//						psysc.setActive(true);
//						psysc.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
//						psysc.setProductName(prnData.getProductName());
//						psysc.setProductCode(prnData.getProductCode());
//						psysc.setProductTechnicalName(prnData.getProductTechnicalName());
//						psysc.setProductDescription(prnData.getProductDescription());
//						psysc.setProductType(prnData.getProductType());
//						psysc.setPackSize(prnData.getPackSize());
//						psysc.setPackUnit(prnData.getPackUnit());
//						psysc.setNoOfUnits(prnData.getNoOfUnits());
//						psysc.setMrp(prnData.getMrp());
//						psysc.setUnitPrice(prnData.getUnitPrice());
//						psysc.setStatus(prnData.getStatus());
//						psysc.setPlantNumber(prnData.getPlantNumber());
//						psysc.setLineNumber(prnData.getLineNumber());
//						psysc.setUseShortUrl(prnData.getUseShortUrl());
//						productMasterManager.saveOrUpdate(psysc);
//
//					} else {
//						LOG.info("[uploadProductsDataForCentralDB] ProductCode And Mrp already exists, skipping: "
//								+ prnData.getProductCode() + " and mrp is :: " + prnData.getMrp());
//					}
//
//					respIds.add(prnData.getId() + "");
//					count++;
//
//					if (count % batchSize == 0) {
//						productMasterManager.flush();
//						productMasterManager.clear();
//						LOG.info("[uploadProductsDataForCentralDB] Batch flushed: " + count);
//					}
//
//				} catch (Exception e) {
//					LOG.error("[uploadProductsDataForCentralDB] Error processing productCode: "
//							+ prnData.getProductCode() + " and mrp is :: " + prnData.getMrp(), e);
//				}
//			}
//
//			productMasterManager.flush();
//			productMasterManager.clear();
//
//			String responseIds = org.springframework.util.StringUtils.collectionToCommaDelimitedString(respIds);
//
//			LOG.info("[uploadProductsDataForCentralDB] Response IDs: " + responseIds);
//
//			resp.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
//			resp.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
//			resp.setResponse(responseIds);
//
//		} catch (Exception e) {
//			LOG.error("[UPLOAD_DATA] Exception in method: ", e);
//			resp.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
//			resp.setStatusCode(appConfig.getProperty("ERROR_CODE"));
//			resp.setResponse(appConfig.getProperty("ERROR_MESSAGE"));
//		}
//
//		LOG.info("[UPLOAD_DATA] Upload process completed.");
//		return resp;
//
//	}

	public ResponseDTO getProductsDataFromCentralDB() {
		ResponseDTO response = new ResponseDTO();
		try {
			response = productMasterManager.getProductsDataFromCentralDB();
			response.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
			response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
		} catch (Exception e) {
			LOG.error("Error fetching yesterday's lot details: ", e);
			response.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
			response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
			response.setResponse(null);
		}
		return response;

	}
	
	public ResponseDTO updateProductSyncStatus(List<Long> ids) {

	    ResponseDTO response = new ResponseDTO();

	    try {
	        response = productMasterManager.updateProductSyncStatus(ids);
	        response.setMessage(appConfig.getProperty("SUCCESS_MESSAGE"));
	        response.setStatusCode(appConfig.getProperty("SUCCESS_CODE"));
	    } catch (Exception e) {
	        LOG.error("Error updating product sync status", e);
	        response.setMessage(appConfig.getProperty("ERROR_MESSAGE"));
	        response.setStatusCode(appConfig.getProperty("ERROR_CODE"));
	        response.setResponse(null);
	    }

	    return response;
	}
	@Transactional
	public synchronized ResponseDTO uploadProductsDataForCentralDB(
	        ResponseDTO resp, String requestJson) {

	    LOG.info("[uploadProductsDataForCentralDB] Request received: " + requestJson);

	    try {

	        // =========================================================
	        // 1. CONVERT JSON TO DTO
	        // =========================================================

	        SyncProductListDTO dtoList =
	                new ObjectMapper().readValue(requestJson, SyncProductListDTO.class);

	        List<String> respIds = new ArrayList<String>();


	        // =========================================================
	        // 2. VALIDATE SYNC LIST
	        // =========================================================

	        if (dtoList == null
	                || dtoList.getSyncList() == null
	                || dtoList.getSyncList().isEmpty()) {

	            LOG.warn("[uploadProductsDataForCentralDB] "
	                    + "Empty or null sync list received.");

	            resp.setMessage(
	                    appConfig.getProperty("ERROR_MESSAGE"));

	            resp.setStatusCode(
	                    appConfig.getProperty("ERROR_CODE"));

	            resp.setResponse("Sync list is empty.");

	            return resp;
	        }


	        LOG.info("[uploadProductsDataForCentralDB] "
	                + "SyncList Size: "
	                + dtoList.getSyncList().size());


	        // =========================================================
	        // 3. GET COMPANY DETAILS
	        // =========================================================

	        CentralDBCompanyDetails cenDBcomp =
	                centralDBCompanyDetailsManager
	                        .getCompanyDetailsByCompanyPlantLineCode(
	                                dtoList.getCompanyCode(),
	                                dtoList.getPlantCode(),
	                                dtoList.getLineCode());


	        if (cenDBcomp == null) {

	            LOG.error("[uploadProductsDataForCentralDB] "
	                    + "Company details not found for given codes.");

	            resp.setMessage(
	                    appConfig.getProperty("ERROR_MESSAGE"));

	            resp.setStatusCode(
	                    appConfig.getProperty("ERROR_CODE"));

	            resp.setResponse(
	                    "Company details not found.");

	            return resp;
	        }


	        // =========================================================
	        // 4. VALIDATE SECURITY KEY
	        // =========================================================

	        LOG.info("[uploadProductsDataForCentralDB] "
	                + "Validating security key for plant: "
	                + cenDBcomp.getPlantName());


	        if (dtoList.getSecurityKey() == null
	                || cenDBcomp.getSecureKey() == null
	                || !dtoList.getSecurityKey()
	                        .equalsIgnoreCase(cenDBcomp.getSecureKey())) {

	            LOG.error("[uploadProductsDataForCentralDB] "
	                    + "Invalid security key provided.");

	            resp.setMessage(
	                    appConfig.getProperty("INVALID_SECURITY_KEY"));

	            resp.setStatusCode(
	                    appConfig.getProperty("ERROR_CODE"));

	            resp.setResponse(
	                    appConfig.getProperty("INVALID_SECURITY_KEY"));

	            return resp;
	        }


	        // =========================================================
	        // 5. PROCESS PRODUCTS
	        // =========================================================

	        int batchSize = 500;
	        int count = 0;


	        for (ProductsDTO prnData : dtoList.getSyncList()) {

	            try {

	                LOG.info("[uploadProductsDataForCentralDB] "
	                        + "Processing Product Code ::: "
	                        + prnData.getProductCode());


	                // =================================================
	                // 6. FIND EXISTING PRODUCT
	                //
	                // Validation fields:
	                //
	                // productName
	                // productTechnicalName
	                // productCode
	                // packSize
	                // packUnit
	                // mrp
	                // lineNumber
	                // =================================================

	                ProductMaster existingProduct =
	                        productMasterManager.getExistingProduct(
	                                prnData.getProductName(),
	                                prnData.getProductTechnicalName(),
	                                prnData.getProductCode(),
	                                prnData.getPackSize(),
	                                prnData.getPackUnit(),
	                                prnData.getMrp(),
	                                prnData.getLineNumber()
	                        );


	                // =================================================
	                // 7. INSERT
	                // =================================================

	                if (existingProduct == null) {

	                    LOG.info("[uploadProductsDataForCentralDB] "
	                            + "No matching product found. "
	                            + "INSERTING product ::: "
	                            + prnData.getProductCode());


	                    ProductMaster psysc =
	                            new ProductMaster();


	                    // -------------------------------------------------
	                    // Basic fields
	                    // -------------------------------------------------

	                    psysc.setActive(true);

	                    psysc.setCreatedOn(
	                            DateUtils.getCurrentSystemTimestamp());


	                    // -------------------------------------------------
	                    // 7 Validation fields
	                    // -------------------------------------------------

	                    psysc.setProductName(
	                            prnData.getProductName());

	                    psysc.setProductTechnicalName(
	                            prnData.getProductTechnicalName());

	                    psysc.setProductCode(
	                            prnData.getProductCode());

	                    psysc.setPackSize(
	                            prnData.getPackSize());

	                    psysc.setPackUnit(
	                            prnData.getPackUnit());

	                    psysc.setMrp(
	                            prnData.getMrp());

	                    psysc.setLineNumber(
	                            prnData.getLineNumber());


	                    // -------------------------------------------------
	                    // Other fields
	                    // -------------------------------------------------

	                    psysc.setProductDescription(
	                            prnData.getProductDescription());

	                    psysc.setProductType(
	                            prnData.getProductType());

	                    psysc.setNoOfUnits(
	                            prnData.getNoOfUnits());

	                    psysc.setUnitPrice(
	                            prnData.getUnitPrice());

	                    psysc.setStatus(
	                            prnData.getStatus());

	                    psysc.setPlantNumber(
	                            prnData.getPlantNumber());

	                    psysc.setUseShortUrl(
	                            prnData.getUseShortUrl());
	                    psysc.setCompanyId(prnData.getCompanyId());

	                    // -------------------------------------------------
	                    // SAVE
	                    // -------------------------------------------------

	                    productMasterManager.saveOrUpdate(psysc);


	                    LOG.info("[uploadProductsDataForCentralDB] "
	                            + "Product INSERTED successfully ::: "
	                            + prnData.getProductCode());
	                }


	                // =================================================
	                // 8. UPDATE
	                // =================================================

	                else {

	                    LOG.info("[uploadProductsDataForCentralDB] "
	                            + "Matching product found. "
	                            + "UPDATING product ::: "
	                            + prnData.getProductCode()
	                            + ", Existing ID ::: "
	                            + existingProduct.getId());


	                    /*
	                     * These 7 fields are validation fields.
	                     *
	                     * productName
	                     * productTechnicalName
	                     * productCode
	                     * packSize
	                     * packUnit
	                     * mrp
	                     * lineNumber
	                     *
	                     * Since these fields matched the existing
	                     * record, they are NOT changed here.
	                     */


	                    // -------------------------------------------------
	                    // Update remaining fields
	                    // -------------------------------------------------

	                    existingProduct.setProductDescription(
	                            prnData.getProductDescription());

	                    existingProduct.setProductType(
	                            prnData.getProductType());

	                    existingProduct.setNoOfUnits(
	                            prnData.getNoOfUnits());

	                    existingProduct.setUnitPrice(
	                            prnData.getUnitPrice());

	                    existingProduct.setStatus(
	                            prnData.getStatus());

	                    existingProduct.setPlantNumber(
	                            prnData.getPlantNumber());

	                    existingProduct.setUseShortUrl(
	                            prnData.getUseShortUrl());

	                    existingProduct.setActive(
	                            prnData.getActive());

	                    existingProduct.setModifiedOn(
	                            DateUtils.getCurrentSystemTimestamp());


	                    // -------------------------------------------------
	                    // SAVE UPDATE
	                    // -------------------------------------------------

	                    productMasterManager.saveOrUpdate(
	                            existingProduct);


	                    LOG.info("[uploadProductsDataForCentralDB] "
	                            + "Product UPDATED successfully ::: "
	                            + prnData.getProductCode()
	                            + ", ID ::: "
	                            + existingProduct.getId());
	                }


	                // =================================================
	                // 9. ADD RESPONSE ID
	                // =================================================

	                respIds.add(
	                        String.valueOf(prnData.getId()));

	                count++;


	                // =================================================
	                // 10. BATCH FLUSH
	                // =================================================

	                if (count % batchSize == 0) {

	                    productMasterManager.flush();
	                    productMasterManager.clear();

	                    LOG.info("[uploadProductsDataForCentralDB] "
	                            + "Batch flushed ::: "
	                            + count);
	                }


	            } catch (Exception e) {

	                LOG.error(
	                        "[uploadProductsDataForCentralDB] "
	                        + "Error processing productCode: "
	                        + prnData.getProductCode()
	                        + ", mrp: "
	                        + prnData.getMrp(),
	                        e);
	            }
	        }


	        // =========================================================
	        // 11. FINAL FLUSH
	        // =========================================================

	        productMasterManager.flush();
	        productMasterManager.clear();


	        // =========================================================
	        // 12. PREPARE RESPONSE IDS
	        // =========================================================

	        String responseIds =
	                org.springframework.util.StringUtils
	                        .collectionToCommaDelimitedString(respIds);


	        LOG.info("[uploadProductsDataForCentralDB] "
	                + "Response IDs: "
	                + responseIds);


	        // =========================================================
	        // 13. SUCCESS RESPONSE
	        // =========================================================

	        resp.setMessage(
	                appConfig.getProperty("SUCCESS_MESSAGE"));

	        resp.setStatusCode(
	                appConfig.getProperty("SUCCESS_CODE"));

	        resp.setResponse(responseIds);


	    } catch (Exception e) {

	        LOG.error(
	                "[UPLOAD_DATA] Exception in method: ",
	                e);


	        resp.setMessage(
	                appConfig.getProperty("ERROR_MESSAGE"));

	        resp.setStatusCode(
	                appConfig.getProperty("ERROR_CODE"));

	        resp.setResponse(
	                appConfig.getProperty("ERROR_MESSAGE"));
	    }


	    LOG.info("[UPLOAD_DATA] Upload process completed.");

	    return resp;
	}
}
