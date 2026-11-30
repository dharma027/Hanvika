package com.hanvika.aggregation;

import java.sql.Timestamp;
import javax.persistence.*;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "AGGREGATION_REQUEST_RESPONSE_LOG")
public class AggregationRequestResponseLog {

    public AggregationRequestResponseLog() {
    }

    @Id
    @GeneratedValue
    @Column(name = "ID", columnDefinition = "bigint")
    private Long id;

    @Column(name = "OPERATION_TYPE")
    private String operationType;

    @Column(name = "SECONDARY_UID")
    private String secondaryUid;

    @Column(name = "AGGREGATION_SESSION_ID")
    private String aggregationSessionId;

    @Column(name = "REQUEST_API", columnDefinition = "VARCHAR(4000)")
    private String requestAPI;

    @Column(name = "REQUEST", columnDefinition = "LONGTEXT")
    private String request;

    @Column(name = "RESPONSE", columnDefinition = "LONGTEXT")
    private String response;

    @Column(name = "REQUESTED_USER_ID")
    private String requestedUserId;

    @Column(name = "REQUESTED_USER_NAME")
    private String requestedUserName;

    @Column(name = "REQUESTED_ON")
    private Timestamp requestedOn;

    @Column(name = "RESPONSE_ON")
    private Timestamp responseOn;

    @Column(name = "TOTAL_RECORDS")
    private Integer totalRecords;

    @Column(name = "SUCCESS_COUNT")
    private Integer successCount;

    @Column(name = "FAILED_COUNT")
    private Integer failedCount;

    @Column(name = "RESPONSE_STATUS")
    private String responseStatus;

    /* GETTERS & SETTERS */

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getOperationType() {
        return operationType;
    }

    public void setOperationType(String operationType) {
        this.operationType = operationType;
    }

    public String getSecondaryUid() {
        return secondaryUid;
    }

    public void setSecondaryUid(String secondaryUid) {
        this.secondaryUid = secondaryUid;
    }

    public String getAggregationSessionId() {
        return aggregationSessionId;
    }

    public void setAggregationSessionId(String aggregationSessionId) {
        this.aggregationSessionId = aggregationSessionId;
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

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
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

    public Timestamp getResponseOn() {
        return responseOn;
    }

    public void setResponseOn(Timestamp responseOn) {
        this.responseOn = responseOn;
    }

    public Integer getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(Integer totalRecords) {
        this.totalRecords = totalRecords;
    }

    public Integer getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }

    public Integer getFailedCount() {
        return failedCount;
    }

    public void setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
    }

    public String getResponseStatus() {
        return responseStatus;
    }

    public void setResponseStatus(String responseStatus) {
        this.responseStatus = responseStatus;
    }
}