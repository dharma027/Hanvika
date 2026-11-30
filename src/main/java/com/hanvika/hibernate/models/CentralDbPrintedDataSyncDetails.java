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
public class CentralDbPrintedDataSyncDetails extends BaseEntity {

    private static final long serialVersionUID = 1L;

    public CentralDbPrintedDataSyncDetails() {}

    public CentralDbPrintedDataSyncDetails(Long id) {
        this.id = id;
    }

    public CentralDbPrintedDataSyncDetails(String id) {
        this.id = Long.parseLong(id);
    }

    // =====================================================
    // PrintJobMaster Fields
    // =====================================================

    @Column(name = "PRINT_JOB_MASTER_ID")
    private Long printJobMasterId;

    @Column(name = "PRODUCT_MASTER_ID")
    private Long productMasterId;

    @Column(name = "PJ_PRODUCT_NAME", length = 50)
    private String pjProductName;

    @Column(name = "PJ_PACK_SIZE", precision = 10, scale = 2)
    private BigDecimal pjPackSize;

    @Column(name = "PJ_PACK_UNIT", length = 5)
    private String pjPackUnit;

    @Column(name = "PJ_GTIN_NUMBER", length = 13)
    private String pjGtinNumber;

    @Column(name = "PJ_BATCH_NUMBER", length = 16)
    private String pjBatchNumber;

    @Column(name = "PJ_MANUFACTURE_DATE")
    private Timestamp pjManufactureDate;

    @Column(name = "PJ_EXPIRY_DATE")
    private Timestamp pjExpiryDate;

    @Column(name = "PJ_MRP", precision = 10, scale = 2)
    private BigDecimal pjMrp;

    @Column(name = "PJ_UNIT_PRICE", precision = 10, scale = 2)
    private BigDecimal pjUnitPrice;

    @Column(name = "QTY_SATCHES_TO_PRINT")
    private int qtySatchesToPrint;

    @Column(name = "START_TIME")
    private Timestamp startTime;

    @Column(name = "END_TIME")
    private Timestamp endTime;

    @Column(name = "NO_OF_SATCHES_PRINTED")
    private int noOfSachesPrinted;

    @Column(name = "PJ_STATUS")
    private String pjStatus;

    @Column(name = "THREAD_ID")
    private long threadId;

    @Column(name = "COMPANY_CODE")
    private String companyCode;

    @Column(name = "PLANT_CODE")
    private String plantCode;

    @Column(name = "LINE_CODE")
    private String lineCode;

    @Column(name = "PRINTING_STATUS")
    private String printingStatus;

    @Column(name = "PJ_USER_ID")
    private String pjUserId;

    @Column(name = "SELECTED_TEMPLATE_NAME")
    private String selectedTemplateName;

    @Column(name = "SYNC_QTY")
    private int syncQty;

    @Column(name = "PJ_USE_SHORT_URL")
    private String pjUseShortUrl;

    @Column(name = "PREV_JOB_ID")
    private String previousJobId;

    @Column(name = "PJ_SKU_CODE", length = 50)
    private String pjSkuCode;

    // =====================================================
    // ProductMaster Fields
    // =====================================================

    @Column(name = "PM_ID")
    private Long pmId;

    @Column(name = "PM_PRODUCT_NAME", length = 255)
    private String pmProductName;

    @Column(name = "PM_GTIN_NUMBER", length = 50)
    private String pmGtinNumber;

    @Column(name = "PM_SKU_CODE", length = 50)
    private String pmSkuCode;

    @Column(name = "PM_PACK_SIZE")
    private Integer pmPackSize;

    @Column(name = "PM_PACK_UNIT", length = 20)
    private String pmPackUnit;

    @Column(name = "PM_MRP", precision = 12, scale = 2)
    private BigDecimal pmMrp;

    @Column(name = "PM_UNIT_PRICE", precision = 12, scale = 2)
    private BigDecimal pmUnitPrice;

    @Column(name = "COMPANY_DETAILS_ID")
    private Long companyDetailsId;

    @Column(name = "PM_STATUS", length = 10)
    private String pmStatus;

    @Column(name = "PRODUCT_TYPE", length = 255)
    private String productType;

    @Column(name = "PM_USE_SHORT_URL")
    private String pmUseShortUrl;

    @Column(name = "PRODUCT_DESCRIPTION", columnDefinition = "TEXT")
    private String productDescription;

