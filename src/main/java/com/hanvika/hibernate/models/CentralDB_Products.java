package com.hanvika.hibernate.models;

import java.math.BigDecimal;
import java.sql.Timestamp;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;
import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;


@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "CENTRAL_DB_PRODUCTS")
public class CentralDB_Products extends BaseEntity{

	private static final long serialVersionUID = 1L;

    public CentralDB_Products()
    {
    }

    public CentralDB_Products(Long id)
    {
        this.id = id; 
    }

    public CentralDB_Products(String id)
    {
        this.id = Long.parseLong(id);
    }
    
    @Column(name = "CROP_NAME" , nullable = false,columnDefinition = "NVARCHAR(40)")
    private String cropName;
    
    @Column(name = "VARIETY_NAME" , nullable = false,columnDefinition = "NVARCHAR(40)")
    private String varietyName; 
    
   @Column(name="PACK_WEIGHT", columnDefinition="Decimal(10,2) default '0.00'")
   private BigDecimal packWeight = BigDecimal.ZERO;
    
    @Column(name="MRP", columnDefinition="Decimal(10,2) default '0.00'")
    private BigDecimal mrp = BigDecimal.ZERO;
    
	@Column(name = "UNIT_PRICE", columnDefinition = "Decimal(10,2) default '0.00'")
	private BigDecimal unitPrice = BigDecimal.ZERO;
    
    @Column(name="MODIFIED_ON")
   	private Timestamp modifiedOn;
    
    @Column(name="EFFECTIVE_FROM_DATE")
   	private Timestamp effectiveFromDate;

	public String getCropName() {
		return cropName;
	}

	public void setCropName(String cropName) {
		this.cropName = cropName;
	}

	public String getVarietyName() {
		return varietyName;
	}

	public void setVarietyName(String varietyName) {
		this.varietyName = varietyName;
	}

	public BigDecimal getPackWeight() {
		return packWeight;
	}

	public void setPackWeight(BigDecimal packWeight) {
		this.packWeight = packWeight;
	}

	public BigDecimal getMrp() {
		return mrp;
	}

	public void setMrp(BigDecimal mrp) {
		this.mrp = mrp;
	}

	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Timestamp getModifiedOn() {
		return modifiedOn;
	}

	public void setModifiedOn(Timestamp modifiedOn) {
		this.modifiedOn = modifiedOn;
	}

	public Timestamp getEffectiveFromDate() {
		return effectiveFromDate;
	}

	public void setEffectiveFromDate(Timestamp effectiveFromDate) {
		this.effectiveFromDate = effectiveFromDate;
	}

	@Override
	public String toString() {
		return "CentralDB_ProductMaster [cropName=" + cropName + ", varietyName=" + varietyName + ", packWeight="
				+ packWeight + ", mrp=" + mrp + ", unitPrice=" + unitPrice + ", modifiedOn=" + modifiedOn
				+ ", effectiveFromDate=" + effectiveFromDate + "]";
	}
    
	
	
    
    
}
