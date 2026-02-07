package com.beetloop.im.marketresearch.dto.response;

import java.util.List;
public class IndustryClassificationDto {
   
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

    public IndustryClassificationDto() {}

    public IndustryClassificationDto(String id, List<String> industryVerticals, String primaryBusinessType, List<String> productTypeHandled, List<String> capabilityTags, String companySize, Integer employeeCount) {
        this.id = id;
        this.industryVerticals = industryVerticals;
        this.primaryBusinessType = primaryBusinessType;
        this.productTypeHandled = productTypeHandled;
        this.capabilityTags = capabilityTags;
        this.companySize = companySize;
        this.employeeCount = employeeCount;
    }

}




