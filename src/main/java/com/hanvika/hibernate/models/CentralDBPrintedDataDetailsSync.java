package com.hanvika.hibernate.models;

import java.math.BigDecimal;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;
@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_PRINTED_DATA_SYNC_DETAILS")
public class CentralDBPrintedDataDetailsSync extends BaseEntity {
	private static final long serialVersionUID = 1L;

	public CentralDBPrintedDataDetailsSync() {
	}

	public CentralDBPrintedDataDetailsSync(Long id) {
		this.id = id;
	}

	public CentralDBPrintedDataDetailsSync(String id) {
		this.id = Long.parseLong(id);
	}

	@Column(name = "PRODUCT_NAME", nullable = false, columnDefinition = "NVARCHAR(50)")
	private String productName;

	@Column(name = "PACK_SIZE", nullable = false, columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal packSize = BigDecimal.ZERO;

	@Column(name = "PACK_UNIT", nullable = false, columnDefinition = "NVARCHAR(5)")
	private String packUnit;

	@Column(name = "GTIN_NUMBER", nullable = false, columnDefinition = "NVARCHAR(13)")
	private String gtinNumber;

	@Column(name = "BATCH_NUMBER", nullable = false, columnDefinition = "NVARCHAR(16)")
	private String batchNumber;

	@Column(name = "MANUFACTURE_DATE", length = 30, nullable = false)
	private Timestamp manufactureDate;

	@Column(name = "EXPIRY_DATE", length = 30, nullable = false)
	private Timestamp expiryDate;

	@Column(name = "MRP", columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal mrp = BigDecimal.ZERO;

	@Column(name = "UNIT_PRICE", columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal unitPrice = BigDecimal.ZERO;

	@Column(name = "UID_CODE", unique = true)
	private String uidCode;

	@Column(name = "URL")
	private String Url;

	@Column(name = "STATUS")
	private String status;

	@Column(name = "SERIAL_NUMBER", nullable = false, columnDefinition = "bigint")
	private Long serialNumber;

	@Column(name = "IS_SYNC", nullable = false, columnDefinition = "bit")
	private Boolean isSync = Boolean.TRUE;

	@Column(name = "PRINTED_CODE_SYNC_ON", length = 30)
	private Timestamp printedCodeSyncOn;

	@Column(name = "REJECTED_CODE_SYNC_ON", length = 30)
	private Timestamp rejectedCodeSyncOn;

	@Column(name = "SERIAL_CODE")
	private String serialCode;

	@Column(name = "PRINTED_ON", length = 30)
	private Timestamp printedOn;

	@Column(name = "PRINTED_USER_ID", length = 30)
	private String printedUserId;

	@Column(name = "PRINT_JOB_ID")
	private String printJobId;

	@Column(name = "USE_SHORT_URL")
	private String useShortUrl;

	@Column(name = "SHORT_URL")
	private String shortUrl;

	@Column(name = "PLANT_NUMBER", nullable = false, columnDefinition = "NVARCHAR(3)")
	private String plantNumber;

	@Column(name = "LINE_NUMBER", nullable = false, columnDefinition = "NVARCHAR(3)")
	private String lineNumber;

//	@Column(name = "LIC_NUMBER")
//	private String licNumber;

	@Column(name = "CODES_YEAR")
	private String codesYear;

	@Column(name = "SKU_CODE", length = 50)
	private String skuCode;

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public BigDecimal getPackSize() {
		return packSize;
	}

	public void setPackSize(BigDecimal packSize) {
		this.packSize = packSize;
	}

	public String getPackUnit() {
		return packUnit;
	}

	public void setPackUnit(String packUnit) {
		this.packUnit = packUnit;
	}

	public String getGtinNumber() {
		return gtinNumber;
	}

	public void setGtinNumber(String gtinNumber) {
		this.gtinNumber = gtinNumber;
	}

	public String getBatchNumber() {
		return batchNumber;
	}

	public void setBatchNumber(String batchNumber) {
		this.batchNumber = batchNumber;
	}

	public Timestamp getManufactureDate() {
		return manufactureDate;
	}

	public void setManufactureDate(Timestamp manufactureDate) {
		this.manufactureDate = manufactureDate;
	}

	public Timestamp getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(Timestamp expiryDate) {
		this.expiryDate = expiryDate;
	}

	public BigDecimal getMrp() {
		return mrp;
	}

	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public String getUidCode() {
		return uidCode;
	}

	public void setUidCode(String uidCode) {
		this.uidCode = uidCode;
	}

	public String getUrl() {
		return Url;
	}

	public void setUrl(String url) {
		Url = url;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(Long serialNumber) {
		this.serialNumber = serialNumber;
	}

	public Boolean getIsSync() {
		return isSync;
	}

	public void setIsSync(Boolean isSync) {
		this.isSync = isSync;
	}

	public Timestamp getPrintedCodeSyncOn() {
		return printedCodeSyncOn;
	}

	public void setPrintedCodeSyncOn(Timestamp printedCodeSyncOn) {
		this.printedCodeSyncOn = printedCodeSyncOn;
	}

	public Timestamp getRejectedCodeSyncOn() {
		return rejectedCodeSyncOn;
	}

	public void setRejectedCodeSyncOn(Timestamp rejectedCodeSyncOn) {
		this.rejectedCodeSyncOn = rejectedCodeSyncOn;
	}

	public String getSerialCode() {
		return serialCode;
	}

	public void setSerialCode(String serialCode) {
		this.serialCode = serialCode;
	}

	public Timestamp getPrintedOn() {
		return printedOn;
	}

	public void setPrintedOn(Timestamp printedOn) {
		this.printedOn = printedOn;
	}

	public String getPrintedUserId() {
		return printedUserId;
	}

	public void setPrintedUserId(String printedUserId) {
		this.printedUserId = printedUserId;
	}

	public String getPrintJobId() {
		return printJobId;
	}

	public void setPrintJobId(String printJobId) {
		this.printJobId = printJobId;
	}

	public String getUseShortUrl() {
		return useShortUrl;
	}

	public void setUseShortUrl(String useShortUrl) {
		this.useShortUrl = useShortUrl;
	}

	public String getShortUrl() {
		return shortUrl;
	}

	public void setShortUrl(String shortUrl) {
		this.shortUrl = shortUrl;
	}

	public String getPlantNumber() {
		return plantNumber;
	}

	public void setPlantNumber(String plantNumber) {
		this.plantNumber = plantNumber;
	}

	public String getLineNumber() {
		return lineNumber;
	}

	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}

	public String getCodesYear() {
		return codesYear;
	}

	public void setCodesYear(String codesYear) {
		this.codesYear = codesYear;
	}

	public String getSkuCode() {
		return skuCode;
	}

	public void setSkuCode(String skuCode) {
		this.skuCode = skuCode;
	}

}
