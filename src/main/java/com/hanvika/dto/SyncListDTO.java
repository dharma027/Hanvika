package com.hanvika.dto;

import java.util.List;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SyncListDTO 
{
	private String id;
	private List<PrintDataDetailsSyncDTO> syncList;
	private String securityKey;
	private String companyCode;
	private String plantCode;
	private String lineCode;
	private List<CentralDB_UniqueCodeMasterDTO> syncUnusedList;
	private List<PrimarySecondaryMappingDataDetailsSyncDTO> syncMappingList;

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public List<PrintDataDetailsSyncDTO> getSyncList() {
		return syncList;
	}
	public void setSyncList(List<PrintDataDetailsSyncDTO> syncList) {
		this.syncList = syncList;
	}
	public String getSecurityKey() {
		return securityKey;
	}
	public void setSecurityKey(String securityKey) {
		this.securityKey = securityKey;
	}
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public List<CentralDB_UniqueCodeMasterDTO> getSyncUnusedList() {
		return syncUnusedList;
	}
	public void setSyncUnusedList(List<CentralDB_UniqueCodeMasterDTO> syncUnusedList) {
		this.syncUnusedList = syncUnusedList;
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
	public List<PrimarySecondaryMappingDataDetailsSyncDTO> getSyncMappingList() {
		return syncMappingList;
	}
	public void setSyncMappingList(List<PrimarySecondaryMappingDataDetailsSyncDTO> syncMappingList) {
		this.syncMappingList = syncMappingList;
	}
	@Override
	public String toString() {
		return "SyncListDTO [id=" + id + ", syncList=" + syncList + ", securityKey=" + securityKey + ", companyCode="
				+ companyCode + ", plantCode=" + plantCode + ", lineCode=" + lineCode + ", syncUnusedList="
				+ syncUnusedList + ", syncMappingList=" + syncMappingList + "]";
	}
	
}
