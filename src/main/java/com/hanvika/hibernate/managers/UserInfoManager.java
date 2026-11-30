package com.hanvika.hibernate.managers;

import java.util.List;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Repository;

import com.hanvika.ThreadLocalData;
import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.UserInfo;

@Repository
public class UserInfoManager extends GenericManager<UserInfo, Long> {
	private static final Log LOG = LogFactory.getLog(UserInfoManager.class);

	public UserInfoManager() {
		super(UserInfo.class);
	}

	@SuppressWarnings("unchecked")
	public List<UserInfo> filterDataForGrid(Vector<String> sortInfo, String filterString, String start, String limit,
			String[] extraParams) {
		String sortColumn = "name";
		String sortDirection = "asc";
		if (sortInfo.size() > 0) {
			sortColumn = sortInfo.get(0);
			sortDirection = sortInfo.get(1);
		}
		String sql = "from UserInfo  where 1 = 1 " + prepareSearchQuery(extraParams) + filterString + " order by "
				+ sortColumn + " " + sortDirection;
		LOG.info("USER INFO GRID QUERY----->" + sql);
		return findByFilter(sql, start, limit);
	}

	public String prepareSearchQuery(String... params) {
		return (params != null && params[0] != null && params[0] != "")
				? " and (empId like '%" + params[0] + "%' or name like '%" + params[0] + "%' ) "
				: "";
	}

	public long getRecordsCount(String filterString, String[] extraParams) {
		String sql = "select count(*) from UserInfo  where 1=1  " + filterString;
		LOG.info("USER INFO COUNT---->" + sql);
		return (Long) getCount(sql);
	}

	@SuppressWarnings("unchecked")
	public List<UserInfo> authoriseeFilterDataForGrid(Vector<String> sortInfo, String filterString, String start,
			String limit, String[] extraParams) {
		String sortColumn = "firstName";
		String sortDirection = "asc";

		if (sortInfo.size() > 0) {
			sortColumn = sortInfo.get(0);
			sortDirection = sortInfo.get(1);
		}
		String sql = "from UserInfo  where 1=1  and isAuthoriseeUser = 1 and authoriserId = "
				+ ThreadLocalData.get().getId() + " " + filterString + " order by " + sortColumn + " " + sortDirection;
		return findByFilter(sql, start, limit);
	}

	public long getRecordsCount(String filterString) {
		String sql = "select count(*) from UserInfo  where 1=1  " + filterString;
		return (Long) getCount(sql);
	}

	public long getAuthoriseeRecordsCount(String filterString) {
		String sql = "select count(*) from UserInfo  where 1=1  and  isAuthoriseeUser = 1 and authoriserId ="
				+ ThreadLocalData.get().getId() + " " + filterString;
		return (Long) getCount(sql);
	}

	@SuppressWarnings("unchecked")
	public UserInfo getUserByUserName(String loginId) {
		try {

			List<UserInfo> users = (List<UserInfo>) find("from UserInfo where employeeId = ?1", loginId);
			if (users.size() > 0) {
				return users.get(0);
			} else {
				return null;
			}
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	public UserInfo getUserByEmplyeeId(String loginId) {
		try {
			String sql = "from UserInfo where 1 = 1  and employeeId='" + loginId + "'";
			List<UserInfo> users = find(sql);
			if (users.size() > 0) {
				return users.get(0);
			} else {
				return null;
			}
		} catch (Exception e) {
			LOG.info(e.getMessage());
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public List<UserInfo> getActiveUsers() {
		try {
			String sql = "from UserInfo  where active = 1 order by firstName asc ";
			return find(sql);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public List<UserInfo> getActiveUsersBySection(long sectionId) {
		try {
			String sql = "from UserInfo  where active = 1 and section.id=" + sectionId + " order by firstName asc ";
			return find(sql);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public List<UserInfo> getActiveUsersBySectionNdesig(long sectionId, long desigId) {
		try {
			String sql = "from UserInfo  where active = 1 and section.id=" + sectionId + " and designationInfo.id="
					+ desigId + " order by firstName asc ";
			return find(sql);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	@SuppressWarnings("unchecked")
	public UserInfo getUserByLoginIdAndPwd(String loginId, String password) {
		try {
			List<UserInfo> userList = find(
					"from UserInfo where (empId = ?1 or name = ?1 or emailId = ?1) and password = ?2 and active = TRUE", loginId, password);
			if (userList != null && userList.size() > 0) {
				return userList.get(0);
			}
			return null;
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return null;
		}
	}

	public UserInfo loadByMobileNumber(String mobileNumber) {
		return (UserInfo) findObject(" from UserInfo where mobileNo='" + mobileNumber + "'");
	}

	@SuppressWarnings("unchecked")
	public UserInfo getUserByLoginId(String loginId) {
		try {
			if (loginId == null || loginId.trim().isEmpty()) {
				return null;
			}
			String term = loginId.trim();
			List<UserInfo> userList = find("from UserInfo where active = TRUE and (lower(empId) = lower(?1) or lower(name) = lower(?1) or lower(emailId) = lower(?1))", term);
			if (userList != null && userList.size() > 0) {
				return userList.get(0);
			}
			return null;
		} catch (Exception e) {
			LOG.info("" + e.getStackTrace(), e);
			return null;
		}
	}

}

