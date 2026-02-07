package com.beetloop.im.marketresearch.dto.response;

import java.util.List;
public class MarketPresenceDto {
   
    private String id;
    /// 3.1 Primary Markets (Core Business) – by region
    private List<String> primaryMarketsNorthAmerica;
    private List<String> primaryMarketsSouthAmerica;
    private List<String> primaryMarketsEurope;
    private List<String> primaryMarketsAsiaPacific;
    private List<String> primaryMarketsMiddleEast;
    private List<String> primaryMarketsAfrica;
    
    // 3.2 Secondary Markets (Exploring/Limited Presence) – by region
    private List<String> secondaryMarketsNorthAmerica;
    private List<String> secondaryMarketsSouthAmerica;
    private List<String> secondaryMarketsEurope;
    private List<String> secondaryMarketsAsiaPacific;
    private List<String> secondaryMarketsMiddleEast;
    private List<String> secondaryMarketsAfrica;
    
    // 3.3 Distribution Channels (multi-select)
    private List<String> distributionChannels;
    
    // 3.4 Target Customer Segments (multi-select)
    private List<String> targetCustomerSegments;
    
    // 3.5 Export Capability & Status (dropdown)
    private String exportCapabilityStatus;
    
    // 3.6 Regulatory Approvals & Certifications – by region
    private List<String> regulatoryApprovalsNorthAmerica;
    private List<String> regulatoryApprovalsEurope;
    private List<String> regulatoryApprovalsAsiaPacific;
    private List<String> regulatoryApprovalsMiddleEast;
    
    // 3.7 Market Entry Timeline (dropdown – e.g. "Select latest period")
    private String marketEntryTimeline;
    
    // 3.8 Future Expansion Plans (text area)
    private String futureExpansionPlans;

    public MarketPresenceDto() {}

    public MarketPresenceDto(String id, List<String> primaryMarketsNorthAmerica, List<String> primaryMarketsSouthAmerica, List<String> primaryMarketsEurope, List<String> primaryMarketsAsiaPacific, List<String> primaryMarketsMiddleEast, List<String> primaryMarketsAfrica, List<String> secondaryMarketsNorthAmerica, List<String> secondaryMarketsSouthAmerica, List<String> secondaryMarketsEurope, List<String> secondaryMarketsAsiaPacific, List<String> secondaryMarketsMiddleEast, List<String> secondaryMarketsAfrica, List<String> distributionChannels, List<String> targetCustomerSegments, String exportCapabilityStatus, List<String> regulatoryApprovalsNorthAmerica, List<String> regulatoryApprovalsEurope, List<String> regulatoryApprovalsAsiaPacific, List<String> regulatoryApprovalsMiddleEast, String marketEntryTimeline, String futureExpansionPlans) {
        this.id = id;
        this.primaryMarketsNorthAmerica = primaryMarketsNorthAmerica;
        this.primaryMarketsSouthAmerica = primaryMarketsSouthAmerica;
        this.primaryMarketsEurope = primaryMarketsEurope;
        this.primaryMarketsAsiaPacific = primaryMarketsAsiaPacific;
        this.primaryMarketsMiddleEast = primaryMarketsMiddleEast;
        this.primaryMarketsAfrica = primaryMarketsAfrica;
        this.secondaryMarketsNorthAmerica = secondaryMarketsNorthAmerica;
        this.secondaryMarketsSouthAmerica = secondaryMarketsSouthAmerica;
        this.secondaryMarketsEurope = secondaryMarketsEurope;
        this.secondaryMarketsAsiaPacific = secondaryMarketsAsiaPacific;
        this.secondaryMarketsMiddleEast = secondaryMarketsMiddleEast;
        this.secondaryMarketsAfrica = secondaryMarketsAfrica;
        this.distributionChannels = distributionChannels;
        this.targetCustomerSegments = targetCustomerSegments;
        this.exportCapabilityStatus = exportCapabilityStatus;
        this.regulatoryApprovalsNorthAmerica = regulatoryApprovalsNorthAmerica;
        this.regulatoryApprovalsEurope = regulatoryApprovalsEurope;
        this.regulatoryApprovalsAsiaPacific = regulatoryApprovalsAsiaPacific;
        this.regulatoryApprovalsMiddleEast = regulatoryApprovalsMiddleEast;
        this.marketEntryTimeline = marketEntryTimeline;
        this.futureExpansionPlans = futureExpansionPlans;
    }
}




