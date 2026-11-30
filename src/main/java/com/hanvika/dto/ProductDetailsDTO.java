package com.hanvika.dto;

import java.math.BigDecimal;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductDetailsDTO {

	private Long id;
	private String productName;
	private String packUnit;
	private BigDecimal packSize;
	private String gtinNumber;
	private String batchNumber;
	private String lotNumber;
	private String mfgDt;
	private String expDt;
	private BigDecimal mrp;
	private Integer qtySatchesToPrint;
	private String status;
	private String uid;
	private String serialNumber;
	private String cautionarySymbol;
	private String customerCare;
	private String antidote;
	private String manufacturerName;
	private String registratonNumber;
	private String marketedBy;

	private String year;
	private String plantNumber;
	private String lineNumber;
	private String category;
	private String subCategory;
	private String variety;
	private String noofpacks;
	private String productCode;
	private BigDecimal unitPrice;
	private String cropName;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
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

	public String getMfgDt() {
		return mfgDt;
	}

	public void setMfgDt(String mfgDt) {
		this.mfgDt = mfgDt;
	}

	public String getExpDt() {
		return expDt;
	}

	public void setExpDt(String expDt) {
		this.expDt = expDt;
	}

	public BigDecimal getMrp() {
		return mrp;
	}

	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}

	public Integer getQtySatchesToPrint() {
		return qtySatchesToPrint;
	}

	public void setQtySatchesToPrint(Integer qtySatchesToPrint) {
		this.qtySatchesToPrint = qtySatchesToPrint;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getCautionarySymbol() {
		return cautionarySymbol;
	}

	public void setCautionarySymbol(String cautionarySymbol) {
		this.cautionarySymbol = cautionarySymbol;
	}

	public String getCustomerCare() {
		return customerCare;
	}

	public void setCustomerCare(String customerCare) {
		this.customerCare = customerCare;
	}

	public String getAntidote() {
		return antidote;
	}

	public void setAntidote(String antidote) {
		this.antidote = antidote;
	}

	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public String getRegistratonNumber() {
		return registratonNumber;
	}

	public void setRegistratonNumber(String registratonNumber) {
		this.registratonNumber = registratonNumber;
	}

	public String getMarketedBy() {
		return marketedBy;
	}

	public void setMarketedBy(String marketedBy) {
		this.marketedBy = marketedBy;
	}

	public BigDecimal getPackSize() {
		return packSize;
	}

	public void setPackSize(BigDecimal packSize) {
		this.packSize = packSize;
	}

	public String getLotNumber() {
		return lotNumber;
	}

	public void setLotNumber(String lotNumber) {
		this.lotNumber = lotNumber;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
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

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSubCategory() {
		return subCategory;
	}

	public void setSubCategory(String subCategory) {
		this.subCategory = subCategory;
	}

	public String getVariety() {
		return variety;
	}

	public void setVariety(String variety) {
		this.variety = variety;
	}

	public String getNoofpacks() {
		return noofpacks;
	}

	public void setNoofpacks(String noofpacks) {
		this.noofpacks = noofpacks;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public String getCropName() {
		return cropName;
	}

	public void setCropName(String cropName) {
		this.cropName = cropName;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

}
