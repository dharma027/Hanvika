package com.hanvika.hibernate.managers;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.CentralDB_SecondaryUniqueCodeMaster;

@Repository
public class CentralDBSecondaryUniqueCodeMasterManager
		extends GenericManager<CentralDB_SecondaryUniqueCodeMaster, Long> {

	private static final Log LOG = LogFactory.getLog(CentralDBSecondaryUniqueCodeMasterManager.class);

	public CentralDBSecondaryUniqueCodeMasterManager() {
		super(CentralDB_SecondaryUniqueCodeMaster.class);
	}

	public Long getMaxSequenceNumberUnder(String customerName) {
		String hql = " select coalesce(max(serialNumber),0) from CentralDB_SecondaryUniqueCodeMaster where active=1 and customerName='"
				+ customerName + "' ";
		LOG.info("" + hql);
		return (long) getColumnValue(hql);
	}

	public Long getMaxSequenceNumberUnderCompanyAndYear(String customerCode, int year) {
		String hql = " select coalesce(max(serialNumber),0) from CentralDB_SecondaryUniqueCodeMaster where active=1 and customerCode='"
				+ customerCode + "' and year=" + year + " ";
		LOG.info("" + hql);
		return (long) getColumnValue(hql);
	}

	public Long getMaxSequenceNumberUnderCompanyYearPlantAndLine(String customerCode, int year, String plantCode,
			String lineCode) {
		String hql = " select coalesce(max(serialNumber),0) from CentralDB_SecondaryUniqueCodeMaster where active=1 and customerCode='"
				+ customerCode + "' and year=" + year + " and plantNumber='" + plantCode + "' and lineNumber='"
				+ lineCode + "' ";
		LOG.info("" + hql);
		return (long) getColumnValue(hql);
	}

	@SuppressWarnings("unchecked")
	public CentralDB_SecondaryUniqueCodeMaster getProductBasedOnCompanyUidAndYear(String customerCode, int year,
			String uid) {
		String hql = "from CentralDB_SecondaryUniqueCodeMaster where active=1 and year=" + year + " and uidCode='" + uid
				+ "' ";
		List<CentralDB_SecondaryUniqueCodeMaster> secondaryCodes = find(hql);
		if(secondaryCodes != null) {
			if(secondaryCodes.size() > 0) {
				return secondaryCodes.get(0);
			}
			else {
				return null;
			}
		}
		else {
			return null;
		}
	}

	public long getCountByUID(String uid) {
		String hql = " select count(*) from CentralDB_SecondaryUniqueCodeMaster where uidCode='"+uid+"' ";
		return (long) getCount(hql);
	}
}
