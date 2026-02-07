package com.beetloop.im.marketresearch.model;

import com.beetloop.im.marketresearch.dto.response.DropdownDto;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.List;

@Document
public class FinancialPerformance {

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


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCompanyType() { return companyType; }
    public void setCompanyType(String companyType) { this.companyType = companyType; }
    public List<RevenueHistoryEntry> getRevenueHistory() { return revenueHistory; }
    public void setRevenueHistory(List<RevenueHistoryEntry> revenueHistory) { this.revenueHistory = revenueHistory; }
    public String getCompanySizeByRevenue() { return companySizeByRevenue; }
    public void setCompanySizeByRevenue(String companySizeByRevenue) { this.companySizeByRevenue = companySizeByRevenue; }
    public String getGrowthStage() { return growthStage; }
    public void setGrowthStage(String growthStage) { this.growthStage = growthStage; }
    public List<String> getRevenueSources() { return revenueSources; }
    public void setRevenueSources(List<String> revenueSources) { this.revenueSources = revenueSources; }
    public String getCurrentProfitability() { return currentProfitability; }
    public void setCurrentProfitability(String currentProfitability) { this.currentProfitability = currentProfitability; }
    public Double getProfitMarginPercent() { return profitMarginPercent; }
    public void setProfitMarginPercent(Double profitMarginPercent) { this.profitMarginPercent = profitMarginPercent; }
    public String getEbitda() { return ebitda; }
    public void setEbitda(String ebitda) { this.ebitda = ebitda; }
    public List<FundingRoundEntry> getFundingHistory() { return fundingHistory; }
    public void setFundingHistory(List<FundingRoundEntry> fundingHistory) { this.fundingHistory = fundingHistory; }
    public String getTotalFundingRaised() { return totalFundingRaised; }
    public void setTotalFundingRaised(String totalFundingRaised) { this.totalFundingRaised = totalFundingRaised; }
    public String getCurrentValuation() { return currentValuation; }
    public void setCurrentValuation(String currentValuation) { this.currentValuation = currentValuation; }
    public String getValuationCurrency() { return valuationCurrency; }
    public void setValuationCurrency(String valuationCurrency) { this.valuationCurrency = valuationCurrency; }
    public String getKeyInvestorsShareholders() { return keyInvestorsShareholders; }
    public void setKeyInvestorsShareholders(String keyInvestorsShareholders) { this.keyInvestorsShareholders = keyInvestorsShareholders; }
    public String getAdditionalFinancialNotes() { return additionalFinancialNotes; }
    public void setAdditionalFinancialNotes(String additionalFinancialNotes) { this.additionalFinancialNotes = additionalFinancialNotes; }
}
