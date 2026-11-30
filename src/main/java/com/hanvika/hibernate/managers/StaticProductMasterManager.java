package com.hanvika.hibernate.managers;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.CentralDB_ProductMaster;
import com.hanvika.hibernate.models.StaticProductMaster;

@Repository
public class StaticProductMasterManager extends GenericManager<StaticProductMaster, Long> {

	private static final Log LOG = LogFactory.getLog(StaticProductMasterManager.class);
	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;

	public StaticProductMasterManager() {
		super(StaticProductMaster.class);
	}


//	@SuppressWarnings("unchecked")
//	public CentralDB_ProductMaster getRecordWithProductAndGtin(String productName) {
//		String hql = " from CentralDB_ProductMaster where active=1 and productName='" + productName
//				+ "'  order by id desc ";
//		LOG.info("" + hql);
//		List<CentralDB_ProductMaster> products = find(hql);
//		if (products != null) {
//			if (products.size() > 0) {
//				return products.get(0);
//			} else {
//				return null;
//			}
//		} else {
//			return null;
//		}
//	}
//public StaticProductMaster getStaticProduct(String uid, String productCode, String batchNo) {
//		StaticProductMaster result = null;
//		LOG.info("uid:::::::::::::" + uid);
//		try {
//			String hql = "FROM StaticProductMaster WHERE uid=:uid AND productCode=:productCode AND batchNo=:batchNo";
//			LOG.info("hql:::::::::::::" + hql);
//
//			result = (StaticProductMaster) hibernateDao.getSession().createQuery(hql).setParameter("uid", uid)
//					.setParameter("productCode", productCode).setParameter("batchNo", batchNo).setMaxResults(1)
//					.uniqueResult();
//		} catch (Exception e) {
//			LOG.error("Error in getProductDataByUid()", e);
//		}
//		return result;
//	}
//	public StaticProductMaster getProductDataByUid(String uid) {
//		StaticProductMaster result = null;
//		LOG.info("uid:::::::::::::" + uid);
//		try {
//			String hql = "FROM StaticProductMaster  WHERE uid = :uid "
//					+ "ORDER BY id DESC";
//			LOG.info("hql:::::::::::::" + hql);
//			result = (StaticProductMaster) hibernateDao.getSession().createQuery(hql)
//					.setParameter("uid", uid).setMaxResults(1).uniqueResult();
//		} catch (Exception e) {
//			LOG.error("Error in getProductDataByUid()", e);
//		}
//
//		return result;
//	}
	public StaticProductMaster getStaticProduct(String uid, String productCode, String batchNo) {

	    StaticProductMaster result = null;

	    LOG.info("==== STATIC QUERY DEBUG ====");
	    LOG.info("UID: " + uid);
	    LOG.info("ProductCode: " + productCode);
	    LOG.info("BatchNo: " + batchNo);

	    try {
	    	
	    	String hql = "FROM StaticProductMaster  WHERE uid = :uid "
	    			+ "AND productCode = :productCode "
	    			+ "AND batchNo = :batchNo "
					+ "ORDER BY id DESC";
	        LOG.info("HQL: " + hql);

	        result = (StaticProductMaster) hibernateDao.getSession()
	                .createQuery(hql)
	                .setParameter("uid", uid)
	                .setParameter("productCode", productCode)
	                .setParameter("batchNo", batchNo)
	                .setMaxResults(1)
	                .uniqueResult();

	        LOG.info("STATIC RESULT: " + result);

	    } catch (Exception e) {
	        LOG.error("Error in getStaticProduct()", e);
	    }

	    return result;
	}
	
	public StaticProductMaster getStaticProductWithOutBatchNumber(String uid, String productCode) {

	    StaticProductMaster result = null;

	    LOG.info("==== getStaticProductWithOutBatchNumber ====");
	    LOG.info("UID:::: " + uid);
	    LOG.info("ProductCode:: " + productCode);
	   // LOG.info("BatchNo: " + batchNo);

	    try {
	    	
	    	String hql = "FROM StaticProductMaster  WHERE uid = :uid "
	    			+ "AND productCode = :productCode "
					+ "ORDER BY id DESC";
	        LOG.info("HQL: " + hql);

	        result = (StaticProductMaster) hibernateDao.getSession()
	                .createQuery(hql)
	                .setParameter("uid", uid)
	                .setParameter("productCode", productCode)
	                .setMaxResults(1)
	                .uniqueResult();

	        LOG.info("STATIC RESULT::::: " + result);

	    } catch (Exception e) {
	        LOG.error("Error in getStaticProduct()", e);
	    }

	    return result;
	}
}
