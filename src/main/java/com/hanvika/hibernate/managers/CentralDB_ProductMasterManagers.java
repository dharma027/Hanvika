package com.hanvika.hibernate.managers;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Timestamp;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.SQLQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.CentralDB_ProductMaster;
import com.hanvika.hibernate.models.PrintedDataDetailsSync;
import com.hanvika.hibernate.models.StaticProductMaster;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.hibernate.Session;

@Repository
public class CentralDB_ProductMasterManagers extends GenericManager<CentralDB_ProductMaster, Long> {

	private static final Log LOG = LogFactory.getLog(CentralDB_ProductMasterManagers.class);
	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;

	public CentralDB_ProductMasterManagers() {
		super(CentralDB_ProductMaster.class);
	}

	public Long getRecordCountWithCompanyId(long companyId) {
		String hql = "select count(*) from CentralDB_ProductMaster where active=1 and companyDetails.id=" + companyId;
		LOG.info("" + hql);
		return (long) getCount(hql);
	}

	@SuppressWarnings("unchecked")
	public CentralDB_ProductMaster getRecordWithProductNameGtinAndEffectiveDate(String productName, String gtin,
			String companyId, Timestamp effectiveDate) {
		String hql = " from CentralDB_ProductMaster where active=1 and productName='" + productName
				+ "' and gtinNumber='" + gtin + "' and companyDetails.companyId='" + companyId
				+ "' and effectiveFromDate='" + effectiveDate + "' ";
		LOG.info("" + hql);
		List<CentralDB_ProductMaster> products = find(hql);
		if (products != null) {
			if (products.size() > 0) {
				return products.get(0);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

//	@SuppressWarnings("unchecked")
//	public CentralDB_ProductMaster getRecordWithProductNameAndEffectiveDate(String productName, 
//			String companyId, String effectiveDate) {
//		String hql = " from CentralDB_ProductMaster where active=1 and productName='" +productName+ "'  and companyId='" +companyId+ "' and effectiveFromDate='" + effectiveDate + "' ";
//		LOG.info("" + hql);
//		List<CentralDB_ProductMaster> products = find(hql);
//		if (products != null) {
//			if (products.size() > 0) {
//				return products.get(0);
//			} else {
//				return null;
//			}
//		} else {
//			return null;̥
//		}
//	}
	public boolean existsByProductNameAndCompanyCodeAndEffectiveFromDate(String productName, String companyCode,
			String effectiveFromDate) {

		if (productName == null || companyCode == null || effectiveFromDate == null || productName.trim().isEmpty()
				|| companyCode.trim().isEmpty() || effectiveFromDate.trim().isEmpty()) {
			return false;
		}

		// Use actual table name and column names (not entity/property names)
		String sql = "SELECT COUNT(*) " + "FROM CENTRAL_DB_PRODUCT_MASTER " + // real table name (adjust)
				"WHERE active = 1 " + "  AND PRODUCT_NAME     = :productName " + // real column name
				"  AND COMPANY_ID     = :companyCode " + "  AND EFFECTIVE_FROM_DATE = :effectiveFromDate";

		SQLQuery query = hibernateDao.getSession().createSQLQuery(sql);

		query.setParameter("productName", productName.trim());
		query.setParameter("companyCode", companyCode.trim());
		query.setParameter("effectiveFromDate", effectiveFromDate.trim());

		BigInteger count = (BigInteger) query.uniqueResult(); // native SQL usually returns BigInteger
		return count != null && count.compareTo(BigInteger.ZERO) > 0;
	}

	@SuppressWarnings("unchecked")
	public CentralDB_ProductMaster getRecordWithProductAndGtin(String productName, String gtin, String companyId) {
		String hql = " from CentralDB_ProductMaster where active=1 and productName='" + productName
				+ "' and gtinNumber='" + gtin + "' and companyDetails.companyId='" + companyId + "' order by id desc ";
		LOG.info("" + hql);
		List<CentralDB_ProductMaster> products = find(hql);
		if (products != null) {
			if (products.size() > 0) {
				return products.get(0);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

//	@SuppressWarnings("unchecked")
//	public CentralDB_ProductMaster getRecordWithProductAndGtin(String productName, String gtin) {
//		String hql = " from CentralDB_ProductMaster where active=1 and productName='" + productName
//				+ "' and gtinNumber='" + gtin + "' order by id desc ";
//		LOG.info("" + hql);
//		List<CentralDB_ProductMaster> products = find(hql);
//		if(products != null) {
//			if(products.size() > 0) {
//				return products.get(0);
//			}
//			else {
//				return null;
//			}
//		}
//		else {
//			return null;
//		}
//	}

	@SuppressWarnings("unchecked")
	public CentralDB_ProductMaster getRecordWithProductAndGtin(String productName) {
		String hql = " from CentralDB_ProductMaster where active=1 and productName='" + productName
				+ "'  order by id desc ";
		LOG.info("" + hql);
		List<CentralDB_ProductMaster> products = find(hql);
		if (products != null) {
			if (products.size() > 0) {
				return products.get(0);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public CentralDB_ProductMaster getRecordWithProductGtin(String gtin) {
		String hql = " from CentralDB_ProductMaster where active=1  and gtinNumber='" + gtin + "' order by id desc ";
		LOG.info("" + hql);
		List<CentralDB_ProductMaster> products = find(hql);
		if (products != null) {
			if (products.size() > 0) {
				return products.get(0);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

//	public CentralDB_ProductMaster getProductDataByProductDetails(String productName, BigDecimal packSize,
//			String unit,BigDecimal mrp,BigDecimal unitPrice) {
//
//		String hql = "FROM CentralDB_ProductMaster " + "WHERE active = 1 " + "AND productName = :productName "
//				+ "AND packSize = :packSize " + "AND packUnit = :unit " + "ORDER BY id DESC";
//
//		return (CentralDB_ProductMaster) hibernateDao.getSession().createQuery(hql)
//				.setParameter("productName", productName).setParameter("packSize", packSize).setParameter("unit", unit)
//				.setMaxResults(1).uniqueResult();
//	}
	public CentralDB_ProductMaster getProductDataByProductDetails(String productName, BigDecimal packSize, String unit,
			BigDecimal mrp, BigDecimal unitPrice) {

		String hql = "FROM CentralDB_ProductMaster " + "WHERE active = 1 " + "AND productName = :productName "
				+ "AND packSize = :packSize " + "AND packUnit = :unit " + "AND mrp = :mrp "
				+ "AND unitPriceInGrmMl = :unitPrice " + "ORDER BY id DESC";
		LOG.info("hql::::" + hql);
		return (CentralDB_ProductMaster) hibernateDao.getSession().createQuery(hql)
				.setParameter("productName", productName).setParameter("packSize", packSize).setParameter("unit", unit)
				.setParameter("mrp", mrp).setParameter("unitPrice", unitPrice).setMaxResults(1).uniqueResult();
	}

//	public CentralDB_ProductMaster getProductDataByProductDetailsNew(String productName, String mfgDate) {
//
//	    CentralDB_ProductMaster result = null;
//
//	    LOG.info("productName:::::::::::::" + productName);
//	    LOG.info("mfgDate:::::::::::::" + mfgDate);
//
//	    try {
//
//	        // Extract only date part
//	        String onlyDate = mfgDate.split(" ")[0];
//	        LOG.info("onlyDate:::::::::::::" + onlyDate);
//
//	        String formattedDate = onlyDate;
//
//	        String[] parts = onlyDate.split("-");
//
//	        // convert dd-MM-yyyy
//	        if (parts[0].length() != 4) {
//
//	            Date parsedDate = new SimpleDateFormat("dd-MM-yyyy").parse(onlyDate);
//	            formattedDate = new SimpleDateFormat("yyyy-MM-dd").format(parsedDate);
//	        }
//
//	        LOG.info("formattedDate:::::::::::::" + formattedDate);
//
//	        String hql = "FROM CentralDB_ProductMaster "
//	                + "WHERE active = 1 "
//	                + "AND productName = :productName "
//	                + "AND mfgDate = :mfgDate "
//	                + "ORDER BY id DESC";
//
//	        LOG.info("hql:::::::::::::" + hql);
//
//	        result = (CentralDB_ProductMaster) hibernateDao.getSession()
//	                .createQuery(hql)
//	                .setParameter("productName", productName)
//	                .setParameter("mfgDate", formattedDate) // pass string
//	                .setMaxResults(1)
//	                .uniqueResult();
//
//	    } catch (Exception e) {
//	        LOG.error("Error in getProductDataByProductDetailsNew()", e);
//	    }
//
//	    return result;
//	}

//	public CentralDB_ProductMaster getProductDataByProductDetailsNew(String productName) {
//
//		CentralDB_ProductMaster result = null;
//
//		LOG.info("productName:::::::::::::" + productName);
//
//		try {
//			String hql = "FROM CentralDB_ProductMaster " + "WHERE active = 1 " + "AND productName = :productName "
//					+ "ORDER BY id DESC";
//
//			LOG.info("hql:::::::::::::" + hql);
//
//			result = (CentralDB_ProductMaster) hibernateDao.getSession().createQuery(hql)
//					.setParameter("productName", productName).setMaxResults(1).uniqueResult();
//		} catch (Exception e) {
//			LOG.error("Error in getProductDataByProductDetailsNew()", e);
//		}
//
//		return result;
//	}
	public CentralDB_ProductMaster getProductDataByProductDetailsNew(String productName,BigDecimal packSize ) {

	    CentralDB_ProductMaster result = null;

	    LOG.info("productName:::::::::::::" + productName);

	    try {
	        String hql = "FROM CentralDB_ProductMaster "
	                + "WHERE active = 1 "
	                + "AND productName = :productName "
	                + "AND packSize = :packSize "
	                + "ORDER BY id DESC";

	        LOG.info("hql:::::::::::::" + hql);

	        result = (CentralDB_ProductMaster) hibernateDao.getSession()
	                .createQuery(hql)
	                .setParameter("productName", productName)
	                .setParameter("packSize", packSize)
	                .setMaxResults(1)
	                .uniqueResult();

	        if (result == null) {
	        	LOG.info("No product found for productName: " + productName + " and packSize: " + packSize);
	        }

	    } catch (Exception e) {
	        LOG.error("Error in getProductDataByProductDetailsNew()", e);
	    }

	    return result;
	}
	public CentralDB_ProductMaster findByProductCode(String productCode) {

		String hql = "FROM CentralDB_ProductMaster " + "WHERE active = 1 " + "AND productCode = :productCode "
				+ "ORDER BY id DESC";
		LOG.info("hql:::::::::::::" + hql);
		return (CentralDB_ProductMaster) hibernateDao.getSession().createQuery(hql)
				.setParameter("productCode", productCode).setMaxResults(1).uniqueResult();
	}


	public CentralDB_ProductMaster findByProductCodeAndMRP(String productCode, String mrp) {

	    String hql = "FROM CentralDB_ProductMaster " +
	                 "WHERE active = 1 " +
	                 "AND productCode = :productCode " +
	                 "AND mrp = :mrp " +
	                 "ORDER BY id DESC";

	    return (CentralDB_ProductMaster) hibernateDao.getSession()
	            .createQuery(hql)
	            .setParameter("productCode", productCode)
	            .setParameter("mrp", new BigDecimal(mrp))  
	            .setMaxResults(1)
	            .uniqueResult();
	}
	public CentralDB_ProductMaster findByProductCodeAndMRPnEW(String productCode, BigDecimal mrp) {

	    String hql = "FROM CentralDB_ProductMaster " +
	                 "WHERE active = 1 " +
	                 "AND productCode = :productCode " +
	                 "AND mrp = :mrp " +
	                 "ORDER BY id DESC";

	    return (CentralDB_ProductMaster) hibernateDao.getSession()
	            .createQuery(hql)
	            .setParameter("productCode", productCode)
	            .setParameter("mrp", mrp)
	            .setMaxResults(1)
	            .uniqueResult();
	}
	
	public CentralDB_ProductMaster getProductDataByProductDetailsNew2(String productCode) {

		CentralDB_ProductMaster result = null;

		LOG.info("productName:::::::::::::" + productCode);

		try {
			String hql = "FROM CentralDB_ProductMaster " + "WHERE active = 1 " + "AND productCode = :productCode "
					+ "ORDER BY id DESC";

			LOG.info("hql:::::::::::::" + hql);

			result = (CentralDB_ProductMaster) hibernateDao.getSession().createQuery(hql)
					.setParameter("productCode", productCode).setMaxResults(1).uniqueResult();
		} catch (Exception e) {
			LOG.error("Error in getProductDataByProductDetailsNew()", e);
		}

		return result;
	}
	public StaticProductMaster findByStaticProductCodeAndMRPnEW(String productCode, BigDecimal mrp) {

	    String hql = "FROM StaticProductMaster " +
	                 "WHERE active = 1 " +
	                 "AND productCode = :productCode " +
	                 "AND mrp = :mrp " +
	                 "ORDER BY id DESC";

	    return (StaticProductMaster) hibernateDao.getSession()
	            .createQuery(hql)
	            .setParameter("productCode", productCode)
	            .setParameter("mrp", mrp)
	            .setMaxResults(1)
	            .uniqueResult();
	}
}
