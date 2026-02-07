package com.beetloop.im.marketresearch.model;

import java.util.List;

public class MarketPresence {
    
    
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


public String getId() { return id; }
public void setId(String id) { this.id = id; }

public List<String> getPrimaryMarketsNorthAmerica() { return primaryMarketsNorthAmerica; }
public void setPrimaryMarketsNorthAmerica(List<String> primaryMarketsNorthAmerica) { this.primaryMarketsNorthAmerica = primaryMarketsNorthAmerica; }

public List<String> getPrimaryMarketsSouthAmerica() { return primaryMarketsSouthAmerica; }
public void setPrimaryMarketsSouthAmerica(List<String> primaryMarketsSouthAmerica) { this.primaryMarketsSouthAmerica = primaryMarketsSouthAmerica; }

public List<String> getPrimaryMarketsEurope() { return primaryMarketsEurope; }
public void setPrimaryMarketsEurope(List<String> primaryMarketsEurope) { this.primaryMarketsEurope = primaryMarketsEurope; }

public List<String> getPrimaryMarketsAsiaPacific() { return primaryMarketsAsiaPacific; }
public void setPrimaryMarketsAsiaPacific(List<String> primaryMarketsAsiaPacific) { this.primaryMarketsAsiaPacific = primaryMarketsAsiaPacific; }

public List<String> getPrimaryMarketsMiddleEast() { return primaryMarketsMiddleEast; }
public void setPrimaryMarketsMiddleEast(List<String> primaryMarketsMiddleEast) { this.primaryMarketsMiddleEast = primaryMarketsMiddleEast; }

public List<String> getPrimaryMarketsAfrica() { return primaryMarketsAfrica; }
public void setPrimaryMarketsAfrica(List<String> primaryMarketsAfrica) { this.primaryMarketsAfrica = primaryMarketsAfrica; }

public List<String> getSecondaryMarketsNorthAmerica() { return secondaryMarketsNorthAmerica; }
public void setSecondaryMarketsNorthAmerica(List<String> secondaryMarketsNorthAmerica) { this.secondaryMarketsNorthAmerica = secondaryMarketsNorthAmerica; }

public List<String> getSecondaryMarketsSouthAmerica() { return secondaryMarketsSouthAmerica; }
public void setSecondaryMarketsSouthAmerica(List<String> secondaryMarketsSouthAmerica) { this.secondaryMarketsSouthAmerica = secondaryMarketsSouthAmerica; }

public List<String> getSecondaryMarketsEurope() { return secondaryMarketsEurope; }
public void setSecondaryMarketsEurope(List<String> secondaryMarketsEurope) { this.secondaryMarketsEurope = secondaryMarketsEurope; }

public List<String> getSecondaryMarketsAsiaPacific() { return secondaryMarketsAsiaPacific; }
public void setSecondaryMarketsAsiaPacific(List<String> secondaryMarketsAsiaPacific) { this.secondaryMarketsAsiaPacific = secondaryMarketsAsiaPacific; }

public List<String> getSecondaryMarketsMiddleEast() { return secondaryMarketsMiddleEast; }
public void setSecondaryMarketsMiddleEast(List<String> secondaryMarketsMiddleEast) { this.secondaryMarketsMiddleEast = secondaryMarketsMiddleEast; }

public List<String> getSecondaryMarketsAfrica() { return secondaryMarketsAfrica; }
public void setSecondaryMarketsAfrica(List<String> secondaryMarketsAfrica) { this.secondaryMarketsAfrica = secondaryMarketsAfrica; }

public List<String> getDistributionChannels() { return distributionChannels; }
public void setDistributionChannels(List<String> distributionChannels) { this.distributionChannels = distributionChannels; }

public List<String> getTargetCustomerSegments() { return targetCustomerSegments; }
public void setTargetCustomerSegments(List<String> targetCustomerSegments) { this.targetCustomerSegments = targetCustomerSegments; }

public String getExportCapabilityStatus() { return exportCapabilityStatus; }
public void setExportCapabilityStatus(String exportCapabilityStatus) { this.exportCapabilityStatus = exportCapabilityStatus; }

public List<String> getRegulatoryApprovalsNorthAmerica() { return regulatoryApprovalsNorthAmerica; }
public void setRegulatoryApprovalsNorthAmerica(List<String> regulatoryApprovalsNorthAmerica) { this.regulatoryApprovalsNorthAmerica = regulatoryApprovalsNorthAmerica; }

public List<String> getRegulatoryApprovalsEurope() { return regulatoryApprovalsEurope; }
public void setRegulatoryApprovalsEurope(List<String> regulatoryApprovalsEurope) { this.regulatoryApprovalsEurope = regulatoryApprovalsEurope; }

public List<String> getRegulatoryApprovalsAsiaPacific() { return regulatoryApprovalsAsiaPacific; }
public void setRegulatoryApprovalsAsiaPacific(List<String> regulatoryApprovalsAsiaPacific) { this.regulatoryApprovalsAsiaPacific = regulatoryApprovalsAsiaPacific; }

public List<String> getRegulatoryApprovalsMiddleEast() { return regulatoryApprovalsMiddleEast; }
public void setRegulatoryApprovalsMiddleEast(List<String> regulatoryApprovalsMiddleEast) { this.regulatoryApprovalsMiddleEast = regulatoryApprovalsMiddleEast; }

public String getMarketEntryTimeline() { return marketEntryTimeline; }
public void setMarketEntryTimeline(String marketEntryTimeline) { this.marketEntryTimeline = marketEntryTimeline; }

public String getFutureExpansionPlans() { return futureExpansionPlans; }
public void setFutureExpansionPlans(String futureExpansionPlans) { this.futureExpansionPlans = futureExpansionPlans; }

}