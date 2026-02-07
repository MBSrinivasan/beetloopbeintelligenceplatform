package com.beetloop.im.marketresearch.dto.response;

import java.util.List;
public class StrategicPositioningDto {
   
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

    public StrategicPositioningDto() {}
    public StrategicPositioningDto(String id, String priceTierMarketPositioning, List<String> healthWellnessFocusAreas, String innovationFrequency, String brandPositioning, String targetDemographic, String uniqueSellingProposition) {
        this.id = id;
        this.priceTierMarketPositioning = priceTierMarketPositioning;
        this.healthWellnessFocusAreas = healthWellnessFocusAreas;
        this.innovationFrequency = innovationFrequency;
        this.brandPositioning = brandPositioning;
        this.targetDemographic = targetDemographic;
        this.uniqueSellingProposition = uniqueSellingProposition;
        }
    }




