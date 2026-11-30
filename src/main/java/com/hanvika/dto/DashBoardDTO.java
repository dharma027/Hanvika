package com.hanvika.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class DashBoardDTO {

	private long id;
	private String generatedCodes;
	private String printedCodes;
	private String usedCodes;
	private String inActiveCodes;
	private String year;
	private String importedCodes;
	private String inActivatedCodes;
	private String plantName;
	private String line;
	private String unusedCount;
	private String remainingCodes;
	private String unUsedCodes;

	// New fields
	private String pendingPrintCodes;
	private String availableCodes;
	private String inactiveCodes;
	private String productName;
	private String productSubName;

	// Dynamic Matrix Column Fields required by ProductAnalyticsManager
	private String columnKeyProperty;
	private String columnHeaderName;
	private String lineCode;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getGeneratedCodes() {
		return generatedCodes;
	}

	public void setGeneratedCodes(String generatedCodes) {
		this.generatedCodes = generatedCodes;
	}

	public String getPrintedCodes() {
		return printedCodes;
	}

	public void setPrintedCodes(String printedCodes) {
		this.printedCodes = printedCodes;
	}

	public String getUsedCodes() {
		return usedCodes;
	}

	public void setUsedCodes(String usedCodes) {
		this.usedCodes = usedCodes;
	}

	public String getInActiveCodes() {
		return inActiveCodes;
	}

	public void setInActiveCodes(String inActiveCodes) {
		this.inActiveCodes = inActiveCodes;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getImportedCodes() {
		return importedCodes;
	}

	public void setImportedCodes(String importedCodes) {
		this.importedCodes = importedCodes;
	}

	public String getInActivatedCodes() {
		return inActivatedCodes;
	}

	public void setInActivatedCodes(String inActivatedCodes) {
		this.inActivatedCodes = inActivatedCodes;
	}

	public String getPlantName() {
		return plantName;
	}

	public void setPlantName(String plantName) {
		this.plantName = plantName;
	}

	public String getLine() {
		return line;
	}

	public void setLine(String line) {
		this.line = line;
	}

	public String getUnusedCount() {
		return unusedCount;
	}

	public void setUnusedCount(String unusedCount) {
		this.unusedCount = unusedCount;
	}

	public String getRemainingCodes() {
		return remainingCodes;
	}

	public void setRemainingCodes(String remainingCodes) {
		this.remainingCodes = remainingCodes;
	}

	public String getPendingPrintCodes() {
		return pendingPrintCodes;
	}

	public void setPendingPrintCodes(String pendingPrintCodes) {
		this.pendingPrintCodes = pendingPrintCodes;
	}

	public String getAvailableCodes() {
		return availableCodes;
	}

	public void setAvailableCodes(String availableCodes) {
		this.availableCodes = availableCodes;
	}

	public String getInactiveCodes() {
		return inactiveCodes;
	}

	public void setInactiveCodes(String inactiveCodes) {
		this.inactiveCodes = inactiveCodes;
	}

	public String getUnUsedCodes() {
		return unUsedCodes;
	}

	public void setUnUsedCodes(String unUsedCodes) {
		this.unUsedCodes = unUsedCodes;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getColumnKeyProperty() {
		return columnKeyProperty;
	}

	public void setColumnKeyProperty(String columnKeyProperty) {
		this.columnKeyProperty = columnKeyProperty;
	}

	public String getColumnHeaderName() {
		return columnHeaderName;
	}

	public void setColumnHeaderName(String columnHeaderName) {
		this.columnHeaderName = columnHeaderName;
	}

	public String getProductSubName() {
		return productSubName;
	}

	public void setProductSubName(String productSubName) {
		this.productSubName = productSubName;
	}

	public String getLineCode() {
		return lineCode;
	}

	public void setLineCode(String lineCode) {
		this.lineCode = lineCode;
	}

	@Override
	public String toString() {
		return "DashBoardDTO [id=" + id + ", generatedCodes=" + generatedCodes + ", printedCodes=" + printedCodes
				+ ", usedCodes=" + usedCodes + ", inActiveCodes=" + inActiveCodes + ", year=" + year
				+ ", importedCodes=" + importedCodes + ", inActivatedCodes=" + inActivatedCodes + ", plantName="
				+ plantName + ", line=" + line + ", unusedCount=" + unusedCount + ", remainingCodes=" + remainingCodes
				+ ", unUsedCodes=" + unUsedCodes + ", pendingPrintCodes=" + pendingPrintCodes + ", availableCodes="
				+ availableCodes + ", inactiveCodes=" + inactiveCodes + ", productName=" + productName
				+ ", productSubName=" + productSubName + ", columnKeyProperty=" + columnKeyProperty
				+ ", columnHeaderName=" + columnHeaderName + ", lineCode=" + lineCode + "]";
	}

}
