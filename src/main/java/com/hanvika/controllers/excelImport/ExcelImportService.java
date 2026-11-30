package com.hanvika.controllers.excelImport;

import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.sql.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hanvika.dto.ResponseDTO;

import au.com.bytecode.opencsv.CSVReader;

@Service
public class ExcelImportService {
	private static final Log LOG = LogFactory.getLog(ExcelImportService.class);
	private static final int BATCH_SIZE = 1000;

	@Autowired
	private DataSource dataSource;

	// Class to hold column metadata
	private static class ColumnInfo {
		String name;
		String type;
		int length; // For VARCHAR/CHAR columns

		ColumnInfo(String name, String type, int length) {
			this.name = name;
			this.type = type;
			this.length = length;
		}

		@Override
		public String toString() {
			return name + "(" + type + "," + length + ")";
		}
	}

	public ResponseDTO insertExcelData(MultipartFile file, String tableName) throws Exception {
		ResponseDTO response = new ResponseDTO();
		String fileName = file.getOriginalFilename().toLowerCase();
		if (fileName.endsWith(".xlsx") || fileName.endsWith(".xls")) {
			insertExcel(file, tableName);
			LOG.info("Processed Excel file: " + fileName);
		} else if (fileName.endsWith(".csv")) {
			insertCSV(file, tableName);
			LOG.info("Processed CSV file: " + fileName);
		} else {
			throw new UserDefinedException("Invalid File Type",
					"Only Excel (.xls, .xlsx) or CSV (.csv) files are supported");
		}
		response.setStatusCode("200");
		response.setMessage("File data inserted into table " + tableName);
		return response;
	}

	// Check if table exists
	private boolean tableExists(String tableName) throws Exception {
		try (Connection conn = dataSource.getConnection()) {
			DatabaseMetaData metaData = conn.getMetaData();
			try (ResultSet rs = metaData.getTables(null, null, tableName.toUpperCase(), new String[] { "TABLE" })) {
				return rs.next();
			}
		}
	}

	// Fetch table columns and their types (excluding ID)
	private List<ColumnInfo> getTableColumns(String tableName) throws Exception {
		List<ColumnInfo> columns = new ArrayList<>();
		try (Connection conn = dataSource.getConnection()) {
			DatabaseMetaData metaData = conn.getMetaData();
			try (ResultSet rs = metaData.getColumns(null, null, tableName.toUpperCase(), null)) {
				while (rs.next()) {
					String columnName = rs.getString("COLUMN_NAME").toUpperCase();
					if (!columnName.equals("ID")) {
						String columnType = rs.getString("TYPE_NAME");
						int columnSize = rs.getInt("COLUMN_SIZE");
						columns.add(new ColumnInfo(columnName, columnType, columnSize));
					}
				}
			}
		}
		LOG.info("Table Columns for " + tableName + ": "
				+ columns.stream().map(Object::toString).collect(Collectors.joining(", ")));
		return columns;
	}

	// Create table based on file header
	private void createTable(String tableName, String[] headers) throws Exception {
		try (Connection conn = dataSource.getConnection()) {
			StringBuilder createTableQuery = new StringBuilder("CREATE TABLE ").append(tableName)
					.append(" (ID INT AUTO_INCREMENT PRIMARY KEY");
			List<String> colDefs = new ArrayList<>();
			for (String header : headers) {
				String columnName = header.replaceAll("[^a-zA-Z0-9_]", "_").trim().toUpperCase();
				if (!columnName.isEmpty() && !columnName.equals("ID")) {
					colDefs.add(columnName + " VARCHAR(255)");
				}
			}
			if (!colDefs.isEmpty()) {
				createTableQuery.append(", ").append(String.join(", ", colDefs));
			}
			createTableQuery.append(")");
			LOG.info("Creating table with query: " + createTableQuery);
			try (Statement stmt = conn.createStatement()) {
				stmt.execute(createTableQuery.toString());
			}
		}
	}

