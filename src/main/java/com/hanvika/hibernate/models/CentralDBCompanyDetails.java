package com.hanvika.hibernate.models;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_COMPANY_DETAILS")
public class CentralDBCompanyDetails 
{
	@SuppressWarnings("unused")
	private static final long serialVersionUID = 1L;

    public CentralDBCompanyDetails()
    {
    	
    }
    
    @Id
    @GeneratedValue
    @Column(name = "ID",  columnDefinition = "bigint")
    protected Long id;
    
    @Column(name = "ACTIVE", nullable = false, columnDefinition = "bit")
   	private Boolean active = Boolean.TRUE;
       
   	@Column(name = "CREATED_ON", length = 30, nullable = false,updatable=false)
   	private Timestamp createdon; 
   	
    @Column(name="MODIFIED_ON")
   	private Timestamp modifiedOn;
    
    @Column(name = "COMPANY_NAME", nullable = false  ,columnDefinition = "NVARCHAR(50)" )
    private String companyName;
    
    @Column(name = "COMPANY_ID" , nullable = false ,columnDefinition = "NVARCHAR(12)")
    private String companyId;
    
    @Column(name = "SECURE_KEY" , nullable = false,columnDefinition = "NVARCHAR(50)")
    private String secureKey;
    
    @Column(name = "PLANT_NAME" , nullable = false,columnDefinition = "NVARCHAR(40)")
    private String plantName;
    
    @Column(name = "PLANT_ID" , nullable = false,columnDefinition = "NVARCHAR(12)")
    private String plantId;
    
    @Column(name = "LINE_NAME" , nullable = false,columnDefinition = "NVARCHAR(40)")
    private String lineName;
    
    @Column(name = "LINE_ID" , nullable = false,columnDefinition = "NVARCHAR(12)")
    private String lineId;
    
   
    @Column(name = "STATUS")
    private String status;
    
    
   
    
	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Timestamp getCreatedon() {
		return createdon;
	}

	public void setCreatedon(Timestamp createdon) {
		this.createdon = createdon;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getSecureKey() {
		return secureKey;
	}

	public void setSecureKey(String secureKey) {
		this.secureKey = secureKey;
	}

	public String getPlantName() {
		return plantName;
	}

	public void setPlantName(String plantName) {
		this.plantName = plantName;
	}

	public String getPlantId() {
		return plantId;
	}

	public void setPlantId(String plantId) {
		this.plantId = plantId;
	}

	public String getLineName() {
		return lineName;
	}

	public void setLineName(String lineName) {
		this.lineName = lineName;
	}

	public String getLineId() {
		return lineId;
	}

	public void setLineId(String lineId) {
		this.lineId = lineId;
	}

	public Timestamp getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Timestamp modifiedOn) {
		this.modifiedOn = modifiedOn;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCompanyId() {
		return companyId;
	}

	public void setCompanyId(String companyId) {
		this.companyId = companyId;
	}


	

}
