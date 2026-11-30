package com.hanvika.hibernate.models;

import java.sql.Timestamp;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@Entity
@Table(name = "SCHEDULER_LOG")
@JsonIgnoreProperties(ignoreUnknown = true)
public class SchedulerLog {
//	private static final long serialVersionUID = 1L;

	@GeneratedValue
    @Id
    @Column(name = "ID",  columnDefinition = "bigint")
    protected Long id;
    public Long getId()
    {
        return id;
    }
	public SchedulerLog() {
	}

	public SchedulerLog(Long id) {
		this.id = id;
	}

	public SchedulerLog(String id) {
		this.id = Long.parseLong(id);
	}

	@Column(name = "SCHEDULER_NAME")
	private String schedulerName;

	@Column(name = "START_TIMESTAMP")
	private Timestamp startTimestamp;

	@Column(name = "END_TIMESTAMP")
	private Timestamp endTimestamp;

	@Column(name="REMARKS", columnDefinition="TEXT")
	private String remarks;
	
	@Column(name = "STATUS")
    private String status;
	
	@Column(name = "HIT_TYPE")
    private String hitType;

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getSchedulerName() {
		return schedulerName;
	}

	public void setSchedulerName(String schedulerName) {
		this.schedulerName = schedulerName;
	}

	public Timestamp getStartTimestamp() {
		return startTimestamp;
	}

	public void setStartTimestamp(Timestamp startTimestamp) {
		this.startTimestamp = startTimestamp;
	}

	public Timestamp getEndTimestamp() {
		return endTimestamp;
	}

	public void setEndTimestamp(Timestamp endTimestamp) {
		this.endTimestamp = endTimestamp;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getHitType() {
		return hitType;
	}

	public void setHitType(String hitType) {
		this.hitType = hitType;
	}
	
	
	
}


