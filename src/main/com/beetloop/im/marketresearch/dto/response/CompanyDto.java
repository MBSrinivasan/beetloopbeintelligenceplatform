package com.beetloop.im.marketresearch.dto.response;

import java.util.List;

/**
 * Company directory card data for Market Intelligence hub.
 */
public class CompanyDto {
    private String id;
    private String logoUrl;         // Company logo URL
    private String name;
    private String countryCode;     // e.g. CH, GB, FR, UK, US
    private String location;        // e.g. "CH Switzerland", "UK United Kingdom"
    private List<String> tags;      // e.g. Food, Nutrition, Dairy, Beverages

    private DataReadinessDto dataReadiness;
    private MarketFootprintDto marketFootprint;
    private PortfolioStrengthDto portfolioStrength;
    private StrategicFocusDto strategicFocus;
    private RdIntelligenceDto rdIntelligence;

    public CompanyDto() {}

    public CompanyDto(String id, String logoUrl, String name, String countryCode, String location, List<String> tags,
                      DataReadinessDto dataReadiness, MarketFootprintDto marketFootprint,
                      PortfolioStrengthDto portfolioStrength, StrategicFocusDto strategicFocus,
                      RdIntelligenceDto rdIntelligence) {
        this.id = id;
        this.logoUrl = logoUrl;
        this.name = name;
        this.countryCode = countryCode;
        this.location = location;
        this.tags = tags;
        this.dataReadiness = dataReadiness;
        this.marketFootprint = marketFootprint;
        this.portfolioStrength = portfolioStrength;
        this.strategicFocus = strategicFocus;
        this.rdIntelligence = rdIntelligence;
    }

    public static CompanyDtoBuilder builder() { return new CompanyDtoBuilder(); }

    public static class CompanyDtoBuilder {
        private String id; private String logoUrl; private String name; private String countryCode; private String location;
        private List<String> tags;
        private DataReadinessDto dataReadiness; private MarketFootprintDto marketFootprint;
        private PortfolioStrengthDto portfolioStrength; private StrategicFocusDto strategicFocus;
        private RdIntelligenceDto rdIntelligence;

        public CompanyDtoBuilder id(String id) { this.id = id; return this; }
        public CompanyDtoBuilder logoUrl(String logoUrl) { this.logoUrl = logoUrl; return this; }
        public CompanyDtoBuilder name(String name) { this.name = name; return this; }
        public CompanyDtoBuilder countryCode(String countryCode) { this.countryCode = countryCode; return this; }
        public CompanyDtoBuilder location(String location) { this.location = location; return this; }
        public CompanyDtoBuilder tags(List<String> tags) { this.tags = tags; return this; }
        public CompanyDtoBuilder dataReadiness(DataReadinessDto dataReadiness) { this.dataReadiness = dataReadiness; return this; }
        public CompanyDtoBuilder marketFootprint(MarketFootprintDto marketFootprint) { this.marketFootprint = marketFootprint; return this; }
        public CompanyDtoBuilder portfolioStrength(PortfolioStrengthDto portfolioStrength) { this.portfolioStrength = portfolioStrength; return this; }
        public CompanyDtoBuilder strategicFocus(StrategicFocusDto strategicFocus) { this.strategicFocus = strategicFocus; return this; }
        public CompanyDtoBuilder rdIntelligence(RdIntelligenceDto rdIntelligence) { this.rdIntelligence = rdIntelligence; return this; }

        public CompanyDto build() {
            return new CompanyDto(id, logoUrl, name, countryCode, location, tags, dataReadiness, marketFootprint, portfolioStrength, strategicFocus, rdIntelligence);
        }
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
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
    public String getLogoUrl() { return logoUrl; }
    public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }
    public RdIntelligenceDto getRdIntelligence() { return rdIntelligence; }
    public void setRdIntelligence(RdIntelligenceDto rdIntelligence) { this.rdIntelligence = rdIntelligence; }
}