    @Column(name = "PM_PLANT_NUMBER")
    private String pmPlantNumber;

    @Column(name = "PM_LINE_NUMBER")
    private String pmLineNumber;

    // =====================================================
    // ProductionPlanMaster Fields
    // =====================================================

    @Column(name = "PRODUCTION_PLAN_MASTER_ID")
    private Long productionPlanMasterId;

    @Column(name = "PRODUCTION_COMPANY_ID")
    private Long productionCompanyId;

    @Column(name = "PRODUCTION_COMPANY_NAME", length = 50)
    private String productionCompanyName;

    @Column(name = "PRODUCTION_PLANT_NAME", length = 50)
    private String productionPlantName;

    @Column(name = "PRODUCTION_LINE_NAME", length = 50)
    private String productionLineName;

    @Column(name = "PRODUCTION_YEAR", length = 4)
    private String productionYear;

    @Column(name = "CODE_COUNTS")
    private int codeCounts;

    @Column(name = "EXCESS_CODE_COUNT")
    private int excessCodeCount;

    @Column(name = "PRODUCTION_STATUS", length = 8)
    private String productionStatus;

    // =====================================================
    // PrintedDataDetails Fields
    // =====================================================

    @Column(name = "PRINTED_PRODUCT_MASTER_ID")
    private Long printedProductMasterId;

    @Column(name = "PRINTED_PRODUCT_NAME", length = 50)
    private String printedProductName;

    @Column(name = "PRINTED_PACK_SIZE", precision = 10, scale = 2)
    private BigDecimal printedPackSize;

    @Column(name = "PRINTED_PACK_UNIT", length = 5)
    private String printedPackUnit;

    @Column(name = "PRINTED_GTIN_NUMBER", length = 13)
    private String printedGtinNumber;

    @Column(name = "PRINTED_BATCH_NUMBER", length = 16)
    private String printedBatchNumber;

    @Column(name = "PRINTED_MANUFACTURE_DATE")
    private Timestamp printedManufactureDate;

    @Column(name = "PRINTED_EXPIRY_DATE")
    private Timestamp printedExpiryDate;

    @Column(name = "PRINTED_MRP", precision = 10, scale = 2)
    private BigDecimal printedMrp;

    @Column(name = "UID_CODE", nullable = false)
    private String uidCode;

    @Column(name = "URL")
    private String url;

    @Column(name = "PRINTED_STATUS")
    private String printedStatus;

    @Column(name = "SERIAL_NUMBER")
    private Long serialNumber;

    @Column(name = "IS_SYNC")
    private Boolean isSync;

    @Column(name = "CUSTOMER_NAME", length = 50)
    private String customerName;

    @Column(name = "CUSTOMER_CODE", length = 10)
    private String customerCode;

    @Column(name = "PRINTED_PLANT_NAME", length = 50)
    private String printedPlantName;

    @Column(name = "PRINTED_PLANT_NUMBER", length = 3)
    private String printedPlantNumber;

    @Column(name = "PRINTED_LINE_NAME", length = 50)
    private String printedLineName;

    @Column(name = "PRINTED_LINE_NUMBER", length = 3)
    private String printedLineNumber;

    @Column(name = "YEAR_OF_USAGE")
    private int yearOfUsage;

    @Column(name = "USED")
    private Boolean used;

    @Column(name = "USED_DATE")
    private Timestamp usedDate;

    @Column(name = "PRINTED_ON")
    private Timestamp printedOn;

    @Column(name = "PRINTED_USER_ID")
    private String printedUserId;

    @Column(name = "CODES_YEAR")
    private String codesYear;

    @Column(name = "PRINTED_UNIT_PRICE", precision = 10, scale = 2)
    private BigDecimal printedUnitPrice;

    @Column(name = "PRINTED_USE_SHORT_URL")
    private String printedUseShortUrl;

    @Column(name = "SHORT_URL")
    private String shortUrl;

    @Column(name = "UID_BY")
    private String uidBy;

    // =====================================================
    // Transient Fields
    // =====================================================

    private String mfdDate;
    private String expDate;
    private String printedDate;
    
    // =====================================================
    // Getters and Setters
    // ===================================================== 
    
  
	public Long getPrintJobMasterId() {
		return printJobMasterId;
	}

	public void setPrintJobMasterId(Long printJobMasterId) {
		this.printJobMasterId = printJobMasterId;
	}