	// ===== Excel Processing =====
	private void insertExcel(MultipartFile file, String tableName) throws Exception {
		Connection conn = null;
		Workbook workbook = null;
		DataFormatter formatter = new DataFormatter();
		try {
			conn = dataSource.getConnection();
			conn.setAutoCommit(false);

			// Get or create table columns
			List<ColumnInfo> tableColumns = getTableColumns(tableName);
			if (tableColumns.isEmpty() && !tableExists(tableName)) {
				// Read header to create table
				workbook = WorkbookFactory.create(file.getInputStream());
				Sheet sheet = workbook.getSheetAt(0);
				Row headerRow = sheet.getRow(0);
				if (headerRow == null) {
					throw new UserDefinedException("Invalid Excel", "Header row is missing");
				}
				int numCells = headerRow.getLastCellNum();
				String[] headers = new String[numCells];
				for (int i = 0; i < numCells; i++) {
					headers[i] = formatter.formatCellValue(headerRow.getCell(i));
				}
				createTable(tableName, headers);
				tableColumns = getTableColumns(tableName);
			}

			// Read header
			if (workbook == null) {
				workbook = WorkbookFactory.create(file.getInputStream());
			}
			Sheet sheet = workbook.getSheetAt(0);
			Row headerRow = sheet.getRow(0);
			if (headerRow == null) {
				throw new UserDefinedException("Invalid Excel", "Header row is missing");
			}
			int cols = headerRow.getLastCellNum();
			String[] headers = new String[cols];
			for (int i = 0; i < cols; i++) {
				headers[i] = formatter.formatCellValue(headerRow.getCell(i));
			}
			LOG.info("Excel Header: " + Arrays.toString(headers) + ", Column count: " + cols);

			// Map header to table columns
			int idColumnIndex = -1;
			List<Integer> columnIndices = new ArrayList<>();
			Map<Integer, ColumnInfo> columnTypeMap = new HashMap<>();
			for (int i = 0; i < cols; i++) {
				String header = headers[i].replaceAll("[^a-zA-Z0-9_]", "_").trim().toUpperCase();
				if (header.equals("ID")) {
					idColumnIndex = i;
					continue;
				}
				if (header.isEmpty()) {
					continue; // Skip empty headers
				}
				int tableColIndex = -1;
				for (int j = 0; j < tableColumns.size(); j++) {
					if (tableColumns.get(j).name.equals(header)) {
						tableColIndex = j;
						break;
					}
				}
				if (tableColIndex == -1) {
					LOG.warn("Column " + header + " not found in table " + tableName + ", will insert NULL");
				} else {
					columnIndices.add(i);
					columnTypeMap.put(i, tableColumns.get(tableColIndex));
				}
			}

			// Prepare insert query
			StringBuilder insertQuery = new StringBuilder("INSERT INTO ").append(tableName).append(" (");
			for (int i = 0; i < tableColumns.size(); i++) {
				insertQuery.append(tableColumns.get(i).name);
				if (i != tableColumns.size() - 1) {
					insertQuery.append(", ");
				}
			}
			insertQuery.append(") VALUES (");
			for (int i = 0; i < tableColumns.size(); i++) {
				insertQuery.append("?");
				if (i != tableColumns.size() - 1) {
					insertQuery.append(",");
				}
			}
			insertQuery.append(")");
			LOG.info("Insert Query: " + insertQuery);

			// Insert data
			try (PreparedStatement pstmt = conn.prepareStatement(insertQuery.toString())) {
				int rowCount = 0;
				for (int i = 1; i <= sheet.getLastRowNum(); i++) {
					Row row = sheet.getRow(i);
					if (row == null || isRowEmpty(row)) {
						LOG.warn("Skipping empty row at index " + i);
						continue;
					}
					for (int j = 0; j < tableColumns.size(); j++) {
						String value = null;
						int fileColIndex = -1;
						for (int k = 0; k < columnIndices.size(); k++) {
							if (columnTypeMap.get(columnIndices.get(k)).name.equals(tableColumns.get(j).name)) {
								fileColIndex = columnIndices.get(k);
								break;
							}
						}
						if (fileColIndex != -1) {
							Cell cell = row.getCell(fileColIndex);
							value = formatter.formatCellValue(cell);
						}
						setPreparedStatementValue(pstmt, j + 1, value, tableColumns.get(j), i + 1);
					}
					pstmt.addBatch();
					rowCount++;
					if (rowCount % BATCH_SIZE == 0) {
						pstmt.executeBatch();
					}
				}
				pstmt.executeBatch();
			}
			conn.commit();
		} catch (Exception e) {
			if (conn != null) {
				conn.rollback();
			}
			LOG.error("Error processing Excel file: " + e.getMessage(), e);
			throw e;
		} finally {
			if (workbook != null) {
				try {
					// For POI < 4.0 — do NOT call close() on Workbook
					// Just let it be garbage collected (or null it out)
					// workbook.close(); REMOVE or comment this line
				} catch (Exception ignored) {
					// ignore
				}
			}
			if (conn != null) {
				try {
					conn.setAutoCommit(true);
					conn.close();
				} catch (Exception e) {
					LOG.error("Error closing connection: " + e.getMessage(), e);
				}
			}
		}
	}

