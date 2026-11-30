package com.hanvika.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CentralDB_ProductMasterDTO {
	private String companyID; // from UI (companyID)
	private String companyCode; // used in service
	private String securityKey; // renamed from secureKey for consistency
	private String productName;
	private String productCode;
	private String technicalName;
	private BigDecimal packSize;
	private String packUnit;
	private Integer noOfUnits; // assuming integer (e.g. 15 packs)
	private String packingDesc;
	private BigDecimal mrp;
	private BigDecimal unitPrice;
	private String mfgDate; // YYYY-MM-DD string from UI
	private String expDate; // YYYY-MM-DD string from UI
	private String manufacturerName;
	private String marketedBy;
	private String manufactureFor;
	private String registrationNo; // corrected spelling from "registratonNumber"
	private String licNumber;
	private String gtinNumber; // kept for future/backward compatibility
	private String cautionarySymbol;
	private String customerCareDetails; // consistent name
	private String antidoteStatement;
	private String effectiveFromDate;
	private String effectiveToDate;
	private String plantId;
	private String lineId;
	private String status;
	public String getCompanyID() {
		return companyID;
	}

	public void setCompanyID(String companyID) {
		this.companyID = companyID;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getSecurityKey() {
		return securityKey;
	}

	public void setSecurityKey(String securityKey) {
		this.securityKey = securityKey;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getTechnicalName() {
		return technicalName;
	}

	public void setTechnicalName(String technicalName) {
		this.technicalName = technicalName;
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

	public Integer getNoOfUnits() {
		return noOfUnits;
	}

	public void setNoOfUnits(Integer noOfUnits) {
		this.noOfUnits = noOfUnits;
	}

	public String getPackingDesc() {
		return packingDesc;
	}

	public void setPackingDesc(String packingDesc) {
		this.packingDesc = packingDesc;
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

	public String getMfgDate() {
		return mfgDate;
	}

	public void setMfgDate(String mfgDate) {
		this.mfgDate = mfgDate;
	}

	public String getExpDate() {
		return expDate;
	}

	public void setExpDate(String expDate) {
		this.expDate = expDate;
	}

	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public String getMarketedBy() {
		return marketedBy;
	}

	public void setMarketedBy(String marketedBy) {
		this.marketedBy = marketedBy;
	}

	public String getManufactureFor() {
		return manufactureFor;
	}

	public void setManufactureFor(String manufactureFor) {
		this.manufactureFor = manufactureFor;
	}

	public String getRegistrationNo() {
		return registrationNo;
	}

	public void setRegistrationNo(String registrationNo) {
		this.registrationNo = registrationNo;
	}

	public String getLicNumber() {
		return licNumber;
	}

	public void setLicNumber(String licNumber) {
		this.licNumber = licNumber;
	}

	public String getGtinNumber() {
		return gtinNumber;
	}

	public void setGtinNumber(String gtinNumber) {
		this.gtinNumber = gtinNumber;
	}

	public String getCautionarySymbol() {
		return cautionarySymbol;
	}

	public void setCautionarySymbol(String cautionarySymbol) {
		this.cautionarySymbol = cautionarySymbol;
	}

	public String getCustomerCareDetails() {
		return customerCareDetails;
	}

	public void setCustomerCareDetails(String customerCareDetails) {
		this.customerCareDetails = customerCareDetails;
	}

	public String getAntidoteStatement() {
		return antidoteStatement;
	}

	public void setAntidoteStatement(String antidoteStatement) {
		this.antidoteStatement = antidoteStatement;
	}

	public String getEffectiveFromDate() {
		return effectiveFromDate;
	}

	public void setEffectiveFromDate(String effectiveFromDate) {
		this.effectiveFromDate = effectiveFromDate;
	}

	public String getEffectiveToDate() {
		return effectiveToDate;
	}

	public void setEffectiveToDate(String effectiveToDate) {
		this.effectiveToDate = effectiveToDate;
	}

	public String getPlantId() {
		return plantId;
	}

	public void setPlantId(String plantId) {
		this.plantId = plantId;
	}

	public String getLineId() {
		return lineId;
	}

	public void setLineId(String lineId) {
		this.lineId = lineId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	

}