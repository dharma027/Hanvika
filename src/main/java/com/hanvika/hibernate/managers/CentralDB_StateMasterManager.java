package com.hanvika.hibernate.managers;

import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.models.CentralDB_StateMaster;

@Repository
public class CentralDB_StateMasterManager extends GenericManager<CentralDB_StateMaster, Long> {

	private static final Log LOG = LogFactory.getLog(CentralDB_StateMasterManager.class);

	public CentralDB_StateMasterManager() {
		super(CentralDB_StateMaster.class);
	}

	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;

	@SuppressWarnings("unchecked")
	public CentralDB_StateMaster getLanguageByStateName(String state) {
		String hql = " from CentralDB_StateMaster where active=1 and state='" + state + "' ";
		LOG.info("" + hql);
		List<CentralDB_StateMaster> data = find(hql);
		if (data != null) {
			if (data.size() > 0) {
				return data.get(0);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

}