	public Long getProductMasterId() {
		return productMasterId;
	}

	public void setProductMasterId(Long productMasterId) {
		this.productMasterId = productMasterId;
	}

	public String getPjProductName() {
		return pjProductName;
	}

	public void setPjProductName(String pjProductName) {
		this.pjProductName = pjProductName;
	}

	public BigDecimal getPjPackSize() {
		return pjPackSize;
	}

	public void setPjPackSize(BigDecimal pjPackSize) {
		this.pjPackSize = pjPackSize;
	}

	public String getPjPackUnit() {
		return pjPackUnit;
	}

	public void setPjPackUnit(String pjPackUnit) {
		this.pjPackUnit = pjPackUnit;
	}

	public String getPjGtinNumber() {
		return pjGtinNumber;
	}

	public void setPjGtinNumber(String pjGtinNumber) {
		this.pjGtinNumber = pjGtinNumber;
	}

	public String getPjBatchNumber() {
		return pjBatchNumber;
	}

	public void setPjBatchNumber(String pjBatchNumber) {
		this.pjBatchNumber = pjBatchNumber;
	}

	public Timestamp getPjManufactureDate() {
		return pjManufactureDate;
	}

	public void setPjManufactureDate(Timestamp pjManufactureDate) {
		this.pjManufactureDate = pjManufactureDate;
	}

	public Timestamp getPjExpiryDate() {
		return pjExpiryDate;
	}

	public void setPjExpiryDate(Timestamp pjExpiryDate) {
		this.pjExpiryDate = pjExpiryDate;
	}

	public BigDecimal getPjMrp() {
		return pjMrp;
	}

	public void setPjMrp(BigDecimal pjMrp) {
		this.pjMrp = pjMrp;
	}

	public BigDecimal getPjUnitPrice() {
		return pjUnitPrice;
	}

	public void setPjUnitPrice(BigDecimal pjUnitPrice) {
		this.pjUnitPrice = pjUnitPrice;
	}

	public int getQtySatchesToPrint() {
		return qtySatchesToPrint;
	}

	public void setQtySatchesToPrint(int qtySatchesToPrint) {
		this.qtySatchesToPrint = qtySatchesToPrint;
	}

	public Timestamp getStartTime() {
		return startTime;
	}

	public void setStartTime(Timestamp startTime) {
		this.startTime = startTime;
	}

	public Timestamp getEndTime() {
		return endTime;
	}

	public void setEndTime(Timestamp endTime) {
		this.endTime = endTime;
	}

	public int getNoOfSachesPrinted() {
		return noOfSachesPrinted;
	}

	public void setNoOfSachesPrinted(int noOfSachesPrinted) {
		this.noOfSachesPrinted = noOfSachesPrinted;
	}

	public String getPjStatus() {
		return pjStatus;
	}

	public void setPjStatus(String pjStatus) {
		this.pjStatus = pjStatus;
	}

	public long getThreadId() {
		return threadId;
	}

