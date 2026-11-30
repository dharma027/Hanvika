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
@Table(name = "PRODUCT_MASTER")
public class ProductMaster extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public ProductMaster() {
	}

	public ProductMaster(Long id) {
		this.id = id;
	}

	public ProductMaster(String id) {
		this.id = Long.parseLong(id);
	}

	@Column(name = "PRODUCT_NAME", nullable = false, length = 255)
	private String productName;

	@Column(name = "PRODUCT_TECHNICAL_NAME", nullable = false, length = 255)
	private String productTechnicalName;

	@Column(name = "PRODUCT_CODE", nullable = false, length = 255)
	private String productCode;

	@Column(name = "PACK_SIZE", nullable = false)
	private String packSize;

	@Column(name = "PACK_UNIT", nullable = false, length = 20)
	private String packUnit;

	@Column(name = "MRP", precision = 12, scale = 2)
	private BigDecimal mrp = BigDecimal.ZERO;

	@Column(name = "UNIT_PRICE", precision = 1, scale = 3)
	private BigDecimal unitPrice = BigDecimal.ZERO;

	@Column(name = "NO_OF_UNITS")
	private Integer noOfUnits;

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

	@Column(name = "STATUS", length = 10)
	private String status;

	@Column(name = "PRODUCT_TYPE", length = 255)
	private String productType;

	@Column(name = "USE_SHORT_URL")
	private String useShortUrl;

	@Column(name = "PRODUCT_DESCRIPTION")
	private String productDescription;

	@Column(name = "PLANT_NUMBER")
	private String plantNumber;

	@Column(name = "LINE_NUMBER")
	private String lineNumber;

	@Column(name = "IS_SYNC", nullable = false, columnDefinition = "bit")
	private Boolean isSync = Boolean.FALSE;
	
	@Column(name = "SYNC_QTY", columnDefinition = "int default 0")
	private int syncQty;
	
	@Column(name = "MODIFIED_ON", length = 30)
	private Timestamp modifiedOn;

	// Getters & Setters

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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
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

	public String getProductTechnicalName() {
		return productTechnicalName;
	}

	public void setProductTechnicalName(String productTechnicalName) {
		this.productTechnicalName = productTechnicalName;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setProductCode(String productCode) {
		this.productCode = productCode;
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

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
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

	public Integer getNoOfUnits() {
		return noOfUnits;
	}

	public void setNoOfUnits(Integer noOfUnits) {
		this.noOfUnits = noOfUnits;
	}

	public String getPackSize() {
		return packSize;
	}

	public void setPackSize(String packSize) {
		this.packSize = packSize;
	}

	public Boolean getIsSync() {
		return isSync;
	}

	public void setIsSync(Boolean isSync) {
		this.isSync = isSync;
	}

	public int getSyncQty() {
		return syncQty;
	}

	public void setSyncQty(int syncQty) {
		this.syncQty = syncQty;
	}

	public Timestamp getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Timestamp modifiedOn) {
		this.modifiedOn = modifiedOn;
	}

}
