package com.hanvika.hibernate.managers;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.CentralDB_SecondaryUniqueCodeLots;

@Repository
public class CentralDBSecondaryUniqueCodeLotsManager extends GenericManager<CentralDB_SecondaryUniqueCodeLots, Long> {

	private static final Log LOG = LogFactory.getLog(CentralDBSecondaryUniqueCodeLotsManager.class);

	public CentralDBSecondaryUniqueCodeLotsManager() {
		super(CentralDB_SecondaryUniqueCodeLots.class);
	}

	@SuppressWarnings("unchecked")
	public List<CentralDB_SecondaryUniqueCodeLots> getList() {
		String hql = " from CentralDB_SecondaryUniqueCodeLots where active=1";
		LOG.info("" + hql);
		return find(hql);
	}

}
