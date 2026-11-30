package com.hanvika.hibernate.managers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.PrimarySecondaryMappingDataDetailsSync;

@Repository
public class PrimarySecondaryMappingPrintedDataDetailsSyncManager extends GenericManager<PrimarySecondaryMappingDataDetailsSync, Long> {
	//@SuppressWarnings("unused")
	//private static final Log LOG = LogFactory.getLog(PrimarySecondaryMappingPrintedDataDetailsSyncManager.class);
	@Autowired
	protected HibernateDao hibernateDao;

	public PrimarySecondaryMappingPrintedDataDetailsSyncManager() {
		super(PrimarySecondaryMappingDataDetailsSync.class);
	}
	
	public Long getMappingRecordCountByUidCode(String uidCode) {
		String hql = " select count(*) from PrimarySecondaryMappingDataDetailsSync where active=1 and primaryUidCode='" + uidCode+ "' ";
		//LOG.info("" + hql);
		return (long) getCount(hql);
	}
}
