package com.hanvika.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SeedReportDTO {
	
	private long noOfCodes;
	private String plantName;
	private String plantNumber;
	private String lineName;
	private String lineNumber;
	private String line;
	private int codesYear;
	private String cpSeed;
	private String primaryOrSecondary;
	private long generatedCodes;
	private long syncedCodes;
	private long unUsedcodes;
	public long getNoOfCodes() {
		return noOfCodes;
	}
	public void setNoOfCodes(long noOfCodes) {
		this.noOfCodes = noOfCodes;
	}
	public String getPlantName() {
		return plantName;
	}
	public void setPlantName(String plantName) {
		this.plantName = plantName;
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
	public String getLine() {
		return line;
	}
	public void setLine(String line) {
		this.line = line;
	}
	public int getCodesYear() {
		return codesYear;
	}
	public void setCodesYear(int codesYear) {
		this.codesYear = codesYear;
	}
	public String getCpSeed() {
		return cpSeed;
	}
	public void setCpSeed(String cpSeed) {
		this.cpSeed = cpSeed;
	}
	public String getPrimaryOrSecondary() {
		return primaryOrSecondary;
	}
	public void setPrimaryOrSecondary(String primaryOrSecondary) {
		this.primaryOrSecondary = primaryOrSecondary;
	}
	public long getGeneratedCodes() {
		return generatedCodes;
	}
	public void setGeneratedCodes(long generatedCodes) {
		this.generatedCodes = generatedCodes;
	}
	public long getSyncedCodes() {
		return syncedCodes;
	}
	public void setSyncedCodes(long syncedCodes) {
		this.syncedCodes = syncedCodes;
	}
	public long getUnUsedcodes() {
		return unUsedcodes;
	}
	public void setUnUsedcodes(long unUsedcodes) {
		this.unUsedcodes = unUsedcodes;
	}
	@Override
	public String toString() {
		return "CpSeedReportDTO [noOfCodes=" + noOfCodes + ", plantName=" + plantName + ", plantNumber=" + plantNumber
				+ ", lineName=" + lineName + ", lineNumber=" + lineNumber + ", line=" + line + ", codesYear="
				+ codesYear + ", cpSeed=" + cpSeed + ", primaryOrSecondary=" + primaryOrSecondary + ", generatedCodes="
				+ generatedCodes + ", syncedCodes=" + syncedCodes + ", unUsedcodes=" + unUsedcodes + "]";
	}

}
