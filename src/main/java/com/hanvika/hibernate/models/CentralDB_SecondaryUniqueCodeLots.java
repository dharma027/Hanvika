package com.hanvika.hibernate.models;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;


@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_SECONDARY_UNIQUE_CODE_LOTS")
public class CentralDB_SecondaryUniqueCodeLots extends BaseEntity{

	private static final long serialVersionUID = 1L;

    public CentralDB_SecondaryUniqueCodeLots()
    {
    }

    public CentralDB_SecondaryUniqueCodeLots(Long id)
    {
        this.id = id; 
    }

    public CentralDB_SecondaryUniqueCodeLots(String id)
    {
        this.id = Long.parseLong(id);
    }

    @Column(name = "CUSTOMER_NAME" ,nullable = false ,columnDefinition = "NVARCHAR(50)")
    private String customerName;
    
    @Column(name = "CUSTOMER_CODE" ,nullable = false ,columnDefinition = "NVARCHAR(10)")
    private String customerCode;
    
    @Column(name = "PLANT_NAME",nullable = false ,columnDefinition = "NVARCHAR(50)")
    private String plantname;
    
    @Column(name = "PLANT_NUMBER" ,nullable = false ,columnDefinition = "NVARCHAR(3)")
    private String plantNumber;
    
    @Column(name = "LINE_NAME",nullable = false ,columnDefinition = "NVARCHAR(50)")
    private String lineName;
    
    @Column(name = "LINE_NUMBER" ,nullable = false ,columnDefinition = "NVARCHAR(3)")
    private String lineNumber;
    
    
    @Column(name = "NO_OF_LOTS" ,nullable = false ,columnDefinition = "int default 0")
    private int noOfLots;
    
    @Column(name = "NO_OF_CODES" ,nullable = false ,columnDefinition = "int default 0")
    private int noOfCodes;
    
    @Column(name = "STATUS",nullable = false ,columnDefinition = "NVARCHAR(8)")
    private String status;

    @Column(name = "YEAR" ,nullable = false ,columnDefinition = "int default 0")
    private int year;
    
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	

	public String getPlantname() {
		return plantname;
	}

	public void setPlantname(String plantname) {
		this.plantname = plantname;
	}


	public String getLineName() {
		return lineName;
	}

	public void setLineName(String lineName) {
		this.lineName = lineName;
	}



	public int getNoOfLots() {
		return noOfLots;
	}

	public void setNoOfLots(int noOfLots) {
		this.noOfLots = noOfLots;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getNoOfCodes() {
		return noOfCodes;
	}

	public void setNoOfCodes(int noOfCodes) {
		this.noOfCodes = noOfCodes;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public String getPlantNumber() {
		return plantNumber;
	}

	public void setPlantNumber(String plantNumber) {
		this.plantNumber = plantNumber;
	}

	public String getLineNumber() {
		return lineNumber;
	}

	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}

	
	
   
    
}
