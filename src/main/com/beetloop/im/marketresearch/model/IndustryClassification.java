package com.beetloop.im.marketresearch.model;

import java.util.List;
public class IndustryClassification {
    
    
    private String id;

    // 2.1 Industry Verticals (multi-select)
    private List<String> industryVerticals;
    
    // 2.3 Primary Business Type (single: Manufacturer, Trader/Distributor, Brand Owner, Service Provider)
    private String primaryBusinessType;
    
    // 2.4 Product Type Handled (multi-select: Finished Goods, Raw Materials/Ingredients, etc.)
    private List<String> productTypeHandled;
    
    // 2.6 Capability Tagging (multi-select: GMP certified, Export ready, etc.)
    private List<String> capabilityTags;
    
    // 2.7 Company Size (dropdown)
    private String companySize;
    
    // 2.8 Employee Count (e.g., 250)
    private Integer employeeCount;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public List<String> getIndustryVerticals() { return industryVerticals; }
    public void setIndustryVerticals(List<String> industryVerticals) { this.industryVerticals = industryVerticals; }
    
    public String getPrimaryBusinessType() { return primaryBusinessType; }
    public void setPrimaryBusinessType(String primaryBusinessType) { this.primaryBusinessType = primaryBusinessType; }
    
    public List<String> getProductTypeHandled() { return productTypeHandled; }
    public void setProductTypeHandled(List<String> productTypeHandled) { this.productTypeHandled = productTypeHandled; }
    
    public List<String> getCapabilityTags() { return capabilityTags; }
    public void setCapabilityTags(List<String> capabilityTags) { this.capabilityTags = capabilityTags; }
    
    public String getCompanySize() { return companySize; }
    public void setCompanySize(String companySize) { this.companySize = companySize; }
    
    public Integer getEmployeeCount() { return employeeCount; }
    public void setEmployeeCount(Integer employeeCount) { this.employeeCount = employeeCount; }
   

}
