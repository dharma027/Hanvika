package com.hanvika.web.services;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hanvika.hibernate.managers.CentralDBCompanyDetailsManager;
import com.hanvika.hibernate.managers.CentralDB_ProductMasterManagers;
import com.hanvika.hibernate.managers.ProductMasterManager;
import com.hanvika.hibernate.managers.UserInfoManager;
import com.hanvika.hibernate.managers.UserTypeMasterManager;
import com.hanvika.hibernate.models.CentralDBCompanyDetails;
import com.hanvika.hibernate.models.CentralDB_ProductMaster;
import com.hanvika.hibernate.models.ProductMaster;
import com.hanvika.hibernate.models.UserInfo;
import com.hanvika.hibernate.models.UserTypeMaster;
import com.hanvika.security.Digester;

@Service
public class MasterManagementService {

	private static final Log LOG = LogFactory.getLog(MasterManagementService.class);

	@Autowired
	private SessionFactory sessionFactory;

	@Autowired
	private CentralDB_ProductMasterManagers centralProductManager;

	@Autowired
	private ProductMasterManager plantProductManager;

	@Autowired
	private CentralDBCompanyDetailsManager companyManager;

	@Autowired
	private UserInfoManager userInfoManager;

	@Autowired
	private UserTypeMasterManager userTypeManager;

	// =========================================================================
	// 1. CENTRAL DB PRODUCT MASTER
	// =========================================================================

	@Transactional(readOnly = true)
	public Map<String, Object> listCentralProducts(int page, int size, String search, String status, String sortBy, String sortOrder) {
		Map<String, Object> result = new LinkedHashMap<>();
		try {
			if (page < 1) page = 1;
			size = Math.max(1, Math.min(size, 100));
			Session session = sessionFactory.getCurrentSession();
			StringBuilder where = new StringBuilder(" WHERE 1=1 ");
			Map<String, Object> params = new HashMap<>();

			if (status != null && !status.trim().isEmpty() && !"all".equalsIgnoreCase(status)) {
				boolean activeBool = "1".equals(status) || "true".equalsIgnoreCase(status) || "active".equalsIgnoreCase(status);
				where.append(" AND p.active = :status ");
				params.put("status", activeBool);
			}

			if (search != null && !search.trim().isEmpty()) {
				where.append(" AND (lower(p.productName) LIKE :srch OR lower(p.productCode) LIKE :srch OR lower(p.companyName) LIKE :srch OR lower(p.productTechnicalName) LIKE :srch) ");
				params.put("srch", "%" + search.trim().toLowerCase() + "%");
			}

			String countHql = "SELECT count(p.id) FROM CentralDB_ProductMaster p " + where.toString();
			Query countQ = session.createQuery(countHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				countQ.setParameter(e.getKey(), e.getValue());
			}
			long totalRecords = ((Number) countQ.uniqueResult()).longValue();

			String validSort = "p.id";
			if ("productName".equalsIgnoreCase(sortBy)) validSort = "p.productName";
			else if ("productCode".equalsIgnoreCase(sortBy)) validSort = "p.productCode";
			else if ("companyName".equalsIgnoreCase(sortBy)) validSort = "p.companyName";
			else if ("packSize".equalsIgnoreCase(sortBy)) validSort = "p.packSize";
			else if ("mrp".equalsIgnoreCase(sortBy)) validSort = "p.mrp";
			else if ("active".equalsIgnoreCase(sortBy)) validSort = "p.active";

			String order = "desc".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
			String dataHql = "FROM CentralDB_ProductMaster p " + where.toString() + " ORDER BY " + validSort + " " + order;
			Query dataQ = session.createQuery(dataHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				dataQ.setParameter(e.getKey(), e.getValue());
			}

			int offset = Math.max(0, (page - 1) * size);
			dataQ.setFirstResult(offset);
			dataQ.setMaxResults(size);

			@SuppressWarnings("unchecked")
			List<CentralDB_ProductMaster> list = dataQ.list();

			result.put("list", list);
			result.put("totalRecords", totalRecords);
			result.put("currentPage", page);
			result.put("pageSize", size);
			result.put("totalPages", (int) Math.ceil((double) totalRecords / size));
		} catch (Exception e) {
			LOG.error("Error in listCentralProducts: " + e.getMessage(), e);
			result.put("list", new ArrayList<>());
			result.put("totalRecords", 0);
		}
		return result;
	}

	@Transactional(readOnly = true)
	public CentralDB_ProductMaster getCentralProductById(Long id) {
		return centralProductManager.get(id);
	}

	@Transactional
	public Map<String, Object> saveCentralProduct(CentralDB_ProductMaster product) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			if (product.getProductName() == null || product.getProductName().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Product Name is required");
				return resp;
			}
			if (product.getProductCode() == null || product.getProductCode().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Product Code is required");
				return resp;
			}

			Session session = sessionFactory.getCurrentSession();
			if (product.getId() == null) {
				Number total = (Number) session.createQuery("select count(p.id) from CentralDB_ProductMaster p").uniqueResult();
				if (total != null && total.longValue() >= 1000) {
					resp.put("success", false);
					resp.put("message", "Product master is limited to 1,000 products.");
					return resp;
				}
				product.setQrUid(java.util.UUID.randomUUID().toString());
			}
			// Duplicate check: productCode must be unique for active records
			String dupSql = "SELECT count(id) FROM CENTRAL_DB_PRODUCT_MASTER WHERE PRODUCT_CODE = :code "
					+ (product.getId() != null ? " AND ID != " + product.getId() : "");
			Number dupCount = (Number) session.createSQLQuery(dupSql).setParameter("code", product.getProductCode().trim()).uniqueResult();
			if (dupCount != null && dupCount.longValue() > 0) {
				resp.put("success", false);
				resp.put("message", "A Central Product with code '" + product.getProductCode() + "' already exists.");
				return resp;
			}

