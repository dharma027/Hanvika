package com.hanvika.web.controllers;

import java.util.List;
import java.util.Map;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import java.math.BigDecimal;
import javax.servlet.http.HttpServletResponse;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Element;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Font;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.BarcodeQRCode;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hanvika.hibernate.models.CentralDBCompanyDetails;
import com.hanvika.hibernate.models.CentralDB_ProductMaster;
import com.hanvika.hibernate.models.ProductMaster;
import com.hanvika.hibernate.models.UserTypeMaster;
import com.hanvika.Constants;
import com.hanvika.hibernate.models.UserInfo;
import com.hanvika.web.services.MasterManagementService;
import com.fasterxml.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/master")
public class MasterController {

	private static final Log LOG = LogFactory.getLog(MasterController.class);

	@Autowired
	private MasterManagementService masterService;

	@Autowired
	private ObjectMapper objectMapper;

	@Value("${hanvika.upload.root:${user.dir}/uploads}")
	private String uploadRoot;

	// =========================================================================
	// 1. CENTRAL DB PRODUCT MASTER ENDPOINTS
	// =========================================================================

	@RequestMapping(value = "/centralProduct/list", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> listCentralProducts(
			@RequestParam(value = "page", defaultValue = "1") int page,
			@RequestParam(value = "size", defaultValue = "10") int size,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
			@RequestParam(value = "sortOrder", defaultValue = "desc") String sortOrder) {
		LOG.info("Invoking /master/centralProduct/list page=" + page + ", size=" + size + ", search=" + search);
		return masterService.listCentralProducts(page, size, search, status, sortBy, sortOrder);
	}

	@RequestMapping(value = "/centralProduct/get", method = RequestMethod.GET)
	public CentralDB_ProductMaster getCentralProduct(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/centralProduct/get id=" + id);
		return masterService.getCentralProductById(id);
	}

	@RequestMapping(value = "/centralProduct/save", method = RequestMethod.POST)
	public Map<String, Object> saveCentralProduct(@RequestBody CentralDB_ProductMaster product, javax.servlet.http.HttpServletRequest request) {
		LOG.info("Invoking /master/centralProduct/save product=" + (product != null ? product.getProductName() : "null"));
		Map<String, Object> result = masterService.saveCentralProduct(product);
		if (Boolean.TRUE.equals(result.get("success")) && result.get("uid") != null) {
			result.put("micrositeUrl", buildMicrositeUrl(result.get("uid").toString(), request));
		}
		return result;
	}

	@RequestMapping(value = "/centralProduct/saveWithFiles", method = RequestMethod.POST, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public Map<String, Object> saveCentralProductWithFiles(
			@RequestParam("jsonData") String jsonData,
			@RequestParam(value = "productImage", required = false) MultipartFile productImage,
			@RequestParam(value = "leafletFile", required = false) MultipartFile leafletFile,
			javax.servlet.http.HttpServletRequest request) throws Exception {
		CentralDB_ProductMaster product = objectMapper.readValue(jsonData, CentralDB_ProductMaster.class);
		if (productImage != null && !productImage.isEmpty()) {
			String name = storeUpload(productImage, "images", false);
			product.setProductImagePath("/hanvika-files/images/" + name);
		}
		if (leafletFile != null && !leafletFile.isEmpty()) {
			String name = storeUpload(leafletFile, "leaflets", true);
			product.setLeafLetPAth("/hanvika-files/leaflets/" + name);
		}
		Map<String, Object> result = masterService.saveCentralProduct(product);
		if (Boolean.TRUE.equals(result.get("success")) && result.get("uid") != null) {
			result.put("micrositeUrl", buildMicrositeUrl(result.get("uid").toString(), request));
		}
		return result;
	}

	@RequestMapping(value = "/centralProduct/importExcel", method = RequestMethod.POST, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public Map<String, Object> importCentralProducts(@RequestParam("file") MultipartFile file) throws Exception {
		Map<String, Object> failed = new java.util.LinkedHashMap<>();
		if (file == null || file.isEmpty()) {
			failed.put("success", false); failed.put("message", "Choose an Excel file to upload."); return failed;
		}
		String filename = file.getOriginalFilename() == null ? "" : file.getOriginalFilename().toLowerCase(java.util.Locale.ROOT);
		if (!(filename.endsWith(".xlsx") || filename.endsWith(".xls"))) {
			failed.put("success", false); failed.put("message", "Choose an .xlsx or .xls Excel workbook."); return failed;
		}
		List<CentralDB_ProductMaster> products = new java.util.ArrayList<>();
		DataFormatter formatter = new DataFormatter(java.util.Locale.ROOT);
		try (java.io.InputStream input = file.getInputStream()) {
			Workbook workbook = WorkbookFactory.create(input);
			if (workbook.getNumberOfSheets() == 0) throw new IllegalArgumentException("The workbook has no worksheet.");
			Sheet sheet = workbook.getSheetAt(0);
			Row headerRow = sheet.getRow(sheet.getFirstRowNum());
			if (headerRow == null) throw new IllegalArgumentException("The first worksheet is empty.");
			Map<String, Integer> columns = new java.util.HashMap<>();
			for (Cell cell : headerRow) columns.put(normalizeExcelHeader(formatter.formatCellValue(cell)), cell.getColumnIndex());
			if (!columns.containsKey("productname") || !columns.containsKey("productcode"))
				throw new IllegalArgumentException("Excel must include Product Name and Product Code columns, plus the required product details shown in the template.");
			for (int r = headerRow.getRowNum() + 1; r <= sheet.getLastRowNum(); r++) {
				Row row = sheet.getRow(r);
				if (row == null || isBlankRow(row, formatter)) continue;
				CentralDB_ProductMaster p = new CentralDB_ProductMaster();
				p.setProductName(excelValue(row, columns, formatter, "productname"));
				p.setProductCode(excelValue(row, columns, formatter, "productcode"));
				p.setProductTechnicalName(excelValue(row, columns, formatter, "producttechnicalname", "technicalgenericname"));
				p.setProductCategory(excelValue(row, columns, formatter, "productcategory", "category"));
				p.setGazetteNotification(excelValue(row, columns, formatter, "gazettenotification", "gazettenotificationnumberanddate"));
				p.setLicNumber(excelValue(row, columns, formatter, "licnumber", "licencenumber", "tglicencenumber"));
				p.setCompositionDetails(excelValue(row, columns, formatter, "compositiondetails", "composition"));
				p.setSpecificationDetails(excelValue(row, columns, formatter, "specificationdetails", "specifications"));
				p.setCropName(excelValue(row, columns, formatter, "cropname", "nameofcrop"));
				p.setDosage(excelValue(row, columns, formatter, "dosage"));
				p.setRegistratonNumber(excelValue(row, columns, formatter, "registratonnumber", "registrationnumber"));
				p.setCautionarySymbol(excelValue(row, columns, formatter, "cautionarysymbol", "cautionarysymboltext"));
				p.setCompanyName(excelValue(row, columns, formatter, "companyname"));
				p.setCompanyId(excelValue(row, columns, formatter, "companyid", "companycode"));
				p.setPlantName(excelValue(row, columns, formatter, "plantname")); p.setPlantId(excelValue(row, columns, formatter, "plantid"));
				p.setLineName(excelValue(row, columns, formatter, "linename")); p.setLineId(excelValue(row, columns, formatter, "lineid"));
				p.setPackSize(excelDecimal(row, columns, formatter, "packsize")); p.setPackUnit(excelValue(row, columns, formatter, "packunit"));
				p.setMrp(excelDecimal(row, columns, formatter, "mrp"));
				p.setUnitPriceInGrmMl(excelDecimal(row, columns, formatter, "unitpriceingrmml", "unitprice"));
				p.setManufacturerName(excelValue(row, columns, formatter, "manufacturername"));
				p.setCustomerCareDetails(excelValue(row, columns, formatter, "customercaredetails", "customercarecontact"));
				p.setAntidoteStatement(excelValue(row, columns, formatter, "antidotestatement"));
				String active = excelValue(row, columns, formatter, "active", "status");
				if (active != null) p.setActive("active".equalsIgnoreCase(active) || "true".equalsIgnoreCase(active) || "1".equals(active));
				products.add(p);
			}
		} catch (Exception e) {
			failed.put("success", false); failed.put("message", e.getMessage() == null ? "Could not read the Excel workbook." : e.getMessage()); return failed;
		}
		return masterService.importCentralProducts(products);
	}

	@RequestMapping(value = "/centralProduct/importTemplate.xls", method = RequestMethod.GET)
	public void downloadProductImportTemplate(HttpServletResponse response) throws IOException {
		String[] headers = { "Product Name", "Product Code", "Product Category", "Gazette Notification", "Licence Number",
				"Composition", "Specifications", "Name of Crop", "Dosage", "Registration Number", "Cautionary Symbol",
				"Technical Generic Name", "Company Name", "Company Code", "Plant Name", "Plant ID", "Line Name", "Line ID",
				"Pack Size", "Pack Unit", "MRP", "Unit Price", "Manufacturer Name", "Customer Care Contact", "Antidote Statement", "Active" };
		response.setContentType("application/vnd.ms-excel");
		response.setHeader("Content-Disposition", "attachment; filename=hanvika-product-import-template.xls");
		{
			Workbook workbook = new HSSFWorkbook();
			Sheet sheet = workbook.createSheet("Products"); Row header = sheet.createRow(0);
			for (int i = 0; i < headers.length; i++) { header.createCell(i).setCellValue(headers[i]); sheet.setColumnWidth(i, Math.min(12000, Math.max(4000, headers[i].length() * 300))); }
			workbook.write(response.getOutputStream());
		}
	}

	private String normalizeExcelHeader(String header) {
		return header == null ? "" : header.toLowerCase(java.util.Locale.ROOT).replaceAll("[^a-z0-9]", "");
	}
	private String excelValue(Row row, Map<String, Integer> columns, DataFormatter formatter, String... names) {
		for (String name : names) {
			Integer index = columns.get(name);
			if (index != null && row.getCell(index) != null) {
				String value = formatter.formatCellValue(row.getCell(index)).trim();
				return value.isEmpty() ? null : value;
			}
		}
		return null;
	}
	private BigDecimal excelDecimal(Row row, Map<String, Integer> columns, DataFormatter formatter, String... names) {
		String value = excelValue(row, columns, formatter, names);
		if (value == null) return null;
		try { return new BigDecimal(value.replace(",", "").replace("₹", "").trim()); }
		catch (NumberFormatException e) { throw new IllegalArgumentException("Invalid number in Excel: " + value); }
	}
	private boolean isBlankRow(Row row, DataFormatter formatter) {
		for (Cell cell : row) if (!formatter.formatCellValue(cell).trim().isEmpty()) return false;
		return true;
	}

	private String storeUpload(MultipartFile file, String folder, boolean allowPdf) throws IOException {
		String original = file.getOriginalFilename() == null ? "" : Paths.get(file.getOriginalFilename()).getFileName().toString();
		int dot = original.lastIndexOf('.');
		String ext = dot >= 0 ? original.substring(dot + 1).toLowerCase(java.util.Locale.ROOT) : "";
		java.util.Set<String> imageExts = new java.util.HashSet<>(java.util.Arrays.asList("jpg", "jpeg", "png", "gif", "webp", "bmp", "jfif"));
		boolean image = imageExts.contains(ext) && file.getContentType() != null && file.getContentType().toLowerCase(java.util.Locale.ROOT).startsWith("image/");
		boolean pdf = "pdf".equals(ext) && "application/pdf".equalsIgnoreCase(file.getContentType());
		if (!image && !(allowPdf && pdf)) throw new IllegalArgumentException("Select a valid " + (allowPdf ? "PDF or image" : "image") + " file.");
		Path directory = Paths.get(uploadRoot).toAbsolutePath().normalize().resolve(folder).normalize();
		Path root = Paths.get(uploadRoot).toAbsolutePath().normalize();
		if (!directory.startsWith(root)) throw new IOException("Invalid upload directory.");
		Files.createDirectories(directory);
		String name = UUID.randomUUID().toString() + "." + ext;
		file.transferTo(directory.resolve(name));
		return name;
	}

	private String buildMicrositeUrl(String uid, javax.servlet.http.HttpServletRequest request) {
		return request.getScheme() + "://" + request.getServerName()
				+ ((request.getServerPort() == 80 || request.getServerPort() == 443) ? "" : ":" + request.getServerPort())
				+ request.getContextPath() + "/hnvk?id=" + java.net.URLEncoder.encode(uid, java.nio.charset.StandardCharsets.UTF_8);
	}

	@RequestMapping(value = "/centralProduct/qr", method = RequestMethod.GET)
	public void productQr(@RequestParam("uid") String uid, @RequestParam(value="format", defaultValue="png") String format,
			javax.servlet.http.HttpServletRequest request, HttpServletResponse response) throws Exception {
		String verifyUrl = request.getScheme() + "://" + request.getServerName()
				+ ((request.getServerPort() == 80 || request.getServerPort() == 443) ? "" : ":" + request.getServerPort())
				+ request.getContextPath() + "/hnvk?id=" + java.net.URLEncoder.encode(uid, "UTF-8");
		if ("pdf".equalsIgnoreCase(format)) {
			response.setContentType("application/pdf");
			response.setHeader("Content-Disposition", "attachment; filename=hanvika-" + uid + ".pdf");
			Document doc = new Document(); PdfWriter.getInstance(doc, response.getOutputStream()); doc.open();
			doc.add(new Paragraph("Hanvika Product Verification")); doc.add(new Paragraph("UID: " + uid));
			BarcodeQRCode code = new BarcodeQRCode(verifyUrl, 220, 220, null); doc.add(code.getImage()); doc.close();
		} else {
			response.setContentType("image/png"); response.setHeader("Content-Disposition", "attachment; filename=hanvika-" + uid + ".png");
			Map<EncodeHintType,Object> hints = new EnumMap<>(EncodeHintType.class); hints.put(EncodeHintType.MARGIN, 1);
			BitMatrix matrix = new MultiFormatWriter().encode(verifyUrl, BarcodeFormat.QR_CODE, 320, 320, hints);
			MatrixToImageWriter.writeToStream(matrix, "PNG", response.getOutputStream());
		}
	}

	@RequestMapping(value = "/centralProduct/qr/bulk.zip", method = RequestMethod.GET)
	public void downloadAllCentralProductQrs(javax.servlet.http.HttpServletRequest request, HttpServletResponse response) throws IOException {
		Object sessionUser = request.getSession(false) == null ? null : request.getSession(false).getAttribute(Constants.USERSESSION);
		if (!(sessionUser instanceof UserInfo) || ((UserInfo) sessionUser).getUserType() == null
				|| ((UserInfo) sessionUser).getUserType().getId() != 1) {
			response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Admin login required");
			return;
		}
		response.setContentType("application/zip");
		response.setHeader("Content-Disposition", "attachment; filename=hanvika-product-qr-codes.zip");
		String baseUrl = request.getScheme() + "://" + request.getServerName()
				+ ((request.getServerPort() == 80 || request.getServerPort() == 443) ? "" : ":" + request.getServerPort())
				+ request.getContextPath() + "/hnvk?id=";
		try (ZipOutputStream zip = new ZipOutputStream(response.getOutputStream())) {
			List<String> manifest = new java.util.ArrayList<>();
			Map<String, Object> firstPage = masterService.listCentralProducts(1, 100, null, "all", "id", "asc");
			int totalPages = firstPage.get("totalPages") instanceof Number ? ((Number) firstPage.get("totalPages")).intValue() : 1;
			for (int page = 1; page <= Math.max(1, totalPages); page++) {
				Map<String, Object> pageData = page == 1 ? firstPage : masterService.listCentralProducts(page, 100, null, "all", "id", "asc");
				Object pageRows = pageData.get("list");
				if (!(pageRows instanceof List<?>)) continue;
				for (Object row : (List<?>) pageRows) {
					if (!(row instanceof CentralDB_ProductMaster)) continue;
					CentralDB_ProductMaster product = (CentralDB_ProductMaster) row;
					String uid = product.getQrUid();
					if (uid == null || uid.trim().isEmpty()) continue;
					String verifyUrl = baseUrl + java.net.URLEncoder.encode(uid, StandardCharsets.UTF_8.name());
					Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class);
					hints.put(EncodeHintType.MARGIN, 1);
					BitMatrix matrix = new MultiFormatWriter().encode(verifyUrl, BarcodeFormat.QR_CODE, 320, 320, hints);
					ByteArrayOutputStream png = new ByteArrayOutputStream();
					MatrixToImageWriter.writeToStream(matrix, "PNG", png);
					String code = product.getProductCode() == null ? "product" : product.getProductCode().replaceAll("[^A-Za-z0-9._-]", "_");
					zip.putNextEntry(new ZipEntry("QR-Codes/" + code + "_" + uid + ".png"));
					png.writeTo(zip);
					zip.closeEntry();
					String csvName = product.getProductName() == null ? "" : product.getProductName().replace("\"", "\"\"");
					manifest.add("\"" + code + "\",\"" + csvName + "\",\"" + uid + "\",\"" + verifyUrl + "\"");
				}
			}
			zip.putNextEntry(new ZipEntry("manifest.csv"));
			zip.write(("Product Code,Product Name,UID,Verification URL\r\n" + String.join("\r\n", manifest)).getBytes(StandardCharsets.UTF_8));
			zip.closeEntry();
		} catch (Exception e) {
			LOG.error("Failed to create the Hanvika bulk QR download", e);
			if (!response.isCommitted()) response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to prepare QR code archive");
		}
	}

	@RequestMapping(value = "/centralProduct/qr/bulk.pdf", method = RequestMethod.GET)
	public void downloadAllCentralProductQrsPdf(javax.servlet.http.HttpServletRequest request, HttpServletResponse response) throws IOException {
		if (!isProductMasterAdmin(request)) { response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Admin login required"); return; }
		response.setContentType("application/pdf");
		response.setHeader("Content-Disposition", "attachment; filename=hanvika-all-product-qr-codes.pdf");
		Document doc = new Document(PageSize.A4, 32, 32, 32, 32);
		try {
			PdfWriter.getInstance(doc, response.getOutputStream()); doc.open();
			doc.add(new Paragraph("Hanvika Product QR Codes", new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD, new BaseColor(35, 90, 54))));
			doc.add(new Paragraph("Each QR opens the verification page for the product UID.", new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, BaseColor.DARK_GRAY)));
			doc.add(new Paragraph(" "));
			PdfPTable table = new PdfPTable(new float[] { 4.9f, 1.1f }); table.setWidthPercentage(100); table.setHeaderRows(1);
			PdfPCell productHeading = new PdfPCell(new Phrase("PRODUCT DETAILS", new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.WHITE)));
			productHeading.setBackgroundColor(new BaseColor(35, 79, 54)); productHeading.setPadding(7); table.addCell(productHeading);
			PdfPCell qrHeading = new PdfPCell(new Phrase("QR CODE", new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.WHITE)));
			qrHeading.setBackgroundColor(new BaseColor(35, 79, 54)); qrHeading.setHorizontalAlignment(Element.ALIGN_CENTER); qrHeading.setPadding(7); table.addCell(qrHeading);
			String baseUrl = request.getScheme() + "://" + request.getServerName()
					+ ((request.getServerPort() == 80 || request.getServerPort() == 443) ? "" : ":" + request.getServerPort())
					+ request.getContextPath() + "/hnvk?id=";
			Map<String, Object> first = masterService.listCentralProducts(1, 100, null, "all", "id", "asc");
			int pages = first.get("totalPages") instanceof Number ? ((Number) first.get("totalPages")).intValue() : 1;
			for (int page = 1; page <= Math.max(1, pages); page++) {
				Map<String, Object> data = page == 1 ? first : masterService.listCentralProducts(page, 100, null, "all", "id", "asc");
				Object rows = data.get("list"); if (!(rows instanceof List<?>)) continue;
				for (Object value : (List<?>) rows) {
					if (!(value instanceof CentralDB_ProductMaster)) continue;
					CentralDB_ProductMaster product = (CentralDB_ProductMaster) value;
					String uid = product.getQrUid(); if (uid == null || uid.trim().isEmpty()) continue;
					String url = baseUrl + java.net.URLEncoder.encode(uid, StandardCharsets.UTF_8.name());
					Image qr = new BarcodeQRCode(url, 105, 105, null).getImage(); qr.scaleToFit(72, 72);
					PdfPCell info = new PdfPCell(); info.setVerticalAlignment(Element.ALIGN_MIDDLE); info.setPadding(8);
					info.addElement(new Paragraph(safePdfText(product.getProductName()), new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(35, 79, 54))));
					addPdfDetail(info, "Product Code", product.getProductCode()); addPdfDetail(info, "Category", product.getProductCategory());
					addPdfDetail(info, "Gazette Notification", product.getGazetteNotification()); addPdfDetail(info, "Licence Number", product.getLicNumber());
					addPdfDetail(info, "Composition", product.getCompositionDetails()); addPdfDetail(info, "Specifications", product.getSpecificationDetails());
					addPdfDetail(info, "Name of Crop", product.getCropName()); addPdfDetail(info, "Dosage", product.getDosage());
					addPdfDetail(info, "Registration Number", product.getRegistratonNumber()); addPdfDetail(info, "Cautionary Symbol", product.getCautionarySymbol());
					addPdfDetail(info, "Company", product.getCompanyName()); addPdfDetail(info, "Pack", safePdfText(product.getPackSize() == null ? null : product.getPackSize().toPlainString()) + " " + safePdfText(product.getPackUnit()));
					addPdfDetail(info, "UID", uid); addPdfDetail(info, "Verification URL", url);
					table.addCell(info);
					PdfPCell qrCell = new PdfPCell(qr, true); qrCell.setHorizontalAlignment(Element.ALIGN_CENTER); qrCell.setVerticalAlignment(Element.ALIGN_MIDDLE); qrCell.setPadding(5); table.addCell(qrCell);
				}
			}
			doc.add(table); doc.close();
		} catch (Exception e) {
			LOG.error("Failed to create the Hanvika bulk QR PDF", e);
			if (doc.isOpen()) doc.close();
			if (!response.isCommitted()) response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to prepare QR PDF");
		}
	}

	private boolean isProductMasterAdmin(javax.servlet.http.HttpServletRequest request) {
		Object sessionUser = request.getSession(false) == null ? null : request.getSession(false).getAttribute(Constants.USERSESSION);
		return sessionUser instanceof UserInfo && ((UserInfo) sessionUser).getUserType() != null
				&& ((UserInfo) sessionUser).getUserType().getId() == 1;
	}
	private String safePdfText(String value) { return value == null || value.trim().isEmpty() ? "-" : value.replace('\n', ' ').replace('\r', ' '); }
	private void addPdfDetail(PdfPCell cell, String label, String value) {
		cell.addElement(new Paragraph(label + ": " + safePdfText(value), new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL, BaseColor.DARK_GRAY)));
	}

	@RequestMapping(value = "/centralProduct/qr/bulk.docx", method = RequestMethod.GET)
	public void downloadAllCentralProductQrsWord(javax.servlet.http.HttpServletRequest request, HttpServletResponse response) throws IOException {
		if (!isProductMasterAdmin(request)) { response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Admin login required"); return; }
		byte[] documentBytes;
		try {
			ByteArrayOutputStream documentBuffer = new ByteArrayOutputStream();
			ZipOutputStream docx = new ZipOutputStream(documentBuffer, StandardCharsets.UTF_8);
			writeDocxEntry(docx, "[Content_Types].xml", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Types xmlns=\"http://schemas.openxmlformats.org/package/2006/content-types\"><Default Extension=\"rels\" ContentType=\"application/vnd.openxmlformats-package.relationships+xml\"/><Default Extension=\"xml\" ContentType=\"application/xml\"/><Default Extension=\"png\" ContentType=\"image/png\"/><Override PartName=\"/word/document.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.wordprocessingml.document.main+xml\"/><Override PartName=\"/docProps/core.xml\" ContentType=\"application/vnd.openxmlformats-package.core-properties+xml\"/><Override PartName=\"/docProps/app.xml\" ContentType=\"application/vnd.openxmlformats-officedocument.extended-properties+xml\"/></Types>");
			writeDocxEntry(docx, "_rels/.rels", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\"><Relationship Id=\"rId1\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument\" Target=\"word/document.xml\"/><Relationship Id=\"rId2\" Type=\"http://schemas.openxmlformats.org/package/2006/relationships/metadata/core-properties\" Target=\"docProps/core.xml\"/><Relationship Id=\"rId3\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/extended-properties\" Target=\"docProps/app.xml\"/></Relationships>");
			writeDocxEntry(docx, "docProps/core.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><cp:coreProperties xmlns:cp=\"http://schemas.openxmlformats.org/package/2006/metadata/core-properties\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\"><dc:title>Hanvika Product QR Codes</dc:title><dc:creator>Hanvika</dc:creator></cp:coreProperties>");
			writeDocxEntry(docx, "docProps/app.xml", "<?xml version=\"1.0\" encoding=\"UTF-8\"?><Properties xmlns=\"http://schemas.openxmlformats.org/officeDocument/2006/extended-properties\"><Application>Hanvika Product Verification</Application></Properties>");
			StringBuilder body = new StringBuilder(32768);
			body.append(wordParagraph("Hanvika Product QR Codes", true, "center", 32, "205532"));
			body.append(wordParagraph("Product details are shown beside the product verification QR.", false, "center", 18, "526458"));
			String baseUrl = request.getScheme() + "://" + request.getServerName()
					+ ((request.getServerPort() == 80 || request.getServerPort() == 443) ? "" : ":" + request.getServerPort())
					+ request.getContextPath() + "/hnvk?id=";
			StringBuilder relationships = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?><Relationships xmlns=\"http://schemas.openxmlformats.org/package/2006/relationships\">");
			Map<String, Object> first = masterService.listCentralProducts(1, 100, null, "all", "id", "asc");
			int pages = first.get("totalPages") instanceof Number ? ((Number) first.get("totalPages")).intValue() : 1;
			int qrIndex = 0;
			for (int page = 1; page <= Math.max(1, pages); page++) {
				Map<String, Object> data = page == 1 ? first : masterService.listCentralProducts(page, 100, null, "all", "id", "asc");
				Object rows = data.get("list"); if (!(rows instanceof List<?>)) continue;
				for (Object value : (List<?>) rows) {
					if (!(value instanceof CentralDB_ProductMaster)) continue;
					CentralDB_ProductMaster product = (CentralDB_ProductMaster) value;
					String uid = product.getQrUid(); if (uid == null || uid.trim().isEmpty()) continue;
					String url = baseUrl + java.net.URLEncoder.encode(uid, StandardCharsets.UTF_8.name());
					qrIndex++;
					String relationshipId = "rIdQr" + qrIndex;
					String imageName = "qr" + qrIndex + ".png";
					writeDocxEntry(docx, "word/media/" + imageName, createQrPng(url));
					relationships.append("<Relationship Id=\"").append(relationshipId).append("\" Type=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships/image\" Target=\"media/").append(imageName).append("\"/>");
					appendWordProductRow(body, product, uid, url, relationshipId, qrIndex);
				}
			}
			body.append("<w:sectPr><w:pgSz w:w=\"11906\" w:h=\"16838\"/><w:pgMar w:top=\"720\" w:right=\"720\" w:bottom=\"720\" w:left=\"720\" w:header=\"360\" w:footer=\"360\" w:gutter=\"0\"/></w:sectPr>");
			relationships.append("</Relationships>");
			String documentXml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><w:document xmlns:w=\"http://schemas.openxmlformats.org/wordprocessingml/2006/main\" xmlns:r=\"http://schemas.openxmlformats.org/officeDocument/2006/relationships\" xmlns:wp=\"http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing\" xmlns:a=\"http://schemas.openxmlformats.org/drawingml/2006/main\" xmlns:pic=\"http://schemas.openxmlformats.org/drawingml/2006/picture\"><w:body>" + body + "</w:body></w:document>";
			writeDocxEntry(docx, "word/document.xml", documentXml);
			writeDocxEntry(docx, "word/_rels/document.xml.rels", relationships.toString());
			docx.finish(); docx.close();
			documentBytes = documentBuffer.toByteArray();
		} catch (Exception e) {
			LOG.error("Failed to create the Hanvika bulk QR Word document", e);
			if (!response.isCommitted()) {
				response.reset();
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Unable to prepare QR Word document. Check the application log for details.");
			}
			return;
		}
		response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
		response.setHeader("Content-Disposition", "attachment; filename=\"hanvika-all-product-qr-codes.docx\"");
		response.setHeader("X-Content-Type-Options", "nosniff");
		response.setContentLength(documentBytes.length);
		response.getOutputStream().write(documentBytes);
		response.getOutputStream().flush();
	}

	private void appendWordProductRow(StringBuilder body, CentralDB_ProductMaster product, String uid, String url, String relationshipId, int imageId) {
		body.append("<w:tbl><w:tblPr><w:tblW w:w=\"10000\" w:type=\"dxa\"/><w:tblLayout w:type=\"fixed\"/><w:tblBorders><w:top w:val=\"single\" w:sz=\"4\" w:color=\"DDE7DB\"/><w:left w:val=\"single\" w:sz=\"4\" w:color=\"DDE7DB\"/><w:bottom w:val=\"single\" w:sz=\"4\" w:color=\"DDE7DB\"/><w:right w:val=\"single\" w:sz=\"4\" w:color=\"DDE7DB\"/><w:insideH w:val=\"single\" w:sz=\"4\" w:color=\"DDE7DB\"/><w:insideV w:val=\"single\" w:sz=\"4\" w:color=\"DDE7DB\"/></w:tblBorders></w:tblPr><w:tblGrid><w:gridCol w:w=\"7800\"/><w:gridCol w:w=\"2200\"/></w:tblGrid><w:tr>");
		body.append("<w:tc><w:tcPr><w:tcW w:w=\"7800\" w:type=\"dxa\"/><w:vAlign w:val=\"center\"/></w:tcPr>");
		body.append(wordParagraph(safeWordText(product.getProductName()), true, "left", 24, "205532"));
		appendWordDetail(body, "Product Code", product.getProductCode()); appendWordDetail(body, "Category", product.getProductCategory());
		appendWordDetail(body, "Gazette Notification", product.getGazetteNotification()); appendWordDetail(body, "Licence Number", product.getLicNumber());
		appendWordDetail(body, "Composition", product.getCompositionDetails()); appendWordDetail(body, "Specifications", product.getSpecificationDetails());
		appendWordDetail(body, "Name of Crop", product.getCropName()); appendWordDetail(body, "Dosage", product.getDosage());
		appendWordDetail(body, "Registration Number", product.getRegistratonNumber()); appendWordDetail(body, "Cautionary Symbol", product.getCautionarySymbol());
		appendWordDetail(body, "Technical / Generic Name", product.getProductTechnicalName()); appendWordDetail(body, "Company", product.getCompanyName());
		appendWordDetail(body, "Company Code", product.getCompanyId()); appendWordDetail(body, "Plant", safeWordText(product.getPlantName()) + " / " + safeWordText(product.getPlantId()));
		appendWordDetail(body, "Line", safeWordText(product.getLineName()) + " / " + safeWordText(product.getLineId()));
		appendWordDetail(body, "Pack Size", safeWordText(product.getPackSize() == null ? null : product.getPackSize().toPlainString()) + " " + safeWordText(product.getPackUnit()));
		appendWordDetail(body, "MRP", product.getMrp() == null ? null : "Rs. " + product.getMrp().toPlainString());
		appendWordDetail(body, "Unit Price", product.getUnitPriceInGrmMl() == null ? null : "Rs. " + product.getUnitPriceInGrmMl().toPlainString());
		appendWordDetail(body, "Manufacturer", product.getManufacturerName()); appendWordDetail(body, "Customer Care", product.getCustomerCareDetails());
		appendWordDetail(body, "Antidote Statement", product.getAntidoteStatement()); appendWordDetail(body, "Status", product.getStatus());
		appendWordDetail(body, "UID", uid); appendWordDetail(body, "Verification URL", url);
		body.append("</w:tc><w:tc><w:tcPr><w:tcW w:w=\"2200\" w:type=\"dxa\"/><w:vAlign w:val=\"center\"/></w:tcPr><w:p><w:pPr><w:jc w:val=\"center\"/></w:pPr><w:r><w:drawing><wp:inline distT=\"0\" distB=\"0\" distL=\"0\" distR=\"0\"><wp:extent cx=\"1050000\" cy=\"1050000\"/><wp:effectExtent l=\"0\" t=\"0\" r=\"0\" b=\"0\"/><wp:docPr id=\"").append(imageId).append("\" name=\"Hanvika QR ").append(imageId).append("\"/><wp:cNvGraphicFramePr><a:graphicFrameLocks noChangeAspect=\"1\"/></wp:cNvGraphicFramePr><a:graphic><a:graphicData uri=\"http://schemas.openxmlformats.org/drawingml/2006/picture\"><pic:pic><pic:nvPicPr><pic:cNvPr id=\"").append(imageId).append("\" name=\"Hanvika QR ").append(imageId).append("\"/><pic:cNvPicPr><a:picLocks noChangeAspect=\"1\"/></pic:cNvPicPr></pic:nvPicPr><pic:blipFill><a:blip r:embed=\"").append(relationshipId).append("\"/><a:stretch><a:fillRect/></a:stretch></pic:blipFill><pic:spPr><a:xfrm><a:off x=\"0\" y=\"0\"/><a:ext cx=\"1050000\" cy=\"1050000\"/></a:xfrm><a:prstGeom prst=\"rect\"><a:avLst/></a:prstGeom></pic:spPr></pic:pic></a:graphicData></a:graphic></wp:inline></w:drawing></w:r></w:p></w:tc></w:tr></w:tbl><w:p><w:pPr><w:spacing w:after=\"100\"/></w:pPr></w:p>");
	}
	private void appendWordDetail(StringBuilder body, String label, String value) {
		body.append("<w:p><w:pPr><w:spacing w:after=\"20\"/></w:pPr><w:r><w:rPr><w:rFonts w:ascii=\"Arial\" w:hAnsi=\"Arial\"/><w:b/><w:sz w:val=\"16\"/></w:rPr><w:t xml:space=\"preserve\">").append(xmlEscape(label + ": ")).append("</w:t></w:r><w:r><w:rPr><w:rFonts w:ascii=\"Arial\" w:hAnsi=\"Arial\"/><w:sz w:val=\"16\"/></w:rPr><w:t xml:space=\"preserve\">").append(xmlEscape(safeWordText(value))).append("</w:t></w:r></w:p>");
	}
	private String wordParagraph(String text, boolean bold, String alignment, int halfPointSize, String color) {
		return "<w:p><w:pPr><w:jc w:val=\"" + alignment + "\"/><w:spacing w:after=\"160\"/></w:pPr><w:r><w:rPr><w:rFonts w:ascii=\"Arial\" w:hAnsi=\"Arial\"/>" + (bold ? "<w:b/>" : "") + "<w:color w:val=\"" + color + "\"/><w:sz w:val=\"" + halfPointSize + "\"/></w:rPr><w:t xml:space=\"preserve\">" + xmlEscape(text) + "</w:t></w:r></w:p>";
	}
	private String xmlEscape(String value) {
		StringBuilder escaped = new StringBuilder(value.length() + 16);
		for (int offset = 0; offset < value.length();) {
			int codePoint = value.codePointAt(offset); offset += Character.charCount(codePoint);
			if (!(codePoint == 0x9 || codePoint == 0xA || codePoint == 0xD || (codePoint >= 0x20 && codePoint <= 0xD7FF) || (codePoint >= 0xE000 && codePoint <= 0xFFFD) || (codePoint >= 0x10000 && codePoint <= 0x10FFFF))) continue;
			if (codePoint == '&') escaped.append("&amp;"); else if (codePoint == '<') escaped.append("&lt;"); else if (codePoint == '>') escaped.append("&gt;"); else if (codePoint == '"') escaped.append("&quot;"); else if (codePoint == '\'') escaped.append("&apos;"); else escaped.appendCodePoint(codePoint);
		}
		return escaped.toString();
	}
	private void writeDocxEntry(ZipOutputStream zip, String name, String text) throws IOException { writeDocxEntry(zip, name, text.getBytes(StandardCharsets.UTF_8)); }
	private void writeDocxEntry(ZipOutputStream zip, String name, byte[] content) throws IOException {
		zip.putNextEntry(new ZipEntry(name)); zip.write(content); zip.closeEntry();
	}
	private String safeWordText(String value) { return value == null || value.trim().isEmpty() ? "-" : value.replace('\n', ' ').replace('\r', ' '); }
	private byte[] createQrPng(String url) throws Exception {
		Map<EncodeHintType, Object> hints = new EnumMap<>(EncodeHintType.class); hints.put(EncodeHintType.MARGIN, 1);
		BitMatrix matrix = new MultiFormatWriter().encode(url, BarcodeFormat.QR_CODE, 320, 320, hints);
		ByteArrayOutputStream png = new ByteArrayOutputStream(); MatrixToImageWriter.writeToStream(matrix, "PNG", png); return png.toByteArray();
	}

	@RequestMapping(value = "/centralProduct/toggleStatus", method = RequestMethod.POST)
	public Map<String, Object> toggleCentralProductStatus(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/centralProduct/toggleStatus id=" + id);
		return masterService.toggleCentralProductStatus(id);
	}

	@RequestMapping(value = "/centralProduct/delete", method = RequestMethod.POST)
	public Map<String, Object> deleteCentralProduct(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/centralProduct/delete id=" + id);
		return masterService.deleteCentralProduct(id);
	}

	// =========================================================================
	// 2. PLANT PRODUCT MASTER ENDPOINTS
	// =========================================================================

	@RequestMapping(value = "/plantProduct/list", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> listPlantProducts(
			@RequestParam(value = "page", defaultValue = "1") int page,
			@RequestParam(value = "size", defaultValue = "10") int size,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
			@RequestParam(value = "sortOrder", defaultValue = "desc") String sortOrder) {
		LOG.info("Invoking /master/plantProduct/list page=" + page + ", size=" + size + ", search=" + search);
		return masterService.listPlantProducts(page, size, search, status, sortBy, sortOrder);
	}

	@RequestMapping(value = "/plantProduct/get", method = RequestMethod.GET)
	public ProductMaster getPlantProduct(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/plantProduct/get id=" + id);
		return masterService.getPlantProductById(id);
	}

	@RequestMapping(value = "/plantProduct/save", method = RequestMethod.POST)
	public Map<String, Object> savePlantProduct(@RequestBody ProductMaster product) {
		LOG.info("Invoking /master/plantProduct/save product=" + (product != null ? product.getProductName() : "null"));
		return masterService.savePlantProduct(product);
	}

	@RequestMapping(value = "/plantProduct/toggleStatus", method = RequestMethod.POST)
	public Map<String, Object> togglePlantProductStatus(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/plantProduct/toggleStatus id=" + id);
		return masterService.togglePlantProductStatus(id);
	}

	@RequestMapping(value = "/plantProduct/delete", method = RequestMethod.POST)
	public Map<String, Object> deletePlantProduct(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/plantProduct/delete id=" + id);
		return masterService.deletePlantProduct(id);
	}

	// =========================================================================
	// 3. COMPANY MASTER ENDPOINTS
	// =========================================================================

	@RequestMapping(value = "/company/list", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> listCompanies(
			@RequestParam(value = "page", defaultValue = "1") int page,
			@RequestParam(value = "size", defaultValue = "10") int size,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
			@RequestParam(value = "sortOrder", defaultValue = "desc") String sortOrder) {
		LOG.info("Invoking /master/company/list page=" + page + ", size=" + size + ", search=" + search);
		return masterService.listCompanies(page, size, search, status, sortBy, sortOrder);
	}

	@RequestMapping(value = "/company/get", method = RequestMethod.GET)
	public CentralDBCompanyDetails getCompany(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/company/get id=" + id);
		return masterService.getCompanyById(id);
	}

	@RequestMapping(value = "/company/save", method = RequestMethod.POST)
	public Map<String, Object> saveCompany(@RequestBody CentralDBCompanyDetails company) {
		LOG.info("Invoking /master/company/save company=" + (company != null ? company.getCompanyName() : "null"));
		return masterService.saveCompany(company);
	}

	@RequestMapping(value = "/company/toggleStatus", method = RequestMethod.POST)
	public Map<String, Object> toggleCompanyStatus(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/company/toggleStatus id=" + id);
		return masterService.toggleCompanyStatus(id);
	}

	@RequestMapping(value = "/company/delete", method = RequestMethod.POST)
	public Map<String, Object> deleteCompany(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/company/delete id=" + id);
		return masterService.deleteCompany(id);
	}

	// =========================================================================
	// 4. USER MASTER ENDPOINTS
	// =========================================================================

	@RequestMapping(value = "/user/list", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> listUsers(
			@RequestParam(value = "page", defaultValue = "1") int page,
			@RequestParam(value = "size", defaultValue = "10") int size,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
			@RequestParam(value = "sortOrder", defaultValue = "desc") String sortOrder) {
		LOG.info("Invoking /master/user/list page=" + page + ", size=" + size + ", search=" + search);
		return masterService.listUsers(page, size, search, status, sortBy, sortOrder);
	}

	@RequestMapping(value = "/user/get", method = RequestMethod.GET)
	public Map<String, Object> getUser(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/user/get id=" + id);
		return masterService.getUserById(id);
	}

	@RequestMapping(value = "/user/save", method = RequestMethod.POST)
	public Map<String, Object> saveUser(@RequestBody Map<String, Object> payload) {
		LOG.info("Invoking /master/user/save");
		return masterService.saveUser(payload);
	}

	@RequestMapping(value = "/user/resetPassword", method = RequestMethod.POST)
	public Map<String, Object> resetPassword(
			@RequestParam("userId") Long userId,
			@RequestParam("newPassword") String newPassword) {
		LOG.info("Invoking /master/user/resetPassword userId=" + userId);
		return masterService.resetPassword(userId, newPassword);
	}

	@RequestMapping(value = "/user/toggleStatus", method = RequestMethod.POST)
	public Map<String, Object> toggleUserStatus(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/user/toggleStatus id=" + id);
		return masterService.toggleUserStatus(id);
	}

	@RequestMapping(value = "/user/delete", method = RequestMethod.POST)
	public Map<String, Object> deleteUser(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/user/delete id=" + id);
		return masterService.deleteUser(id);
	}

	// =========================================================================
	// 5. ROLE MASTER ENDPOINTS
	// =========================================================================

	@RequestMapping(value = "/role/list", method = {RequestMethod.GET, RequestMethod.POST})
	public Map<String, Object> listRoles(
			@RequestParam(value = "page", defaultValue = "1") int page,
			@RequestParam(value = "size", defaultValue = "10") int size,
			@RequestParam(value = "search", required = false) String search,
			@RequestParam(value = "status", required = false) String status,
			@RequestParam(value = "sortBy", defaultValue = "id") String sortBy,
			@RequestParam(value = "sortOrder", defaultValue = "desc") String sortOrder) {
		LOG.info("Invoking /master/role/list page=" + page + ", size=" + size + ", search=" + search);
		return masterService.listRoles(page, size, search, status, sortBy, sortOrder);
	}

	@RequestMapping(value = "/role/get", method = RequestMethod.GET)
	public UserTypeMaster getRole(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/role/get id=" + id);
		return masterService.getRoleById(id);
	}

	@RequestMapping(value = "/role/allActive", method = RequestMethod.GET)
	public List<UserTypeMaster> getAllActiveRoles() {
		LOG.info("Invoking /master/role/allActive");
		return masterService.getAllActiveRoles();
	}

	@RequestMapping(value = "/role/save", method = RequestMethod.POST)
	public Map<String, Object> saveRole(@RequestBody UserTypeMaster role) {
		LOG.info("Invoking /master/role/save role=" + (role != null ? role.getName() : "null"));
		return masterService.saveRole(role);
	}

	@RequestMapping(value = "/role/toggleStatus", method = RequestMethod.POST)
	public Map<String, Object> toggleRoleStatus(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/role/toggleStatus id=" + id);
		return masterService.toggleRoleStatus(id);
	}

	@RequestMapping(value = "/role/delete", method = RequestMethod.POST)
	public Map<String, Object> deleteRole(@RequestParam("id") Long id) {
		LOG.info("Invoking /master/role/delete id=" + id);
		return masterService.deleteRole(id);
	}
}
