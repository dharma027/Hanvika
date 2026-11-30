package com.hanvika.controllers;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Random;
import java.util.UUID;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.hanvika.hibernate.managers.SecondaryPrintedDataDetailsSyncManager;
import com.hanvika.hibernate.models.SecondaryPrintedDataDetailsSync;
import com.hanvika.services.APIService;
import com.hanvika.utils.DateUtils;

@RestController
@RequestMapping(value = "/rest/webAPI")
public class APIController {
	private static final Log LOG = LogFactory.getLog(APIController.class);
	
	@Autowired private APIService apiService;
	@Autowired private SessionFactory sessionFactory;
	@Autowired private SecondaryPrintedDataDetailsSyncManager secondaryPrintedDataDetailsSyncManager;
    public void setSessionFactory(SessionFactory sessionFactory) {
		this.sessionFactory = sessionFactory;
	}
	
	@RequestMapping(value = "/generateSeedsUidCodesReport", method = RequestMethod.GET) 
	public void generateSeedsUidCodesReport() {
		Timestamp reqOn = DateUtils.getCurrentSystemTimestamp();
		LOG.info("==generateSeedsUidCodesReport==");
		Session session = sessionFactory.openSession();
		try {
			apiService.generateSeedsUidCodesReport(session, reqOn, "manual");
		} catch (Exception e) {
			LOG.info("Exception===> " + e.getStackTrace(), e);
		}
		finally {
			try {
				if(session != null) {
					  session.flush(); session.close(); 
				}
			}catch(Exception ex)
			{
				LOG.info(ex.getCause(), ex);
			}
		}
	}
	
	
	@RequestMapping(value = "/insertSecondaryTestRecords", method = RequestMethod.POST)
	public String insertSecondaryTestRecords() {
	    LOG.info("insertSecondaryTestRecords:::");
	    Timestamp now = new Timestamp(System.currentTimeMillis());
	    Random random = new Random();

	    for (int i = 1; i <= 1000; i++) {
	        SecondaryPrintedDataDetailsSync record = new SecondaryPrintedDataDetailsSync();

	        record.setCreatedOn(now);
	        record.setUrl("http://example.com/secondary/" + UUID.randomUUID());

	        record.setCodesYear(String.valueOf(2020 + random.nextInt(6))); // 2020�2025
	        record.setIsSync(random.nextBoolean());

	        record.setMrp(BigDecimal.valueOf(1000 + random.nextInt(2001))); // 
	        record.setPlantCode("P" + (1 + random.nextInt(3))); // P1, P2, P3
	        record.setPrintJobId(UUID.randomUUID().toString());

	        record.setPrintedCodeSyncOn(now);
	        record.setPrintedOn(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(randomPastTimestamp()));
	        record.setPrintedPlantCode("P" + (1 + random.nextInt(3)));

	        record.setSerialNumber(100000000L + random.nextInt(900000000));
	        record.setStatus("Printed");
	        record.setTotalNetWeight(BigDecimal.valueOf(20 + random.nextInt(31))); // 20�50

	        record.setUidCode("UID_" + UUID.randomUUID());

	        record.setBatchNumber(generateBatchNumber());

	       // record.setDateOfTest(null);
	        record.setActive(true);
	        record.setLineCode("P" + (1 + random.nextInt(3)) + "L" + (1 + random.nextInt(5)));

	        // Save using manager
	        secondaryPrintedDataDetailsSyncManager.saveOrUpdate(record);
	    }

	    return "Inserted 1000 randomized secondary test records successfully";
	}

	// Helper methods
	private Timestamp randomPastTimestamp() {
	    long now = System.currentTimeMillis();
	    long offset = (long) (Math.random() * 365L * 24 * 60 * 60 * 1000); // up to 1 year ago
	    return new Timestamp(now - offset);
	}

	private Timestamp randomFutureTimestamp() {
	    long now = System.currentTimeMillis();
	    long offset = (long) (Math.random() * 365L * 24 * 60 * 60 * 1000); // up to 1 year in future
	    return new Timestamp(now + offset);
	}

	private String randomCropName() {
	    String[] crops = {"Research Paddy", "Hybrid Maize", "Wheat", "Cotton", "Sorghum"};
	    return crops[new Random().nextInt(crops.length)];
	}

	private String randomVarietyName() {
	    String[] varieties = {"Dilkhush", "Golden Star", "Super Yield", "Green Field", "Agro Prime"};
	    return varieties[new Random().nextInt(varieties.length)];
	}

	private String generateBatchNumber() {
	    int year = 2020 + new Random().nextInt(6);
	    int month = 1 + new Random().nextInt(12);
	    int day = 1 + new Random().nextInt(28);
	    return String.format("%02d%02d%02d", year % 100, month, day);
	}


	
}