			Timestamp now = new Timestamp(System.currentTimeMillis());
			if (product.getId() == null) {
				product.setCreatedOn(now);
				if (product.getActive() == null) product.setActive(true);
				product.setStatus(product.getActive() ? "Active" : "Inactive");
				centralProductManager.saveOrUpdate(product);
			} else {
				CentralDB_ProductMaster existing = centralProductManager.get(product.getId());
				if (existing == null) {
					resp.put("success", false);
					resp.put("message", "Product record not found");
					return resp;
				}
				copyEditableProductFields(product, existing);
				// UID and the QR target are permanent once assigned. Ignore any client-supplied UID.
				if (existing.getQrUid() == null || existing.getQrUid().trim().isEmpty()) {
					existing.setQrUid(java.util.UUID.randomUUID().toString());
				}
				product.setQrUid(existing.getQrUid());
				existing.setModifiedOn(now);
				if (product.getActive() != null) {
					existing.setActive(product.getActive());
					existing.setStatus(product.getActive() ? "Active" : "Inactive");
				}
				centralProductManager.saveOrUpdate(existing);
			}
			resp.put("success", true);
			resp.put("status", "SUCCESS");
			resp.put("message", "Hanvika product saved successfully");
			resp.put("uid", product.getQrUid());
		} catch (Exception e) {
			LOG.error("Error saving central product", e);
			resp.put("success", false);
			resp.put("message", "Failed to save product: " + e.getMessage());
		}
		return resp;
	}

	/** Imports rows by product code: matching rows are edited in place; new codes consume capacity. */
	@Transactional
	public Map<String, Object> importCentralProducts(List<CentralDB_ProductMaster> imported) {
		Map<String, Object> result = new LinkedHashMap<>();
		if (imported == null || imported.isEmpty()) {
			result.put("success", false);
			result.put("message", "The Excel sheet has no product rows.");
			return result;
		}
		try {
			Session session = sessionFactory.getCurrentSession();
			@SuppressWarnings("unchecked")
			List<CentralDB_ProductMaster> existingRows = session.createQuery("from CentralDB_ProductMaster").list();
			Map<String, CentralDB_ProductMaster> byCode = new HashMap<>();
			for (CentralDB_ProductMaster p : existingRows) {
				if (p.getProductCode() != null) byCode.put(p.getProductCode().trim().toLowerCase(java.util.Locale.ROOT), p);
			}
			java.util.Set<String> seenCodes = new java.util.HashSet<>();
			int newCount = 0;
			for (int i = 0; i < imported.size(); i++) {
				CentralDB_ProductMaster row = imported.get(i);
				String code = row.getProductCode() == null ? "" : row.getProductCode().trim();
				if (row.getProductName() == null || row.getProductName().trim().isEmpty() || code.isEmpty()) {
					result.put("success", false);
					result.put("message", "Excel row " + (i + 2) + " must include Product Name and Product Code.");
					return result;
				}
				String[] requiredFields = { row.getProductCategory(), row.getGazetteNotification(), row.getLicNumber(),
						row.getCompositionDetails(), row.getSpecificationDetails(), row.getCropName(), row.getDosage(),
						row.getRegistratonNumber(), row.getCautionarySymbol() };
				for (String field : requiredFields) {
					if (field == null || field.trim().isEmpty()) {
						result.put("success", false);
						result.put("message", "Excel row " + (i + 2) + " is missing a required Product Master field (category, gazette, licence, composition, specifications, crop, dosage, registration, or cautionary symbol).");
						return result;
					}
				}
				String normalized = code.toLowerCase(java.util.Locale.ROOT);
				if (!seenCodes.add(normalized)) {
					result.put("success", false);
					result.put("message", "Duplicate Product Code in Excel: " + code);
					return result;
				}
				if (!byCode.containsKey(normalized)) newCount++;
			}
			if (existingRows.size() + newCount > 1000) {
				result.put("success", false);
				result.put("message", "Import stopped: only " + Math.max(0, 1000 - existingRows.size()) + " more product(s) can be added. Existing product codes can still be updated.");
				return result;
			}

			int inserted = 0, updated = 0;
			Timestamp now = new Timestamp(System.currentTimeMillis());
			for (CentralDB_ProductMaster row : imported) {
				String normalized = row.getProductCode().trim().toLowerCase(java.util.Locale.ROOT);
				CentralDB_ProductMaster existing = byCode.get(normalized);
				if (existing == null) {
					row.setProductCode(row.getProductCode().trim());
					row.setQrUid(java.util.UUID.randomUUID().toString());
					row.setCreatedOn(now);
					if (row.getActive() == null) row.setActive(true);
					row.setStatus(Boolean.TRUE.equals(row.getActive()) ? "Active" : "Inactive");
					session.save(row);
					inserted++;
				} else {
					copyEditableProductFields(row, existing);
					existing.setModifiedOn(now);
					session.update(existing);
					updated++;
				}
			}
			result.put("success", true);
			result.put("inserted", inserted);
			result.put("updated", updated);
			result.put("total", imported.size());
			result.put("message", "Excel import completed: " + inserted + " inserted, " + updated + " updated.");
		} catch (Exception e) {
			LOG.error("Error importing central products", e);
			result.put("success", false);
			result.put("message", "Excel import failed. No rows were imported: " + e.getMessage());
			org.springframework.transaction.interceptor.TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
		}
		return result;
	}

	private void copyEditableProductFields(CentralDB_ProductMaster from, CentralDB_ProductMaster to) {
		to.setProductName(from.getProductName());
		to.setProductCode(from.getProductCode());
		to.setProductTechnicalName(from.getProductTechnicalName());
		to.setProductCategory(from.getProductCategory());
		to.setGazetteNotification(from.getGazetteNotification());
		to.setCompositionDetails(from.getCompositionDetails());
		to.setSpecificationDetails(from.getSpecificationDetails());
		to.setCropName(from.getCropName());
		to.setDosage(from.getDosage());
		to.setCompanyId(from.getCompanyId()); to.setCompanyName(from.getCompanyName());
		to.setPlantId(from.getPlantId()); to.setPlantName(from.getPlantName());
		to.setLineId(from.getLineId()); to.setLineName(from.getLineName());
		to.setPackSize(from.getPackSize()); to.setPackUnit(from.getPackUnit());
		to.setMrp(from.getMrp()); to.setUnitPriceInGrmMl(from.getUnitPriceInGrmMl());
		to.setManufacturerName(from.getManufacturerName()); to.setManufactureFor(from.getManufactureFor());
		to.setMarketedBy(from.getMarketedBy()); to.setAntidoteStatement(from.getAntidoteStatement());
		to.setCautionarySymbol(from.getCautionarySymbol()); to.setCustomerCareDetails(from.getCustomerCareDetails());
		to.setRegistratonNumber(from.getRegistratonNumber()); to.setLicNumber(from.getLicNumber());
		if (from.getLeafLetPAth() != null && !from.getLeafLetPAth().trim().isEmpty()) to.setLeafLetPAth(from.getLeafLetPAth());
		if (from.getProductImagePath() != null && !from.getProductImagePath().trim().isEmpty()) to.setProductImagePath(from.getProductImagePath());
		if (from.getActive() != null) { to.setActive(from.getActive()); to.setStatus(from.getActive() ? "Active" : "Inactive"); }
	}

	@Transactional(readOnly = true)
	public CentralDB_ProductMaster findProductByQrUid(String uid) {
		@SuppressWarnings("unchecked")
		List<CentralDB_ProductMaster> found = sessionFactory.getCurrentSession()
				.createQuery("from CentralDB_ProductMaster p where p.qrUid = :uid")
				.setParameter("uid", uid).setMaxResults(1).list();
		return found.isEmpty() ? null : found.get(0);
	}

	@Transactional
	public Map<String, Object> toggleCentralProductStatus(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			CentralDB_ProductMaster p = centralProductManager.get(id);
			if (p == null) {
				resp.put("success", false);
				resp.put("message", "Product record not found");
				return resp;
			}
			boolean newStatus = (p.getActive() == null || !p.getActive());
			p.setActive(newStatus);
			p.setStatus(newStatus ? "Active" : "Inactive");
			p.setModifiedOn(new Timestamp(System.currentTimeMillis()));
			centralProductManager.saveOrUpdate(p);
			resp.put("success", true);
			resp.put("active", newStatus);
			resp.put("message", "Product status updated to " + (newStatus ? "Active" : "Inactive"));
		} catch (Exception e) {
			LOG.error("Error toggling product status", e);
			resp.put("success", false);
			resp.put("message", "Error toggling status: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> deleteCentralProduct(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			CentralDB_ProductMaster p = centralProductManager.get(id);
			if (p == null) {
				resp.put("success", false);
				resp.put("message", "Product record not found");
				return resp;
			}
			// DELETE SAFETY: Check if product code is referenced in production or batches
			Session session = sessionFactory.getCurrentSession();
			String checkUsageSql = "SELECT count(*) FROM CENTRAL_DB_PRIMARY_PRODUCTION_DATA WHERE PRODUCT_NAME = :pname";
			Number count = (Number) session.createSQLQuery(checkUsageSql).setParameter("pname", p.getProductName()).uniqueResult();

			if (count != null && count.longValue() > 0) {
				// Deactivate safely instead of physical deletion
				p.setActive(false);
				p.setStatus("Inactive");
				p.setModifiedOn(new Timestamp(System.currentTimeMillis()));
				centralProductManager.saveOrUpdate(p);
				resp.put("success", true);
				resp.put("message", "Product has associated historical production data. It has been safely deactivated instead of deleted.");
				return resp;
			}

			// Safe to soft-deactivate
			p.setActive(false);
			p.setStatus("Inactive");
			p.setModifiedOn(new Timestamp(System.currentTimeMillis()));
			centralProductManager.saveOrUpdate(p);
			resp.put("success", true);
			resp.put("message", "Product record successfully deactivated.");
		} catch (Exception e) {
			LOG.error("Error deleting product", e);
			resp.put("success", false);
			resp.put("message", "Error deleting product: " + e.getMessage());
		}
		return resp;
	}

	// =========================================================================
	// 2. PLANT PRODUCT MASTER
	// =========================================================================

	@Transactional(readOnly = true)
	public Map<String, Object> listPlantProducts(int page, int size, String search, String status, String sortBy, String sortOrder) {
		Map<String, Object> result = new LinkedHashMap<>();
		try {
			Session session = sessionFactory.getCurrentSession();
			StringBuilder where = new StringBuilder(" WHERE 1=1 ");
			Map<String, Object> params = new HashMap<>();

			if (status != null && !status.trim().isEmpty() && !"all".equalsIgnoreCase(status)) {
				boolean activeBool = "1".equals(status) || "true".equalsIgnoreCase(status) || "active".equalsIgnoreCase(status);
				where.append(" AND p.active = :status ");
				params.put("status", activeBool);
			}

			if (search != null && !search.trim().isEmpty()) {
				where.append(" AND (lower(p.productName) LIKE :srch OR lower(p.productCode) LIKE :srch OR lower(p.plantName) LIKE :srch OR lower(p.lineName) LIKE :srch) ");
				params.put("srch", "%" + search.trim().toLowerCase() + "%");
			}

			String countHql = "SELECT count(p.id) FROM ProductMaster p " + where.toString();
			Query countQ = session.createQuery(countHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				countQ.setParameter(e.getKey(), e.getValue());
			}
			long totalRecords = ((Number) countQ.uniqueResult()).longValue();

			String validSort = "p.id";
			if ("productName".equalsIgnoreCase(sortBy)) validSort = "p.productName";
			else if ("productCode".equalsIgnoreCase(sortBy)) validSort = "p.productCode";
			else if ("plantName".equalsIgnoreCase(sortBy)) validSort = "p.plantName";
			else if ("lineName".equalsIgnoreCase(sortBy)) validSort = "p.lineName";
			else if ("packSize".equalsIgnoreCase(sortBy)) validSort = "p.packSize";
			else if ("active".equalsIgnoreCase(sortBy)) validSort = "p.active";

			String order = "desc".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
			String dataHql = "FROM ProductMaster p " + where.toString() + " ORDER BY " + validSort + " " + order;
			Query dataQ = session.createQuery(dataHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				dataQ.setParameter(e.getKey(), e.getValue());
			}

			int offset = Math.max(0, (page - 1) * size);
			dataQ.setFirstResult(offset);
			dataQ.setMaxResults(size);

			@SuppressWarnings("unchecked")
			List<ProductMaster> list = dataQ.list();

			result.put("list", list);
			result.put("totalRecords", totalRecords);
			result.put("currentPage", page);
			result.put("pageSize", size);
			result.put("totalPages", (int) Math.ceil((double) totalRecords / size));
		} catch (Exception e) {
			LOG.error("Error in listPlantProducts: " + e.getMessage(), e);
			result.put("list", new ArrayList<>());
			result.put("totalRecords", 0);
		}
		return result;
	}

	@Transactional(readOnly = true)
	public ProductMaster getPlantProductById(Long id) {
		return plantProductManager.get(id);
	}

	@Transactional
	public Map<String, Object> savePlantProduct(ProductMaster product) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			if (product.getProductName() == null || product.getProductName().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Product Name is required");
				return resp;
			}
			if (product.getProductCode() == null || product.getProductCode().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Product Code is required");
				return resp;
			}
			Session session = sessionFactory.getCurrentSession();
			String dupSql = "SELECT count(id) FROM product_master WHERE PRODUCT_CODE = :code "
					+ (product.getPlantId() != null ? " AND PLANT_ID = '" + product.getPlantId() + "'" : "")
					+ (product.getId() != null ? " AND ID != " + product.getId() : "");
			Number dupCount = (Number) session.createSQLQuery(dupSql).setParameter("code", product.getProductCode().trim()).uniqueResult();
			if (dupCount != null && dupCount.longValue() > 0) {
				resp.put("success", false);
				resp.put("message", "A Plant Product with code '" + product.getProductCode() + "' already exists for this plant.");
				return resp;
			}

			Timestamp now = new Timestamp(System.currentTimeMillis());
			if (product.getId() == null) {
				product.setCreatedOn(now);
				if (product.getActive() == null) product.setActive(true);
				product.setStatus(product.getActive() ? "Active" : "Inactive");
				plantProductManager.saveOrUpdate(product);
			} else {
				ProductMaster existing = plantProductManager.get(product.getId());
				if (existing == null) {
					resp.put("success", false);
					resp.put("message", "Plant product record not found");
					return resp;
				}
				existing.setProductName(product.getProductName());
				existing.setProductCode(product.getProductCode());
				existing.setProductTechnicalName(product.getProductTechnicalName());
				existing.setCompanyId(product.getCompanyId());
				existing.setCompanyName(product.getCompanyName());
				existing.setPlantId(product.getPlantId());
				existing.setPlantName(product.getPlantName());
				existing.setLineId(product.getLineId());
				existing.setLineName(product.getLineName());
				existing.setPackSize(product.getPackSize());
				existing.setPackUnit(product.getPackUnit());
				existing.setMrp(product.getMrp());
				existing.setUnitPrice(product.getUnitPrice());
				existing.setProductType(product.getProductType());
				existing.setProductDescription(product.getProductDescription());
				existing.setModifiedOn(now);
				if (product.getActive() != null) {
					existing.setActive(product.getActive());
					existing.setStatus(product.getActive() ? "Active" : "Inactive");
				}
				plantProductManager.saveOrUpdate(existing);
			}
			resp.put("success", true);
			resp.put("status", "SUCCESS");
			resp.put("message", "Plant Product saved successfully");
		} catch (Exception e) {
			LOG.error("Error saving plant product", e);
			resp.put("success", false);
			resp.put("message", "Failed to save plant product: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> togglePlantProductStatus(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			ProductMaster p = plantProductManager.get(id);
			if (p == null) {
				resp.put("success", false);
				resp.put("message", "Plant product record not found");
				return resp;
			}
			boolean newStatus = (p.getActive() == null || !p.getActive());
			p.setActive(newStatus);
			p.setStatus(newStatus ? "Active" : "Inactive");
			p.setModifiedOn(new Timestamp(System.currentTimeMillis()));
			plantProductManager.saveOrUpdate(p);
			resp.put("success", true);
			resp.put("active", newStatus);
			resp.put("message", "Plant product status updated to " + (newStatus ? "Active" : "Inactive"));
		} catch (Exception e) {
			LOG.error("Error toggling plant product status", e);
			resp.put("success", false);
			resp.put("message", "Error toggling status: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> deletePlantProduct(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			ProductMaster p = plantProductManager.get(id);
			if (p == null) {
				resp.put("success", false);
				resp.put("message", "Plant product record not found");
				return resp;
			}
			p.setActive(false);
			p.setStatus("Inactive");
			p.setModifiedOn(new Timestamp(System.currentTimeMillis()));
			plantProductManager.saveOrUpdate(p);
			resp.put("success", true);
			resp.put("message", "Plant Product record successfully deactivated.");
		} catch (Exception e) {
			LOG.error("Error deleting plant product", e);
			resp.put("success", false);
			resp.put("message", "Error: " + e.getMessage());
		}
		return resp;
	}

	// =========================================================================
	// 3. COMPANY MASTER
	// =========================================================================

	@Transactional(readOnly = true)
	public Map<String, Object> listCompanies(int page, int size, String search, String status, String sortBy, String sortOrder) {
		Map<String, Object> result = new LinkedHashMap<>();
		try {
			Session session = sessionFactory.getCurrentSession();
			StringBuilder where = new StringBuilder(" WHERE 1=1 ");
			Map<String, Object> params = new HashMap<>();

			if (status != null && !status.trim().isEmpty() && !"all".equalsIgnoreCase(status)) {
				boolean activeBool = "1".equals(status) || "true".equalsIgnoreCase(status) || "active".equalsIgnoreCase(status);
				where.append(" AND c.active = :status ");
				params.put("status", activeBool);
			}

			if (search != null && !search.trim().isEmpty()) {
				where.append(" AND (lower(c.companyName) LIKE :srch OR lower(c.companyId) LIKE :srch OR lower(c.plantName) LIKE :srch OR lower(c.lineName) LIKE :srch) ");
				params.put("srch", "%" + search.trim().toLowerCase() + "%");
			}

			String countHql = "SELECT count(c.id) FROM CentralDBCompanyDetails c " + where.toString();
			Query countQ = session.createQuery(countHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				countQ.setParameter(e.getKey(), e.getValue());
			}
			long totalRecords = ((Number) countQ.uniqueResult()).longValue();

			String validSort = "c.id";
			if ("companyName".equalsIgnoreCase(sortBy)) validSort = "c.companyName";
			else if ("companyId".equalsIgnoreCase(sortBy)) validSort = "c.companyId";
			else if ("plantName".equalsIgnoreCase(sortBy)) validSort = "c.plantName";
			else if ("lineName".equalsIgnoreCase(sortBy)) validSort = "c.lineName";
			else if ("active".equalsIgnoreCase(sortBy)) validSort = "c.active";

			String order = "desc".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
			String dataHql = "FROM CentralDBCompanyDetails c " + where.toString() + " ORDER BY " + validSort + " " + order;
			Query dataQ = session.createQuery(dataHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				dataQ.setParameter(e.getKey(), e.getValue());
			}

			int offset = Math.max(0, (page - 1) * size);
			dataQ.setFirstResult(offset);
			dataQ.setMaxResults(size);

			@SuppressWarnings("unchecked")
			List<CentralDBCompanyDetails> list = dataQ.list();

			result.put("list", list);
			result.put("totalRecords", totalRecords);
			result.put("currentPage", page);
			result.put("pageSize", size);
			result.put("totalPages", (int) Math.ceil((double) totalRecords / size));
		} catch (Exception e) {
			LOG.error("Error in listCompanies: " + e.getMessage(), e);
			result.put("list", new ArrayList<>());
			result.put("totalRecords", 0);
		}
		return result;
	}

	@Transactional(readOnly = true)
	public CentralDBCompanyDetails getCompanyById(Long id) {
		return companyManager.get(id);
	}

	@Transactional
	public Map<String, Object> saveCompany(CentralDBCompanyDetails company) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			if (company.getCompanyName() == null || company.getCompanyName().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Company Name is required");
				return resp;
			}
			if (company.getCompanyId() == null || company.getCompanyId().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Company Code/ID is required");
				return resp;
			}
			if (company.getPlantId() == null || company.getPlantId().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Plant ID is required");
				return resp;
			}
			if (company.getLineId() == null || company.getLineId().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Line ID is required");
				return resp;
			}

			Session session = sessionFactory.getCurrentSession();
			String dupSql = "SELECT count(id) FROM central_db_company_details WHERE COMPANY_ID = :cid AND PLANT_ID = :pid AND LINE_ID = :lid "
					+ (company.getId() != null ? " AND ID != " + company.getId() : "");
			Number dupCount = (Number) session.createSQLQuery(dupSql)
					.setParameter("cid", company.getCompanyId().trim())
					.setParameter("pid", company.getPlantId().trim())
					.setParameter("lid", company.getLineId().trim())
					.uniqueResult();

			if (dupCount != null && dupCount.longValue() > 0) {
				resp.put("success", false);
				resp.put("message", "A record with Company ID '" + company.getCompanyId() + "', Plant '" + company.getPlantId() + "', Line '" + company.getLineId() + "' already exists.");
				return resp;
			}

			Timestamp now = new Timestamp(System.currentTimeMillis());
			if (company.getId() == null) {
				company.setCreatedon(now);
				if (company.getActive() == null) company.setActive(true);
				if (company.getSecureKey() == null || company.getSecureKey().trim().isEmpty()) {
					company.setSecureKey(company.getCompanyId() + "_" + company.getPlantId() + "_" + company.getLineId());
				}
				company.setStatus(company.getActive() ? "Active" : "Inactive");
				companyManager.saveOrUpdate(company);
			} else {
				CentralDBCompanyDetails existing = companyManager.get(company.getId());
				if (existing == null) {
					resp.put("success", false);
					resp.put("message", "Company record not found");
					return resp;
				}
				existing.setCompanyName(company.getCompanyName());
				existing.setCompanyId(company.getCompanyId());
				existing.setPlantName(company.getPlantName());
				existing.setPlantId(company.getPlantId());
				existing.setLineName(company.getLineName());
				existing.setLineId(company.getLineId());
				if (company.getSecureKey() != null && !company.getSecureKey().trim().isEmpty()) {
					existing.setSecureKey(company.getSecureKey().trim());
				}
				existing.setModifiedOn(now);
				if (company.getActive() != null) {
					existing.setActive(company.getActive());
					existing.setStatus(company.getActive() ? "Active" : "Inactive");
				}
				companyManager.saveOrUpdate(existing);
			}
			resp.put("success", true);
			resp.put("message", "Company details saved successfully");
		} catch (Exception e) {
			LOG.error("Error saving company", e);
			resp.put("success", false);
			resp.put("message", "Failed to save company: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> toggleCompanyStatus(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			CentralDBCompanyDetails c = companyManager.get(id);
			if (c == null) {
				resp.put("success", false);
				resp.put("message", "Company record not found");
				return resp;
			}
			boolean newStatus = (c.getActive() == null || !c.getActive());
			c.setActive(newStatus);
			c.setStatus(newStatus ? "Active" : "Inactive");
			c.setModifiedOn(new Timestamp(System.currentTimeMillis()));
			companyManager.saveOrUpdate(c);
			resp.put("success", true);
			resp.put("active", newStatus);
			resp.put("message", "Company status updated to " + (newStatus ? "Active" : "Inactive"));
		} catch (Exception e) {
			LOG.error("Error toggling company status", e);
			resp.put("success", false);
			resp.put("message", "Error: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> deleteCompany(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			CentralDBCompanyDetails c = companyManager.get(id);
			if (c == null) {
				resp.put("success", false);
				resp.put("message", "Company record not found");
				return resp;
			}
			// Soft-deactivate for delete safety
			c.setActive(false);
			c.setStatus("Inactive");
			c.setModifiedOn(new Timestamp(System.currentTimeMillis()));
			companyManager.saveOrUpdate(c);
			resp.put("success", true);
			resp.put("message", "Company record successfully deactivated.");
		} catch (Exception e) {
			LOG.error("Error deleting company", e);
			resp.put("success", false);
			resp.put("message", "Error: " + e.getMessage());
		}
		return resp;
	}

	// =========================================================================
	// 4. USER MASTER
	// =========================================================================

	@Transactional(readOnly = true)
	public Map<String, Object> listUsers(int page, int size, String search, String status, String sortBy, String sortOrder) {
		Map<String, Object> result = new LinkedHashMap<>();
		try {
			Session session = sessionFactory.getCurrentSession();
			StringBuilder where = new StringBuilder(" WHERE 1=1 ");
			Map<String, Object> params = new HashMap<>();

			if (status != null && !status.trim().isEmpty() && !"all".equalsIgnoreCase(status)) {
				boolean activeBool = "1".equals(status) || "true".equalsIgnoreCase(status) || "active".equalsIgnoreCase(status);
				where.append(" AND u.active = :status ");
				params.put("status", activeBool);
			}

			if (search != null && !search.trim().isEmpty()) {
				where.append(" AND (lower(u.name) LIKE :srch OR lower(u.empId) LIKE :srch OR lower(u.emailId) LIKE :srch OR u.mobileNo LIKE :srch) ");
				params.put("srch", "%" + search.trim().toLowerCase() + "%");
			}

			String countHql = "SELECT count(u.id) FROM UserInfo u " + where.toString();
			Query countQ = session.createQuery(countHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				countQ.setParameter(e.getKey(), e.getValue());
			}
			long totalRecords = ((Number) countQ.uniqueResult()).longValue();

			String validSort = "u.id";
			if ("name".equalsIgnoreCase(sortBy)) validSort = "u.name";
			else if ("empId".equalsIgnoreCase(sortBy)) validSort = "u.empId";
			else if ("emailId".equalsIgnoreCase(sortBy)) validSort = "u.emailId";
			else if ("active".equalsIgnoreCase(sortBy)) validSort = "u.active";

			String order = "desc".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
			String dataHql = "FROM UserInfo u " + where.toString() + " ORDER BY " + validSort + " " + order;
			Query dataQ = session.createQuery(dataHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				dataQ.setParameter(e.getKey(), e.getValue());
			}

			int offset = Math.max(0, (page - 1) * size);
			dataQ.setFirstResult(offset);
			dataQ.setMaxResults(size);

			@SuppressWarnings("unchecked")
			List<UserInfo> list = dataQ.list();

			// Strip password before returning in list
			List<Map<String, Object>> safeList = new ArrayList<>();
			for (UserInfo u : list) {
				Map<String, Object> map = new LinkedHashMap<>();
				map.put("id", u.getId());
				map.put("name", u.getName());
				map.put("empId", u.getEmpId());
				map.put("emailId", u.getEmailId());
				map.put("mobileNo", u.getMobileNo());
				map.put("active", u.getActive());
				map.put("createdOn", u.getCreatedOn());
				if (u.getUserType() != null) {
					map.put("roleId", u.getUserType().getId());
					map.put("roleName", u.getUserType().getName());
				}
				safeList.add(map);
			}

			result.put("list", safeList);
			result.put("totalRecords", totalRecords);
			result.put("currentPage", page);
			result.put("pageSize", size);
			result.put("totalPages", (int) Math.ceil((double) totalRecords / size));
		} catch (Exception e) {
			LOG.error("Error in listUsers: " + e.getMessage(), e);
			result.put("list", new ArrayList<>());
			result.put("totalRecords", 0);
		}
		return result;
	}

	@Transactional(readOnly = true)
	public Map<String, Object> getUserById(Long id) {
		UserInfo u = userInfoManager.get(id);
		if (u == null) return null;
		Map<String, Object> map = new LinkedHashMap<>();
		map.put("id", u.getId());
		map.put("name", u.getName());
		map.put("empId", u.getEmpId());
		map.put("emailId", u.getEmailId());
		map.put("mobileNo", u.getMobileNo());
		map.put("active", u.getActive());
		if (u.getUserType() != null) {
			map.put("roleId", u.getUserType().getId());
			map.put("roleName", u.getUserType().getName());
		}
		return map;
	}

	@Transactional
	public Map<String, Object> saveUser(Map<String, Object> payload) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			Long id = payload.get("id") != null && !payload.get("id").toString().isEmpty()
					? Long.parseLong(payload.get("id").toString()) : null;
			String name = payload.get("name") != null ? payload.get("name").toString().trim() : null;
			String empId = payload.get("empId") != null ? payload.get("empId").toString().trim() : null;
			String emailId = payload.get("emailId") != null ? payload.get("emailId").toString().trim() : null;
			String mobileNo = payload.get("mobileNo") != null ? payload.get("mobileNo").toString().trim() : null;
			String rawPassword = payload.get("password") != null ? payload.get("password").toString().trim() : null;
			Long roleId = payload.get("roleId") != null ? Long.parseLong(payload.get("roleId").toString()) : null;

			if (name == null || name.isEmpty()) {
				resp.put("success", false);
				resp.put("message", "User Name is required");
				return resp;
			}
			if (empId == null || empId.isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Employee ID / Username is required");
				return resp;
			}

			Session session = sessionFactory.getCurrentSession();
			// Duplicate check for empId
			String dupSql = "SELECT count(id) FROM user_master WHERE EMP_ID = :eid " + (id != null ? " AND ID != " + id : "");
			Number dupCount = (Number) session.createSQLQuery(dupSql).setParameter("eid", empId).uniqueResult();
			if (dupCount != null && dupCount.longValue() > 0) {
				resp.put("success", false);
				resp.put("message", "A user with Employee ID '" + empId + "' already exists.");
				return resp;
			}

			UserTypeMaster role = null;
			if (roleId != null) {
				role = userTypeManager.get(roleId);
			}

			Timestamp now = new Timestamp(System.currentTimeMillis());
			if (id == null) {
				if (rawPassword == null || rawPassword.isEmpty()) {
					resp.put("success", false);
					resp.put("message", "Password is required for new user");
					return resp;
				}
				UserInfo newUser = new UserInfo();
				newUser.setName(name);
				newUser.setEmpId(empId);
				newUser.setEmailId(emailId);
				newUser.setMobileNo(mobileNo);
				newUser.setPassword(Digester.digest(rawPassword));
				newUser.setUserType(role);
				newUser.setActive(true);
				newUser.setCreatedOn(now);
				userInfoManager.saveOrUpdate(newUser);
			} else {
				UserInfo existing = userInfoManager.get(id);
				if (existing == null) {
					resp.put("success", false);
					resp.put("message", "User not found");
					return resp;
				}
				existing.setName(name);
				existing.setEmpId(empId);
				existing.setEmailId(emailId);
				existing.setMobileNo(mobileNo);
				existing.setUserType(role);
				if (rawPassword != null && !rawPassword.isEmpty()) {
					existing.setPassword(Digester.digest(rawPassword));
				}
				userInfoManager.saveOrUpdate(existing);
			}
			resp.put("success", true);
			resp.put("message", "User record saved successfully");
		} catch (Exception e) {
			LOG.error("Error saving user", e);
			resp.put("success", false);
			resp.put("message", "Failed to save user: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> resetPassword(Long userId, String newPassword) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			if (newPassword == null || newPassword.trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "New password cannot be empty");
				return resp;
			}
			UserInfo u = userInfoManager.get(userId);
			if (u == null) {
				resp.put("success", false);
				resp.put("message", "User not found");
				return resp;
			}
			u.setPassword(Digester.digest(newPassword.trim()));
			userInfoManager.saveOrUpdate(u);
			resp.put("success", true);
			resp.put("message", "Password for user '" + u.getName() + "' reset successfully");
		} catch (Exception e) {
			LOG.error("Error resetting password", e);
			resp.put("success", false);
			resp.put("message", "Failed to reset password: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> toggleUserStatus(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			UserInfo u = userInfoManager.get(id);
			if (u == null) {
				resp.put("success", false);
				resp.put("message", "User record not found");
				return resp;
			}
			boolean newStatus = (u.getActive() == null || !u.getActive());
			u.setActive(newStatus);
			userInfoManager.saveOrUpdate(u);
			resp.put("success", true);
			resp.put("active", newStatus);
			resp.put("message", "User status updated to " + (newStatus ? "Active" : "Inactive"));
		} catch (Exception e) {
			LOG.error("Error toggling user status", e);
			resp.put("success", false);
			resp.put("message", "Error: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> deleteUser(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			UserInfo u = userInfoManager.get(id);
			if (u == null) {
				resp.put("success", false);
				resp.put("message", "User record not found");
				return resp;
			}
			u.setActive(false);
			userInfoManager.saveOrUpdate(u);
			resp.put("success", true);
			resp.put("message", "User deactivated successfully.");
		} catch (Exception e) {
			LOG.error("Error deleting user", e);
			resp.put("success", false);
			resp.put("message", "Error: " + e.getMessage());
		}
		return resp;
	}

	// =========================================================================
	// 5. ROLE MASTER
	// =========================================================================

	@Transactional(readOnly = true)
	public Map<String, Object> listRoles(int page, int size, String search, String status, String sortBy, String sortOrder) {
		Map<String, Object> result = new LinkedHashMap<>();
		try {
			Session session = sessionFactory.getCurrentSession();
			StringBuilder where = new StringBuilder(" WHERE 1=1 ");
			Map<String, Object> params = new HashMap<>();

			if (status != null && !status.trim().isEmpty() && !"all".equalsIgnoreCase(status)) {
				boolean activeBool = "1".equals(status) || "true".equalsIgnoreCase(status) || "active".equalsIgnoreCase(status);
				where.append(" AND r.active = :status ");
				params.put("status", activeBool);
			}

			if (search != null && !search.trim().isEmpty()) {
				where.append(" AND (lower(r.name) LIKE :srch OR lower(r.description) LIKE :srch) ");
				params.put("srch", "%" + search.trim().toLowerCase() + "%");
			}

			String countHql = "SELECT count(r.id) FROM UserTypeMaster r " + where.toString();
			Query countQ = session.createQuery(countHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				countQ.setParameter(e.getKey(), e.getValue());
			}
			long totalRecords = ((Number) countQ.uniqueResult()).longValue();

			String validSort = "r.id";
			if ("name".equalsIgnoreCase(sortBy)) validSort = "r.name";
			else if ("description".equalsIgnoreCase(sortBy)) validSort = "r.description";
			else if ("active".equalsIgnoreCase(sortBy)) validSort = "r.active";

			String order = "desc".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
			String dataHql = "FROM UserTypeMaster r " + where.toString() + " ORDER BY " + validSort + " " + order;
			Query dataQ = session.createQuery(dataHql);
			for (Map.Entry<String, Object> e : params.entrySet()) {
				dataQ.setParameter(e.getKey(), e.getValue());
			}

			int offset = Math.max(0, (page - 1) * size);
			dataQ.setFirstResult(offset);
			dataQ.setMaxResults(size);

			@SuppressWarnings("unchecked")
			List<UserTypeMaster> list = dataQ.list();

			result.put("list", list);
			result.put("totalRecords", totalRecords);
			result.put("currentPage", page);
			result.put("pageSize", size);
			result.put("totalPages", (int) Math.ceil((double) totalRecords / size));
		} catch (Exception e) {
			LOG.error("Error in listRoles: " + e.getMessage(), e);
			result.put("list", new ArrayList<>());
			result.put("totalRecords", 0);
		}
		return result;
	}

	@Transactional(readOnly = true)
	public UserTypeMaster getRoleById(Long id) {
		return userTypeManager.get(id);
	}

	@Transactional(readOnly = true)
	public List<UserTypeMaster> getAllActiveRoles() {
		try {
			Session session = sessionFactory.getCurrentSession();
			Query q = session.createQuery("FROM UserTypeMaster WHERE active = true ORDER BY name ASC");
			@SuppressWarnings("unchecked")
			List<UserTypeMaster> list = q.list();
			return list;
		} catch (Exception e) {
			LOG.error("Error fetching active roles", e);
			return new ArrayList<>();
		}
	}

	@Transactional
	public Map<String, Object> saveRole(UserTypeMaster role) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			if (role.getName() == null || role.getName().trim().isEmpty()) {
				resp.put("success", false);
				resp.put("message", "Role Name is required");
				return resp;
			}

			Session session = sessionFactory.getCurrentSession();
			String dupSql = "SELECT count(id) FROM user_type_master WHERE lower(NAME) = :name "
					+ (role.getId() != null ? " AND ID != " + role.getId() : "");
			Number dupCount = (Number) session.createSQLQuery(dupSql)
					.setParameter("name", role.getName().trim().toLowerCase())
					.uniqueResult();
			if (dupCount != null && dupCount.longValue() > 0) {
				resp.put("success", false);
				resp.put("message", "A role named '" + role.getName() + "' already exists.");
				return resp;
			}

			Timestamp now = new Timestamp(System.currentTimeMillis());
			if (role.getId() == null) {
				role.setCreatedOn(now);
				if (role.getActive() == null) role.setActive(true);
				userTypeManager.saveOrUpdate(role);
			} else {
				UserTypeMaster existing = userTypeManager.get(role.getId());
				if (existing == null) {
					resp.put("success", false);
					resp.put("message", "Role not found");
					return resp;
				}
				existing.setName(role.getName());
				existing.setDescription(role.getDescription());
				if (role.getActive() != null) {
					existing.setActive(role.getActive());
				}
				userTypeManager.saveOrUpdate(existing);
			}
			resp.put("success", true);
			resp.put("message", "Role saved successfully");
		} catch (Exception e) {
			LOG.error("Error saving role", e);
			resp.put("success", false);
			resp.put("message", "Failed to save role: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> toggleRoleStatus(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			UserTypeMaster r = userTypeManager.get(id);
			if (r == null) {
				resp.put("success", false);
				resp.put("message", "Role not found");
				return resp;
			}
			boolean newStatus = (r.getActive() == null || !r.getActive());
			r.setActive(newStatus);
			userTypeManager.saveOrUpdate(r);
			resp.put("success", true);
			resp.put("active", newStatus);
			resp.put("message", "Role status updated to " + (newStatus ? "Active" : "Inactive"));
		} catch (Exception e) {
			LOG.error("Error toggling role status", e);
			resp.put("success", false);
			resp.put("message", "Error: " + e.getMessage());
		}
		return resp;
	}

	@Transactional
	public Map<String, Object> deleteRole(Long id) {
		Map<String, Object> resp = new LinkedHashMap<>();
		try {
			UserTypeMaster r = userTypeManager.get(id);
			if (r == null) {
				resp.put("success", false);
				resp.put("message", "Role not found");
				return resp;
			}

			// DELETE SAFETY: check if any users are assigned this role
			Session session = sessionFactory.getCurrentSession();
			String checkSql = "SELECT count(id) FROM user_master WHERE USER_TYPE_ID = :rid AND ACTIVE = 1";
			Number count = (Number) session.createSQLQuery(checkSql).setParameter("rid", id).uniqueResult();
			if (count != null && count.longValue() > 0) {
				resp.put("success", false);
				resp.put("message", "Cannot delete role '" + r.getName() + "': " + count + " active user(s) currently assigned to this role.");
				return resp;
			}

			r.setActive(false);
			userTypeManager.saveOrUpdate(r);
			resp.put("success", true);
			resp.put("message", "Role successfully deactivated.");
		} catch (Exception e) {
			LOG.error("Error deleting role", e);
			resp.put("success", false);
			resp.put("message", "Error: " + e.getMessage());
		}
		return resp;
	}
}
