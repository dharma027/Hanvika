package com.hanvika.hibernate.managers;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.CentralDB_UniqueCodeLots;

@Repository
public class CentralDBUniqueCodeLotsManager extends GenericManager<CentralDB_UniqueCodeLots, Long> {

	private static final Log LOG = LogFactory.getLog(CentralDBUniqueCodeLotsManager.class);

	public CentralDBUniqueCodeLotsManager() {
		super(CentralDB_UniqueCodeLots.class);
	}

	@SuppressWarnings("unchecked")
	public List<CentralDB_UniqueCodeLots> getList() {
		String hql = " from CentralDB_UniqueCodeLots where active=1";
		LOG.info("" + hql);
		return find(hql);
	}

}