	public void setThreadId(long threadId) {
		this.threadId = threadId;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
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

	public String getPrintingStatus() {
		return printingStatus;
	}

	public void setPrintingStatus(String printingStatus) {
		this.printingStatus = printingStatus;
	}

	public String getPjUserId() {
		return pjUserId;
	}

	public void setPjUserId(String pjUserId) {
		this.pjUserId = pjUserId;
	}

	public String getSelectedTemplateName() {
		return selectedTemplateName;
	}

	public void setSelectedTemplateName(String selectedTemplateName) {
		this.selectedTemplateName = selectedTemplateName;
	}

	public int getSyncQty() {
		return syncQty;
	}

	public void setSyncQty(int syncQty) {
		this.syncQty = syncQty;
	}

	public String getPjUseShortUrl() {
		return pjUseShortUrl;
	}

	public void setPjUseShortUrl(String pjUseShortUrl) {
		this.pjUseShortUrl = pjUseShortUrl;
	}

	public String getPreviousJobId() {
		return previousJobId;
	}

	public void setPreviousJobId(String previousJobId) {
		this.previousJobId = previousJobId;
	}

	public String getPjSkuCode() {
		return pjSkuCode;
	}

	public void setPjSkuCode(String pjSkuCode) {
		this.pjSkuCode = pjSkuCode;
	}

	public Long getPmId() {
		return pmId;
	}

	public void setPmId(Long pmId) {
		this.pmId = pmId;
	}

	public String getPmProductName() {
		return pmProductName;
	}

	public void setPmProductName(String pmProductName) {
		this.pmProductName = pmProductName;
	}

	public String getPmGtinNumber() {
		return pmGtinNumber;
	}

	public void setPmGtinNumber(String pmGtinNumber) {
		this.pmGtinNumber = pmGtinNumber;
	}

	public String getPmSkuCode() {
		return pmSkuCode;
	}

	public void setPmSkuCode(String pmSkuCode) {
		this.pmSkuCode = pmSkuCode;
	}

	public Integer getPmPackSize() {
		return pmPackSize;
	}

	public void setPmPackSize(Integer pmPackSize) {
		this.pmPackSize = pmPackSize;
	}

	public String getPmPackUnit() {
		return pmPackUnit;
	}

	public void setPmPackUnit(String pmPackUnit) {
		this.pmPackUnit = pmPackUnit;
	}

	public BigDecimal getPmMrp() {
		return pmMrp;
	}

	public void setPmMrp(BigDecimal pmMrp) {
		this.pmMrp = pmMrp;
	}

	public BigDecimal getPmUnitPrice() {
		return pmUnitPrice;
	}

	public void setPmUnitPrice(BigDecimal pmUnitPrice) {
		this.pmUnitPrice = pmUnitPrice;
	}

	public Long getCompanyDetailsId() {
		return companyDetailsId;
	}

	public void setCompanyDetailsId(Long companyDetailsId) {
		this.companyDetailsId = companyDetailsId;
	}

	public String getPmStatus() {
		return pmStatus;
	}

	public void setPmStatus(String pmStatus) {
		this.pmStatus = pmStatus;
	}

	public String getProductType() {
		return productType;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}

	public String getPmUseShortUrl() {
		return pmUseShortUrl;
	}

	public void setPmUseShortUrl(String pmUseShortUrl) {
		this.pmUseShortUrl = pmUseShortUrl;
	}

	public String getProductDescription() {
		return productDescription;
	}

	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}

	public String getPmPlantNumber() {
		return pmPlantNumber;
	}

	public void setPmPlantNumber(String pmPlantNumber) {
		this.pmPlantNumber = pmPlantNumber;
	}

	public String getPmLineNumber() {
		return pmLineNumber;
	}

	public void setPmLineNumber(String pmLineNumber) {
		this.pmLineNumber = pmLineNumber;
	}

	public Long getProductionPlanMasterId() {
		return productionPlanMasterId;
	}

	public void setProductionPlanMasterId(Long productionPlanMasterId) {
		this.productionPlanMasterId = productionPlanMasterId;
	}

	public Long getProductionCompanyId() {
		return productionCompanyId;
	}

	public void setProductionCompanyId(Long productionCompanyId) {
		this.productionCompanyId = productionCompanyId;
	}

	public String getProductionCompanyName() {
		return productionCompanyName;
	}

	public void setProductionCompanyName(String productionCompanyName) {
		this.productionCompanyName = productionCompanyName;
	}

	public String getProductionPlantName() {
		return productionPlantName;
	}

	public void setProductionPlantName(String productionPlantName) {
		this.productionPlantName = productionPlantName;
	}

	public String getProductionLineName() {
		return productionLineName;
	}

	public void setProductionLineName(String productionLineName) {
		this.productionLineName = productionLineName;
	}

	public String getProductionYear() {
		return productionYear;
	}

	public void setProductionYear(String productionYear) {
		this.productionYear = productionYear;
	}

	public int getCodeCounts() {
		return codeCounts;
	}

	public void setCodeCounts(int codeCounts) {
		this.codeCounts = codeCounts;
	}

	public int getExcessCodeCount() {
		return excessCodeCount;
	}

	public void setExcessCodeCount(int excessCodeCount) {
		this.excessCodeCount = excessCodeCount;
	}

	public String getProductionStatus() {
		return productionStatus;
	}

	public void setProductionStatus(String productionStatus) {
		this.productionStatus = productionStatus;
	}

	public Long getPrintedProductMasterId() {
		return printedProductMasterId;
	}

	public void setPrintedProductMasterId(Long printedProductMasterId) {
		this.printedProductMasterId = printedProductMasterId;
	}

	public String getPrintedProductName() {
		return printedProductName;
	}

	public void setPrintedProductName(String printedProductName) {
		this.printedProductName = printedProductName;
	}

