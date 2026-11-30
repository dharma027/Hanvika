package com.hanvika.controllers.excelImport;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.hanvika.dto.ResponseDTO;

@RestController
@RequestMapping(value = "/rest")
public class ExcelImportController {
	private static final Log LOG = LogFactory.getLog(ExcelImportController.class);

	@Autowired
	private ExcelImportService impotrtService;

	@RequestMapping(value = "/insertExcelData", method = RequestMethod.POST)
	public ResponseDTO uploadExcel(@RequestParam("file") MultipartFile file,
			@RequestParam("tableName") String tableName) throws Exception {
		if (file == null || file.isEmpty()) {
			throw new UserDefinedException("Invalid File", "No file uploaded");
		}
		if (tableName == null || tableName.trim().isEmpty() || !tableName.matches("^[a-zA-Z0-9_]+$")) {
			throw new UserDefinedException("Invalid Table Name",
					"Table name must contain only alphanumeric characters and underscores");
		}
		LOG.info("Uploading file: " + file.getOriginalFilename() + " to table: " + tableName);
		try {
			return impotrtService.insertExcelData(file, tableName);
		} catch (UserDefinedException e) {
			LOG.error("Error processing file: " + e.getMessage(), e);
			throw e;
		} catch (Exception e) {
			LOG.error("Unexpected error processing file: " + e.getMessage(), e);
			throw new UserDefinedException("Server Error", "Failed to process file: " + e.getMessage());
		}
	}

}
