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
@Table(name = "CENTRAL_DB_SECONDARY_PRODUCTION_DATA")
public class SecondaryPrintedDataDetailsSync extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public SecondaryPrintedDataDetailsSync() {
	}

	public SecondaryPrintedDataDetailsSync(Long id) {
		this.id = id;
	}

	public SecondaryPrintedDataDetailsSync(String id) {
		this.id = Long.parseLong(id);
	}

	@Column(name = "COMPANY_NAME")
	private String companyName;

	@Column(name = "PLANT_CODE")
	private String plantCode;

	@Column(name = "LINE_CODE")
	private String lineCode;

	@Column(name = "CUSTOMER_CODE")
	private String customerCode;

	@Column(name = "PLANT_NAME")
	private String plantName;

	@Column(name = "LINE_NAME")
	private String lineName;

	@Column(name = "PACK_SIZE", columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal packSize = BigDecimal.ZERO;
	

	@Column(name = "PACK_UNIT", nullable = false, columnDefinition = "NVARCHAR(2)")
	private String packUnit;

	@Column(name = "BATCH_NUMBER", nullable = false, columnDefinition = "NVARCHAR(16)")
	private String batchNumber;

	@Column(name = "MANUFACTURE_DATE", length = 30, nullable = false)
	private String manufactureDate;

//	@Column(name = "DATE_OF_TEST", length = 30)
//	private String dateOfTest;

	@Column(name = "EXPIRY_DATE", length = 30, nullable = false)
	private String expiryDate;

	@Column(name = "MRP", columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal mrp = BigDecimal.ZERO;

	@Column(name = "UNIT_PRICE", columnDefinition = "Decimal(10,3) default '0.00'")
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

	@Column(name = "PRINTED_ON")
	private String printedOn;

	@Column(name = "PRINTED_USER_ID", length = 30)
	private String printedUserId;

	@Column(name = "PRINT_JOB_ID")
	private String printJobId;

	@Column(name = "PRINTED_PLANT_CODE")
	private String printedPlantCode;

	@Column(name = "CODES_YEAR")
	private String codesYear;

	@Column(name = "PRODUCT_NAME")
	private String productName;

	@Column(name = "USED", columnDefinition = "bit")
	private Boolean used;

	@Column(name = "USED_DATE")
	private String usedDate;

	@Column(name = "YEAR_OF_USAGE")
	private int yearOfUsage;

	@Column(name = "PRODUCTION_PLAN_ID")
	private String productionPlanId;

	@Column(name = "USER_ID")
	private String userId;

	@Column(name = "NO_OF_PACKETS")
	private String noOfPackets;

	@Column(name = "NET_CONTENTS")
	private String netContents;

	@Column(name = "NET_WEIGHT")
	private String netWeight;

	@Column(name = "TOTAL_NET_WEIGHT", columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal totalNetWeight = BigDecimal.ZERO;

	@Column(name = "NO_OF_UNITS")
	private Integer noOfUnits;

	@Column(name = "TOTAL_MRP", columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal totalMrp = BigDecimal.ZERO;

	@Column(name = "PRODUCT_CODE", columnDefinition = "NVARCHAR(50)")
	private String productCode;

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getPlantCode() {
		return plantCode;
	}

	public void setPlantCode(String plantCode) {
		this.plantCode = plantCode;
	}

	public String getLineCode() {
		return lineCode;
	}

	public void setLineCode(String lineCode) {
		this.lineCode = lineCode;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getPlantName() {
		return plantName;
	}

	public void setPlantName(String plantName) {
		this.plantName = plantName;
	}

	public String getLineName() {
		return lineName;
	}

	public void setLineName(String lineName) {
		this.lineName = lineName;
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

	public String getBatchNumber() {
		return batchNumber;
	}

	public void setBatchNumber(String batchNumber) {
		this.batchNumber = batchNumber;
	}

	public String getManufactureDate() {
		return manufactureDate;
	}

	public void setManufactureDate(String manufactureDate) {
		this.manufactureDate = manufactureDate;
	}

	

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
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

	public String getPrintedOn() {
		return printedOn;
	}

	public void setPrintedOn(String printedOn) {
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

	public String getPrintedPlantCode() {
		return printedPlantCode;
	}

	public void setPrintedPlantCode(String printedPlantCode) {
		this.printedPlantCode = printedPlantCode;
	}

	public String getCodesYear() {
		return codesYear;
	}

	public void setCodesYear(String codesYear) {
		this.codesYear = codesYear;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Boolean getUsed() {
		return used;
	}

	public void setUsed(Boolean used) {
		this.used = used;
	}

	public String getUsedDate() {
		return usedDate;
	}

	public void setUsedDate(String usedDate) {
		this.usedDate = usedDate;
	}

	public int getYearOfUsage() {
		return yearOfUsage;
	}

	public void setYearOfUsage(int yearOfUsage) {
		this.yearOfUsage = yearOfUsage;
	}

	public String getProductionPlanId() {
		return productionPlanId;
	}

	public void setProductionPlanId(String productionPlanId) {
		this.productionPlanId = productionPlanId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getNoOfPackets() {
		return noOfPackets;
	}

	public void setNoOfPackets(String noOfPackets) {
		this.noOfPackets = noOfPackets;
	}

	public String getNetContents() {
		return netContents;
	}

	public void setNetContents(String netContents) {
		this.netContents = netContents;
	}

	public String getNetWeight() {
		return netWeight;
	}

	public void setNetWeight(String netWeight) {
		this.netWeight = netWeight;
	}

	public BigDecimal getTotalNetWeight() {
		return totalNetWeight;
	}

	public void setTotalNetWeight(BigDecimal totalNetWeight) {
		this.totalNetWeight = totalNetWeight;
	}

	public Integer getNoOfUnits() {
		return noOfUnits;
	}

	public void setNoOfUnits(Integer noOfUnits) {
		this.noOfUnits = noOfUnits;
	}

	public BigDecimal getTotalMrp() {
		return totalMrp;
	}

	public void setTotalMrp(BigDecimal totalMrp) {
		this.totalMrp = totalMrp;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	@Override
	public String toString() {
		return "SecondaryPrintedDataDetailsSync [companyName=" + companyName + ", plantCode=" + plantCode
				+ ", lineCode=" + lineCode + ", customerCode=" + customerCode + ", plantName=" + plantName
				+ ", lineName=" + lineName + ", packSize=" + packSize + ", packUnit=" + packUnit + ", batchNumber="
				+ batchNumber + ", manufactureDate=" + manufactureDate + ", expiryDate=" + expiryDate + ", mrp=" + mrp
				+ ", unitPrice=" + unitPrice + ", uidCode=" + uidCode + ", Url=" + Url + ", status=" + status
				+ ", serialNumber=" + serialNumber + ", isSync=" + isSync + ", printedCodeSyncOn=" + printedCodeSyncOn
				+ ", printedOn=" + printedOn + ", printedUserId=" + printedUserId + ", printJobId=" + printJobId
				+ ", printedPlantCode=" + printedPlantCode + ", codesYear=" + codesYear + ", productName=" + productName
				+ ", used=" + used + ", usedDate=" + usedDate + ", yearOfUsage=" + yearOfUsage + ", productionPlanId="
				+ productionPlanId + ", userId=" + userId + ", noOfPackets=" + noOfPackets + ", netContents="
				+ netContents + ", netWeight=" + netWeight + ", totalNetWeight=" + totalNetWeight + ", noOfUnits="
				+ noOfUnits + ", totalMrp=" + totalMrp + ", productCode=" + productCode + "]";
	}


}
