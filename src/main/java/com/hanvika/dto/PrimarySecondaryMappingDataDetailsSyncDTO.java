package com.hanvika.dto;

import java.math.BigDecimal;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

/**
 * DTO Used for mapping print details
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PrimarySecondaryMappingDataDetailsSyncDTO {

	private long id;
	
	private String secondaryCompanyName;
	private String secondaryPlantNumber;
	private String secondaryLineNumber;
	private String secondaryUidCode;
	private String secondaryGtinNumber;
	private String secondaryBatchNumber;
	private String secondaryLotNumber;
	private String secondaryCropName;
	private String secondaryVarietyName;
	private String year;
	private String marketedBy;
	private String category;
	private String subCategory;
	private String secManufactureDate;
	private String secExpiryDate;
	private BigDecimal secNetWeight;
	private String secNetWeightUnits;
	private String secNoOfPouches;
	
	private String primaryUidCode;
	private String primaryVarietyName;
	private String primaryLotNumber;
	private String primaryManufactureDate;
	private BigDecimal primaryPackWeight;
	private BigDecimal primaryMrp;
	
	private String primaryLabelNumber;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getSecondaryGtinNumber() {
		return secondaryGtinNumber;
	}
	public void setSecondaryGtinNumber(String secondaryGtinNumber) {
		this.secondaryGtinNumber = secondaryGtinNumber;
	}
	public String getSecondaryCompanyName() {
		return secondaryCompanyName;
	}
	public void setSecondaryCompanyName(String secondaryCompanyName) {
		this.secondaryCompanyName = secondaryCompanyName;
	}
	public String getSecondaryPlantNumber() {
		return secondaryPlantNumber;
	}
	public void setSecondaryPlantNumber(String secondaryPlantNumber) {
		this.secondaryPlantNumber = secondaryPlantNumber;
	}
	public String getSecondaryLineNumber() {
		return secondaryLineNumber;
	}
	public void setSecondaryLineNumber(String secondaryLineNumber) {
		this.secondaryLineNumber = secondaryLineNumber;
	}
	public String getSecondaryUidCode() {
		return secondaryUidCode;
	}
	public void setSecondaryUidCode(String secondaryUidCode) {
		this.secondaryUidCode = secondaryUidCode;
	}
	public String getSecondaryBatchNumber() {
		return secondaryBatchNumber;
	}
	public void setSecondaryBatchNumber(String secondaryBatchNumber) {
		this.secondaryBatchNumber = secondaryBatchNumber;
	}
	public String getSecondaryLotNumber() {
		return secondaryLotNumber;
	}
	public void setSecondaryLotNumber(String secondaryLotNumber) {
		this.secondaryLotNumber = secondaryLotNumber;
	}
	public String getSecondaryCropName() {
		return secondaryCropName;
	}
	public void setSecondaryCropName(String secondaryCropName) {
		this.secondaryCropName = secondaryCropName;
	}
	public String getSecondaryVarietyName() {
		return secondaryVarietyName;
	}
	public void setSecondaryVarietyName(String secondaryVarietyName) {
		this.secondaryVarietyName = secondaryVarietyName;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMarketedBy() {
		return marketedBy;
	}
	public void setMarketedBy(String marketedBy) {
		this.marketedBy = marketedBy;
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
	public String getSecManufactureDate() {
		return secManufactureDate;
	}
	public void setSecManufactureDate(String secManufactureDate) {
		this.secManufactureDate = secManufactureDate;
	}
	public String getSecExpiryDate() {
		return secExpiryDate;
	}
	public void setSecExpiryDate(String secExpiryDate) {
		this.secExpiryDate = secExpiryDate;
	}
	public BigDecimal getSecNetWeight() {
		return secNetWeight;
	}
	public void setSecNetWeight(BigDecimal secNetWeight) {
		this.secNetWeight = secNetWeight;
	}
	public String getSecNetWeightUnits() {
		return secNetWeightUnits;
	}
	public void setSecNetWeightUnits(String secNetWeightUnits) {
		this.secNetWeightUnits = secNetWeightUnits;
	}
	public String getSecNoOfPouches() {
		return secNoOfPouches;
	}
	public void setSecNoOfPouches(String secNoOfPouches) {
		this.secNoOfPouches = secNoOfPouches;
	}
	public String getPrimaryUidCode() {
		return primaryUidCode;
	}
	public void setPrimaryUidCode(String primaryUidCode) {
		this.primaryUidCode = primaryUidCode;
	}
	public String getPrimaryVarietyName() {
		return primaryVarietyName;
	}
	public void setPrimaryVarietyName(String primaryVarietyName) {
		this.primaryVarietyName = primaryVarietyName;
	}
	public String getPrimaryLotNumber() {
		return primaryLotNumber;
	}
	public void setPrimaryLotNumber(String primaryLotNumber) {
		this.primaryLotNumber = primaryLotNumber;
	}
	public String getPrimaryManufactureDate() {
		return primaryManufactureDate;
	}
	public void setPrimaryManufactureDate(String primaryManufactureDate) {
		this.primaryManufactureDate = primaryManufactureDate;
	}
	public BigDecimal getPrimaryPackWeight() {
		return primaryPackWeight;
	}
	public void setPrimaryPackWeight(BigDecimal primaryPackWeight) {
		this.primaryPackWeight = primaryPackWeight;
	}
	public BigDecimal getPrimaryMrp() {
		return primaryMrp;
	}
	public void setPrimaryMrp(BigDecimal primaryMrp) {
		this.primaryMrp = primaryMrp;
	}
	public String getPrimaryLabelNumber() {
		return primaryLabelNumber;
	}
	public void setPrimaryLabelNumber(String primaryLabelNumber) {
		this.primaryLabelNumber = primaryLabelNumber;
	}
	@Override
	public String toString() {
		return "PrimarySecondaryMappingDataDetailsSyncDTO [id=" + id + ", secondaryGtinNumber=" + secondaryGtinNumber
				+ ", secondaryCompanyName=" + secondaryCompanyName
				+ ", secondaryPlantNumber=" + secondaryPlantNumber + ", secondaryLineNumber=" + secondaryLineNumber
				+ ", secondaryUidCode=" + secondaryUidCode + ", secondaryBatchNumber=" + secondaryBatchNumber
				+ ", secondaryLotNumber=" + secondaryLotNumber + ", secondaryCropName=" + secondaryCropName
				+ ", secondaryVarietyName=" + secondaryVarietyName + ", year=" + year
				+ ", marketedBy=" + marketedBy + ", category=" + category + ", subCategory=" + subCategory
				+ ", secManufactureDate=" + secManufactureDate + ", secExpiryDate=" + secExpiryDate + ", secNetWeight="
				+ secNetWeight + ", secNetWeightUnits=" + secNetWeightUnits + ", secNoOfPouches=" + secNoOfPouches
				+ ", primaryUidCode=" + primaryUidCode + ", primaryVarietyName=" + primaryVarietyName
				+ ", primaryLotNumber=" + primaryLotNumber + ", primaryManufactureDate=" + primaryManufactureDate
				+ ", primaryPackWeight=" + primaryPackWeight
				+ ", primaryMrp=" + primaryMrp + ", primaryLabelNumber=" + primaryLabelNumber + "]";
	}
	
	
	
}
