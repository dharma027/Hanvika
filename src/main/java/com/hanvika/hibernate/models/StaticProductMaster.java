package com.hanvika.hibernate.models;

import java.math.BigDecimal;
import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

import com.hanvika.hibernate.common.BaseEntity;

@Entity
@Table(name = "static_product_master")
@JsonIgnoreProperties(ignoreUnknown = true)
public class StaticProductMaster extends BaseEntity {

    private static final long serialVersionUID = 1L;

    public StaticProductMaster() {
    }

    public StaticProductMaster(Long id) {
        this.id = id;
    }

    // ================= PRODUCT =================

    @Column(name = "product_name")
    private String productName;

    @Column(name = "product_description")
    private String productDescription;
    @Column(name = "product_code")   // note: explicit
    private String productCode;




    // ================= PACK =================

    @Column(name = "pack_size")
    private String packSize;
    @Column(name = "batch_no")
    private String batchNo;

    // ================= DATES =================

    @Column(name = "mfg_date")
    private Date mfgDate;

    @Column(name = "exp_date")
    private Date expDate;

    // ================= PRICE =================

    @Column(name = "mrp")
    private BigDecimal mrp;

    @Column(name = "unit_price")
    private BigDecimal unitPrice;

    // ================= COMPANY =================

    @Column(name = "manufactured_by")
    private String manufacturedBy;

    @Column(name = "marketed_by")
    private String marketedBy;

    // ================= SAFETY =================

    @Column(name = "toxicity_symbol")
    private String toxicitySymbol;

    @Column(name = "safety_description")
    private String safetyDescription;

    // ================= CUSTOMER =================

    @Column(name = "customer_care_phone")
    private String customerCarePhone;

    @Column(name = "customer_care_email")
    private String customerCareEmail;

    @Column(name = "antidote_statement")
    private String antidoteStatement;

    // ================= LINKS =================

    @Column(name = "leaflet_url")
    private String leafletUrl;

    @Column(name = "image_url")
    private String imageUrl;

    @Column(name = "url")
    private String url;

    // ================= QR =================

    @Column(name = "uid")
    private String uid;

    @Column(name = "serial_number")
    private String serialNumber;

    // ================= GETTERS & SETTERS =================

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getProductDescription() { return productDescription; }
    public void setProductDescription(String productDescription) { this.productDescription = productDescription; }

    public String getProductCode() { return productCode; }
    public void setProductCode(String productCode) { this.productCode = productCode; }

    public String getPackSize() { return packSize; }
    public void setPackSize(String packSize) { this.packSize = packSize; }

    public String getBatchNo() { return batchNo; }
    public void setBatchNo(String batchNo) { this.batchNo = batchNo; }

    public Date getMfgDate() { return mfgDate; }
    public void setMfgDate(Date mfgDate) { this.mfgDate = mfgDate; }

    public Date getExpDate() { return expDate; }
    public void setExpDate(Date expDate) { this.expDate = expDate; }

    public BigDecimal getMrp() { return mrp; }
    public void setMrp(BigDecimal mrp) { this.mrp = mrp; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public String getManufacturedBy() { return manufacturedBy; }
    public void setManufacturedBy(String manufacturedBy) { this.manufacturedBy = manufacturedBy; }

    public String getMarketedBy() { return marketedBy; }
    public void setMarketedBy(String marketedBy) { this.marketedBy = marketedBy; }

    public String getToxicitySymbol() { return toxicitySymbol; }
    public void setToxicitySymbol(String toxicitySymbol) { this.toxicitySymbol = toxicitySymbol; }

    public String getSafetyDescription() { return safetyDescription; }
    public void setSafetyDescription(String safetyDescription) { this.safetyDescription = safetyDescription; }

    public String getCustomerCarePhone() { return customerCarePhone; }
    public void setCustomerCarePhone(String customerCarePhone) { this.customerCarePhone = customerCarePhone; }

    public String getCustomerCareEmail() { return customerCareEmail; }
    public void setCustomerCareEmail(String customerCareEmail) { this.customerCareEmail = customerCareEmail; }

    public String getAntidoteStatement() { return antidoteStatement; }
    public void setAntidoteStatement(String antidoteStatement) { this.antidoteStatement = antidoteStatement; }

    public String getLeafletUrl() { return leafletUrl; }
    public void setLeafletUrl(String leafletUrl) { this.leafletUrl = leafletUrl; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }

    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
}