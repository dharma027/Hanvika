package com.hanvika.hibernate.managers;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.SQLQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.CentralDB_SecondaryUniqueCodeMaster;
import com.hanvika.hibernate.models.CentralDB_UniqueCodeMaster;
import com.hanvika.hibernate.models.RandomNumberMaster;

@Repository
public class CentralDBUniqueCodeMasterManager extends GenericManager<CentralDB_UniqueCodeMaster, Long> {

	private static final Log LOG = LogFactory.getLog(CentralDBUniqueCodeMasterManager.class);
	@Autowired protected HibernateDao hibernateDao;
	public CentralDBUniqueCodeMasterManager() {
		super(CentralDB_UniqueCodeMaster.class);
	}

	public Long getMaxSequenceNumberUnder(String customerName) {
		String hql = " select coalesce(max(serialNumber),0) from CentralDB_UniqueCodeMaster where active=1 and customerName='"
				+ customerName + "' ";
		LOG.info("" + hql);
		return (long) getColumnValue(hql);
	}

	public Long getMaxSequenceNumberUnderCompanyAndYear(String customerCode, int year) {
		String hql = " select coalesce(max(serialNumber),0) from CentralDB_UniqueCodeMaster where active=1 and customerCode='"
				+ customerCode + "' and year=" + year + " ";
		LOG.info("" + hql);
		return (long) getColumnValue(hql);
	}

	public Long getMaxSequenceNumberUnderCompanyYearPlantAndLine(String customerCode, int year, String plantCode,
			String lineCode) {
		String hql = " select coalesce(max(serialNumber),0) from CentralDB_UniqueCodeMaster where active=1 and customerCode='"
				+ customerCode + "' and year=" + year + " and plantNumber='" + plantCode + "' and lineNumber='"
				+ lineCode + "' ";
		LOG.info("" + hql);
		return (long) getColumnValue(hql);
	}

	@SuppressWarnings("unchecked")
	public CentralDB_UniqueCodeMaster getProductBasedOnCompanyUidAndYear(String customerCode, int year, String uid) {
		String hql = "from CentralDB_UniqueCodeMaster where active=1 and year=" + year + " and uidCode='" + uid + "' ";
		LOG.info("" + hql);
		List<CentralDB_UniqueCodeMaster> masterCodes = find(hql);
		if(masterCodes != null) {
			if(masterCodes.size() > 0) {
				return masterCodes.get(0);
			}
			else {
				return null;
			}
		}
		else {
			return null;
		}

	}

	public long getUsedCodesCountByLot(Long lotId) {
		String hql = " select count(*) from CentralDB_UniqueCodeMaster where active=1 and used=1 and uniqueCodeLots.id='"
				+ lotId + "'  ";
		LOG.info("" + hql);
		return (long) getCount(hql);
	}
	
	
//	public long getCountByUID(String uidCode) {
//		String hql = " select count(*) from CentralDB_UniqueCodeMaster where uidCode='"+uidCode+"' ";
//		LOG.info("" + hql);
//		return (long) getCount(hql);
//	}
	public long getCountByUID(String uidCode) {
	    String hql = " select count(*) from CentralDB_UniqueCodeMaster where uidCode='"
	            + uidCode + "' ";

	    LOG.info("" + hql);

	    return (long) getCount(hql);
	}
	public CentralDB_UniqueCodeMaster getRandamCodebygeneratedCode(String generatedCode) {
		String sql = "from CentralDB_UniqueCodeMaster WHERE  randomNumber='" + generatedCode + "' ";
		LOG.info("sql generatedCode:::Primary Code:::" + sql);
		return (CentralDB_UniqueCodeMaster) findObject(sql);

	}
	
	public CentralDB_SecondaryUniqueCodeMaster getSecondaryRandamCodebygeneratedCode(String generatedCode) {
		String sql = "from CentralDB_SecondaryUniqueCodeMaster WHERE  randomNumber='" + generatedCode + "' ";
		LOG.info("sql generatedCode::::Secondary codes::" + sql);
		return (CentralDB_SecondaryUniqueCodeMaster) findObject(sql);

	}
	public Long getSerialNumberByUidCode(String uidCode) {
		LOG.info("::getSerialNumberByUidCode::uidCode::::"+uidCode);
	    String hql = "SELECT serialNumber FROM CentralDB_UniqueCodeMaster WHERE uidCode = '" + uidCode + "'";
	    LOG.info("Executing Query: " + hql);
	    Object result = getCount(hql);
	    if (result != null) {
	        return (Long) result;  // Cast to Long if not null
	    }
	    return null; // Return null if no result found
	}
//	public long getProductUIDisAvaible(String uidCode) {
//		String hql = " select count(*) from CentralDB_UniqueCodeMaster where uidCode='"+uidCode+"' ";
//		LOG.info("getProductUIDisAvaible::::" + hql);
//		return (long) getCount(hql);
//	}
	
	public long getProductUIDisAvaible(String uidCode) {

	    String hql1 = "select count(*) from CentralDB_UniqueCodeMaster where uidCode = :uidCode";
	    Long count1 = (Long) hibernateDao.getSession()
	            .createQuery(hql1)
	            .setParameter("uidCode", uidCode)
	            .uniqueResult();

	    if (count1 != null && count1 > 0) {
	        LOG.info("UID found in CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER");
	        return count1;
	    }

	    String hql2 = "select count(*) from CentralDB_SecondaryUniqueCodeMaster where uidCode = :uidCode";
	    Long count2 = (Long) hibernateDao.getSession()
	            .createQuery(hql2)
	            .setParameter("uidCode", uidCode)
	            .uniqueResult();

	    if (count2 != null && count2 > 0) {
	        LOG.info("UID found in CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER");
	        return count2;
	    }

	    return 0;
	}
}
