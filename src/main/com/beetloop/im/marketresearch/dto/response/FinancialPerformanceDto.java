package com.beetloop.im.marketresearch.dto.response;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.List;

@Document
public class FinancialPerformanceDto {

    @Id
    @Field(targetType = FieldType.STRING)
    private String id;

    
// 9.1 Company Status & Type

// 9.1.1 Company Type (select)
private String companyType;

// 9.2 Revenue History (Multi-Year Tracking) – list of yearly entries
private List<RevenueHistoryEntry> revenueHistory;

// 9.3 Company Size & Growth Stage

// 9.3.1 Company Size (by Revenue) – select
private String companySizeByRevenue;

// 9.3.2 Growth Stage – select
private String growthStage;

// 9.4 Revenue Sources / Business Model (multi-select)
private List<String> revenueSources;

// Inner class for 9.2 Revenue History entries
public static class RevenueHistoryEntry {
    private Integer fiscalYear;
    private Double revenue;
    private String currency;
    private Double yoyGrowthPercent;
    private String dataSource;

    public RevenueHistoryEntry() {}

    public Integer getFiscalYear() { return fiscalYear; }
    public void setFiscalYear(Integer fiscalYear) { this.fiscalYear = fiscalYear; }

    public Double getRevenue() { return revenue; }
    public void setRevenue(Double revenue) { this.revenue = revenue; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public Double getYoyGrowthPercent() { return yoyGrowthPercent; }
    public void setYoyGrowthPercent(Double yoyGrowthPercent) { this.yoyGrowthPercent = yoyGrowthPercent; }

    public String getDataSource() { return dataSource; }
    public void setDataSource(String dataSource) { this.dataSource = dataSource; }
    }

    // 9.5 Profitability Status

    // 9.5.1 Current Profitability (select)
    private String currentProfitability;

    // 9.5.2 Profit Margin (if disclosed) – percentage
    private Double profitMarginPercent;

    // 9.5.3 EBITDA (if disclosed) – text
    private String ebitda;

    // 9.6 Funding History (for Private Companies) – list of rounds
    private List<FundingRoundEntry> fundingHistory;

    // Total Funding Raised (computed or stored)
    private String totalFundingRaised;

    // 9.7 Market Valuation

    // 9.7.1 Current Valuation / Market Cap
    private String currentValuation;
    private String valuationCurrency;

    // 9.7.2 Key Investors / Shareholders (text)
    private String keyInvestorsShareholders;

    // 9.8 Additional Financial Notes (text)
    private String additionalFinancialNotes;

    // Inner class for 9.6 Funding History entries
    public static class FundingRoundEntry {
        private String date;
        private String roundType;
        private String amountRaised;
        private String leadInvestors;
        private String valuation;

        public FundingRoundEntry() {}

        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }

        public String getRoundType() { return roundType; }
        public void setRoundType(String roundType) { this.roundType = roundType; }

        public String getAmountRaised() { return amountRaised; }
        public void setAmountRaised(String amountRaised) { this.amountRaised = amountRaised; }

        public String getLeadInvestors() { return leadInvestors; }
        public void setLeadInvestors(String leadInvestors) { this.leadInvestors = leadInvestors; }

        public String getValuation() { return valuation; }
        public void setValuation(String valuation) { this.valuation = valuation; }
}


    public FinancialPerformanceDto() {}
    public FinancialPerformanceDto(String id, String companyType, List<RevenueHistoryEntry> revenueHistory, String companySizeByRevenue, String growthStage, List<String> revenueSources, String currentProfitability, Double profitMarginPercent, String ebitda, List<FundingRoundEntry> fundingHistory, String totalFundingRaised, String currentValuation, String valuationCurrency, String keyInvestorsShareholders, String additionalFinancialNotes) {
        this.id = id;
        this.companyType = companyType;
        this.revenueHistory = revenueHistory;
        this.companySizeByRevenue = companySizeByRevenue;
        this.growthStage = growthStage;
        this.revenueSources = revenueSources;
        this.currentProfitability = currentProfitability;
        this.profitMarginPercent = profitMarginPercent;
        this.ebitda = ebitda;
        this.fundingHistory = fundingHistory;
        this.totalFundingRaised = totalFundingRaised;
        this.currentValuation = currentValuation;
        this.valuationCurrency = valuationCurrency;
        this.keyInvestorsShareholders = keyInvestorsShareholders;
        this.additionalFinancialNotes = additionalFinancialNotes;
    }
}
