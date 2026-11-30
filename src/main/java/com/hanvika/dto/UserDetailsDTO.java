package com.hanvika.dto;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDetailsDTO {

	private Long projectOfficerId;
	private String name;
	private String mobileNumber;
	private String state;
	private String district;
	private String email;
	private String country;
	private String countryCode;
	private String countryLanguageCode;
	private String language;
	private String languageCode;
	private String UserAuthorizationToken;
	
	
	public Long getProjectOfficerId() {
		return projectOfficerId;
	}
	public void setProjectOfficerId(Long projectOfficerId) {
		this.projectOfficerId = projectOfficerId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getDistrict() {
		return district;
	}
	public void setDistrict(String district) {
		this.district = district;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getCountryCode() {
		return countryCode;
	}
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getUserAuthorizationToken() {
		return UserAuthorizationToken;
	}
	public void setUserAuthorizationToken(String userAuthorizationToken) {
		UserAuthorizationToken = userAuthorizationToken;
	}
	public String getCountryLanguageCode() {
		return countryLanguageCode;
	}
	public void setCountryLanguageCode(String countryLanguageCode) {
		this.countryLanguageCode = countryLanguageCode;
	}
	public String getLanguageCode() {
		return languageCode;
	}
	public void setLanguageCode(String languageCode) {
		this.languageCode = languageCode;
	}
	
}
