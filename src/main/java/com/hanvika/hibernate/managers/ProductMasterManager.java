package com.hanvika.hibernate.managers;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.hanvika.dto.ProductsDTO;
import com.hanvika.dto.ResponseDTO;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.ProductMaster;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.type.BigDecimalType;
import org.hibernate.type.BooleanType;
import org.hibernate.type.IntegerType;
import org.hibernate.type.LongType;
import org.hibernate.type.StringType;
import org.hibernate.type.TimestampType;

@Repository
public class ProductMasterManager extends GenericManager<ProductMaster, Long> {

	private static final Log LOG = LogFactory.getLog(ProductMasterManager.class);
	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;

	public ProductMasterManager() {
		super(ProductMaster.class);
	}


	public long getRecordCountByProductCode(String productCode, String packSize,BigDecimal mrp,BigDecimal unitPrice) {
	    LOG.info("getRecordCountByProductCode ::: " + productCode + " and packSize ::: " + packSize+ " +  and   mrp ::: " + mrp+ " and unitPrice ::: " + unitPrice);
	    String hql = "select count(*) from ProductMaster where active = true and productCode = :productCode  and packSize = :packSize  and mrp = :mrp and unitPrice = :unitPrice";
	    Query query = hibernateDao.getSession().createQuery(hql);
	    query.setParameter("productCode", productCode);
	    query.setParameter("packSize", packSize);
	    query.setParameter("mrp", mrp);
	    query.setParameter("unitPrice", unitPrice);
	    Long count = (Long) query.uniqueResult();
	    return count != null ? count : 0;
	}
	public long getRecordCountByProductCodeAndPackSize(String productCode, String packSize) {
	    LOG.info("getRecordCountByProductCodeAndPackSize ::: " + productCode + " and packSize ::: " + packSize);
	    String hql = "select count(*) from ProductMaster where active = true and productCode = :productCode  and packSize = :packSize ";
	    Query query = hibernateDao.getSession().createQuery(hql);
	    query.setParameter("productCode", productCode);
	    query.setParameter("packSize", packSize);
	    Long count = (Long) query.uniqueResult();
	    return count != null ? count : 0;
	}
	public ResponseDTO getProductsDataFromCentralDB() {

	    LOG.info("Entering getProductsDataFromCentralDB");

	    ResponseDTO response = new ResponseDTO();
	    List<ProductsDTO> productsList = new ArrayList<>();

	    try {

	        String sql = "SELECT ID, ACTIVE, CREATED_ON, PRODUCT_NAME, PRODUCT_CODE, PRODUCT_TECHNICAL_NAME, " +
	                "PACK_SIZE, PACK_UNIT, MRP, UNIT_PRICE, NO_OF_UNITS, STATUS, PRODUCT_TYPE, " +
	                "USE_SHORT_URL, PRODUCT_DESCRIPTION, COMPANY_ID, COMPANY_NAME, " +
	                "PLANT_NAME, PLANT_ID, LINE_NAME, LINE_ID, PLANT_NUMBER, LINE_NUMBER " +
	                "FROM PRODUCT_MASTER WHERE ACTIVE = 1";

	        LOG.info("SQL Query: " + sql);

	        SQLQuery query = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
	                .addScalar("ID", LongType.INSTANCE)
	                .addScalar("ACTIVE", BooleanType.INSTANCE)
	                .addScalar("CREATED_ON", TimestampType.INSTANCE)
	                .addScalar("PRODUCT_NAME", StringType.INSTANCE)
	                .addScalar("PRODUCT_CODE", StringType.INSTANCE)
	                .addScalar("PRODUCT_TECHNICAL_NAME", StringType.INSTANCE)
	                .addScalar("PACK_SIZE", StringType.INSTANCE)
	                .addScalar("PACK_UNIT", StringType.INSTANCE)
	                .addScalar("MRP", BigDecimalType.INSTANCE)
	                .addScalar("UNIT_PRICE", BigDecimalType.INSTANCE)
	                .addScalar("NO_OF_UNITS", IntegerType.INSTANCE)
	                .addScalar("STATUS", StringType.INSTANCE)
	                .addScalar("PRODUCT_TYPE", StringType.INSTANCE)
	                .addScalar("USE_SHORT_URL", StringType.INSTANCE)
	                .addScalar("PRODUCT_DESCRIPTION", StringType.INSTANCE)
	                .addScalar("COMPANY_ID", StringType.INSTANCE)
	                .addScalar("COMPANY_NAME", StringType.INSTANCE)
	                .addScalar("PLANT_NAME", StringType.INSTANCE)
	                .addScalar("PLANT_ID", StringType.INSTANCE)
	                .addScalar("LINE_NAME", StringType.INSTANCE)
	                .addScalar("LINE_ID", StringType.INSTANCE)
	                .addScalar("PLANT_NUMBER", StringType.INSTANCE)
	                .addScalar("LINE_NUMBER", StringType.INSTANCE);

	        List<Object[]> resultList = query.list();
	        for (Object[] row : resultList) {
	            ProductsDTO dto = new ProductsDTO();
	            dto.setId((Long) row[0]);
	            dto.setActive((Boolean) row[1]);
	            dto.setCreatedOn((Timestamp) row[2]);
	            dto.setProductName((String) row[3]);
	            dto.setProductCode((String) row[4]);
	            dto.setProductTechnicalName((String) row[5]);
	            dto.setPackSize((String) row[6]);
	            dto.setPackUnit((String) row[7]);
	            dto.setMrp((BigDecimal) row[8]);
	            dto.setUnitPrice((BigDecimal) row[9]);
	            dto.setNoOfUnits((Integer) row[10]);
	            dto.setStatus((String) row[11]);
	            dto.setProductType((String) row[12]);
	            dto.setUseShortUrl((String) row[13]);
	            dto.setProductDescription((String) row[14]);
	            dto.setCompanyId((String) row[15]);
	            dto.setCompanyName((String) row[16]);
	            dto.setPlantName((String) row[17]);
	            dto.setPlantId((String) row[18]);
	            dto.setLineName((String) row[19]);
	            dto.setLineId((String) row[20]);
	            dto.setPlantNumber((String) row[21]);
	            dto.setLineNumber((String) row[22]);
	            productsList.add(dto);
	        }
	        LOG.info("Products count: " + productsList.size());
	        response.setResponse(productsList);
	        if (productsList.isEmpty()) {
	            response.setMessage("No product data found");
	            response.setStatusCode("204");
	        } else {
	            response.setMessage("Products fetched successfully");
	            response.setStatusCode("200");
	        }
	    } catch (Exception e) {
	        LOG.error("Error fetching product data", e);
	        response.setMessage("Error occurred");
	        response.setStatusCode("500");
	    }
	    return response;
	}
	public ResponseDTO updateProductSyncStatus(List<Long> ids) {

	    ResponseDTO resp = new ResponseDTO();

	    try {

	        String hql = "UPDATE ProductMaster " +
	                     "SET isSync = true, modifiedOn = :time, syncQty = syncQty + 1 " +
	                     "WHERE id IN (:ids)";

	        Query query = hibernateDao.getSession().createQuery(hql);
	        query.setParameterList("ids", ids);
	        query.setParameter("time", new Timestamp(System.currentTimeMillis()));

	        int updated = query.executeUpdate();

	        resp.setMessage("Updated count: " + updated);
	        resp.setStatusCode("200");

	    } catch (Exception e) {
	        LOG.error("Error updating sync status", e);
	        resp.setMessage("Error");
	        resp.setStatusCode("500");
	    }

	    return resp;
	}
	public ProductMaster getExistingProduct(
	        String productName,
	        String productTechnicalName,
	        String productCode,
	        String packSize,
	        String packUnit,
	        BigDecimal mrp,
	        String lineNumber) {

	    LOG.info("getExistingProduct ::: "
	            + "productName=" + productName
	            + ", productTechnicalName=" + productTechnicalName
	            + ", productCode=" + productCode
	            + ", packSize=" + packSize
	            + ", packUnit=" + packUnit
	            + ", mrp=" + mrp
	            + ", lineNumber=" + lineNumber);

	    String hql =
	            "from ProductMaster "
	            + "where active = true "
	            + "and productName = :productName "
	            + "and productTechnicalName = :productTechnicalName "
	            + "and productCode = :productCode "
	            + "and packSize = :packSize "
	            + "and packUnit = :packUnit "
	            + "and mrp = :mrp "
	            + "and lineNumber = :lineNumber";

	    Query query = hibernateDao.getSession().createQuery(hql);

	    query.setParameter("productName", productName);
	    query.setParameter("productTechnicalName", productTechnicalName);
	    query.setParameter("productCode", productCode);
	    query.setParameter("packSize", packSize);
	    query.setParameter("packUnit", packUnit);
	    query.setParameter("mrp", mrp);
	    query.setParameter("lineNumber", lineNumber);

	    query.setMaxResults(1);

	    ProductMaster existingProduct =
	            (ProductMaster) query.uniqueResult();

	    if (existingProduct != null) {

	        LOG.info("Existing product found ::: ID = "
	                + existingProduct.getId());

	    } else {

	        LOG.info("Existing product not found for productCode ::: "
	                + productCode);
	    }

	    return existingProduct;
	}
}
