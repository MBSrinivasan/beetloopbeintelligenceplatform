package com.beetloop.im.marketresearch.model;

import org.springframework.data.annotation.Id;
import com.beetloop.im.marketresearch.dto.response.DataReadinessDto;
import com.beetloop.im.marketresearch.dto.response.MarketFootprintDto;
import com.beetloop.im.marketresearch.dto.response.PortfolioStrengthDto;
import com.beetloop.im.marketresearch.dto.response.StrategicFocusDto;
import com.beetloop.im.marketresearch.dto.response.RdIntelligenceDto;
import java.util.List;

public class CompanyDetails {

    @Id
    private String id;
    private String logoUrl;
    private String name;
    private String countryCode;
    private String location;
    private List<String> tags;
    private DataReadinessDto dataReadiness;
    private MarketFootprintDto marketFootprint;
    private PortfolioStrengthDto portfolioStrength;
    private StrategicFocusDto strategicFocus;
    private RdIntelligenceDto rdIntelligence;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCountryCode() { return countryCode; }
    public void setCountryCode(String countryCode) { this.countryCode = countryCode; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
    public DataReadinessDto getDataReadiness() { return dataReadiness; }
    public void setDataReadiness(DataReadinessDto dataReadiness) { this.dataReadiness = dataReadiness; }
    public MarketFootprintDto getMarketFootprint() { return marketFootprint; }
    public void setMarketFootprint(MarketFootprintDto marketFootprint) { this.marketFootprint = marketFootprint; }
    public PortfolioStrengthDto getPortfolioStrength() { return portfolioStrength; }
    public void setPortfolioStrength(PortfolioStrengthDto portfolioStrength) { this.portfolioStrength = portfolioStrength; }
    public StrategicFocusDto getStrategicFocus() { return strategicFocus; }
    public void setStrategicFocus(StrategicFocusDto strategicFocus) { this.strategicFocus = strategicFocus; }
    public RdIntelligenceDto getRdIntelligence() { return rdIntelligence; }
    public void setRdIntelligence(RdIntelligenceDto rdIntelligence) { this.rdIntelligence = rdIntelligence; }
}
