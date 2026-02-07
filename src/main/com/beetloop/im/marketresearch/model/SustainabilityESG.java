package com.beetloop.im.marketresearch.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.List;

@Document
public class SustainabilityESG {

    @Id
    @Field(targetType = FieldType.STRING)
    private String id;

    // 12.1 Environmental Initiatives (multi-select)
    private List<String> environmentalInitiatives;

    // 12.2 Environmental Certifications & Badges – by category

    // Overall ESG (B Corporation Certified)
    private List<String> overallEsgCertifications;

    // Climate (Carbon Neutral Certified, Climate Neutral Certified, Carbon Trust Standard)
    private List<String> climateCertifications;

    // Waste (Plastic Neutral Certified, Zero Waste Certified)
    private List<String> wasteCertifications;

    // Circular Economy (Cradle to Cradle Certified)
    private List<String> circularEconomyCertifications;

    // Forestry (FSC - Forest Stewardship Council)
    private List<String> forestryCertifications;

    // Agriculture (Rainforest Alliance Certified, USDA Organic, EU Organic)
    private List<String> agricultureCertifications;

    // Social (Fair Trade Certified)
    private List<String> socialCertifications;

    // Buildings (LEED Certified Building)
    private List<String> buildingsCertifications;

    // Energy (Energy Star Certified)
    private List<String> energyCertifications;

    // Philanthropy (1% for the Planet)
    private List<String> philanthropyCertifications;

    // Ocean (Ocean Bound Plastic)
    private List<String> oceanCertifications;
    

    // 12.3 Carbon Footprint & Emissions Data – list of yearly entries
    private List<CarbonEmissionsEntry> carbonEmissionsData;

    // Carbon Footprint Summary
    private Integer yearsOfEmissionsData;

    // 12.4 Sustainability Goals & Targets – list of goals
    private List<SustainabilityGoalEntry> sustainabilityGoals;

    // Goals Progress Summary
    private Integer totalGoals;
    private Integer goalsAchieved;
    private Integer goalsOnTrack;
    private Integer goalsNeedAttention;

    // Inner class for 12.3 Carbon Emissions entries
    public static class CarbonEmissionsEntry {
        private Integer year;
        private Double scope1Direct;
        private Double scope2Indirect;
        private Double scope3ValueChain;
        private Double totalEmissions;
        private String reductionTarget;

        public CarbonEmissionsEntry() {}

        public Integer getYear() { return year; }
        public void setYear(Integer year) { this.year = year; }

        public Double getScope1Direct() { return scope1Direct; }
        public void setScope1Direct(Double scope1Direct) { this.scope1Direct = scope1Direct; }

        public Double getScope2Indirect() { return scope2Indirect; }
        public void setScope2Indirect(Double scope2Indirect) { this.scope2Indirect = scope2Indirect; }

        public Double getScope3ValueChain() { return scope3ValueChain; }
        public void setScope3ValueChain(Double scope3ValueChain) { this.scope3ValueChain = scope3ValueChain; }

        public Double getTotalEmissions() { return totalEmissions; }
        public void setTotalEmissions(Double totalEmissions) { this.totalEmissions = totalEmissions; }

        public String getReductionTarget() { return reductionTarget; }
        public void setReductionTarget(String reductionTarget) { this.reductionTarget = reductionTarget; }
    }

    // Inner class for 12.4 Sustainability Goal entries
    public static class SustainabilityGoalEntry {
        private String goalCategory;
        private String specificGoal;
        private String targetValue;
        private String targetDate;
        private String currentProgress;
        private String status;

        public SustainabilityGoalEntry() {}

        public String getGoalCategory() { return goalCategory; }
        public void setGoalCategory(String goalCategory) { this.goalCategory = goalCategory; }

        public String getSpecificGoal() { return specificGoal; }
        public void setSpecificGoal(String specificGoal) { this.specificGoal = specificGoal; }

        public String getTargetValue() { return targetValue; }
        public void setTargetValue(String targetValue) { this.targetValue = targetValue; }

        public String getTargetDate() { return targetDate; }
        public void setTargetDate(String targetDate) { this.targetDate = targetDate; }

        public String getCurrentProgress() { return currentProgress; }
        public void setCurrentProgress(String currentProgress) { this.currentProgress = currentProgress; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }
    }

        // 12.5 Social Responsibility & Impact Programs (multi-select)
    private List<String> socialResponsibilityPrograms;

    // 12.5.1 Specific Social Impact Programs – list of programs
    private List<SocialImpactProgramEntry> socialImpactPrograms;

    // Inner class for 12.5.1 Social Impact Program entries
    public static class SocialImpactProgramEntry {
        private String programName;
        private String programType;
        private String beneficiaries;
        private String investment;
        private String impactMetrics;
        private String startDate;

        public SocialImpactProgramEntry() {}

        public String getProgramName() { return programName; }
        public void setProgramName(String programName) { this.programName = programName; }

        public String getProgramType() { return programType; }
        public void setProgramType(String programType) { this.programType = programType; }

        public String getBeneficiaries() { return beneficiaries; }
        public void setBeneficiaries(String beneficiaries) { this.beneficiaries = beneficiaries; }

        public String getInvestment() { return investment; }
        public void setInvestment(String investment) { this.investment = investment; }

        public String getImpactMetrics() { return impactMetrics; }
        public void setImpactMetrics(String impactMetrics) { this.impactMetrics = impactMetrics; }

        public String getStartDate() { return startDate; }
        public void setStartDate(String startDate) { this.startDate = startDate; }
    }

}
