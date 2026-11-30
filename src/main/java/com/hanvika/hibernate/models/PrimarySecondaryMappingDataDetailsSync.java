package com.hanvika.hibernate.models;

import java.math.BigDecimal;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_PRIMARY_SECONDARY_MAPPING_PRODUCTION_DATA")
public class PrimarySecondaryMappingDataDetailsSync extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public PrimarySecondaryMappingDataDetailsSync() {
	}

	public PrimarySecondaryMappingDataDetailsSync(Long id) {
		this.id = id;
	}

	public PrimarySecondaryMappingDataDetailsSync(String id) {
		this.id = Long.parseLong(id);
	}


	@Column(name = "SECONDARY_COMPANY_NAME" ,nullable = false ,columnDefinition = "NVARCHAR(50)")
    private String secondaryCompanyName;
    
    @Column(name = "SECONDARY_PLANT_NUMBER",nullable = false ,columnDefinition = "NVARCHAR(3)")
    private String secondaryPlantNumber;
    
    @Column(name = "SECONDARY_LINE_NUMBER",nullable = false ,columnDefinition = "NVARCHAR(3)")
    private String secondaryLineNumber;
	
	@Column(name = "SECONDARY_UID_CODE", nullable = false)
	private String secondaryUidCode;
	
	@Column(name = "SECONDARY_GTIN_NUMBER",columnDefinition = "NVARCHAR(13)")
	    private String secondaryGtinNumber;
	
	@Column(name = "SECONDARY_BATCH_NUMBER", columnDefinition = "NVARCHAR(16)")
	private String secondaryBatchNumber;
	
	@Column(name = "SECONDARY_LOT_NUMBER")
	private String secondaryLotNumber;
	
	@Column(name = "SECONDARY_CROP_NAME")
	private String secondaryCropName;
	
	@Column(name = "SECONDARY_VARIETY_NAME")
	private String secondaryVarietyName;
	

	@Column(name = "YEAR")
	private String year;
	
	@Column(name = "IS_SYNC", nullable = false, columnDefinition = "bit")
   	private Boolean isSync = Boolean.FALSE;
	
	@Column(name = "MARKETED_BY")
    private String marketedBy;
    
    @Column(name = "CATEGORY")
    private String category;
    
    @Column(name = "SUB_CATEGORY")
    private String subCategory;

   @Column(name="SEC_MANUFACTURE_DATE",length = 30)
  	private String secManufactureDate;
    
    @Column(name="SEC_EXPIRY_DATE" ,length = 30)
  	private String secExpiryDate;
    
    @Column(name = "SEC_NET_WEIGHT"  ,columnDefinition = "Decimal(10,2) default '0.00'")
    private BigDecimal secNetWeight;
    
   @Column(name = "SEC_NET_WEIGHT_UNITS",columnDefinition = "NVARCHAR(5)")
    private String secNetWeightUnits;
    
    @Column(name = "SEC_NO_OF_POUCHES",columnDefinition = "NVARCHAR(5)")
    private String secNoOfPouches;

 
    @Column(name = "PRIMARY_UID_CODE", nullable = false, unique = true)
	private String primaryUidCode;
    
	@Column(name = "PRIMARY_VARIETY_NAME")
	private String primaryVarietyName;

	@Column(name = "PRIMARY_LOT_NUMBER")
	private String primaryLotNumber;
	
	@Column(name = "PRIMARY_LABEL_NUMBER")
	private String primaryLabelNumber;

	@Column(name = "PRIMARY_MANUFACTURE_DATE", length = 30)
	private String primaryManufactureDate;

	//@Column(name = "PRIMARY_EXPIRY_DATE", length = 30)
	//private String primaryExpiryDate;

	@Column(name = "PRIMARY_PACK_WEIGHT" ,columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal primaryPackWeight;
	
	@Column(name = "PRIMARY_MRP", columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal primaryMrp = BigDecimal.ZERO;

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

	public String getSecondaryGtinNumber() {
		return secondaryGtinNumber;
	}

	public void setSecondaryGtinNumber(String secondaryGtinNumber) {
		this.secondaryGtinNumber = secondaryGtinNumber;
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

	public Boolean getIsSync() {
		return isSync;
	}

	public void setIsSync(Boolean isSync) {
		this.isSync = isSync;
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

	public String getPrimaryLabelNumber() {
		return primaryLabelNumber;
	}

	public void setPrimaryLabelNumber(String primaryLabelNumber) {
		this.primaryLabelNumber = primaryLabelNumber;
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
	
	
	
}
