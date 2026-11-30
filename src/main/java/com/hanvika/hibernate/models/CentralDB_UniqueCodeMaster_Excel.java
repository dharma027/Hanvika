package com.hanvika.hibernate.models;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_UNIQUE_CODE_MASTER_EXCEL")
public class CentralDB_UniqueCodeMaster_Excel extends BaseEntity
{


	private static final long serialVersionUID = 1L;

    public CentralDB_UniqueCodeMaster_Excel()
    {
    }

    public CentralDB_UniqueCodeMaster_Excel(Long id)
    {
        this.id = id; 
    }

    public CentralDB_UniqueCodeMaster_Excel(String id)
    {
        this.id = Long.parseLong(id);
    }
    
    @Column(name = "UID_CODE",nullable = false,unique=true)
    private String uidCode;
    
    @Column(name = "SERIAL_NUMBER",nullable=false,unique =true)
    private String serialNumber;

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

	
	
    
    

}
