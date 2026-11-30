package com.hanvika.aggregation;

import java.sql.Timestamp;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;
import com.hanvika.hibernate.common.BaseEntity;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "PRIMARY_SECONDARY_AGGREGATION_DATA")
public class PrimarySecondaryAggregationData extends BaseEntity {

    private static final long serialVersionUID = 1L;

    public PrimarySecondaryAggregationData() {
    }

    public PrimarySecondaryAggregationData(Long id) {
        this.id = id;
    }

    public PrimarySecondaryAggregationData(String id) {
        this.id = Long.parseLong(id);
    }

    @Column(name = "SECONDARY_UID_CODE", nullable = false, columnDefinition = "NVARCHAR(100)")
    private String secondaryUidCode;

    @Column(name = "PRIMARY_UID_CODE", nullable = false, columnDefinition = "NVARCHAR(100)")
    private String primaryUidCode;

    @Column(name = "LINKED_AT")
    private Timestamp linkedAt;

    @Column(name = "LINKED_BY_USER_ID", columnDefinition = "NVARCHAR(50)")
    private String linkedByUserId;

    @Column(name = "LINKED_BY_USER_NAME", columnDefinition = "NVARCHAR(100)")
    private String linkedByUserName;

    @Column(name = "AGGREGATION_SESSION_ID", columnDefinition = "NVARCHAR(100)")
    private String aggregationSessionId;

    @Column(name = "IS_VERIFIED", columnDefinition = "bit")
    private Boolean isVerified = Boolean.FALSE;

    @Column(name = "VERIFICATION_METHOD", columnDefinition = "NVARCHAR(50)")
    private String verificationMethod;

    @Column(name = "IS_ACTIVE", columnDefinition = "bit")
    private Boolean isActive = Boolean.TRUE;

    @Column(name = "DELINKED_AT")
    private Timestamp delinkedAt;

    @Column(name = "IS_SYNC", columnDefinition = "bit")
    private Boolean isSync = Boolean.FALSE;

    @Column(name = "SYNC_STATUS", columnDefinition = "NVARCHAR(50)")
    private String syncStatus;

    @Column(name = "SYNC_ATTEMPTED_AT")
    private Timestamp syncAttemptedAt;

    @Column(name = "SYNC_ERROR", columnDefinition = "NVARCHAR(500)")
    private String syncError;

    @Column(name = "CREATED_AT")
    private Timestamp createdAt;

    @Column(name = "UPDATED_AT")
    private Timestamp updatedAt;

    public String getSecondaryUidCode() {
        return secondaryUidCode;
    }

    public void setSecondaryUidCode(String secondaryUidCode) {
        this.secondaryUidCode = secondaryUidCode;
    }

    public String getPrimaryUidCode() {
        return primaryUidCode;
    }

    public void setPrimaryUidCode(String primaryUidCode) {
        this.primaryUidCode = primaryUidCode;
    }

    public Timestamp getLinkedAt() {
        return linkedAt;
    }

    public void setLinkedAt(Timestamp linkedAt) {
        this.linkedAt = linkedAt;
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

    public String getAggregationSessionId() {
        return aggregationSessionId;
    }

    public void setAggregationSessionId(String aggregationSessionId) {
        this.aggregationSessionId = aggregationSessionId;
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

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Timestamp getDelinkedAt() {
        return delinkedAt;
    }

    public void setDelinkedAt(Timestamp delinkedAt) {
        this.delinkedAt = delinkedAt;
    }

    public Boolean getIsSync() {
        return isSync;
    }

    public void setIsSync(Boolean isSync) {
        this.isSync = isSync;
    }

    public String getSyncStatus() {
        return syncStatus;
    }

    public void setSyncStatus(String syncStatus) {
        this.syncStatus = syncStatus;
    }

    public Timestamp getSyncAttemptedAt() {
        return syncAttemptedAt;
    }

    public void setSyncAttemptedAt(Timestamp syncAttemptedAt) {
        this.syncAttemptedAt = syncAttemptedAt;
    }

    public String getSyncError() {
        return syncError;
    }

    public void setSyncError(String syncError) {
        this.syncError = syncError;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
}