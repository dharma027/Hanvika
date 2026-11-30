package com.hanvika.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AppVersionDTO 
{
	private String appVersionCode;
	private String appVersionName;
	private String updatedDate;
	private String deviceType;
	private String releaseFeature;
	private boolean forceUpdate;
	private boolean mandatoryUpdate;
	
	public boolean isMandatoryUpdate() {
		return mandatoryUpdate;
	}
	public void setMandatoryUpdate(boolean mandatoryUpdate) {
		this.mandatoryUpdate = mandatoryUpdate;
	}
	public boolean isForceUpdate() {
		return forceUpdate;
	}
	public void setForceUpdate(boolean forceUpdate) {
		this.forceUpdate = forceUpdate;
	}
	public String getAppVersionCode() {
		return appVersionCode;
	}
	public void setAppVersionCode(String appVersionCode) {
		this.appVersionCode = appVersionCode;
	}
	public String getAppVersionName() {
		return appVersionName;
	}
	public void setAppVersionName(String appVersionName) {
		this.appVersionName = appVersionName;
	}
	public String getUpdatedDate() {
		return updatedDate;
	}
	public void setUpdatedDate(String updatedDate) {
		this.updatedDate = updatedDate;
	}
	public String getDeviceType() {
		return deviceType;
	}
	public void setDeviceType(String deviceType) {
		this.deviceType = deviceType;
	}
	public String getReleaseFeature() {
		return releaseFeature;
	}
	public void setReleaseFeature(String releaseFeature) {
		this.releaseFeature = releaseFeature;
	}
	
}