	public BigDecimal getPrintedPackSize() {
		return printedPackSize;
	}

	public void setPrintedPackSize(BigDecimal printedPackSize) {
		this.printedPackSize = printedPackSize;
	}

	public String getPrintedPackUnit() {
		return printedPackUnit;
	}

	public void setPrintedPackUnit(String printedPackUnit) {
		this.printedPackUnit = printedPackUnit;
	}

	public String getPrintedGtinNumber() {
		return printedGtinNumber;
	}

	public void setPrintedGtinNumber(String printedGtinNumber) {
		this.printedGtinNumber = printedGtinNumber;
	}

	public String getPrintedBatchNumber() {
		return printedBatchNumber;
	}

	public void setPrintedBatchNumber(String printedBatchNumber) {
		this.printedBatchNumber = printedBatchNumber;
	}

	public Timestamp getPrintedManufactureDate() {
		return printedManufactureDate;
	}

	public void setPrintedManufactureDate(Timestamp printedManufactureDate) {
		this.printedManufactureDate = printedManufactureDate;
	}

	public Timestamp getPrintedExpiryDate() {
		return printedExpiryDate;
	}

	public void setPrintedExpiryDate(Timestamp printedExpiryDate) {
		this.printedExpiryDate = printedExpiryDate;
	}

	public BigDecimal getPrintedMrp() {
		return printedMrp;
	}

	public void setPrintedMrp(BigDecimal printedMrp) {
		this.printedMrp = printedMrp;
	}

	public String getUidCode() {
		return uidCode;
	}

	public void setUidCode(String uidCode) {
		this.uidCode = uidCode;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getPrintedStatus() {
		return printedStatus;
	}

	public void setPrintedStatus(String printedStatus) {
		this.printedStatus = printedStatus;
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

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getPrintedPlantName() {
		return printedPlantName;
	}

	public void setPrintedPlantName(String printedPlantName) {
		this.printedPlantName = printedPlantName;
	}

	public String getPrintedPlantNumber() {
		return printedPlantNumber;
	}

	public void setPrintedPlantNumber(String printedPlantNumber) {
		this.printedPlantNumber = printedPlantNumber;
	}

	public String getPrintedLineName() {
		return printedLineName;
	}

	public void setPrintedLineName(String printedLineName) {
		this.printedLineName = printedLineName;
	}

	public String getPrintedLineNumber() {
		return printedLineNumber;
	}

	public void setPrintedLineNumber(String printedLineNumber) {
		this.printedLineNumber = printedLineNumber;
	}

	public int getYearOfUsage() {
		return yearOfUsage;
	}

	public void setYearOfUsage(int yearOfUsage) {
		this.yearOfUsage = yearOfUsage;
	}

	public Boolean getUsed() {
		return used;
	}

	public void setUsed(Boolean used) {
		this.used = used;
	}

	public Timestamp getUsedDate() {
		return usedDate;
	}

	public void setUsedDate(Timestamp usedDate) {
		this.usedDate = usedDate;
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

	public String getCodesYear() {
		return codesYear;
	}

	public void setCodesYear(String codesYear) {
		this.codesYear = codesYear;
	}

	public BigDecimal getPrintedUnitPrice() {
		return printedUnitPrice;
	}

	public void setPrintedUnitPrice(BigDecimal printedUnitPrice) {
		this.printedUnitPrice = printedUnitPrice;
	}

	public String getPrintedUseShortUrl() {
		return printedUseShortUrl;
	}

	public void setPrintedUseShortUrl(String printedUseShortUrl) {
		this.printedUseShortUrl = printedUseShortUrl;
	}

	public String getShortUrl() {
		return shortUrl;
	}

	public void setShortUrl(String shortUrl) {
		this.shortUrl = shortUrl;
	}

	public String getUidBy() {
		return uidBy;
	}

	public void setUidBy(String uidBy) {
		this.uidBy = uidBy;
	}

	public String getMfdDate() {
		return mfdDate;
	}

	public void setMfdDate(String mfdDate) {
		this.mfdDate = mfdDate;
	}

	public String getExpDate() {
		return expDate;
	}

	public void setExpDate(String expDate) {
		this.expDate = expDate;
	}

	public String getPrintedDate() {
		return printedDate;
	}

	public void setPrintedDate(String printedDate) {
		this.printedDate = printedDate;
	}
    
  
    
    
    
    
    
}
