package com.hanvika.services;

import java.io.File;
import java.io.FileOutputStream;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hanvika.components.MailService;
import com.hanvika.dto.SeedReportDTO;
import com.hanvika.hibernate.managers.SQLQueryManager;
import com.hanvika.hibernate.managers.SchedulerLogManager;
import com.hanvika.hibernate.models.SchedulerLog;
import com.hanvika.utils.DateUtils;
import com.hanvika.utils.ExcelUtils;
import com.hanvika.utils.FileUtils;

@Service
public class APIService {
	
	private static final Log LOG = LogFactory.getLog(APIService.class);
	@Autowired private Properties appConfig;
	@Autowired private MailService mailService;
	@Autowired SQLQueryManager sqlQueryManager;
	@Autowired private SchedulerLogManager schedulerLogManager;
	
	public SchedulerLog saveRequestLog(Timestamp reqOn, String schedName, String hitType) {
		try {
			SchedulerLog schedulerLog = new SchedulerLog();
			schedulerLog.setStartTimestamp(reqOn);
			schedulerLog.setSchedulerName(schedName);
			schedulerLog.setHitType(hitType);
			schedulerLogManager.saveOrUpdate(schedulerLog);
			return schedulerLog;
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
			return null;
		}
	}

	public void saveResponseLog(SchedulerLog schedulerLog, Timestamp respOn, String status, String remarks) {
		try {
			schedulerLog.setEndTimestamp(respOn);
			schedulerLog.setStatus(status);
			schedulerLog.setRemarks(remarks);
			schedulerLogManager.saveOrUpdate(schedulerLog);
		} catch (Exception e) {
			LOG.info(e.getCause(), e);
		}
	}
	
