package com.hanvika.controllers;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.hanvika.hibernate.managers.CentralDBUniqueCodeMasterManager;
import com.hanvika.hibernate.managers.StaticProductMasterManager;
import com.hanvika.hibernate.models.CentralDB_ProductMaster;
import com.hanvika.hibernate.models.PrintedDataDetailsSync;
import com.hanvika.hibernate.models.StaticProductMaster;
import com.hanvika.services.CentralDBService;
import com.hanvika.web.services.MasterManagementService;
import com.hanvika.utils.DateUtils;

@Controller
@RequestMapping(value = {"/hnvk", "/sacpl"})
public class QRScanControllerHNVK {

	private static final Log LOG = LogFactory.getLog(QRScanControllerHNVK.class);

	@Autowired
	private CentralDBService centralDBService;
	@Autowired
	private StaticProductMasterManager staticProductMasterManager;
	@Autowired
	private Properties appConfig;
	@Autowired
	private CentralDBUniqueCodeMasterManager centralDBUniqueCodeMasterManager;
	@Autowired
	private MasterManagementService masterManagementService;

	@RequestMapping(method = RequestMethod.GET)
	public ModelAndView getDetailsByVariety(@RequestParam("id") String id, ModelMap model) {

		try {
			String productCode = null;
			String batchNumber = null;
			String mfgDt = null;
			String expDt = null;
			if (id == null || id.trim().isEmpty()) {
				LOG.error("QR id is empty or null");
				model.addAttribute("genuine", "0");
				model.addAttribute("message", appConfig.getProperty("INVALID_QR_MESSAGE", "Invalid QR code"));
				return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_WEB_PAGE"));
			}
			LOG.info("Scanned QR id : " + id);
			String[] parts = id.split(":");
			String uidCode;
			if (parts.length == 1) {
				uidCode = parts[0].trim();
			} else if (parts.length == 5) {
				uidCode = parts[0].trim();
				productCode = parts[1].trim();
				batchNumber = parts[2].trim();
				mfgDt = DateUtils.convertDateFormatyyMMddToddMMMyyyy(parts[3].trim());
				expDt = DateUtils.convertDateFormatyyMMddToddMMMyyyy(parts[4].trim());
				model.addAttribute("productCode", productCode);
				model.addAttribute("batchNumber", batchNumber);
				model.addAttribute("mfgDt", mfgDt);
				model.addAttribute("expDt", expDt);
			} else if (parts.length == 4) {
				uidCode = parts[0].trim();
				productCode = parts[1].trim();
				mfgDt = DateUtils.convertDateFormatyyMMddToddMMMyyyy(parts[2].trim());
				expDt = DateUtils.convertDateFormatyyMMddToddMMMyyyy(parts[3].trim());
				model.addAttribute("productCode", productCode);
				model.addAttribute("mfgDt", mfgDt);
				model.addAttribute("expDt", expDt);
			} else {
				LOG.error("Invalid QR format. Expected 1 or 5 parts but found : " + parts.length);
				model.addAttribute("genuine", "0");
				model.addAttribute("message", appConfig.getProperty("INVALID_QR_FORMAT_MESSAGE", "Invalid QR code format"));
				return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_WEB_PAGE"));
			}
			uidCode = uidCode.trim();
			if (parts.length == 1) {
				CentralDB_ProductMaster hanvikaProduct = masterManagementService.findProductByQrUid(uidCode);
				if (hanvikaProduct != null) {
					model.addAttribute("genuine", "1");
					model.addAttribute("uidCode", uidCode);
					model.addAttribute("serialNumber", uidCode);
					model.addAttribute("product", hanvikaProduct);
					model.addAttribute("compositionRows", parseLeafletRows(hanvikaProduct.getCompositionDetails()));
					model.addAttribute("specificationRows", parseLeafletRows(hanvikaProduct.getSpecificationDetails()));
					model.addAttribute("productName", hanvikaProduct.getProductName());
					model.addAttribute("productCode", hanvikaProduct.getProductCode());
					model.addAttribute("companyName", "Hanvika");
					model.addAttribute("customerCareDetails", hanvikaProduct.getCustomerCareDetails());
					model.addAttribute("cautionarySymbol", hanvikaProduct.getCautionarySymbol());
					model.addAttribute("leafLetPAth", hanvikaProduct.getLeafLetPAth());
					model.addAttribute("productImagePath", hanvikaProduct.getProductImagePath());
					model.addAttribute("registratonNumber", hanvikaProduct.getRegistratonNumber());
					model.addAttribute("licNumber", hanvikaProduct.getLicNumber());
					model.addAttribute("technicalName", hanvikaProduct.getProductTechnicalName());
					model.addAttribute("packSize", hanvikaProduct.getPackSize());
					model.addAttribute("packUnit", hanvikaProduct.getPackUnit());
					return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_WEB_PAGE"));
				}
			}
			LOG.info("Controller values -> UID: " + uidCode 
				    + " | Product: " + productCode 
				    + " | Batch: " + batchNumber);

			if (parts.length == 5) {
				productCode = productCode.trim();
				batchNumber = batchNumber.trim();
				StaticProductMaster staticProduct = staticProductMasterManager.getStaticProduct(uidCode, productCode, batchNumber);

				if (staticProduct != null) {
					LOG.info("Static product found in DB for UID: " + uidCode);
					model.addAttribute("genuine", "1");
					model.addAttribute("productName", staticProduct.getProductName());
					model.addAttribute("productCode", staticProduct.getProductCode());
					model.addAttribute("batchNumber", staticProduct.getBatchNo());
					model.addAttribute("manufactureDate", formatDateToDDMMYYYY(staticProduct.getMfgDate()));
					model.addAttribute("expiryDate", formatDateToDDMMYYYY(staticProduct.getExpDate()));
					LOG.info("manufactureDate:::" + formatDateToDDMMYYYY(staticProduct.getMfgDate()));
					LOG.info("expiryDate:::" + formatDateToDDMMYYYY(staticProduct.getExpDate()));

					model.addAttribute("mrp", staticProduct.getMrp());
					model.addAttribute("unitPrice", staticProduct.getUnitPrice());
					model.addAttribute("packSize", staticProduct.getPackSize());
					model.addAttribute("companyName", staticProduct.getManufacturedBy());
					model.addAttribute("serialNumber", staticProduct.getSerialNumber());

					model.addAttribute("customerCareDetails",
					        staticProduct.getCustomerCarePhone() + " | " + staticProduct.getCustomerCareEmail());

					model.addAttribute("antiDotStatement", staticProduct.getAntidoteStatement());
					model.addAttribute("leafLetPAth", staticProduct.getLeafletUrl());
					model.addAttribute("productImagePath", staticProduct.getImageUrl());
					model.addAttribute("cautionarySymbol", staticProduct.getToxicitySymbol());

					return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_STATIC_WEB_PAGE"));
				}
			}

			if (parts.length == 4) {
				productCode = productCode.trim();
				StaticProductMaster staticProduct = staticProductMasterManager.getStaticProductWithOutBatchNumber(uidCode, productCode);

				if (staticProduct != null) {
					LOG.info("Static product found in DB for UID: " + uidCode);
					model.addAttribute("genuine", "1");
					model.addAttribute("productName", staticProduct.getProductName());
					model.addAttribute("productCode", staticProduct.getProductCode());
					model.addAttribute("manufactureDate", formatDateToDDMMYYYY(staticProduct.getMfgDate()));
					model.addAttribute("expiryDate", formatDateToDDMMYYYY(staticProduct.getExpDate()));
					LOG.info("manufactureDate:::" + formatDateToDDMMYYYY(staticProduct.getMfgDate()));
					LOG.info("expiryDate:::" + formatDateToDDMMYYYY(staticProduct.getExpDate()));

					model.addAttribute("mrp", staticProduct.getMrp());
					model.addAttribute("unitPrice", staticProduct.getUnitPrice());
					model.addAttribute("packSize", staticProduct.getPackSize());
					model.addAttribute("companyName", staticProduct.getManufacturedBy());
					model.addAttribute("serialNumber", staticProduct.getSerialNumber());

					model.addAttribute("customerCareDetails",
					        staticProduct.getCustomerCarePhone() + " | " + staticProduct.getCustomerCareEmail());

					model.addAttribute("antiDotStatement", staticProduct.getAntidoteStatement());
					model.addAttribute("leafLetPAth", staticProduct.getLeafletUrl());
					model.addAttribute("productImagePath", staticProduct.getImageUrl());
					model.addAttribute("cautionarySymbol", staticProduct.getToxicitySymbol());

					return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_STATIC_WEB_PAGE"));
				}
			}

			model.addAttribute("uidCode", uidCode);
			LOG.info("Checking UID : " + uidCode);
			// Step 1: Check if UID exists in master table (was ever generated)
			Long serialNumber = centralDBUniqueCodeMasterManager.getSerialNumberByUidCode(uidCode);
			LOG.info("UID lookup - serialNumber: " + serialNumber);

			if (serialNumber == null) {
				LOG.warn("UID does not exist in master table: " + uidCode);
				model.addAttribute("genuine", "0"); // Fake / never existed
				return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_WEB_PAGE"));
			}

			model.addAttribute("serialNumber", serialNumber);

			// Step 2: Check if detailed printed/sync data exists
			PrintedDataDetailsSync prdMaster = centralDBService.getProductDetailsUidCode(uidCode);

			if (prdMaster == null) {
				// UID exists but details not yet synced / printed
				long uidExistsCount = centralDBUniqueCodeMasterManager.getProductUIDisAvaible(uidCode);

				if (uidExistsCount > 0) {
					LOG.info("UID exists in master but product details not synced yet: " + uidCode);
					model.addAttribute("genuine", "2"); // Genuine but pending verification/sync
					model.addAttribute("message", appConfig.getProperty("GENUINE_PENDING_MESSAGE", "Hanvika product verification is in progress"));
					if (parts.length == 1) {
					    return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_WEB_PAGE"));
					}
					LOG.info("productCode: " + productCode);
					CentralDB_ProductMaster productInformation = centralDBService.getProductByCode(productCode);

					if (productInformation != null) {
						model.addAttribute("productName", productInformation.getProductName());
						model.addAttribute("mrp", productInformation.getMrp());
						model.addAttribute("batchNumber", batchNumber);
						model.addAttribute("unitPrice", productInformation.getUnitPriceInGrmMl());
						model.addAttribute("packSize", productInformation.getPackSize());
						model.addAttribute("companyName", productInformation.getCompanyName());
						model.addAttribute("plantName", productInformation.getPlantName());
						model.addAttribute("manufactureDate", mfgDt);
						model.addAttribute("expiryDate", expDt);
						model.addAttribute("cautionColour", productInformation.getCautionarySymbol());
						model.addAttribute("customerCareDetails", productInformation.getCustomerCareDetails());
						model.addAttribute("antiDotStatement", productInformation.getAntidoteStatement());
						model.addAttribute("leafLetPAth", productInformation.getLeafLetPAth());
						model.addAttribute("productImagePath", productInformation.getProductImagePath());
						model.addAttribute("cautionarySymbol", productInformation.getCautionarySymbol());
						model.addAttribute("packDisplay", (productInformation.getPackSize() != null && productInformation.getPackUnit() != null) ? productInformation.getPackSize() + " " + productInformation.getPackUnit() : "");
					}
					return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_WEB_PAGE"));
				} else {
					LOG.warn("Inconsistent state - serial found but availability check failed: " + uidCode);
					model.addAttribute("genuine", "0");
				}
				return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_WEB_PAGE"));
			}

			if (prdMaster != null) {
			    String productCodeFromDB = null;

			    if (prdMaster.getUrl() != null && prdMaster.getUrl().contains("id=")) {
			        String idPart = prdMaster.getUrl().split("id=")[1];
			        if (idPart.contains(":")) {
			            String[] dbParts = idPart.split(":");
			            if (dbParts.length >= 2) {
			                productCodeFromDB = dbParts[1];
			            }
			        }
			    }

			    Object existingProductCode = model.get("productCode");
			    if ((existingProductCode == null || existingProductCode.toString().isEmpty()) 
			            && productCodeFromDB != null) {
			        model.addAttribute("productCode", productCodeFromDB);
			    }
			}

			String productName = prdMaster.getProductName();
			String mfgDate = prdMaster.getManufactureDate();
			LOG.info("mfgDate: " + mfgDate);
			BigDecimal packSize = prdMaster.getPackSize();
			String unit = prdMaster.getPackUnit();
			BigDecimal mrp = prdMaster.getMrp();
			BigDecimal unitPrice = prdMaster.getUnitPrice();
			CentralDB_ProductMaster productData = centralDBService.getProductDataByUidCodeNew(productName, packSize);

			model.addAttribute("genuine", "1"); // Fully genuine + details available

			// ================= Product Info =================
			model.addAttribute("productName", productName);
			model.addAttribute("mrp", mrp);
			model.addAttribute("unitPrice", unitPrice);

			// ================= Pack Info =================
			model.addAttribute("packSize", packSize);
			model.addAttribute("packUnit", unit);
			model.addAttribute("packDisplay", (packSize != null && unit != null) ? packSize + " " + unit : "");

			// ================= Manufacturing & Expiry =================
			model.addAttribute("manufactureDate", prdMaster.getManufactureDate());
			model.addAttribute("expiryDate", prdMaster.getExpiryDate());
			model.addAttribute("dateOfTest", prdMaster.getDateOfTest());

			// ================= Company & Plant Info =================
			model.addAttribute("companyName", prdMaster.getCompanyName());
			model.addAttribute("plantName", prdMaster.getPlantName());
			model.addAttribute("plantCode", prdMaster.getPlantCode());
			model.addAttribute("lineName", prdMaster.getLineName());
			model.addAttribute("lineCode", prdMaster.getLineCode());

			// ================= Production Info =================
			model.addAttribute("productionPlanId", prdMaster.getProductionPlanId());
			model.addAttribute("printJobId", prdMaster.getPrintJobId());
			model.addAttribute("printedOn", prdMaster.getPrintedOn());
			model.addAttribute("printedUserId", prdMaster.getPrintedUserId());
			model.addAttribute("codesYear", prdMaster.getCodesYear());

			// ================= Usage / Activation Info =================
			model.addAttribute("used", prdMaster.getUsed());
			model.addAttribute("usedDate", prdMaster.getUsedDate());
			model.addAttribute("yearOfUsage", prdMaster.getYearOfUsage());
			model.addAttribute("uidBy", prdMaster.getUidBy());

			// ================= URL / Redirect Info =================
			model.addAttribute("url", prdMaster.getUrl());
			model.addAttribute("shortUrl", prdMaster.getShortUrl());
			model.addAttribute("useShortUrl", prdMaster.getUseShortUrl());

			// ================= Status Flags =================
			model.addAttribute("status", prdMaster.getStatus());
			model.addAttribute("isSync", prdMaster.getIsSync());
			model.addAttribute("batchNumber", prdMaster.getBatchNumber());

			// ================= Central DB Product Master Info =================
			if (productData != null) {
				LOG.info("ProductImagePath WITH OUT URL: " + productData.getProductImagePath());
				LOG.info("ProductLeafLet WITH OUT URL: " + productData.getLeafLetPAth());
				LOG.info("ProductImagePath WITH URL: " + appConfig.getProperty("IMAGE_ACCESS_URL")
						+ productData.getProductImagePath());
				model.addAttribute("cautionColour", productData.getCautionarySymbol());
				model.addAttribute("customerCareDetails", productData.getCustomerCareDetails());
				model.addAttribute("antiDotStatement", productData.getAntidoteStatement());
				model.addAttribute("leafLetPAth", productData.getLeafLetPAth());
				model.addAttribute("productImagePath", productData.getProductImagePath());
				model.addAttribute("cautionarySymbol", productData.getCautionarySymbol());
			}

		} catch (Exception e) {
			LOG.error("Error processing QR scan request for id: " + id, e);
			model.addAttribute("genuine", "3"); // System/technical error
			model.addAttribute("errorMessage", appConfig.getProperty("GENUINE_ERROR_MESSAGE", "Unable to verify at this moment. Please try again later."));
		}
		return new ModelAndView(appConfig.getProperty("VALIDATE_PRODUCT_WEB_PAGE"));
	}

