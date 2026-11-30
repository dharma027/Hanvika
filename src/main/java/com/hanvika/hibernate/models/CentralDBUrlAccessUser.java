package com.hanvika.hibernate.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_URL_ACCESS_USER")
public class CentralDBUrlAccessUser extends BaseEntity {

	private static final long serialVersionUID = 1L;

	public CentralDBUrlAccessUser() {

	}

	public CentralDBUrlAccessUser(Long id) {
		this.id = id;
	}

	public CentralDBUrlAccessUser(String id) {
		this.id = Long.parseLong(id);
	}

	@Column(name = "NAME", nullable = false, columnDefinition = "NVARCHAR(50)")
	private String name;

	@Column(name = "MOBILE_NUMBER")
	private String mobileNumber;

	@Column(name = "UID_CODE")
	private String uidCode;

	@Column(name = "SERIAL_NUMBER")
	private String serialNumber;

	@Column(name = "STATE")
	private String state;

	@Column(name = "CITY")
	private String city;

	@Column(name = "DISTRICT")
	private String district;

	@Column(name = "SUB_DISTRICT")
	private String subDistrict;

	@Column(name = "PINCODE")
	private String pincode;

	@Column(name = "LATITUDE")
	private String latitude;

	@Column(name = "LONGITUDE")
	private String longitude;

	@Column(name = "AREA")
	private String area;

	@Column(name = "LOCALITY")
	private String locality;

	@Column(name = "SUB_LOCALITY")
	private String subLocality;

	@Column(name = "SUB_SUB_LOCALITY")
	private String subSubLocality;

	@Column(name = "STREET")
	private String street;

	@Column(name = "VILLAGE")
	private String village;

	@Column(name = "SOURCE_TYPE")
	private String sourceType;

	@Column(name = "URL")
	private String url;

	@Column(name = "LANGUAGE")
	private String language;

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

	public String getUidCode() {
		return uidCode;
	}

	public void setUidCode(String uidCode) {
		this.uidCode = uidCode;
	}

	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getSubDistrict() {
		return subDistrict;
	}

	public void setSubDistrict(String subDistrict) {
		this.subDistrict = subDistrict;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getLatitude() {
		return latitude;
	}

	public void setLatitude(String latitude) {
		this.latitude = latitude;
	}

	public String getLongitude() {
		return longitude;
	}

	public void setLongitude(String longitude) {
		this.longitude = longitude;
	}

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getLocality() {
		return locality;
	}

	public void setLocality(String locality) {
		this.locality = locality;
	}

	public String getSubLocality() {
		return subLocality;
	}

	public void setSubLocality(String subLocality) {
		this.subLocality = subLocality;
	}

	public String getSubSubLocality() {
		return subSubLocality;
	}

	public void setSubSubLocality(String subSubLocality) {
		this.subSubLocality = subSubLocality;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getVillage() {
		return village;
	}

	public void setVillage(String village) {
		this.village = village;
	}

	public String getSourceType() {
		return sourceType;
	}

	public void setSourceType(String sourceType) {
		this.sourceType = sourceType;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	@Override
	public String toString() {
		return "CentralDBUrlAccessUser [name=" + name + ", mobileNumber=" + mobileNumber + ", uidCode=" + uidCode
				+ ", serialNumber=" + serialNumber + ", state=" + state + ", city=" + city + ", district=" + district
				+ ", subDistrict=" + subDistrict + ", pincode=" + pincode + ", latitude=" + latitude + ", longitude="
				+ longitude + ", area=" + area + ", locality=" + locality + ", subLocality=" + subLocality
				+ ", subSubLocality=" + subSubLocality + ", street=" + street + ", village=" + village + ", sourceType="
				+ sourceType + ", url=" + url + ", language=" + language + "]";
	}

}
