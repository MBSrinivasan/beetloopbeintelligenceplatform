package com.beetloop.im.marketresearch.model;

import java.util.List;
public class StrategicPositioning {
   
    private String id;
    
   // 5.1 Price Tier & Market Positioning (single-select)
    private String priceTierMarketPositioning;

    // 5.2 Health & Wellness Focus Areas (multi-select)
    private List<String> healthWellnessFocusAreas;

    // 5.3 Innovation Frequency (single-select)
    private String innovationFrequency;

    // 5.4 Brand Positioning (text)
    private String brandPositioning;

    // 5.5 Target Demographic (text)
    private String targetDemographic;

    // 5.6 Unique Selling Proposition (USP) (text)
    private String uniqueSellingProposition;

    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPriceTierMarketPositioning() { return priceTierMarketPositioning; }
    public void setPriceTierMarketPositioning(String priceTierMarketPositioning) { this.priceTierMarketPositioning = priceTierMarketPositioning; }
    public List<String> getHealthWellnessFocusAreas() { return healthWellnessFocusAreas; }
    public void setHealthWellnessFocusAreas(List<String> healthWellnessFocusAreas) { this.healthWellnessFocusAreas = healthWellnessFocusAreas; }
    public String getInnovationFrequency() { return innovationFrequency; }
    public void setInnovationFrequency(String innovationFrequency) { this.innovationFrequency = innovationFrequency; }
    public String getBrandPositioning() { return brandPositioning; }
    public void setBrandPositioning(String brandPositioning) { this.brandPositioning = brandPositioning; }
    public String getTargetDemographic() { return targetDemographic; }
    public void setTargetDemographic(String targetDemographic) { this.targetDemographic = targetDemographic; }
    public String getUniqueSellingProposition() { return uniqueSellingProposition; }
    public void setUniqueSellingProposition(String uniqueSellingProposition) { this.uniqueSellingProposition = uniqueSellingProposition; }
}




