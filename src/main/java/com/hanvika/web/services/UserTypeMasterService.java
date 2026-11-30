package com.hanvika.web.services;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hanvika.components.ComboComponent;
import com.hanvika.components.ServiceComponent;
import com.hanvika.hibernate.managers.UserTypeMasterManager;
import com.hanvika.hibernate.models.UserTypeMaster;
import com.hanvika.utils.DateUtils;

@Service
public class UserTypeMasterService implements ServiceComponent, ComboComponent {
	private static final Log LOG = LogFactory.getLog(UserTypeMasterService.class);
	@Autowired
	private UserTypeMasterManager roleManager;

	@Override
	@Transactional
	public String insert(String jsonData, String... extraParams) throws Exception {
		try {
			UserTypeMaster roleInfo = new ObjectMapper().readValue(jsonData, UserTypeMaster.class);
			if (roleInfo != null && roleInfo.getId() != null && roleInfo.getId() > 0) {
				UserTypeMaster uroleInfo = roleManager.get(roleInfo.getId());
				if (uroleInfo != null) {
					uroleInfo.setActive(roleInfo.getActive());
				} else {
					return "Failure";
				}
			} else {
				roleInfo.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
				roleInfo.setActive(roleInfo.getActive());
				roleManager.saveOrUpdate(roleInfo);
			}
			return "Success";
		} catch (Exception e) {
			LOG.info("---->" + e.getStackTrace(), e);
			return "Failure";
		}
	}

	@Override
	public List<?> getData4Combo(String... extraParams) {
		return roleManager.loadAll();
	}

}
