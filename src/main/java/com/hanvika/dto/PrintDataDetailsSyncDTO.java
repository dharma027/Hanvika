package com.hanvika.dto;

import java.math.BigDecimal;
import java.sql.Timestamp;

import javax.persistence.Column;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

/**
 * DTO Used for mapping print details
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PrintDataDetailsSyncDTO {

	private long id;
	private String productName;
	private String packUnit;
	private String gtinNumber;
	private String batchNumber;
	private String uidCode;
	private String status;
	private String Url;
	private Boolean active;
	private Boolean isSync;
	private String netWeightUnits;
	private String packedOn;
	private String validUpto;
	private String serialCode;
	private String cropName;
	private String varietyName;
	private String treatedText;
	private String rabi;
	private String kharif;
	private String summer;
	private String qrcodeData;
	private String printJobId;
	private String lotNo;
	private String plantCode;
	private String lotNumber;
	private String variety;
	private String treatment;
	private String materialSuffix;
	private String companyName;
	private String lineCode;
	private String printedPlantCode;
	private String printedUserId;
	private String codesYear;
	private String delimiter;
	private String line_no;
	private Long minSerialNo;
	private Long maxSerialNo;
	private Long serialNo;
	private BigDecimal packSize;
	private BigDecimal totalNetWeight;
	private BigDecimal mrp;
	private BigDecimal unitPrice;
	private String netWeight;
	private BigDecimal physicalPurity;
	private BigDecimal germination;
	private BigDecimal geneticPurity;
	private BigDecimal treatedWithDeltamthain;
	private Timestamp createdon;
	private String aliasCode;

	private String noOfPackets;
	private String inOut;
	private String rfid;

	private BigDecimal grossWeight;

	private String inAndOut;

	private String customerCode;
	private String plantName;
	private String lineName;
	private String skuCode;

	private Boolean used;
	private int yearOfUsage;

	private String uidBy;
	private String useShortUrl;
	private String shortUrl;

	private String productionPlanId;
	private String userId;
	private int YearofUsage;

	private String dateOfTest;
	private String manufactureDate;
	private String expiryDate;
	private String usedDate;
	private String printedOn;
	private BigDecimal totalMrp;
	private String productCode;
	private String netContents;
	private Integer noOfUnits;
	private String customerName;

	public String getLotNo() {
		return lotNo;
	}

	public void setLotNo(String lotNo) {
		this.lotNo = lotNo;
	}

	public String getPlantCode() {
		return plantCode;
	}

	public void setPlantCode(String plantCode) {
		this.plantCode = plantCode;
	}

	public String getPrintJobId() {
		return printJobId;
	}

	public void setPrintJobId(String printJobId) {
		this.printJobId = printJobId;
	}

	public String getPrintedOn() {
		return printedOn;
	}

	public void setPrintedOn(String printedOn) {
		this.printedOn = printedOn;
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

	public BigDecimal getMrp() {
		return mrp;
	}

	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}

	public String getUidCode() {
		return uidCode;
	}

	public void setUidCode(String uidCode) {
		this.uidCode = uidCode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getSerialNo() {
		return serialNo;
	}

	public void setSerialNo(Long serialNo) {
		this.serialNo = serialNo;
	}

	public String getUrl() {
		return Url;
	}

	public void setUrl(String url) {
		Url = url;
	}

	public Timestamp getCreatedon() {
		return createdon;
	}

	public void setCreatedon(Timestamp createdon) {
		this.createdon = createdon;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Boolean getIsSync() {
		return isSync;
	}

	public void setIsSync(Boolean isSync) {
		this.isSync = isSync;
	}

	public String getNetWeightUnits() {
		return netWeightUnits;
	}

	public void setNetWeightUnits(String netWeightUnits) {
		this.netWeightUnits = netWeightUnits;
	}

	public String getPackedOn() {
		return packedOn;
	}

	public void setPackedOn(String packedOn) {
		this.packedOn = packedOn;
	}

	public String getValidUpto() {
		return validUpto;
	}

	public void setValidUpto(String validUpto) {
		this.validUpto = validUpto;
	}

	public String getSerialCode() {
		return serialCode;
	}

	public void setSerialCode(String serialCode) {
		this.serialCode = serialCode;
	}

	public String getCropName() {
		return cropName;
	}

	public void setCropName(String cropName) {
		this.cropName = cropName;
	}

	public String getVarietyName() {
		return varietyName;
	}

	public void setVarietyName(String varietyName) {
		this.varietyName = varietyName;
	}

	public String getTreatedText() {
		return treatedText;
	}

	public void setTreatedText(String treatedText) {
		this.treatedText = treatedText;
	}

	public String getRabi() {
		return rabi;
	}

	public void setRabi(String rabi) {
		this.rabi = rabi;
	}

	public String getKharif() {
		return kharif;
	}

	public void setKharif(String kharif) {
		this.kharif = kharif;
	}

	public String getSummer() {
		return summer;
	}

	public void setSummer(String summer) {
		this.summer = summer;
	}

	public String getQrcodeData() {
		return qrcodeData;
	}

	public void setQrcodeData(String qrcodeData) {
		this.qrcodeData = qrcodeData;
	}

	public BigDecimal getPhysicalPurity() {
		return physicalPurity;
	}

	public void setPhysicalPurity(BigDecimal physicalPurity) {
		this.physicalPurity = physicalPurity;
	}

	public BigDecimal getGermination() {
		return germination;
	}

	public void setGermination(BigDecimal germination) {
		this.germination = germination;
	}

	public BigDecimal getGeneticPurity() {
		return geneticPurity;
	}

	public void setGeneticPurity(BigDecimal geneticPurity) {
		this.geneticPurity = geneticPurity;
	}

	public BigDecimal getTreatedWithDeltamthain() {
		return treatedWithDeltamthain;
	}

	public void setTreatedWithDeltamthain(BigDecimal treatedWithDeltamthain) {
		this.treatedWithDeltamthain = treatedWithDeltamthain;
	}

	public String getLotNumber() {
		return lotNumber;
	}

	public void setLotNumber(String lotNumber) {
		this.lotNumber = lotNumber;
	}

	public String getVariety() {
		return variety;
	}

	public void setVariety(String variety) {
		this.variety = variety;
	}

	public String getTreatment() {
		return treatment;
	}

	public void setTreatment(String treatment) {
		this.treatment = treatment;
	}

	public String getMaterialSuffix() {
		return materialSuffix;
	}

	public void setMaterialSuffix(String materialSuffix) {
		this.materialSuffix = materialSuffix;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getLineCode() {
		return lineCode;
	}

	public void setLineCode(String lineCode) {
		this.lineCode = lineCode;
	}

	public String getPrintedPlantCode() {
		return printedPlantCode;
	}

	public void setPrintedPlantCode(String printedPlantCode) {
		this.printedPlantCode = printedPlantCode;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public BigDecimal getPackSize() {
		return packSize;
	}

	public void setPackSize(BigDecimal packSize) {
		this.packSize = packSize;
	}

	public BigDecimal getTotalNetWeight() {
		return totalNetWeight;
	}

	public void setTotalNetWeight(BigDecimal totalNetWeight) {
		this.totalNetWeight = totalNetWeight;
	}

	public String getCodesYear() {
		return codesYear;
	}

	public void setCodesYear(String codesYear) {
		this.codesYear = codesYear;
	}

	public String getDelimiter() {
		return delimiter;
	}

	public void setDelimiter(String delimiter) {
		this.delimiter = delimiter;
	}

	public long getMinSerialNo() {
		return minSerialNo;
	}

	public String getLine_no() {
		return line_no;
	}

	public void setLine_no(String line_no) {
		this.line_no = line_no;
	}

	public Long getMaxSerialNo() {
		return maxSerialNo;
	}

	public void setMaxSerialNo(Long maxSerialNo) {
		this.maxSerialNo = maxSerialNo;
	}

	public void setMinSerialNo(Long minSerialNo) {
		this.minSerialNo = minSerialNo;
	}

	public String getAliasCode() {
		return aliasCode;
	}

	public void setAliasCode(String aliasCode) {
		this.aliasCode = aliasCode;
	}

	public BigDecimal getGrossWeight() {
		return grossWeight;
	}

	public void setGrossWeight(BigDecimal grossWeight) {
		this.grossWeight = grossWeight;
	}

	public String getInOut() {
		return inOut;
	}

	public void setInOut(String inOut) {
		this.inOut = inOut;
	}

	public String getRfid() {
		return rfid;
	}

	public void setRfid(String rfid) {
		this.rfid = rfid;
	}

	public String getInAndOut() {
		return inAndOut;
	}

	public void setInAndOut(String inAndOut) {
		this.inAndOut = inAndOut;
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

	public String getSkuCode() {
		return skuCode;
	}

	public void setSkuCode(String skuCode) {
		this.skuCode = skuCode;
	}

	public Boolean getUsed() {
		return used;
	}

	public void setUsed(Boolean used) {
		this.used = used;
	}

	public int getYearOfUsage() {
		return yearOfUsage;
	}

	public void setYearOfUsage(int yearOfUsage) {
		this.yearOfUsage = yearOfUsage;
	}

	public String getUidBy() {
		return uidBy;
	}

	public void setUidBy(String uidBy) {
		this.uidBy = uidBy;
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

	public String getProductionPlanId() {
		return productionPlanId;
	}

	public void setProductionPlanId(String productionPlanId) {
		this.productionPlanId = productionPlanId;
	}

	/**
	 * @return
	 */
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUsedDate() {
		return usedDate;
	}

	public void setUsedDate(String usedDate) {
		this.usedDate = usedDate;
	}

	public String getNoOfPackets() {
		return noOfPackets;
	}

	public void setNoOfPackets(String noOfPackets) {
		this.noOfPackets = noOfPackets;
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

	public String getPrintedUserId() {
		return printedUserId;
	}

	public void setPrintedUserId(String printedUserId) {
		this.printedUserId = printedUserId;
	}

	public int getYearofUsage() {
		return YearofUsage;
	}

	public void setYearofUsage(int yearofUsage) {
		YearofUsage = yearofUsage;
	}

	public String getDateOfTest() {
		return dateOfTest;
	}

	public void setDateOfTest(String dateOfTest) {
		this.dateOfTest = dateOfTest;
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

	public String getNetContents() {
		return netContents;
	}

	public void setNetContents(String netContents) {
		this.netContents = netContents;
	}

	public Integer getNoOfUnits() {
		return noOfUnits;
	}

	public void setNoOfUnits(Integer noOfUnits) {
		this.noOfUnits = noOfUnits;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	

	public String getNetWeight() {
		return netWeight;
	}

	public void setNetWeight(String netWeight) {
		this.netWeight = netWeight;
	}

	@Override
	public String toString() {
		return "PrintDataDetailsSyncDTO [id=" + id + ", productName=" + productName + ", packUnit=" + packUnit
				+ ", gtinNumber=" + gtinNumber + ", batchNumber=" + batchNumber + ", uidCode=" + uidCode + ", status="
				+ status + ", Url=" + Url + ", active=" + active + ", isSync=" + isSync + ", netWeightUnits="
				+ netWeightUnits + ", packedOn=" + packedOn + ", validUpto=" + validUpto + ", serialCode=" + serialCode
				+ ", cropName=" + cropName + ", varietyName=" + varietyName + ", treatedText=" + treatedText + ", rabi="
				+ rabi + ", kharif=" + kharif + ", summer=" + summer + ", qrcodeData=" + qrcodeData + ", printJobId="
				+ printJobId + ", lotNo=" + lotNo + ", plantCode=" + plantCode + ", lotNumber=" + lotNumber
				+ ", variety=" + variety + ", treatment=" + treatment + ", materialSuffix=" + materialSuffix
				+ ", companyName=" + companyName + ", lineCode=" + lineCode + ", printedPlantCode=" + printedPlantCode
				+ ", printedUserId=" + printedUserId + ", codesYear=" + codesYear + ", delimiter=" + delimiter
				+ ", line_no=" + line_no + ", minSerialNo=" + minSerialNo + ", maxSerialNo=" + maxSerialNo
				+ ", serialNo=" + serialNo + ", packSize=" + packSize + ", totalNetWeight=" + totalNetWeight + ", mrp="
				+ mrp + ", unitPrice=" + unitPrice + ", netWeight=" + netWeight + ", physicalPurity=" + physicalPurity
				+ ", germination=" + germination + ", geneticPurity=" + geneticPurity + ", treatedWithDeltamthain="
				+ treatedWithDeltamthain + ", createdon=" + createdon + ", aliasCode=" + aliasCode + ", noOfPackets="
				+ noOfPackets + ", inOut=" + inOut + ", rfid=" + rfid + ", grossWeight=" + grossWeight + ", inAndOut="
				+ inAndOut + ", customerCode=" + customerCode + ", plantName=" + plantName + ", lineName=" + lineName
				+ ", skuCode=" + skuCode + ", used=" + used + ", yearOfUsage=" + yearOfUsage + ", uidBy=" + uidBy
				+ ", useShortUrl=" + useShortUrl + ", shortUrl=" + shortUrl + ", productionPlanId=" + productionPlanId
				+ ", userId=" + userId + ", YearofUsage=" + YearofUsage + ", dateOfTest=" + dateOfTest
				+ ", manufactureDate=" + manufactureDate + ", expiryDate=" + expiryDate + ", usedDate=" + usedDate
				+ ", printedOn=" + printedOn + ", totalMrp=" + totalMrp + ", productCode=" + productCode
				+ ", netContents=" + netContents + ", noOfUnits=" + noOfUnits + ", customerName=" + customerName + "]";
	}

}