	private String formatDateToDDMMYYYY(java.util.Date date) {
	    if (date == null) return "";
	    java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd-MM-yyyy");
	    return sdf.format(date);
	}
	/** Parses legacy delimiter rows and multiline label/value entries for the microsite table. */
	private List<String[]> parseLeafletRows(String details) {
		List<String[]> rows = new ArrayList<>();
		if (details == null || details.trim().isEmpty()) return rows;
		String normalized = details.replace("\r\n", "\n").replace('\r', '\n').replace("~", "\n");
		for (String raw : normalized.split("\n")) {
			String entry = raw == null ? "" : raw.trim();
			if (entry.isEmpty()) continue;

			String[] cells = entry.split("\\|", 2);
			if (cells.length != 2) cells = entry.split("\\s+[—–−-]\\s+", 2);
			if (cells.length != 2) cells = entry.split("\\s*[:=]\\s*", 2);
			String label = cells[0].trim().replaceFirst("(?i)^\\(?([ivxlcdm]+|\\d+)\\)?[.)]?\\s+", "");
			String value = cells.length == 2 ? cells[1].trim() : "";
			rows.add(new String[] {toRomanNumber(rows.size() + 1), label, value});
		}
		return rows;
	}

	private String toRomanNumber(int number) {
		int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
		String[] numerals = {"m", "cm", "d", "cd", "c", "xc", "l", "xl", "x", "ix", "v", "iv", "i"};
		StringBuilder roman = new StringBuilder();
		for (int i = 0; i < values.length; i++) {
			while (number >= values[i]) {
				roman.append(numerals[i]);
				number -= values[i];
			}
		}
		return roman.toString();
	}
}
