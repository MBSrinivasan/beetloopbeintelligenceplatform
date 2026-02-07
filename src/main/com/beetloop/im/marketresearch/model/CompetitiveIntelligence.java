package com.beetloop.im.marketresearch.model;

import org.springframework.data.annotation.Id;
import com.beetloop.im.marketresearch.dto.response.DataReadinessDto;
import com.beetloop.im.marketresearch.dto.response.MarketFootprintDto;
import com.beetloop.im.marketresearch.dto.response.PortfolioStrengthDto;
import com.beetloop.im.marketresearch.dto.response.StrategicFocusDto;
import com.beetloop.im.marketresearch.dto.response.RdIntelligenceDto;
import java.util.List;

public class CompetitiveIntelligence {

    @Id
    private String id;

    // 10.1 Market Position & Ranking

    // 10.1.1 Current Market Position (select)
    private String currentMarketPosition;

    // 10.1.2 Estimated Market Share (%)
    private Double estimatedMarketSharePercent;

    // 10.1.3 Market Rank (text)
    private String marketRank;

    // 10.1.4 Market Dynamics (multi-select)
    private List<String> marketDynamics;

    // 10.2 Direct Competitor Analysis – list of competitors
    private List<CompetitorEntry> directCompetitors;

    // 10.3 Our Competitive Position

    // 10.3.1 Competitive Strengths (multi-select)
    private List<String> competitiveStrengths;

    // 10.3.2 Competitive Weaknesses (multi-select)
    private List<String> competitiveWeaknesses;

    // Inner class for 10.2 Competitor entries
    public static class CompetitorEntry {
        private String competitorName;
        private String competitorWebsite;
        private String marketPosition;
        private String estimatedRevenue;
        private String keyStrengths;
        private String keyWeaknesses;
        private String notes;

        public CompetitorEntry() {}

        public String getCompetitorName() { return competitorName; }
        public void setCompetitorName(String competitorName) { this.competitorName = competitorName; }

        public String getCompetitorWebsite() { return competitorWebsite; }
        public void setCompetitorWebsite(String competitorWebsite) { this.competitorWebsite = competitorWebsite; }

        public String getMarketPosition() { return marketPosition; }
        public void setMarketPosition(String marketPosition) { this.marketPosition = marketPosition; }

        public String getEstimatedRevenue() { return estimatedRevenue; }
        public void setEstimatedRevenue(String estimatedRevenue) { this.estimatedRevenue = estimatedRevenue; }

        public String getKeyStrengths() { return keyStrengths; }
        public void setKeyStrengths(String keyStrengths) { this.keyStrengths = keyStrengths; }

        public String getKeyWeaknesses() { return keyWeaknesses; }
        public void setKeyWeaknesses(String keyWeaknesses) { this.keyWeaknesses = keyWeaknesses; }

        public String getNotes() { return notes; }
        public void setNotes(String notes) { this.notes = notes; }
    }

        // 10.4 Key Competitive Advantages – list of advantages
    private List<CompetitiveAdvantageEntry> keyCompetitiveAdvantages;

    // Inner class for 10.4 Competitive Advantage entries
    public static class CompetitiveAdvantageEntry {
        private String advantageCategory;
        private String description;
        private String strengthLevel;

        public CompetitiveAdvantageEntry() {}

        public String getAdvantageCategory() { return advantageCategory; }
        public void setAdvantageCategory(String advantageCategory) { this.advantageCategory = advantageCategory; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public String getStrengthLevel() { return strengthLevel; }
        public void setStrengthLevel(String strengthLevel) { this.strengthLevel = strengthLevel; }
    }
    // 10.5 Barriers to Entry – list of barriers with severity levels
    private List<BarrierToEntryEntry> barriersToEntry;

    // 10.6 Competitive Threats & Risks (multi-select)
    private List<String> competitiveThreatsAndRisks;

    // 10.7 SWOT Analysis (Detailed)
    private List<String> swotStrengths;
    private List<String> swotWeaknesses;
    private List<String> swotOpportunities;
    private List<String> swotThreats;