	// ===== CSV Processing =====
	private void insertCSV(MultipartFile file, String tableName) throws Exception {
		Connection conn = null;
		CSVReader csvReader = null;
		try {
			conn = dataSource.getConnection();
			conn.setAutoCommit(false);

			// Get or create table columns
			List<ColumnInfo> tableColumns = getTableColumns(tableName);
			csvReader = new CSVReader(new InputStreamReader(file.getInputStream()));
			String[] headers = csvReader.readNext();
			if (headers == null) {
				throw new UserDefinedException("Invalid CSV", "CSV file is empty");
			}
			int cols = headers.length;
			LOG.info("CSV Header: " + Arrays.toString(headers) + ", Column count: " + cols);

			if (tableColumns.isEmpty() && !tableExists(tableName)) {
				createTable(tableName, headers);
				tableColumns = getTableColumns(tableName);
			}

			// Map header to table columns
			int idColumnIndex = -1;
			List<Integer> columnIndices = new ArrayList<>();
			Map<Integer, ColumnInfo> columnTypeMap = new HashMap<>();
			for (int i = 0; i < cols; i++) {
				String header = headers[i].replaceAll("[^a-zA-Z0-9_]", "_").trim().toUpperCase();
				if (header.equals("ID")) {
					idColumnIndex = i;
					continue;
				}
				if (header.isEmpty()) {
					continue; // Skip empty headers
				}
				int tableColIndex = -1;
				for (int j = 0; j < tableColumns.size(); j++) {
					if (tableColumns.get(j).name.equals(header)) {
						tableColIndex = j;
						break;
					}
				}
				if (tableColIndex == -1) {
					LOG.warn("Column " + header + " not found in table " + tableName + ", will insert NULL");
				} else {
					columnIndices.add(i);
					columnTypeMap.put(i, tableColumns.get(tableColIndex));
				}
			}

			// Prepare insert query
			StringBuilder insertQuery = new StringBuilder("INSERT INTO ").append(tableName).append(" (");
			for (int i = 0; i < tableColumns.size(); i++) {
				insertQuery.append(tableColumns.get(i).name);
				if (i != tableColumns.size() - 1) {
					insertQuery.append(", ");
				}
			}
			insertQuery.append(") VALUES (");
			for (int i = 0; i < tableColumns.size(); i++) {
				insertQuery.append("?");
				if (i != tableColumns.size() - 1) {
					insertQuery.append(",");
				}
			}
			insertQuery.append(")");
			LOG.info("Insert Query: " + insertQuery);

			// Insert data
			try (PreparedStatement pstmt = conn.prepareStatement(insertQuery.toString())) {
				String[] values;
				int rowNum = 1;
				int batchCount = 0;
				while ((values = csvReader.readNext()) != null) {
					if (values.length == 0 || allEmpty(values)) {
						LOG.warn("Skipping empty row at line " + (rowNum + 1));
						rowNum++;
						continue;
					}
					if (values.length != cols) {
						throw new UserDefinedException("Invalid CSV Data",
								"Row " + (rowNum + 1) + " has " + values.length + " values, expected " + cols);
					}
					LOG.info("Row " + (rowNum + 1) + ": " + Arrays.toString(values));
					for (int i = 0; i < tableColumns.size(); i++) {
						String value = null;
						int fileColIndex = -1;
						for (int j = 0; j < columnIndices.size(); j++) {
							if (columnTypeMap.get(columnIndices.get(j)).name.equals(tableColumns.get(i).name)) {
								fileColIndex = columnIndices.get(j);
								break;
							}
						}
						if (fileColIndex != -1) {
							value = values[fileColIndex].isEmpty() ? null : values[fileColIndex];
						}
						setPreparedStatementValue(pstmt, i + 1, value, tableColumns.get(i), rowNum + 1);
					}
					pstmt.addBatch();
					batchCount++;
					if (batchCount % BATCH_SIZE == 0) {
						pstmt.executeBatch();
					}
					rowNum++;
				}
				pstmt.executeBatch();
			}
			conn.commit();
		} catch (Exception e) {
			if (conn != null) {
				conn.rollback();
			}
			LOG.error("Error processing CSV file: " + e.getMessage(), e);
			throw e;
		} finally {
			if (csvReader != null) {
				try {
					csvReader.close();
				} catch (Exception e) {
					LOG.error("Error closing CSVReader: " + e.getMessage(), e);
				}
			}
			if (conn != null) {
				try {
					conn.setAutoCommit(true);
					conn.close();
				} catch (Exception e) {
					LOG.error("Error closing connection: " + e.getMessage(), e);
				}
			}
		}
	}

