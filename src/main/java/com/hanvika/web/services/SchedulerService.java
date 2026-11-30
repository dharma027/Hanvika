package com.hanvika.web.services;

import java.sql.Timestamp;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.hanvika.dto.ResponseDTO;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.services.APIService;
import com.hanvika.services.CentralDBService;
import com.hanvika.utils.DateUtils;

@Service
public class SchedulerService {
	private static final Log LOG = LogFactory.getLog(SchedulerService.class);

	@Autowired private CentralDBService centralDBService;
	@Autowired private APIService apiService;
	@Autowired private SessionFactory sessionFactory;

	@Autowired
	@Qualifier("hibernateDao")
	protected HibernateDao hibernateDao;

	public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}

	public void generateCSVFilesAndUploadToFTPServer() {
		Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
		LOG.info("generateCSVFilesAndUploadToFTPServer schedular started....");
		Session session = sessionFactory.openSession();
		try {
			ResponseDTO reponse = new ResponseDTO();
			reponse = centralDBService.createCSVFilesAndSaveToFileServer(session, reponse, reqOn, "scheduled");
			LOG.info("generateCSVFilesAndUploadToFTPServer_Response==>" + new JSONObject(reponse).toString());
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		} finally {
			try {
				if (session != null) {
					session.flush();
					session.close();
				}
			} catch (Exception ex) {
				LOG.info("" + ex.getStackTrace(), ex);
			}
		}
		LOG.info("generateCSVFilesAndUploadToFTPServer schedular End....");
	}

//	SEED UID CODES REPORT FROM ALL PLANTS
	public void generateWeeklyReportOfSeedsUIDcodes() {
		Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
		LOG.info("\n\n---generateWeeklyReportOfSeedsUIDcodes scheduler started....");
		Session session = sessionFactory.openSession();
		try {
			apiService.generateSeedsUidCodesReport(session, reqOn, "scheduled");
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		} finally {
			try {
				if (session != null) {
					session.flush();
					session.close();
				}
			} catch (Exception ex) {
				LOG.info(ex.getCause(), ex);
			}
		}
		LOG.info("\n\ngenerateWeeklyReportOfCPUIDcodes scheduler end....");
	}
}
