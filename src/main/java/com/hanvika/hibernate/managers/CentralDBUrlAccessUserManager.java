package com.hanvika.hibernate.managers;

import org.springframework.stereotype.Repository;

import com.hanvika.hibernate.common.GenericManager;
import com.hanvika.hibernate.models.CentralDBUrlAccessUser;

@Repository
public class CentralDBUrlAccessUserManager extends GenericManager<CentralDBUrlAccessUser, Long> {

	// private static final Log LOG =
	// LogFactory.getLog(CentralDBUrlAccessUserManager.class);

	public CentralDBUrlAccessUserManager() {
		super(CentralDBUrlAccessUser.class);
	}

}
