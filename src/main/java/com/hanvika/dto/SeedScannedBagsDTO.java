package com.hanvika.dto;

import java.sql.Timestamp;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SeedScannedBagsDTO {

	private Long id;
	private String parentLotNumber;
	private Long userId;
	private Boolean active;
	private Timestamp createdOn;
	private Timestamp modifiedOn;
	private Boolean isSync;
	private String uid;
	private String cropName;
	private String variety;
	private String weight;
	private String individualBagWeight;
	private String lotNumber;
	private String locationCode;
	private String remarks;
	private String seasonCode;
	private String supervisorCode;
	private String uniqueKey;
	private String delivaryChallan;
	private String lotCount;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getParentLotNumber() {
		return parentLotNumber;
	}

	public void setParentLotNumber(String parentLotNumber) {
		this.parentLotNumber = parentLotNumber;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Timestamp getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Timestamp createdOn) {
		this.createdOn = createdOn;
	}

	public Timestamp getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Timestamp modifiedOn) {
		this.modifiedOn = modifiedOn;
	}

	public Boolean getIsSync() {
		return isSync;
	}

	public void setIsSync(Boolean isSync) {
		this.isSync = isSync;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public String getCropName() {
		return cropName;
	}

	public void setCropName(String cropName) {
		this.cropName = cropName;
	}

	public String getVariety() {
		return variety;
	}

	public void setVariety(String variety) {
		this.variety = variety;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getIndividualBagWeight() {
		return individualBagWeight;
	}

	public void setIndividualBagWeight(String individualBagWeight) {
		this.individualBagWeight = individualBagWeight;
	}

	public String getLotNumber() {
		return lotNumber;
	}

	public void setLotNumber(String lotNumber) {
		this.lotNumber = lotNumber;
	}

	public String getLocationCode() {
		return locationCode;
	}

	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getSeasonCode() {
		return seasonCode;
	}

	public void setSeasonCode(String seasonCode) {
		this.seasonCode = seasonCode;
	}

	public String getSupervisorCode() {
		return supervisorCode;
	}

	public void setSupervisorCode(String supervisorCode) {
		this.supervisorCode = supervisorCode;
	}

	public String getUniqueKey() {
		return uniqueKey;
	}

	public void setUniqueKey(String uniqueKey) {
		this.uniqueKey = uniqueKey;
	}

	public String getDelivaryChallan() {
		return delivaryChallan;
	}

	public void setDelivaryChallan(String delivaryChallan) {
		this.delivaryChallan = delivaryChallan;
	}

	public String getLotCount() {
		return lotCount;
	}

	public void setLotCount(String lotCount) {
		this.lotCount = lotCount;
	}
}