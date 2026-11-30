package com.hanvika.aggregation;

import java.util.List;

public class AggregationListDTO {

    private String companyCode;
    private String plantCode;
    private String lineCode;
    private String securityKey;

    private List<AggregationDto> aggregationList;

    public List<AggregationDto> getAggregationList() {
        return aggregationList;
    }

    public void setAggregationList(List<AggregationDto> aggregationList) {
        this.aggregationList = aggregationList;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    public String getPlantCode() {
        return plantCode;
    }

    public void setPlantCode(String plantCode) {
        this.plantCode = plantCode;
    }

    public String getLineCode() {
        return lineCode;
    }

    public void setLineCode(String lineCode) {
        this.lineCode = lineCode;
    }

    public String getSecurityKey() {
        return securityKey;
    }

    public void setSecurityKey(String securityKey) {
        this.securityKey = securityKey;
    }
}