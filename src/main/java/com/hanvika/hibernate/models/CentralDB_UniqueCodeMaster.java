package com.hanvika.hibernate.models;

import java.sql.Timestamp;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_PRIMARY_UNIQUE_CODE_MASTER")
public class CentralDB_UniqueCodeMaster extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public CentralDB_UniqueCodeMaster() {

	}

	public CentralDB_UniqueCodeMaster(Long id) {
		this.id = id;
	}

	public CentralDB_UniqueCodeMaster(String id) {
		this.id = Long.parseLong(id);
	}

	@Column(name = "CUSTOMER_NAME", nullable = false, columnDefinition = "NVARCHAR(50)")
	private String customerName;

	@Column(name = "CUSTOMER_CODE", nullable = false, columnDefinition = "NVARCHAR(10)")
	private String customerCode;

	@Column(name = "SERIAL_NUMBER", nullable = false, columnDefinition = "bigint")
	private Long serialNumber;

	@Column(name = "PLANT_NAME", nullable = false, columnDefinition = "NVARCHAR(50)")
	private String plantname;

	@Column(name = "PLANT_NUMBER", nullable = false, columnDefinition = "NVARCHAR(3)")
	private String plantNumber;

	@Column(name = "LINE_NAME", nullable = false, columnDefinition = "NVARCHAR(50)")
	private String lineName;

	@Column(name = "LINE_NUMBER", nullable = false, columnDefinition = "NVARCHAR(3)")
	private String lineNumber;

	@Column(name = "LOT_NUMBER", nullable = false, columnDefinition = "int default 0")
	private int lotNumber;

	@Column(name = "YEAR", nullable = false, columnDefinition = "int default 0")
	private int year;

	@Column(name = "YEAR_OF_USAGE", nullable = false, columnDefinition = "int default 0")
	private int yearOfUsage;

	@Column(name = "UID_CODE", nullable = false, unique = true)
	private String uidCode;

	@Column(name = "RANDOM_NUMBER", nullable = false, unique = true)
	private String randomNumber;

	@Column(name = "USED_DATE", length = 25, nullable = true)
	private Timestamp usedDate;

	@Column(name = "USED", nullable = false, columnDefinition = "bit")
	private Boolean used;

	@Column(name = "STATUS", nullable = false, columnDefinition = "NVARCHAR(15)")
	private String status;

	@OneToOne
	@JoinColumn(name = "UNIQUE_CODE_LOTS_ID", columnDefinition = "bigint")
	private CentralDB_UniqueCodeLots uniqueCodeLots;

	@Column(name = "TYPE")
	private String type;

	@Column(name = "VERSION", columnDefinition = "int default 1")
	private int version;

	@Column(name = "USED_BY_PLANT_CODE")
	private String usedPlantCode;

	@Column(name = "USED_BY_LINE_CODE")
	private String usedLineCode;

	@Column(name = "REMARKS", columnDefinition = "NVARCHAR(1000)")
	private String remarks;

