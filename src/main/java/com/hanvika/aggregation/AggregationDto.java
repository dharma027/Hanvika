package com.hanvika.aggregation;

public class AggregationDto {

    private Long id;

    private String aggregationSessionId;
    private String primaryUidCode;
    private String secondaryUidCode;

    private String linkedByUserId;
    private String linkedByUserName;

    private Boolean isVerified;
    private String verificationMethod;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getAggregationSessionId() {
		return aggregationSessionId;
	}
	public void setAggregationSessionId(String aggregationSessionId) {
		this.aggregationSessionId = aggregationSessionId;
	}
	public String getPrimaryUidCode() {
		return primaryUidCode;
	}
	public void setPrimaryUidCode(String primaryUidCode) {
		this.primaryUidCode = primaryUidCode;
	}
	public String getSecondaryUidCode() {
		return secondaryUidCode;
	}
	public void setSecondaryUidCode(String secondaryUidCode) {
		this.secondaryUidCode = secondaryUidCode;
	}
	public String getLinkedByUserId() {
		return linkedByUserId;
	}
	public void setLinkedByUserId(String linkedByUserId) {
		this.linkedByUserId = linkedByUserId;
	}
	public String getLinkedByUserName() {
		return linkedByUserName;
	}
	public void setLinkedByUserName(String linkedByUserName) {
		this.linkedByUserName = linkedByUserName;
	}
	public Boolean getIsVerified() {
		return isVerified;
	}
	public void setIsVerified(Boolean isVerified) {
		this.isVerified = isVerified;
	}
	public String getVerificationMethod() {
		return verificationMethod;
	}
	public void setVerificationMethod(String verificationMethod) {
		this.verificationMethod = verificationMethod;
	}
    
    
}