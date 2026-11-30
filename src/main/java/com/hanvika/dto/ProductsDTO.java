package com.hanvika.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.sql.Date;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductsDTO {

	private long id;
	private String productName;
	private String packSize;
	private String packUnit;
	private String gtinNumber;
	private BigDecimal mrp;
	private String status;
	private String companyId;
	private String companyName;
	private String securityKey;
	private BigDecimal unitPrice;
	private long productId;
	private Timestamp modifiedOn;
	private Timestamp createdOn;
	private String manufactureFor;
	private String plantName;
	private String plantId;
	private String lineName;
	private String lineId;
	private String productType;
	private String useShortUrl;
	private String url;
	private Integer noOfUnits;
	private Boolean active;
	private Boolean isSync;
	// ===== Product Details =====

	private String productDescription;
	private String productCode;

	// ===== Identification =====
	private String licNumber;
	private String registrationNumber;

	// ===== Safety / Compliance =====
	private String antidoteStatement;
	private String cautionarySymbol;

	// ===== Customer Support =====
	private String customerCareDetails;
	// ===== Dates =====
	private Date effectiveFromDate;
	// ===== Manufacturer / Marketing =====
	private String manufacturerName;
	private String marketedBy;

	private String plantNumber;
	private String lineNumber;
	private String skuCode;

	private String productTechnicalName;

	public String getPlantName() {
		return plantName;
	}

	public void setPlantName(String plantName) {
		this.plantName = plantName;
	}

	public String getPlantId() {
		return plantId;
	}

	public void setPlantId(String plantId) {
		this.plantId = plantId;
	}

	public String getLineName() {
		return lineName;
	}

	public void setLineName(String lineName) {
		this.lineName = lineName;
	}

	public String getLineId() {
		return lineId;
	}

	public void setLineId(String lineId) {
		this.lineId = lineId;
	}

	public long getProductId() {
		return productId;
	}

	public void setProductId(long productId) {
		this.productId = productId;
	}

	public Timestamp getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Timestamp modifiedOn) {
		this.modifiedOn = modifiedOn;
	}

	public Timestamp getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Timestamp createdOn) {
		this.createdOn = createdOn;
	}

	public String getManufactureFor() {
		return manufactureFor;
	}

	public void setManufactureFor(String manufactureFor) {
		this.manufactureFor = manufactureFor;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getPackSize() {
		return packSize;
	}

	public void setPackSize(String packSize) {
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

	public BigDecimal getMrp() {
		return mrp;
	}

	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getSecurityKey() {
		return securityKey;
	}

	public void setSecurityKey(String securityKey) {
		this.securityKey = securityKey;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getLicNumber() {
		return licNumber;
	}

	public void setLicNumber(String licNumber) {
		this.licNumber = licNumber;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public void setRegistrationNumber(String registrationNumber) {
		this.registrationNumber = registrationNumber;
	}

	public String getAntidoteStatement() {
		return antidoteStatement;
	}

	public void setAntidoteStatement(String antidoteStatement) {
		this.antidoteStatement = antidoteStatement;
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

	public Date getEffectiveFromDate() {
		return effectiveFromDate;
	}

	public void setEffectiveFromDate(Date effectiveFromDate) {
		this.effectiveFromDate = effectiveFromDate;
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

	public String getProductType() {
		return productType;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}

	public String getUseShortUrl() {
		return useShortUrl;
	}

	public void setUseShortUrl(String useShortUrl) {
		this.useShortUrl = useShortUrl;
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

	public String getSkuCode() {
		return skuCode;
	}

	public void setSkuCode(String skuCode) {
		this.skuCode = skuCode;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getProductTechnicalName() {
		return productTechnicalName;
	}

	public void setProductTechnicalName(String productTechnicalName) {
		this.productTechnicalName = productTechnicalName;
	}

	public Integer getNoOfUnits() {
		return noOfUnits;
	}

	public void setNoOfUnits(Integer noOfUnits) {
		this.noOfUnits = noOfUnits;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Boolean getIsSync() {
		return isSync;
	}

	public void setIsSync(Boolean isSync) {
		this.isSync = isSync;
	}

}