//	@Column(name = "PRIMARY_ALIAS_CODE")
//	private String primaryAliasCode;
//
//	@Column(name = "PRIMARY_UPC_SERIAL_NUMBER")
//	private String primaryUPCSerialNumber;
//
//	@Column(name = "PRIMARY_UPC_CODE")
//	private String primaryUPCCode;
//
//	@Column(name = "IS_SUBSIDY")
//	private String subsidyYN;

	@Column(name = "IS_CODE_BLOCKED")
	private String codeBlockedYN;

	@Column(name = "UID_BY")
	private String uidBy;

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

	public Long getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(Long serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getPlantname() {
		return plantname;
	}

	public void setPlantname(String plantname) {
		this.plantname = plantname;
	}

	public String getLineName() {
		return lineName;
	}

	public void setLineName(String lineName) {
		this.lineName = lineName;
	}

	public int getYearOfUsage() {
		return yearOfUsage;
	}

	public void setYearOfUsage(int yearOfUsage) {
		this.yearOfUsage = yearOfUsage;
	}

	public String getUidCode() {
		return uidCode;
	}

	public void setUidCode(String uidCode) {
		this.uidCode = uidCode;
	}

	public Timestamp getUsedDate() {
		return usedDate;
	}

	public void setUsedDate(Timestamp usedDate) {
		this.usedDate = usedDate;
	}

	public Boolean getUsed() {
		return used;
	}

	public void setUsed(Boolean used) {
		this.used = used;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getLotNumber() {
		return lotNumber;
	}

	public void setLotNumber(int lotNumber) {
		this.lotNumber = lotNumber;
	}

	public String getRandomNumber() {
		return randomNumber;
	}

	public void setRandomNumber(String randomNumber) {
		this.randomNumber = randomNumber;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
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

	public CentralDB_UniqueCodeLots getUniqueCodeLots() {
		return uniqueCodeLots;
	}

	public void setUniqueCodeLots(CentralDB_UniqueCodeLots uniqueCodeLots) {
		this.uniqueCodeLots = uniqueCodeLots;
	}

	public int getVersion() {
		return version;
	}

	public void setVersion(int version) {
		this.version = version;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getUsedPlantCode() {
		return usedPlantCode;
	}

	public void setUsedPlantCode(String usedPlantCode) {
		this.usedPlantCode = usedPlantCode;
	}

	public String getUsedLineCode() {
		return usedLineCode;
	}

	public void setUsedLineCode(String usedLineCode) {
		this.usedLineCode = usedLineCode;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

//	public String getPrimaryAliasCode() {
//		return primaryAliasCode;
//	}
//
//	public void setPrimaryAliasCode(String primaryAliasCode) {
//		this.primaryAliasCode = primaryAliasCode;
//	}
//
//	public String getPrimaryUPCSerialNumber() {
//		return primaryUPCSerialNumber;
//	}
//
//	public void setPrimaryUPCSerialNumber(String primaryUPCSerialNumber) {
//		this.primaryUPCSerialNumber = primaryUPCSerialNumber;
//	}
//
//	public String getPrimaryUPCCode() {
//		return primaryUPCCode;
//	}
//
//	public void setPrimaryUPCCode(String primaryUPCCode) {
//		this.primaryUPCCode = primaryUPCCode;
//	}
//
//	public String getSubsidyYN() {
//		return subsidyYN;
//	}
//
//	public void setSubsidyYN(String subsidyYN) {
//		this.subsidyYN = subsidyYN;
//	}

	public String getCodeBlockedYN() {
		return codeBlockedYN;
	}

	public void setCodeBlockedYN(String codeBlockedYN) {
		this.codeBlockedYN = codeBlockedYN;
	}

	public String getUidBy() {
		return uidBy;
	}

	public void setUidBy(String uidBy) {
		this.uidBy = uidBy;
	}

	@Override
	public String toString() {
		return "CentralDB_UniqueCodeMaster [customerName=" + customerName + ", customerCode=" + customerCode
				+ ", serialNumber=" + serialNumber + ", plantname=" + plantname + ", plantNumber=" + plantNumber
				+ ", lineName=" + lineName + ", lineNumber=" + lineNumber + ", lotNumber=" + lotNumber + ", year="
				+ year + ", yearOfUsage=" + yearOfUsage + ", uidCode=" + uidCode + ", randomNumber=" + randomNumber
				+ ", usedDate=" + usedDate + ", used=" + used + ", status=" + status + ", uniqueCodeLots="
				+ uniqueCodeLots + ", type=" + type + ", version=" + version + ", usedPlantCode=" + usedPlantCode
				+ ", usedLineCode=" + usedLineCode + ", remarks=" + remarks + ", codeBlockedYN=" + codeBlockedYN
				+ ", uidBy=" + uidBy + "]";
	}

}
