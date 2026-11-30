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
@Table(name = "CENTRAL_DB_SECONDARY_UNIQUE_CODE_MASTER")
public class CentralDB_SecondaryUniqueCodeMaster extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public CentralDB_SecondaryUniqueCodeMaster() {
	}

	public CentralDB_SecondaryUniqueCodeMaster(Long id) {
		this.id = id;
	}

	public CentralDB_SecondaryUniqueCodeMaster(String id) {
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

	@Column(name = "USED_DATE", length = 30, nullable = true)
	private Timestamp usedDate;

	@Column(name = "USED", nullable = false, columnDefinition = "bit")
	private Boolean used;

	@Column(name = "STATUS", nullable = false, columnDefinition = "NVARCHAR(15)")
	private String status;

	@OneToOne
	@JoinColumn(name = "UNIQUE_CODE_LOTS_ID", columnDefinition = "bigint")
	private CentralDB_SecondaryUniqueCodeLots uniqueCodeLots;

	@Column(name = "USED_BY_PLANT_CODE")
	private String usedPlantCode;

	@Column(name = "USED_BY_LINE_CODE")
	private String usedLineCode;

	@Column(name = "SECONDARY_UCC_CODE")
	private String secondaryUCCCode;

	@Column(name = "SECONDARY_UCC_ALIAS")
	private String secondaryUCCAlias;

	@Column(name = "SECONDARY_UPC_CODE")
	private String secondaryUPCCode;

	@Column(name = "IS_SUBSIDY")
	private String subsidyYN;

	@Column(name = "IS_CODE_BLOCKED")
	private String codeBlockedYN;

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

	public CentralDB_SecondaryUniqueCodeLots getUniqueCodeLots() {
		return uniqueCodeLots;
	}

	public void setUniqueCodeLots(CentralDB_SecondaryUniqueCodeLots uniqueCodeLots) {
		this.uniqueCodeLots = uniqueCodeLots;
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

	public String getSecondaryUCCCode() {
		return secondaryUCCCode;
	}

	public void setSecondaryUCCCode(String secondaryUCCCode) {
		this.secondaryUCCCode = secondaryUCCCode;
	}

	public String getSecondaryUCCAlias() {
		return secondaryUCCAlias;
	}

	public void setSecondaryUCCAlias(String secondaryUCCAlias) {
		this.secondaryUCCAlias = secondaryUCCAlias;
	}

	public String getSecondaryUPCCode() {
		return secondaryUPCCode;
	}

	public void setSecondaryUPCCode(String secondaryUPCCode) {
		this.secondaryUPCCode = secondaryUPCCode;
	}

	public String getSubsidyYN() {
		return subsidyYN;
	}

	public void setSubsidyYN(String subsidyYN) {
		this.subsidyYN = subsidyYN;
	}

	public String getCodeBlockedYN() {
		return codeBlockedYN;
	}

	public void setCodeBlockedYN(String codeBlockedYN) {
		this.codeBlockedYN = codeBlockedYN;
	}

	@Override
	public String toString() {
		return "CentralDB_SecondaryUniqueCodeMaster [customerName=" + customerName + ", customerCode=" + customerCode
				+ ", serialNumber=" + serialNumber + ", plantname=" + plantname + ", plantNumber=" + plantNumber
				+ ", lineName=" + lineName + ", lineNumber=" + lineNumber + ", lotNumber=" + lotNumber + ", year="
				+ year + ", yearOfUsage=" + yearOfUsage + ", uidCode=" + uidCode + ", randomNumber=" + randomNumber
				+ ", usedDate=" + usedDate + ", used=" + used + ", status=" + status + ", uniqueCodeLots="
				+ uniqueCodeLots + ", usedPlantCode=" + usedPlantCode + ", usedLineCode=" + usedLineCode
				+ ", secondaryUCCCode=" + secondaryUCCCode + ", secondaryUCCAlias=" + secondaryUCCAlias
				+ ", secondaryUPCCode=" + secondaryUPCCode + ", subsidyYN=" + subsidyYN + ", codeBlockedYN="
				+ codeBlockedYN + "]";
	}

}
