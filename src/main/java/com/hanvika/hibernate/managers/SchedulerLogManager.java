package com.hanvika.hibernate.managers;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.SchedulerLog;

@Repository
public class SchedulerLogManager extends GenericManager<SchedulerLog, Long> {
	@SuppressWarnings("unused")
	private static final Log LOG = LogFactory.getLog(SchedulerLogManager.class);

	public SchedulerLogManager() {
		super(SchedulerLog.class);
	}
}
