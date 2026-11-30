package com.hanvika.dto;

import java.sql.Timestamp;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CompanyDetailsDTO {

	private Long id;
	private String companyName;
	private String companyId;	
	private String secureKey;
	private String plantName;
	private String plantId;
	private String lineName;
	private String lineId;
	private int year;
	private int noOfLots;
	private int noOfCodes;
	private int noOfCodesUsed;
	private Timestamp createdOn;
	private Timestamp modifiedOn;
	private String status;
	private String date;
	
	
	public int getNoOfCodesUsed() {
		return noOfCodesUsed;
	}
	public void setNoOfCodesUsed(int noOfCodesUsed) {
		this.noOfCodesUsed = noOfCodesUsed;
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
	public String getSecureKey() {
		return secureKey;
	}
	public void setSecureKey(String secureKey) {
		this.secureKey = secureKey;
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
	public Timestamp getModifiedOn() {
		return modifiedOn;
	}
	public void setModifiedOn(Timestamp modifiedOn) {
		this.modifiedOn = modifiedOn;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	public int getNoOfLots() {
		return noOfLots;
	}
	public void setNoOfLots(int noOfLots) {
		this.noOfLots = noOfLots;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public int getNoOfCodes() {
		return noOfCodes;
	}
	public void setNoOfCodes(int noOfCodes) {
		this.noOfCodes = noOfCodes;
	}
	public Timestamp getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(Timestamp createdOn) {
		this.createdOn = createdOn;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	
	
	
	
}