	public void generateSeedsUidCodesReport(Session session,Timestamp reqOn,String hitType) {
		
		LOG.info("================================================== ");
		SchedulerLog schedulerLog =null;
		try {
			schedulerLog = saveRequestLog(reqOn,"generateSeedsUidCodesReport", hitType);

			Workbook workbook = new SXSSFWorkbook();
		
			List<SeedReportDTO> seedPrimaryCodesList = sqlQueryManager.getTotalSeedCodes("PRIMARY","CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER","CENTRAL_DB_PRIMARY_PRODUCTION_DATA",session);
			LOG.info("seedPrimaryCodesList====>" + seedPrimaryCodesList.size());
			List<SeedReportDTO> seedPrimaryYearWiseList = sqlQueryManager.getYearWiseSeedCodes("PRIMARY","CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER","CENTRAL_DB_PRIMARY_PRODUCTION_DATA",session);
			LOG.info("seedPrimaryYearWiseList====>" + seedPrimaryYearWiseList.size());
			List<SeedReportDTO> seedPrimaryPlantWiseList = sqlQueryManager.getPlantWiseSeedCodes("PRIMARY","CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER","CENTRAL_DB_PRIMARY_PRODUCTION_DATA",session);
			LOG.info("seedPrimaryPlantWiseList====>" + seedPrimaryPlantWiseList.size());
			List<SeedReportDTO> seedPrimaryLineWiseList = sqlQueryManager.getLineWiseSeedCodes("PRIMARY","CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER","CENTRAL_DB_PRIMARY_PRODUCTION_DATA",session);
			LOG.info("seedPrimaryLineWiseList====>" + seedPrimaryLineWiseList.size());
//Sheet 1............			
			Sheet sheet1 = workbook.createSheet("SEED_PRIMARY");
			sheet1.setColumnWidth(0, 2000);
			sheet1.setColumnWidth(1, 4000);
			sheet1.setColumnWidth(2, 4000);
			sheet1.setColumnWidth(3, 4000);
			sheet1.setColumnWidth(4, 4000);
			sheet1.setColumnWidth(5, 4000);
			sheet1.setColumnWidth(6, 4000);
			sheet1.setColumnWidth(7, 4000);
			int currentRow1 = 1;
			
//Title 1 starts....	        
			String title1 = "SEED-Primary Total Codes";
			ExcelUtils.mergeCells(workbook, sheet1, sheet1.createRow(0), 0, "A1:E1", title1, true);
			
			LOG.info("title1-->" + title1);
			LOG.info("currentRow1-->" + currentRow1);
			
			Cell titleCell1 = sheet1.getRow(0).getCell(0);
			CellStyle titleCellStyle1 = titleCell1.getCellStyle();
			titleCellStyle1.setAlignment(CellStyle.ALIGN_CENTER);
			titleCell1.setCellStyle(titleCellStyle1);
			
			List<Object> headers1 = new ArrayList<>(Arrays.asList("CP_Seed", "Primary_Secondary","Generated_Codes","Synced_Codes","Unused_Codes"));
			ExcelUtils.createRows(workbook, sheet1, 1, headers1, true);
			currentRow1++;
			if (seedPrimaryCodesList != null && !seedPrimaryCodesList.isEmpty()) {
				for (SeedReportDTO dto : seedPrimaryCodesList) {
					List<Object> rowData = new ArrayList<>();
					rowData.add(dto.getCpSeed());
					rowData.add(dto.getPrimaryOrSecondary());
					rowData.add(dto.getGeneratedCodes());
					rowData.add(dto.getSyncedCodes());
					rowData.add(dto.getGeneratedCodes()-dto.getSyncedCodes());
					ExcelUtils.createRows(workbook, sheet1, currentRow1, rowData, false);
					currentRow1++;
				}
			} 
			currentRow1++;	
			
//Title 2 starts....	        
			String title2 = "SEED-Primary Year Wise Codes";
			Row titleRow2 = sheet1.createRow(currentRow1);
			ExcelUtils.mergeCells(workbook, sheet1, titleRow2, 0, "A" + (currentRow1 + 1) + ":F" + (currentRow1 + 1), title2, true);

			Cell titleCell2 = titleRow2.getCell(0);
			CellStyle titleCellStyle2 = titleCell2.getCellStyle();
			titleCellStyle2.setAlignment(CellStyle.ALIGN_CENTER);
			titleCell2.setCellStyle(titleCellStyle2);
			currentRow1++;
			
			List<Object> headers2 = new ArrayList<>(Arrays.asList("CP_Seed", "Primary_Secondary","Year","Generated_Codes","Synced_Codes","Unused_Codes"));
			ExcelUtils.createRows(workbook, sheet1, currentRow1, headers2, true);
			currentRow1++;
			if (seedPrimaryYearWiseList != null && !seedPrimaryYearWiseList.isEmpty()) {
				for (SeedReportDTO dto : seedPrimaryYearWiseList) {
					List<Object> rowData = new ArrayList<>();
					rowData.add(dto.getCpSeed());
					rowData.add(dto.getPrimaryOrSecondary());
					rowData.add(dto.getCodesYear());
					rowData.add(dto.getGeneratedCodes());
					rowData.add(dto.getSyncedCodes());
					rowData.add(dto.getGeneratedCodes()-dto.getSyncedCodes());
					ExcelUtils.createRows(workbook, sheet1, currentRow1, rowData, false);
					currentRow1++;
				}
			} 
			currentRow1++;	
		
//Title 3 starts....	        
			String title3 = "SEED-Primary Plant Wise Codes";
			Row titleRow3 = sheet1.createRow(currentRow1);
			ExcelUtils.mergeCells(workbook, sheet1, titleRow3, 0, "A" + (currentRow1 + 1) + ":G" + (currentRow1 + 1), title3, true);

			Cell titleCell3 = titleRow3.getCell(0);
			CellStyle titleCellStyle3 = titleCell3.getCellStyle();
			titleCellStyle3.setAlignment(CellStyle.ALIGN_CENTER);
			titleCell3.setCellStyle(titleCellStyle3);
			currentRow1++;
			
			List<Object> headers3 = new ArrayList<>(Arrays.asList("CP_Seed", "Primary_Secondary","Year","Plant_Name","Generated_Codes","Synced_Codes","Unused_Codes"));
			ExcelUtils.createRows(workbook, sheet1, currentRow1, headers3, true);
			currentRow1++;
			if (seedPrimaryPlantWiseList != null && !seedPrimaryPlantWiseList.isEmpty()) {
				for (SeedReportDTO dto : seedPrimaryPlantWiseList) {
					List<Object> rowData = new ArrayList<>();
					rowData.add(dto.getCpSeed());
					rowData.add(dto.getPrimaryOrSecondary());
					rowData.add(dto.getCodesYear());
					rowData.add(dto.getPlantName());
					rowData.add(dto.getGeneratedCodes());
					rowData.add(dto.getSyncedCodes());
					rowData.add(dto.getGeneratedCodes()-dto.getSyncedCodes());
					ExcelUtils.createRows(workbook, sheet1, currentRow1, rowData, false);
					currentRow1++;
				}
			} 
			currentRow1++;	
			
//Title 3a starts....	        
			String title3a = "SEED-Primary Line Wise Codes";
			Row titleRow3a = sheet1.createRow(currentRow1);
			ExcelUtils.mergeCells(workbook, sheet1, titleRow3a, 0, "A" + (currentRow1 + 1) + ":H" + (currentRow1 + 1), title3a, true);

			Cell titleCell3a = titleRow3a.getCell(0);
			CellStyle titleCellStyle3a = titleCell3a.getCellStyle();
			titleCellStyle3a.setAlignment(CellStyle.ALIGN_CENTER);
			titleCell3a.setCellStyle(titleCellStyle3a);
			currentRow1++;
			
			List<Object> headers3a = new ArrayList<>(Arrays.asList("CP_Seed", "Primary_Secondary","Year","Plant_Name","Line_Name","Generated_Codes","Synced_Codes","Unused_Codes"));
			ExcelUtils.createRows(workbook, sheet1, currentRow1, headers3a, true);
			currentRow1++;
			if (seedPrimaryLineWiseList != null && !seedPrimaryLineWiseList.isEmpty()) {
				for (SeedReportDTO dto : seedPrimaryLineWiseList) {
					List<Object> rowData = new ArrayList<>();
					rowData.add(dto.getCpSeed());
					rowData.add(dto.getPrimaryOrSecondary());
					rowData.add(dto.getCodesYear());
					rowData.add(dto.getPlantName());
					rowData.add(dto.getLineName());
					rowData.add(dto.getGeneratedCodes());
					rowData.add(dto.getSyncedCodes());
					rowData.add(dto.getGeneratedCodes()-dto.getSyncedCodes());
					ExcelUtils.createRows(workbook, sheet1, currentRow1, rowData, false);
					currentRow1++;
				}
			} 
						
			List<SeedReportDTO> seedSecondaryCodesList = sqlQueryManager.getTotalSeedCodes("SECONDARY","CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER","CENTRAL_DB_SECONDARY_PRODUCTION_DATA",session);
			LOG.info("seedSecondaryCodesList====>" + seedSecondaryCodesList.size());
			List<SeedReportDTO> seedSecondaryYearWiseList = sqlQueryManager.getYearWiseSeedCodes("SECONDARY","CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER","CENTRAL_DB_SECONDARY_PRODUCTION_DATA",session);
			LOG.info("seedSecondaryYearWiseList====>" + seedSecondaryYearWiseList.size());
			List<SeedReportDTO> seedSecondaryPlantWiseList = sqlQueryManager.getPlantWiseSeedCodes("SECONDARY","CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER","CENTRAL_DB_SECONDARY_PRODUCTION_DATA",session);
			LOG.info("seedSecondaryPlantWiseList====>" + seedSecondaryPlantWiseList.size());
	 //		List<SeedReportDTO> seedSecondaryLineWiseList = sqlQueryManager.getLineWiseSeedCodes("SECONDARY","CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER","CENTRAL_DB_SECONDARY_PRODUCTION_DATA",session);
	 //	    LOG.info("seedSecondaryLineWiseList====>" + seedSecondaryLineWiseList.size());
			
//Sheet 2............			
			Sheet sheet2 = workbook.createSheet("SEED_SECONDARY");
			sheet2.setColumnWidth(0, 2000);
			sheet2.setColumnWidth(1, 4000);
			sheet2.setColumnWidth(2, 4000);
			sheet2.setColumnWidth(3, 4000);
			sheet2.setColumnWidth(4, 4000);
			sheet2.setColumnWidth(5, 4000);
			sheet2.setColumnWidth(6, 4000);
			sheet2.setColumnWidth(7, 4000);
			int currentRow2 = 1;
			
//Title 4 starts....	        
			String title4 = "SEED-Secondary Total Codes";
			ExcelUtils.mergeCells(workbook, sheet2, sheet2.createRow(0), 0, "A1:E1", title4, true);
			
			LOG.info("title4-->" + title4);
			LOG.info("currentRow2-->" + currentRow2);
			
			Cell titleCell4 = sheet2.getRow(0).getCell(0);
			CellStyle titleCellStyle4 = titleCell4.getCellStyle();
			titleCellStyle4.setAlignment(CellStyle.ALIGN_CENTER);
			titleCell4.setCellStyle(titleCellStyle4);
			//currentRow2++;
			
			List<Object> headers4 = new ArrayList<>(Arrays.asList("CP_Seed", "Primary_Secondary","Generated_Codes","Synced_Codes","Unused_Codes"));
			ExcelUtils.createRows(workbook, sheet2, currentRow2, headers4, true);
			currentRow2++;
			if (seedSecondaryCodesList != null && !seedSecondaryCodesList.isEmpty()) {
				for (SeedReportDTO dto : seedSecondaryCodesList) {
					List<Object> rowData = new ArrayList<>();
					rowData.add(dto.getCpSeed() != null ? dto.getCpSeed() : "");
					rowData.add(dto.getPrimaryOrSecondary() != null ? dto.getPrimaryOrSecondary() : "");
					rowData.add(dto.getGeneratedCodes());
					rowData.add(dto.getSyncedCodes());
					rowData.add(dto.getGeneratedCodes()-dto.getSyncedCodes());
					ExcelUtils.createRows(workbook, sheet2, currentRow2, rowData, false);
					currentRow2++;
				}
			} 
			currentRow2++;	
			
//Title 5 starts....	        
			String title5 = "SEED-Secondary Year Wise Codes";
			Row titleRow5 = sheet2.createRow(currentRow2);
			ExcelUtils.mergeCells(workbook, sheet2, titleRow5, 0, "A" + (currentRow2 + 1) + ":F" + (currentRow2 + 1), title5, true);

			Cell titleCell5 = titleRow5.getCell(0);
			CellStyle titleCellStyle5 = titleCell5.getCellStyle();
			titleCellStyle5.setAlignment(CellStyle.ALIGN_CENTER);
			titleCell5.setCellStyle(titleCellStyle5);
			currentRow2++;
			
			List<Object> headers5 = new ArrayList<>(Arrays.asList("CP_Seed", "Primary_Secondary","Year","Generated_Codes","Synced_Codes","Unused_Codes"));
			ExcelUtils.createRows(workbook, sheet2, currentRow2, headers5, true);
			currentRow2++;
			if (seedSecondaryYearWiseList != null && !seedSecondaryYearWiseList.isEmpty()) {
				for (SeedReportDTO dto : seedSecondaryYearWiseList) {
					List<Object> rowData = new ArrayList<>();
					rowData.add(dto.getCpSeed() != null ? dto.getCpSeed() : "");
					rowData.add(dto.getPrimaryOrSecondary() != null ? dto.getPrimaryOrSecondary() : "");
					rowData.add(dto.getCodesYear());
					rowData.add(dto.getGeneratedCodes());
					rowData.add(dto.getSyncedCodes());
					rowData.add(dto.getGeneratedCodes()-dto.getSyncedCodes());
					ExcelUtils.createRows(workbook, sheet2, currentRow2, rowData, false);
					currentRow2++;
				}
			} 
			currentRow2++;			

//Title 6 starts....	        
			String title6 = "SEED-Secondary Plant Wise Codes";
			Row titleRow6 = sheet2.createRow(currentRow2);
			ExcelUtils.mergeCells(workbook, sheet2, titleRow6, 0, "A" + (currentRow2 + 1) + ":G" + (currentRow2 + 1), title6, true);

			Cell titleCell6 = titleRow6.getCell(0);
			CellStyle titleCellStyle6 = titleCell6.getCellStyle();
			titleCellStyle6.setAlignment(CellStyle.ALIGN_CENTER);
			titleCell6.setCellStyle(titleCellStyle6);
			currentRow2++;
			
			List<Object> headers6 = new ArrayList<>(Arrays.asList("CP_Seed", "Primary_Secondary","Year","Plant_Name","Generated_Codes","Synced_Codes","Unused_Codes"));
			ExcelUtils.createRows(workbook, sheet2, currentRow2, headers6, true);
			currentRow2++;
			if (seedSecondaryPlantWiseList != null && !seedSecondaryPlantWiseList.isEmpty()) {
				for (SeedReportDTO dto : seedSecondaryPlantWiseList) {
					List<Object> rowData = new ArrayList<>();
					rowData.add(dto.getCpSeed() != null ? dto.getCpSeed() : "");
					rowData.add(dto.getPrimaryOrSecondary() != null ? dto.getPrimaryOrSecondary() : "");
					rowData.add(dto.getCodesYear());
					rowData.add(dto.getPlantName());
					rowData.add(dto.getGeneratedCodes());
					rowData.add(dto.getSyncedCodes());
					rowData.add(dto.getGeneratedCodes()-dto.getSyncedCodes());
					ExcelUtils.createRows(workbook, sheet2, currentRow2, rowData, false);
					currentRow2++;
				}
			} 

			String subject = "SEED UID Code Weekly Report";
			String content = " Hi Sir, <br/><br/> Please click the below link to download the Report"+".  <br/><br/>" + appConfig.getProperty("REPORTS_DOWNLOAD_PATH");			
		  	
			LOG.info("EXCEL_UPLOAD_PATH------------->"+appConfig.getProperty("REPORTS_UPLOAD_PATH"));

		        if (FileUtils.createDirs(appConfig.getProperty("REPORTS_UPLOAD_PATH"))) 
			  	{
					String filePath = appConfig.getProperty("REPORTS_UPLOAD_PATH") + "SEED_Production_UID_Codes_Report.xlsx";
					LOG.info("filePath------------->" + filePath);
					File file = new File(filePath);
					FileOutputStream outputStream = new FileOutputStream(file);
					workbook.write(outputStream);
					outputStream.close();
					
					String address = appConfig.getProperty("REPORT_EMAIL_IDS");
					String address12 = appConfig.getProperty("REPORT_EMAIL_IDS_CCADDRESS");
					
					String[] toAddresses = address.split(",");
					String[] ccAddresses = address12.split(",");
					String[] fileNameArr = filePath.split("/");
					content = content + fileNameArr[fileNameArr.length - 1] + appConfig.getProperty("REPORT_MAIL_CONTENT2");

					LOG.info("content------------->"+content);
					mailService.sendMail(toAddresses, ccAddresses, subject, content, null, null);
					LOG.info("THE END*+-------->");
				}

		        Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
				saveResponseLog(schedulerLog,respOn,"SUCCESS","");
			} catch (Exception e) {
				LOG.error("Error generating report", e);
				Timestamp respOn = DateUtils.getCurrentSystemTimestamp();
				saveResponseLog(schedulerLog,respOn,"FAILURE","Error");
			}
	
	}
}
