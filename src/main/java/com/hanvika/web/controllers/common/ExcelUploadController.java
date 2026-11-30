package com.hanvika.web.controllers.common;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Properties;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.hanvika.components.MailService;
import com.hanvika.hibernate.common.HibernateDao;
import com.hanvika.hibernate.managers.UniqueCodePrintedDataDetailsExcelManager;
import com.hanvika.utils.FileUtils;
import com.hanvika.web.services.TextUploadThreadService;


@RestController
@RequestMapping(value = "/uploadExcel")
public class ExcelUploadController
{
    private static final Log LOG = LogFactory.getLog(ExcelUploadController.class);

    @Value("#{appConfig['EXCEL_UPLOAD_PATH']}")
   	private String excelUploadPath;
       
   	@Autowired
   	@Qualifier("hibernateDao")
   	protected HibernateDao hibernateDao;
   	@Autowired
   	private Properties appConfig;
   	
   	@Autowired
   	private MailService mailService;
   	
   	@Autowired
   	private UniqueCodePrintedDataDetailsExcelManager uniqueCodePrintedDataDetailsExcelManager;
     
  
    public String nullValidateFormatter(int row, int cell)
    {
        return String.format("{\"success\":false,\"data\":{\"result\":\"Invalid Data. The Data should not be empty for Row %d : Cell %d\"}}", row, cell);
    }

    public String objectValidateFormatter(String object, int row, int cell)
    {
        return String.format("{\"success\":false,\"data\":{\"result\":\"Invalid Data. The " + object + " doesnot exist for Row %d : Cell %d\"}}", row, cell);
    }

    public String exceptionMsgFormatter(String message)
    {
        return String.format("{\"success\":false,\"data\":{\"result\":\"Remote Exception %d\"}}", message);
    }

    public String masterDataValidateFormatter(String masterData, int row, int cell)
    {
        return String.format("{\"success\":false,\"data\":{\"result\":\"Invalid Data. The Data must be " + masterData + " for Row %d : Cell %d\"}}", row, cell);
    }

    @SuppressWarnings("unused")
    public static boolean isNumericDoubleVal(String str)  
    {  
      try  
      {  
        double d = Double.parseDouble(str);  
      }  
      catch(NumberFormatException nfe)  
      {  
        return false;  
      }  
      return true;  
    }
    public static boolean isNegativeNumericDoubleVal(String str)  
    {  
      try  
      {  
        double d = Double.parseDouble(str);  
        if(d>0){
            return true;  
        }
        else{
            return false;  
        }
      }  
      catch(NumberFormatException nfe)  
      {  
        return false;  
      }  
      
    }
    @SuppressWarnings("unused")
    public static boolean isNumericLongVal(String str)  
    {  
      try  
      {  
          Long d = Long.parseLong(str);  
      }  
      catch(NumberFormatException nfe)  
      {  
        return false;  
      }  
      return true;  
    }
    
    public boolean isThisDateValid(String dateToValidate, String dateFromat){

        if(dateToValidate == null){
            return false;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(dateFromat);
        sdf.setLenient(false);

        try {

            //if not valid, it will throw ParseException new java.sql.Date(dateToValidate.getTime());
            //Date date = new java.sql.Date(sdf.parse(dateToValidate).getTime());
            java.util.Date date = sdf.parse(dateToValidate);
            Date dateToSend = new Date(date.getTime());
            LOG.info("date by Excel :"+dateToSend);
        } catch (Exception e) {
            LOG.info(e.getCause());
            e.printStackTrace();
            return false;
        }

        return true;
    }
    public Date getValidDate(String dateToValidate, String dateFromat){

        SimpleDateFormat sdf = new SimpleDateFormat(dateFromat);
        sdf.setLenient(false);

        try {

            //if not valid, it will throw ParseException
            java.util.Date date = sdf.parse(dateToValidate);
            Date dateToSend = new Date(date.getTime());
            
            /*
            
            Date date = new java.sql.Date(sdf.parse(dateToValidate).getTime());
            String dateVal = date.getDate()+"-"+date.getMonth()+"-"+date.getYear();
            Date date1 = new Date(dateVal);
            date = sdf.format(date);
            LOG.info("date by Excel1 :"+date);*/
            return dateToSend;
        } catch (Exception e) {
            LOG.info(e.getCause());
            e.printStackTrace();
            return null;
        }
    }
    
    @RequestMapping(value = "/uploadPrintedData", method = RequestMethod.POST)
   	public String uploadPrintedData(@RequestBody MultipartFile multipartFile, HttpServletRequest request,
   			HttpServletResponse response) throws IOException {
   		try {
   			LOG.info("------> uploadPrintedData <----------------");
   			if (multipartFile != null) {
   				if (FileUtils.createDirs(excelUploadPath)) {
   					
   					String filePath = excelUploadPath + System.currentTimeMillis() + "_"+ multipartFile.getOriginalFilename().replace(" ", "_");
   					File file = new File(filePath);
   					FileOutputStream fos = new FileOutputStream(file);
   					fos.write(multipartFile.getBytes());
   					fos.close();

   					FileInputStream in = new FileInputStream(file);
   					LOG.info("file.length:" + file.length());
   				//	CSVReader reader = new CSVReader(new FileReader(filePath));
   					Workbook workbook = WorkbookFactory.create(in);
   					Sheet sheet = workbook.getSheetAt(0);
   					int rows = sheet.getPhysicalNumberOfRows();
   					LOG.info("rows:" + rows);
   					if (rows < 2) {
   						return "{\"success\":false,\"data\":{\"result\":\"Please enter data in excel sheet\"}}";
   					} else {
   					//	String emailId = ThreadLocalData.get().getEmailId();
   						
   						TextUploadThreadService service = new TextUploadThreadService();
   						service.setFile(file);
   						service.setFilePath(filePath);
   					//	service.setEmailId(emailId);
   						service.setHibernateDao(hibernateDao);
   						service.setMailService(mailService);
   						service.setAppConfig(appConfig);
   						service.setUniqueCodePrintedDataDetailsExcelManager(uniqueCodePrintedDataDetailsExcelManager);
   						service.start();
   						 
   						return "{\"success\":true,\"message\":\"\"Successfully Excel Uploaded\"data\":{\"result\":\" We are processing your request. The report will be sent through mail to ";
   					}
   				} else {
   					return "{\"success\":false,\"message\":\"File Path Doesn't Exist.\"}";
   				}
   			}
   			return "{\"success\":false,\"message\":\"Not a File.\"}";
   		} catch (Exception e) {
   			LOG.info(e.getCause(), e);
   			return "{\"success\":false,\"message\":\"Remote Exception.\"}";
   		}
   	}
}
