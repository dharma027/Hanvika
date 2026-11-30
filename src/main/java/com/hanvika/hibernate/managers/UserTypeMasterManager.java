package com.hanvika.hibernate.managers;

import java.util.List;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.UserTypeMaster;

@Repository
public class UserTypeMasterManager extends GenericManager<UserTypeMaster, Long> {

	private static final Log LOG = LogFactory.getLog(UserTypeMasterManager.class);

	public UserTypeMasterManager() {
		super(UserTypeMaster.class);
	}

	@SuppressWarnings("unchecked")
	public List<UserTypeMaster> filterDataForGrid(Vector<String> sortInfo, String filterString, String start,
			String limit, String... extraParams) {
		try {
			String sortColumn = "id";
			String sortDirection = "DESC";
			if (sortInfo.size() > 0) {
				sortColumn = sortInfo.get(0);
				sortDirection = sortInfo.get(1);
			}
			String sql = "from UserTypeMaster  where 1=1 " + filterString + " order by " + sortColumn + " "
					+ sortDirection;
			LOG.info("ROLE GRID--->" + sql);
			return findByFilter(sql, start, limit);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	public long getRecordsCount(String filterString, String... extraParams) {
		String sql = "select count(*) from UserTypeMaster  where 1=1 " + filterString;
		LOG.info("ROLE COUNT--->" + sql);
		return (Long) getCount(sql);
	}

}
