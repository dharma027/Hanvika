package com.hanvika.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductionPlanDTO {

    private Long id;
    private String companyName;
    private String plantName;
    private String lineName;
    private String year;
    private int codeCounts;
    private int excessCodeCount;
    private String status;
    private long companyId;
    private long companyCode;
    private String key;
    private int unUsedCodesCount;
    private int noOfCodesToImport;
    private String plantCode;
    private String lineCode;
    private String currentPlantCode;
    private String uidBy;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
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
	public String getLineName() {
		return lineName;
	}
	public void setLineName(String lineName) {
		this.lineName = lineName;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public long getCompanyId() {
		return companyId;
	}
	public void setCompanyId(long companyId) {
		this.companyId = companyId;
	}
	public long getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(long companyCode) {
		this.companyCode = companyCode;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public long getUnUsedCodesCount() {
		return unUsedCodesCount;
	}
	public void setUnUsedCodesCount(int unUsedCodesCount) {
		this.unUsedCodesCount = unUsedCodesCount;
	}
	public int getNoOfCodesToImport() {
		return noOfCodesToImport;
	}
	public void setNoOfCodesToImport(int noOfCodesToImport) {
		this.noOfCodesToImport = noOfCodesToImport;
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
	public String getCurrentPlantCode() {
		return currentPlantCode;
	}
	public void setCurrentPlantCode(String currentPlantCode) {
		this.currentPlantCode = currentPlantCode;
	}
	public String getUidBy() {
		return uidBy;
	}
	public void setUidBy(String uidBy) {
		this.uidBy = uidBy;
	}
	
	
	
    

}