    // Inner class for 10.5 Barriers to Entry entries
    public static class BarrierToEntryEntry {
        private String barrierName;
        private String severityLevel; // HIGH, MEDIUM, LOW

        public BarrierToEntryEntry() {}

        public String getBarrierName() { return barrierName; }
        public void setBarrierName(String barrierName) { this.barrierName = barrierName; }

        public String getSeverityLevel() { return severityLevel; }
        public void setSeverityLevel(String severityLevel) { this.severityLevel = severityLevel; }
    }

    // Competitive Intelligence Summary (computed or stored metrics)
    private Integer competitorsTracked;
    private Integer keyAdvantages;
    private Integer strengthAreas;
    private Integer swotPoints;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Integer getCompetitorsTracked() { return competitorsTracked; }
    public void setCompetitorsTracked(Integer competitorsTracked) { this.competitorsTracked = competitorsTracked; }
    public Integer getKeyAdvantages() { return keyAdvantages; }
    public void setKeyAdvantages(Integer keyAdvantages) { this.keyAdvantages = keyAdvantages; }
    public Integer getStrengthAreas() { return strengthAreas; }
    public void setStrengthAreas(Integer strengthAreas) { this.strengthAreas = strengthAreas; }
    public Integer getSwotPoints() { return swotPoints; }
    public void setSwotPoints(Integer swotPoints) { this.swotPoints = swotPoints; } 

    
    public List<CompetitorEntry> getDirectCompetitors() { return directCompetitors; }
    public void setDirectCompetitors(List<CompetitorEntry> directCompetitors) { this.directCompetitors = directCompetitors; }
    public List<CompetitiveAdvantageEntry> getKeyCompetitiveAdvantages() { return keyCompetitiveAdvantages; }
    public void setKeyCompetitiveAdvantages(List<CompetitiveAdvantageEntry> keyCompetitiveAdvantages) { this.keyCompetitiveAdvantages = keyCompetitiveAdvantages; }
    public List<BarrierToEntryEntry> getBarriersToEntry() { return barriersToEntry; }
    public void setBarriersToEntry(List<BarrierToEntryEntry> barriersToEntry) { this.barriersToEntry = barriersToEntry; }
    public List<String> getCompetitiveThreatsAndRisks() { return competitiveThreatsAndRisks; }
    public void setCompetitiveThreatsAndRisks(List<String> competitiveThreatsAndRisks) { this.competitiveThreatsAndRisks = competitiveThreatsAndRisks; }
    public List<String> getSwotStrengths() { return swotStrengths; }
    public void setSwotStrengths(List<String> swotStrengths) { this.swotStrengths = swotStrengths; }    
    public List<String> getSwotWeaknesses() { return swotWeaknesses; }
    public void setSwotWeaknesses(List<String> swotWeaknesses) { this.swotWeaknesses = swotWeaknesses; }
    public List<String> getSwotOpportunities() { return swotOpportunities; }
    public void setSwotOpportunities(List<String> swotOpportunities) { this.swotOpportunities = swotOpportunities; }
    public List<String> getSwotThreats() { return swotThreats; }
    public void setSwotThreats(List<String> swotThreats) { this.swotThreats = swotThreats; }
    public String getCurrentMarketPosition() { return currentMarketPosition; }
    public void setCurrentMarketPosition(String currentMarketPosition) { this.currentMarketPosition = currentMarketPosition; }
    public Double getEstimatedMarketSharePercent() { return estimatedMarketSharePercent; }
    public void setEstimatedMarketSharePercent(Double estimatedMarketSharePercent) { this.estimatedMarketSharePercent = estimatedMarketSharePercent; }
    public String getMarketRank() { return marketRank; }
    public void setMarketRank(String marketRank) { this.marketRank = marketRank; }
    public List<String> getMarketDynamics() { return marketDynamics; }
    public void setMarketDynamics(List<String> marketDynamics) { this.marketDynamics = marketDynamics; }
    
}
