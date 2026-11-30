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
@Table(name = "CENTRAL_DB_PRODUCT_MASTER")
public class CentralDB_ProductMaster extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public CentralDB_ProductMaster() {
	}

	public CentralDB_ProductMaster(Long id) {
		this.id = id;
	}

	public CentralDB_ProductMaster(String id) {
		this.id = Long.parseLong(id);
	}

	@Column(name = "PRODUCT_NAME", nullable = false, length = 255)
	private String productName;

	@Column(name = "PRODUCT_TECHNICAL_NAME", length = 255)
	private String productTechnicalName;

	@Column(name = "PRODUCT_CODE", length = 100)
	private String productCode;

	@Column(name = "QR_UID", length = 36, unique = true)
	private String qrUid;
	@Column(name="PRODUCT_CATEGORY", length=255) private String productCategory;
	@Column(name="GAZETTE_NOTIFICATION", length=255) private String gazetteNotification;
	@Column(name="COMPOSITION_DETAILS", columnDefinition="TEXT") private String compositionDetails;
	@Column(name="SPECIFICATION_DETAILS", columnDefinition="TEXT") private String specificationDetails;
	@Column(name="CROP_NAME", length=1000) private String cropName;
	@Column(name="DOSAGE", length=1000) private String dosage;

	@Column(name = "PACKING_DESCRIPTION", length = 255)
	private String packingDescription;

	@Column(name = "PACK_SIZE", precision = 10, scale = 2)
	private BigDecimal packSize = BigDecimal.ZERO;

	@Column(name = "PACK_UNIT", length = 50)
	private String packUnit;

	@Column(name = "NO_OF_UNITS")
	private Integer noOfUnits;

	// ================= PRICING =================

	@Column(name = "MRP", precision = 10, scale = 2)
	private BigDecimal mrp = BigDecimal.ZERO;

	@Column(name = "UNIT_PRICE_IN__GRM_ML_", precision = 10, scale = 3)
	private BigDecimal unitPriceInGrmMl = BigDecimal.ZERO;

	// ================= DATE FIELDS =================

	@Column(name = "MFG_DATE")
	private String mfgDate;

	@Column(name = "EXP_DATE")
	private String expDate;

	// ================= REGULATORY INFO =================

	@Column(name = "REGISTRATON_NUMBER", length = 255)
	private String registratonNumber;

	@Column(name = "CAUTIONARY_SYMBOL", columnDefinition = "TEXT")
	private String cautionarySymbol;

	@Column(name = "CUSTOMER_CARE_DETAILS", columnDefinition = "TEXT")
	private String customerCareDetails;

	@Column(name = "ANTIDOTE_STATEMENT", columnDefinition = "TEXT")
	private String antidoteStatement;

	@Column(name = "LIC_NUMBER", length = 250)
	private String licNumber;

	// ================= COMPANY INFO =================

	@Column(name = "MANUFACTURER_NAME", columnDefinition = "TEXT")
	private String manufacturerName;

	@Column(name = "MANUFACTURE_FOR", columnDefinition = "TEXT")
	private String manufactureFor;

	@Column(name = "MARKETED_BY", columnDefinition = "TEXT")
	private String marketedBy;

	@Column(name = "COMPANY_NAME", length = 255)
	private String companyName;

	@Column(name = "COMPANY_ID", columnDefinition = "NVARCHAR(12)")
	private String companyId;

	@Column(name = "PLANT_NAME", length = 255)
	private String plantName;

	@Column(name = "PLANT_ID", length = 255)
	private String plantId;

	@Column(name = "LINE_NAME", length = 255)
	private String lineName;

	@Column(name = "LINE_ID", length = 255)
	private String lineId;

	// ================= STATUS FIELDS =================

	@Column(name = "STATUS")
	private String status;

	@Column(name = "EFFECTIVE_FROM_DATE")
	private String effectiveFromDate;

	@Column(name = "EFFECTIVE_TO_DATE")
	private String effectiveToDate;

	@Column(name = "PRODUCT_IMAGE_PATH")
	private String productImagePath;

	@Column(name = "LEAFLET_PATH",length = 1500)
	private String leafLetPAth;

	@Column(name = "MODIFIED_ON")
	private Timestamp modifiedOn;

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getProductTechnicalName() {
		return productTechnicalName;
	}

	public void setProductTechnicalName(String productTechnicalName) {
		this.productTechnicalName = productTechnicalName;
	}

	public String getProductCode() {
		return productCode;
	}

	public String getQrUid() { return qrUid; }
	public void setQrUid(String qrUid) { this.qrUid = qrUid; }
	public String getProductCategory(){return productCategory;} public void setProductCategory(String v){productCategory=v;}
	public String getGazetteNotification(){return gazetteNotification;} public void setGazetteNotification(String v){gazetteNotification=v;}
	public String getCompositionDetails(){return compositionDetails;} public void setCompositionDetails(String v){compositionDetails=v;}
	public String getSpecificationDetails(){return specificationDetails;} public void setSpecificationDetails(String v){specificationDetails=v;}
	public String getCropName(){return cropName;} public void setCropName(String v){cropName=v;}
	public String getDosage(){return dosage;} public void setDosage(String v){dosage=v;}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}

	public String getPackingDescription() {
		return packingDescription;
	}

	public void setPackingDescription(String packingDescription) {
		this.packingDescription = packingDescription;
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

	public BigDecimal getMrp() {
		return mrp;
	}

	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}

	public BigDecimal getUnitPriceInGrmMl() {
		return unitPriceInGrmMl;
	}

	public void setUnitPriceInGrmMl(BigDecimal unitPriceInGrmMl) {
		this.unitPriceInGrmMl = unitPriceInGrmMl;
	}

	public String getRegistratonNumber() {
		return registratonNumber;
	}

	public void setRegistratonNumber(String registratonNumber) {
		this.registratonNumber = registratonNumber;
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

	public String getLicNumber() {
		return licNumber;
	}

	public void setLicNumber(String licNumber) {
		this.licNumber = licNumber;
	}

	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public String getManufactureFor() {
		return manufactureFor;
	}

	public void setManufactureFor(String manufactureFor) {
		this.manufactureFor = manufactureFor;
	}

	public String getMarketedBy() {
		return marketedBy;
	}

	public void setMarketedBy(String marketedBy) {
		this.marketedBy = marketedBy;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getProductImagePath() {
		return productImagePath;
	}

	public void setProductImagePath(String productImagePath) {
		this.productImagePath = productImagePath;
	}

	public String getLeafLetPAth() {
		return leafLetPAth;
	}

	public void setLeafLetPAth(String leafLetPAth) {
		this.leafLetPAth = leafLetPAth;
	}

	public Timestamp getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Timestamp modifiedOn) {
		this.modifiedOn = modifiedOn;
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

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	@Override
	public String toString() {
		return "CentralDB_ProductMaster [productName=" + productName + ", productTechnicalName=" + productTechnicalName
				+ ", productCode=" + productCode + ", packingDescription=" + packingDescription + ", packSize="
				+ packSize + ", packUnit=" + packUnit + ", noOfUnits=" + noOfUnits + ", mrp=" + mrp
				+ ", unitPriceInGrmMl=" + unitPriceInGrmMl + ", mfgDate=" + mfgDate + ", expDate=" + expDate
				+ ", registratonNumber=" + registratonNumber + ", cautionarySymbol=" + cautionarySymbol
				+ ", customerCareDetails=" + customerCareDetails + ", antidoteStatement=" + antidoteStatement
				+ ", licNumber=" + licNumber + ", manufacturerName=" + manufacturerName + ", manufactureFor="
				+ manufactureFor + ", marketedBy=" + marketedBy + ", companyName=" + companyName + ", companyId="
				+ companyId + ", plantName=" + plantName + ", plantId=" + plantId + ", lineName=" + lineName
				+ ", lineId=" + lineId + ", status=" + status + ", effectiveFromDate=" + effectiveFromDate
				+ ", effectiveToDate=" + effectiveToDate + ", productImagePath=" + productImagePath + ", leafLetPAth="
				+ leafLetPAth + ", modifiedOn=" + modifiedOn + "]";
	}

}
