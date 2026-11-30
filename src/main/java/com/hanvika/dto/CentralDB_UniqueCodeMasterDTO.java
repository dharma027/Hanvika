package com.hanvika.dto;

import java.sql.Timestamp;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.models.CentralDB_UniqueCodeLots;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CentralDB_UniqueCodeMasterDTO {

	private long id;
    private String customerName;
    private String customerCode;
    private Long serialNumber;
    private String plantname;
    private String plantNumber;
    private String lineName;
    private String lineNumber;
    private int lotNumber;
    private int year;
    private int yearOfUsage;
    private String uidCode;
    private String randomNumber;
  	private Timestamp usedDate;
   	private Boolean used;
    private String status;
    private CentralDB_UniqueCodeLots uniqueCodeLots;
    private String codeType;

    
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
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
	public String getPlantNumber() {
		return plantNumber;
	}
	public void setPlantNumber(String plantNumber) {
		this.plantNumber = plantNumber;
	}
	public String getLineName() {
		return lineName;
	}
	public void setLineName(String lineName) {
		this.lineName = lineName;
	}
	public String getLineNumber() {
		return lineNumber;
	}
	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	public int getLotNumber() {
		return lotNumber;
	}
	public void setLotNumber(int lotNumber) {
		this.lotNumber = lotNumber;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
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
	public String getRandomNumber() {
		return randomNumber;
	}
	public void setRandomNumber(String randomNumber) {
		this.randomNumber = randomNumber;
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
	public CentralDB_UniqueCodeLots getUniqueCodeLots() {
		return uniqueCodeLots;
	}
	public void setUniqueCodeLots(CentralDB_UniqueCodeLots uniqueCodeLots) {
		this.uniqueCodeLots = uniqueCodeLots;
	}
	public String getCodeType() {
		return codeType;
	}
	public void setCodeType(String codeType) {
		this.codeType = codeType;
	}
    
    

}
