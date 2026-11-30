package com.hanvika.hibernate.managers;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.RandomNumberMaster;

@Repository
public class RandamMasterManager extends GenericManager<RandomNumberMaster, Long> {
	
	private static final Log LOG = LogFactory.getLog(RandamMasterManager.class);
	public RandamMasterManager() {
		super(RandomNumberMaster.class);
	}
	
	public RandomNumberMaster getRandamCodebygeneratedCode(String generatedCode) {
		String sql = "from RandomNumberMaster WHERE  code='" + generatedCode + "' ";
		LOG.info("sql generatedCode::::::" + sql);
		return (RandomNumberMaster) findObject(sql);

	}

}



