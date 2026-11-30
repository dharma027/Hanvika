package com.hanvika.hibernate.models;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "REQUEST_RESPONSE_LOG")
public class RequestResponseLog {

	public RequestResponseLog() {
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID", columnDefinition = "bigint")
	protected Long id;

	// Legacy Columns
	@Column(name = "REQUESTED_USER_ID")
	private String requestedUserId;

	@Column(name = "REQUESTED_USER_NAME")
	private String requestedUserName;

	@Column(name = "REQUESTED_ON")
	private Timestamp requestedOn;

	@Column(name = "REQUEST_API", columnDefinition = "NVARCHAR(4000)")
	private String requestAPI;

	@Column(name = "REQUEST", columnDefinition = "LONGTEXT")
	private String request;

	@Column(name = "RESPONSE_ON")
	private Timestamp responseOn;

	@Column(name = "RESPONSE", columnDefinition = "LONGTEXT")
	private String response;

	@Column(name = "RESPONSE_STATUS")
	private String responseStatus;

	// Standard Enterprise Audit Columns
	@Column(name = "REQUEST_TIME")
	private Timestamp requestTime;

	@Column(name = "RESPONSE_TIME")
	private Timestamp responseTime;

	@Column(name = "EXECUTION_TIME")
	private Long executionTime;

	@Column(name = "HTTP_METHOD", length = 10)
	private String httpMethod;

	@Column(name = "REQUEST_URL", columnDefinition = "TEXT")
	private String requestUrl;

	@Column(name = "REQUEST_URI", length = 500)
	private String requestUri;

	@Column(name = "API_NAME")
	private String apiName;

	@Column(name = "REQUEST_PARAMETERS", columnDefinition = "LONGTEXT")
	private String requestParameters;

	@Column(name = "REQUEST_HEADERS", columnDefinition = "LONGTEXT")
	private String requestHeaders;

	@Column(name = "REQUEST_BODY", columnDefinition = "LONGTEXT")
	private String requestBody;

	@Column(name = "RESPONSE_BODY", columnDefinition = "LONGTEXT")
	private String responseBody;

	@Column(name = "ERROR_MESSAGE", columnDefinition = "LONGTEXT")
	private String errorMessage;

	@Column(name = "EXCEPTION_DETAILS", columnDefinition = "LONGTEXT")
	private String exceptionDetails;

	@Column(name = "USERNAME", length = 100)
	private String username;

	@Column(name = "USER_ID", length = 50)
	private String userId;

	@Column(name = "IP_ADDRESS", length = 64)
	private String ipAddress;

	@Column(name = "COMPANY_ID", length = 50)
	private String companyId;

	@Column(name = "PLANT_ID", length = 50)
	private String plantId;

	@Column(name = "LINE_ID", length = 50)
	private String lineId;

	@Column(name = "STATUS", length = 50)
	private String status;

	@Column(name = "CREATED_ON")
	private Timestamp createdOn;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRequestedUserId() {
		return requestedUserId;
	}

	public void setRequestedUserId(String requestedUserId) {
		this.requestedUserId = requestedUserId;
	}

	public String getRequestedUserName() {
		return requestedUserName;
	}

	public void setRequestedUserName(String requestedUserName) {
		this.requestedUserName = requestedUserName;
	}

	public Timestamp getRequestedOn() {
		return requestedOn;
	}

	public void setRequestedOn(Timestamp requestedOn) {
		this.requestedOn = requestedOn;
	}

	public String getRequestAPI() {
		return requestAPI;
	}

	public void setRequestAPI(String requestAPI) {
		this.requestAPI = requestAPI;
	}

	public String getRequest() {
		return request;
	}

	public void setRequest(String request) {
		this.request = request;
	}

	public Timestamp getResponseOn() {
		return responseOn;
	}

	public void setResponseOn(Timestamp responseOn) {
		this.responseOn = responseOn;
	}

	public String getResponse() {
		return response;
	}

	public void setResponse(String response) {
		this.response = response;
	}

	public String getResponseStatus() {
		return responseStatus;
	}

	public void setResponseStatus(String responseStatus) {
		this.responseStatus = responseStatus;
	}

	public Timestamp getRequestTime() {
		return requestTime;
	}

	public void setRequestTime(Timestamp requestTime) {
		this.requestTime = requestTime;
	}

	public Timestamp getResponseTime() {
		return responseTime;
	}

	public void setResponseTime(Timestamp responseTime) {
		this.responseTime = responseTime;
	}

	public Long getExecutionTime() {
		return executionTime;
	}

	public void setExecutionTime(Long executionTime) {
		this.executionTime = executionTime;
	}

	public String getHttpMethod() {
		return httpMethod;
	}

	public void setHttpMethod(String httpMethod) {
		this.httpMethod = httpMethod;
	}

	public String getRequestUrl() {
		return requestUrl;
	}

	public void setRequestUrl(String requestUrl) {
		this.requestUrl = requestUrl;
	}

	public String getRequestUri() {
		return requestUri;
	}

	public void setRequestUri(String requestUri) {
		this.requestUri = requestUri;
	}

	public String getApiName() {
		return apiName;
	}

	public void setApiName(String apiName) {
		this.apiName = apiName;
	}

	public String getRequestParameters() {
		return requestParameters;
	}

	public void setRequestParameters(String requestParameters) {
		this.requestParameters = requestParameters;
	}

	public String getRequestHeaders() {
		return requestHeaders;
	}

	public void setRequestHeaders(String requestHeaders) {
		this.requestHeaders = requestHeaders;
	}

	public String getRequestBody() {
		return requestBody;
	}

	public void setRequestBody(String requestBody) {
		this.requestBody = requestBody;
	}

	public String getResponseBody() {
		return responseBody;
	}

	public void setResponseBody(String responseBody) {
		this.responseBody = responseBody;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public String getExceptionDetails() {
		return exceptionDetails;
	}

	public void setExceptionDetails(String exceptionDetails) {
		this.exceptionDetails = exceptionDetails;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}

	public String getPlantId() {
		return plantId;
	}

	public void setPlantId(String plantId) {
		this.plantId = plantId;
	}

	public String getLineId() {
		return lineId;
	}

	public void setLineId(String lineId) {
		this.lineId = lineId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Timestamp getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Timestamp createdOn) {
		this.createdOn = createdOn;
	}
}