	// Helper method to set PreparedStatement value based on column type
	private void setPreparedStatementValue(PreparedStatement pstmt, int index, String value, ColumnInfo colInfo,
			int rowNum) throws Exception {
		if (value == null || value.trim().equalsIgnoreCase("NULL")) {
			pstmt.setNull(index, Types.NULL);
			return;
		}
		String type = colInfo.type.toUpperCase();
		String trimmedValue = value.trim();
		try {
			LOG.debug("Setting value for column " + colInfo.name + ": " + trimmedValue);
			if (type.contains("VARCHAR") || type.contains("CHAR") || type.contains("TEXT")) {
				if (colInfo.length > 0 && trimmedValue.length() > colInfo.length) {
					LOG.warn("Row " + rowNum + ": Truncating value for column " + colInfo.name + " (length "
							+ trimmedValue.length() + " > " + colInfo.length + "): " + trimmedValue);
					trimmedValue = trimmedValue.substring(0, colInfo.length);
				}
				pstmt.setString(index, trimmedValue);
			} else if (type.contains("INT") || type.contains("TINYINT") || type.contains("SMALLINT")
					|| type.contains("BIGINT")) {
				pstmt.setInt(index, Integer.parseInt(trimmedValue));
			} else if (type.contains("DECIMAL") || type.contains("NUMERIC") || type.contains("FLOAT")
					|| type.contains("DOUBLE")) {
				pstmt.setBigDecimal(index, new BigDecimal(trimmedValue));
			} else if (type.contains("DATE") || type.contains("DATETIME") || type.contains("TIMESTAMP")) {
				if (trimmedValue.matches("\\d{4}-\\d{2}-\\d{2}")) {
					pstmt.setDate(index, Date.valueOf(trimmedValue));
				} else if (trimmedValue.matches("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}")) {
					pstmt.setTimestamp(index, java.sql.Timestamp.valueOf(trimmedValue));
				} else {
					// If it's a formatted date like "2/21/2026", parse it (adjust pattern as per
					// your data)
					java.time.LocalDate localDate = java.time.LocalDate.parse(trimmedValue,
							java.time.format.DateTimeFormatter.ofPattern("M/d/yyyy"));
					pstmt.setDate(index, Date.valueOf(localDate));
				}
			} else if (type.contains("BOOLEAN")) {
				pstmt.setBoolean(index, "true".equalsIgnoreCase(trimmedValue) || "1".equals(trimmedValue));
			} else {
				pstmt.setString(index, trimmedValue); // Fallback to string
			}
		} catch (Exception e) {
			LOG.error("Row " + rowNum + ": Cannot convert value '" + trimmedValue + "' for column " + colInfo.name
					+ " with type " + colInfo.type);
			throw new UserDefinedException("Invalid Data", "Row " + rowNum + ": Cannot convert value '" + trimmedValue
					+ "' for column " + colInfo.name + " with type " + colInfo.type + ": " + e.getMessage());
		}
	}

	// Helper method to check if a row is effectively empty
	private boolean allEmpty(String[] values) {
		for (String value : values) {
			if (!value.trim().isEmpty()) {
				return false;
			}
		}
		return true;
	}

	// Helper method to check if an Excel row is empty
	private boolean isRowEmpty(Row row) {
		DataFormatter formatter = new DataFormatter();
		for (int i = 0; i < row.getLastCellNum(); i++) {
			Cell cell = row.getCell(i);
			if (cell != null && !formatter.formatCellValue(cell).trim().isEmpty()) {
				return false;
			}
		}
		return true;
	}

	@Override
	public String toString() {
		return "ExcelSheetInsertionService []";
	}
}

// Custom exception class (assuming it's defined elsewhere, but including for completeness)
class UserDefinedException extends Exception {
	private String errorCode;
	private String errorMessage;

	public UserDefinedException(String errorCode, String errorMessage) {
		super(errorMessage);
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}

	// Getters if needed
}