package com.hanvika.web.services;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Properties;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.hibernate.Session;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.hanvika.components.MailService;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.managers.UniqueCodePrintedDataDetailsExcelManager;
import com.hanvika.hibernate.models.CentralDB_UniqueCodeMaster;
import com.hanvika.utils.DateUtils;

@Service
@Scope("prototype")
public class TextUploadThreadService extends Thread {
	private static final Log LOG = LogFactory.getLog(TextUploadThreadService.class);

	protected HibernateDao hibernateDao;
	private File file;
	private String filePath;
	private String emailId;
	private MailService mailService;
	private Properties appConfig;
	private UniqueCodePrintedDataDetailsExcelManager uniqueCodePrintedDataDetailsExcelManager;

	public HibernateDao getHibernateDao() {
		return hibernateDao;
	}

	public void setHibernateDao(HibernateDao hibernateDao) {
		this.hibernateDao = hibernateDao;
	}

	public File getFile() {
		return file;
	}

	public void setFile(File file) {
		this.file = file;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public MailService getMailService() {
		return mailService;
	}

	public void setMailService(MailService mailService) {
		this.mailService = mailService;
	}

	public Properties getAppConfig() {
		return appConfig;
	}

	public void setAppConfig(Properties appConfig) {
		this.appConfig = appConfig;
	}

	public UniqueCodePrintedDataDetailsExcelManager getUniqueCodePrintedDataDetailsExcelManager() {
		return uniqueCodePrintedDataDetailsExcelManager;
	}

	public void setUniqueCodePrintedDataDetailsExcelManager(
			UniqueCodePrintedDataDetailsExcelManager uniqueCodePrintedDataDetailsExcelManager) {
		this.uniqueCodePrintedDataDetailsExcelManager = uniqueCodePrintedDataDetailsExcelManager;
	}

	/* Using this thread we are uploading text File
	 * (non-Javadoc)
	 * @see java.lang.Thread#run()
	 */
	@SuppressWarnings({ "unused" })
	@Override
	public void run() {
		String mailMessage = "";
		Session session = hibernateDao.openSession();

		try {
			InputStream in = new FileInputStream(file);
			Workbook workbook = WorkbookFactory.create(in);
			{
				Sheet sheet = workbook.getSheetAt(0);
				int rows = sheet.getPhysicalNumberOfRows();
				LOG.info("rows:" + rows);
				if (rows < 2) {
//                    return "{\"success\":false,\"data\":{\"result\":\"Please enter data in excel sheet\"}}";
				} else {
					long updatedRecords = 0;
					long errorRecords = 0;
					boolean flag = false;
					FileOutputStream fileOutputStream = new FileOutputStream(file);
					LOG.info("ExcelUploadController:::process Plantex::::Loop Started...");
					long startTime = System.currentTimeMillis();
					LOG.info("startTime:" + startTime);

					CellStyle cellStyle = workbook.createCellStyle();
					cellStyle.setBorderBottom(CellStyle.BORDER_THIN);
					cellStyle.setBorderTop(CellStyle.BORDER_THIN);
					cellStyle.setBorderRight(CellStyle.BORDER_THIN);
					cellStyle.setBorderLeft(CellStyle.BORDER_THIN);
					cellStyle.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
					cellStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
					cellStyle.setAlignment(CellStyle.ALIGN_CENTER);
					Font font = workbook.createFont();
					font.setFontName("Calibri");
					font.setFontHeightInPoints((short) 11);
					font.setColor(IndexedColors.RED.getIndex());
					cellStyle.setFont(font);

					Row headingRow = sheet.getRow(0);
					Cell cell = headingRow.createCell(17);
					cell.setCellStyle(cellStyle);
					cell.setCellValue("Remarks");

					int rowIndex = 1;
					for (rowIndex = 1; rowIndex < rows; rowIndex++) {
						Row row = sheet.getRow(rowIndex);

						if (row.getCell(0) != null) {
							row.getCell(0).setCellType(Cell.CELL_TYPE_STRING);
						}
						String companyName = row.getCell(0) != null ? row.getCell(0).getStringCellValue().trim() : "";

						if (row.getCell(1) != null) {
							row.getCell(1).setCellType(Cell.CELL_TYPE_STRING);
						}
						String companyCode = row.getCell(1) != null ? row.getCell(1).getStringCellValue().trim() : "";

						if (row.getCell(2) != null) {
							row.getCell(2).setCellType(Cell.CELL_TYPE_STRING);
						}
						String lineName = row.getCell(2) != null ? row.getCell(2).getStringCellValue().trim() : "";
						if (row.getCell(3) != null) {
							row.getCell(3).setCellType(Cell.CELL_TYPE_STRING);
						}
						String lineNumber = row.getCell(3) != null ? row.getCell(3).getStringCellValue().trim() : "";

						if (row.getCell(4) != null) {
							row.getCell(4).setCellType(Cell.CELL_TYPE_NUMERIC);
						}
						int lotNumber = (int) (row.getCell(4) != null ? row.getCell(4).getNumericCellValue() : 0);

						if (row.getCell(5) != null) {
							row.getCell(5).setCellType(Cell.CELL_TYPE_STRING);
						}
						String plantNumber = row.getCell(5) != null ? row.getCell(5).getStringCellValue().trim() : "";

						if (row.getCell(6) != null) {
							row.getCell(6).setCellType(Cell.CELL_TYPE_STRING);
						}
						String plantName = row.getCell(6) != null ? row.getCell(6).getStringCellValue().trim() : "";

						if (row.getCell(7) != null) {
							row.getCell(7).setCellType(Cell.CELL_TYPE_STRING);
						}
						String randomNumber = (row.getCell(7) != null ? row.getCell(7).getStringCellValue().trim()
								: "");

						if (row.getCell(8) != null) {
							row.getCell(8).setCellType(Cell.CELL_TYPE_NUMERIC);
						}
						long serialNumber = (long) (row.getCell(8) != null ? row.getCell(8).getNumericCellValue() : 0);

						if (row.getCell(9) != null) {
							row.getCell(9).setCellType(Cell.CELL_TYPE_STRING);
						}
						String uidCode = row.getCell(9) != null ? row.getCell(9).getStringCellValue().trim() : "";
						if (row.getCell(10) != null) {
							row.getCell(10).setCellType(Cell.CELL_TYPE_BOOLEAN);
						}

						Boolean used = (Boolean) (row.getCell(10) != null ? row.getCell(10).getBooleanCellValue() : 0);

						if (row.getCell(11) != null) {
							row.getCell(11).setCellType(Cell.CELL_TYPE_NUMERIC);
						}
						int version = (int) (row.getCell(11) != null ? row.getCell(11).getNumericCellValue() : 1);

						if (row.getCell(12) != null) {
							row.getCell(12).setCellType(Cell.CELL_TYPE_NUMERIC);
						}
						int year = (int) (row.getCell(12) != null ? row.getCell(12).getNumericCellValue() : 0);

						if (row.getCell(13) != null) {
							row.getCell(13).setCellType(Cell.CELL_TYPE_NUMERIC);
						}
						int uniqueCodeLotNo = (int) (row.getCell(13) != null ? row.getCell(13).getNumericCellValue()
								: 0);

						if ((serialNumber == 0) || (companyName == null || companyName.equalsIgnoreCase(""))
								|| (companyCode == null || companyCode.equalsIgnoreCase(""))
								|| (plantName == null || plantName.equalsIgnoreCase(""))
								|| (plantNumber == null || plantNumber.equalsIgnoreCase(""))
								|| (lineName == null || lineName.equalsIgnoreCase(""))
								|| (lineNumber == null || lineNumber.equalsIgnoreCase(""))
								|| (randomNumber == null || randomNumber.equalsIgnoreCase(""))

								|| (uidCode == null || uidCode.equalsIgnoreCase(""))) {
							row.createCell(17).setCellValue(
									"Invalid Data. The Data should not be empty for Row " + rowIndex + " ");
							LOG.info("Invalid Data. The Data should not be empty for Row " + rowIndex + " .");
							flag = true;
							errorRecords++;
							continue;
						} else {
							LOG.info(
									"Entering into Else Condition  ===>  " + uidCode + " Serial No==> " + serialNumber);
							long count = uniqueCodePrintedDataDetailsExcelManager.getSerialNoAndUidCode(session,
									serialNumber, uidCode);
							LOG.info("count===>  " + count);
							if (count == 0) {
								LOG.info("Insert DB" + companyName);
								CentralDB_UniqueCodeMaster textDataTable = new CentralDB_UniqueCodeMaster();
								textDataTable.setCustomerName(companyName);
								textDataTable.setCustomerCode(companyCode);
								textDataTable.setLineName(lineName);
								textDataTable.setLineNumber(lineNumber);
								textDataTable.setLotNumber(lotNumber);
								textDataTable.setPlantname(plantName);
								textDataTable.setPlantNumber(plantNumber);
								textDataTable.setRandomNumber(randomNumber);
								textDataTable.setSerialNumber(serialNumber);
								textDataTable.setStatus("");
								textDataTable.setUidCode(uidCode);
								textDataTable.setUsed(used);
								textDataTable.setVersion(version);
								textDataTable.setYear(year);
								textDataTable.setYearOfUsage(0);
								textDataTable.setUsedDate(null);
								textDataTable.setType("Upload Excel");

								textDataTable.setCreatedOn(DateUtils.getCurrentSystemTimestamp());
								textDataTable.setActive(true);
								LOG.info("DATA ===> " + textDataTable.toString());

								session.saveOrUpdate(textDataTable);
								row.createCell(17).setCellValue("Success");
								updatedRecords++;
							} else {
								row.createCell(17).setCellValue("Already Record exist");
							}
						}

					}

					session.flush();
					if (file.canWrite()) {
						workbook.write(fileOutputStream);
					}
					fileOutputStream.close();
					long endTime = System.currentTimeMillis();
					LOG.info("endTime:" + endTime);
					LOG.info("ExcelUploadController:::UIDCODES::::Loop ended...");
					LOG.info("Time taken in milliseconds:" + (endTime - startTime));
					if (flag) {
						mailMessage += " Successfully updated " + updatedRecords + " records." + " We found issues in "
								+ errorRecords + " records." + " Please download the file and verify it. <br/> <br/> "
								+ appConfig.getProperty("EXCEL_UPLOAD_PATH") + file.getName();
					} else {
						mailMessage += " Successfully updated " + updatedRecords + " records. Please download and check"
								+ appConfig.getProperty("EXCEL_UPLOAD_PATH") + file.getName();
					}
				}
			}

		} catch (Exception e) {
			LOG.info(e.getStackTrace(), e);
			mailMessage += "Exception occured while uploading . Please download the file and verify it. <br/><br/>"
					+ appConfig.getProperty("EXCEL_UPLOAD_PATH") + file.getName();
		} finally {
			try {
				if (session != null)
					session.close();
			} catch (Exception ex) {
				LOG.info(ex.getMessage(), ex);
			}
		}
	}
}
