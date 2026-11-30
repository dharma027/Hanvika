package com.hanvika.hibernate.managers;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StringType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hanvika.dto.DashBoardDTO;
import com.hanvika.dto.PrintDataDetailsSyncDTO;
import com.hanvika.dto.ProductDetailsDTO;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.SecondaryPrintedDataDetailsSync;

@Repository
public class SecondaryPrintedDataDetailsSyncManager extends GenericManager<SecondaryPrintedDataDetailsSync, Long> {
	private static final Log LOG = LogFactory.getLog(SecondaryPrintedDataDetailsSyncManager.class);
	@Autowired
	protected HibernateDao hibernateDao;

	public SecondaryPrintedDataDetailsSyncManager() {
		super(SecondaryPrintedDataDetailsSync.class);
	}

	@SuppressWarnings("unchecked")
	public SecondaryPrintedDataDetailsSync getRecordByParamsOnScan(ProductDetailsDTO printDto) {
		String hql = " from SecondaryPrintedDataDetailsSync where active=1 and gtinNumber='"
				+ printDto.getGtinNumber().trim() + "' and batchNumber='" + printDto.getBatchNumber().trim()
				+ "' and serialNumber='" + printDto.getSerialNumber().trim() + "' and uidCode='"
				+ printDto.getUid().trim() + "' and status in ('Printed') ";
		LOG.info("" + hql);
		List<SecondaryPrintedDataDetailsSync> secondaryPrintedData = find(hql);
		if(secondaryPrintedData != null) {
			if(secondaryPrintedData.size() >0 ) {
				return secondaryPrintedData.get(0);
			}
			else {
				return null;
			}
		}
		else {
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public SecondaryPrintedDataDetailsSync getRecordByParamsOnScanForRejected(PrintDataDetailsSyncDTO prnData) {
		String hql = " from SecondaryPrintedDataDetailsSync where active=1 and gtinNumber='" + prnData.getGtinNumber()
				+ "' and batchNumber='" + prnData.getBatchNumber() + "' and serialNumber='" + prnData.getSerialNo()
				+ "' and uidCode='" + prnData.getUidCode() + "' ";
		LOG.info("" + hql);
		List<SecondaryPrintedDataDetailsSync> secondaryPrintedData = find(hql);
		if(secondaryPrintedData != null) {
			if(secondaryPrintedData.size() >0 ) {
				return secondaryPrintedData.get(0);
			}
			else {
				return null;
			}
		}
		else {
			return null;
		}
	}
	
	public long getRecordCountByUIDCode(String uidCode)
	{
		String hql=" select count(*) from SecondaryPrintedDataDetailsSync where active=1 and uidCode='"+uidCode+"' ";
		return (long)getCount(hql);
	}

	@SuppressWarnings("unchecked")
	public List<DashBoardDTO> getAllYears() {
		try {
			String sql = "select distinct  YEAR as year from CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER";
			SQLQuery sqlQuery = (SQLQuery) hibernateDao.getSession().createSQLQuery(sql)
					.setResultTransformer(Transformers.aliasToBean(DashBoardDTO.class));
			sqlQuery.addScalar("year", StringType.INSTANCE);
			return sqlQuery.list();

		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return new ArrayList<DashBoardDTO>();
		}
	}

}
