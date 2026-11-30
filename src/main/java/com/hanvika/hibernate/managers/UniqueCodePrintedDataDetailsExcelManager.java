package com.hanvika.hibernate.managers;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.CentralDB_UniqueCodeMaster;

@Repository
public class UniqueCodePrintedDataDetailsExcelManager extends GenericManager<CentralDB_UniqueCodeMaster, Long> {

	private static final Log LOG = LogFactory.getLog(UniqueCodePrintedDataDetailsExcelManager.class);

	public UniqueCodePrintedDataDetailsExcelManager() {
		super(CentralDB_UniqueCodeMaster.class);
	}

	public long getSerialNoAndUidCode(Session session, long serialNumber, String uidCode) {

		String sql = "select count(*)  from CENTRAL_DB_UNIQUE_CODE_MASTER where SERIAL_NUMBER='" + serialNumber
				+ "' and UID_CODE='" + uidCode + "' ";
		LOG.info("getSerialNoAndUidCode===> " + sql);
		return ((Number) session.createSQLQuery(sql.toString()).uniqueResult()).longValue();
	}

}
