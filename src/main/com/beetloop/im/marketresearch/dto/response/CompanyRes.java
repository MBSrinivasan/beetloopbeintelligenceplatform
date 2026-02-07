package com.beetloop.im.marketresearch.dto.response;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.Date;
import java.util.List;

/**
 * COMPANY ENTITY - MongoDB Document Model
 * 
 * Main entity representing a Company in the Market Intelligence system.
 * Maps to the "companies" collection in MongoDB.
 * 
 * This entity supports the 13-step comprehensive company intelligence form:
 * Step 1: Basic Information
 * Step 2: Industry & Classification
 * Step 3: Market Presence
 * Step 4: Product Portfolio Overview
 * Step 5: Strategic Positioning
 * Step 6: Research & Development
 * Step 7: Marketing Strategy (7Ps)
 * Step 8: Regulatory Compliance
 * Step 9: Financial Performance
 * Step 10: Competitive Intelligence
 * Step 11: Supply Chain & Manufacturing
 * Step 12: Sustainability & ESG
 * Step 13: Data Quality & Tracking
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "market_intelligence_companies")
public class CompanyRes {
    
    @Id
    private String id;
    
    // ========== STEP 1: BASIC INFORMATION ==========
    @Field("company_name")
    private String companyName;
    
    @Field("logo_url")
    private String logoUrl;  // S3/Cloud storage URL after upload
    
    @Field("headquarters")
    private String headquarters;
    
    @Field("country")
    private String country;
    
    @Field("state")
    private String state;
    
    @Field("city")
    private String city;
    
    @Field("website")
    private String website;
    
    @Field("founded_year")
    private String foundedYear;
    
    @Field("email")
    private String email;
    
    @Field("phone")
    private String phone;
    
    @Field("linkedin")
    private String linkedIn;
    
    // ========== STEP 2: INDUSTRY & CLASSIFICATION ==========
    @Field("industry_verticals")
    private List<String> industryVerticals;
    
    @Field("category_mappings")
    private List<CategoryMapping> categoryMappings;
    
    @Field("primary_business_role")
    private String primaryBusinessRole;
    
    @Field("product_types")
    private List<String> productTypes;
    
    @Field("manufacturing_models")
    private List<String> manufacturingModels;
    
    @Field("brand_ownership")
    private String brandOwnership;
    
    @Field("supply_roles")
    private List<String> supplyRoles;
    
    @Field("source_control")
    private String sourceControl;
    
    @Field("packaging_types")
    private List<String> packagingTypes;
    
    @Field("packaging_role")
    private String packagingRole;
    
    @Field("machinery_role")
    private String machineryRole;
    
    @Field("capability_tags")
    private List<String> capabilityTags;
    
    @Field("company_size")
    private String companySize;
    
    @Field("employee_count")
    private String employeeCount;
    
    // ========== STEP 3: MARKET PRESENCE ==========
    @Field("countries_covered")
    private List<String> countriesCovered;
    
    @Field("regional_presence")
    private List<String> regionalPresence;
    
    @Field("market_depth")
    private String marketDepth;
    
    @Field("expansion_plans")
    private String expansionPlans;
    
    @Field("international_strategy")
    private String internationalStrategy;
    
    // ========== STEP 4: PRODUCT PORTFOLIO OVERVIEW ==========
    @Field("total_products")
    private String totalProducts;
    
    @Field("category_diversity")
    private String categoryDiversity;
    
    @Field("format_diversity")
    private List<String> formatDiversity;
    
    @Field("sku_count")
    private String skuCount;
    
    @Field("brand_portfolio")
    private String brandPortfolio;
    
    // ========== STEP 5: STRATEGIC POSITIONING ==========
    @Field("price_tier")
    private String priceTier;
    
    @Field("health_focus_areas")
    private List<String> healthFocusAreas;
    
    @Field("innovation_frequency")
    private String innovationFrequency;
    
    @Field("brand_positioning")
    private String brandPositioning;
    
    @Field("target_demographic")
    private String targetDemographic;
    
    @Field("unique_selling_proposition")
    private String uniqueSellingProposition;
    
    // ========== STEP 6: RESEARCH & DEVELOPMENT ==========
    @Field("clinical_trials")
    private String clinicalTrials;
    
    @Field("rd_investment_percent")
    private String rdInvestmentPercent;
    
    @Field("innovation_pipeline")
    private String innovationPipeline;
    
    @Field("patents_count")
    private String patentsCount;
    
    @Field("rd_facilities")
    private String rdFacilities;
    
    @Field("research_partnerships")
    private String researchPartnerships;
    
    // ========== STEP 7: MARKETING STRATEGY (7Ps) ==========
    @Field("differentiation_factors")
    private List<String> differentiationFactors;
    
    @Field("quality_standards")
    private String qualityStandards;
    
    @Field("pricing_strategy")
    private String pricingStrategy;
    
    @Field("price_range")
    private String priceRange;
    
    @Field("discount_policies")
    private String discountPolicies;
    
    @Field("distribution_channels")
    private List<String> distributionChannels;
    
    @Field("retail_partnerships")
    private String retailPartnerships;
    
    @Field("marketing_channels")
    private List<String> marketingChannels;
    
    @Field("social_media_platforms")
    private List<String> socialMediaPlatforms;
    
    @Field("campaign_strategy")
    private String campaignStrategy;
    
    @Field("influencer_partnerships")
    private String influencerPartnerships;
    
    @Field("customer_service_approach")
    private String customerServiceApproach;
    
    @Field("employee_training")
    private String employeeTraining;
    
    @Field("purchase_process")
    private String purchaseProcess;
    
    @Field("fulfillment_process")
    private String fulfillmentProcess;
    
    @Field("packaging_strategy")
    private String packagingStrategy;
    
    @Field("store_presence")
    private String storePresence;
    
    // ========== STEP 8: REGULATORY COMPLIANCE ==========
    @Field("licenses")
    private List<String> licenses;
    
    @Field("certifications")
    private List<String> certifications;
    
    @Field("regulatory_bodies")
    private List<String> regulatoryBodies;
    
    @Field("compliance_status")
    private String complianceStatus;
    
    @Field("registration_numbers")
    private String registrationNumbers;
    
    @Field("legal_entity_name")
    private String legalEntityName;
    
    @Field("legal_entity_type")
    private String legalEntityType;
    
    @Field("tax_id")
    private String taxId;
    
    // ========== STEP 9: FINANCIAL PERFORMANCE ==========
    @Field("company_type")
    private String companyType;
    
    @Field("stock_ticker")
    private String stockTicker;
    
    @Field("stock_exchange")
    private String stockExchange;
    
    @Field("parent_company")
    private String parentCompany;
    
    @Field("revenue_history")
    private List<RevenueHistory> revenueHistory;
    
    @Field("growth_stage")
    private String growthStage;
    
    @Field("revenue_sources")
    private List<String> revenueSources;
    
    @Field("profitability_status")
    private String profitabilityStatus;
    
    @Field("profit_margin")
    private String profitMargin;
    
    @Field("ebitda")
    private String ebitda;
    
    @Field("funding_rounds")
    private List<FundingRound> fundingRounds;
    
    @Field("market_cap")
    private String marketCap;
    
    @Field("valuation_date")
    private String valuationDate;
    
    @Field("key_investors")
    private String keyInvestors;
    
    @Field("financial_notes")
    private String financialNotes;
    
    // ========== STEP 10: COMPETITIVE INTELLIGENCE ==========
    @Field("market_position")
    private String marketPosition;
    
    @Field("market_share")
    private String marketShare;
    
    @Field("market_rank")
    private String marketRank;
    
    @Field("market_dynamics")
    private List<String> marketDynamics;
    
    @Field("competitors")
    private List<Competitor> competitors;
    
    @Field("competitive_strengths")
    private List<String> competitiveStrengths;
    
    @Field("competitive_weaknesses")
    private List<String> competitiveWeaknesses;
    
    @Field("competitive_advantages")
    private List<CompetitiveAdvantage> competitiveAdvantages;
    
    @Field("barrier_to_entry")
    private List<String> barrierToEntry;
    
    @Field("competitive_threats")
    private List<String> competitiveThreats;
    
    @Field("swot_strengths")
    private List<String> swotStrengths;
    
    @Field("swot_weaknesses")
    private List<String> swotWeaknesses;
    
    @Field("swot_opportunities")
    private List<String> swotOpportunities;
    
    @Field("swot_threats")
    private List<String> swotThreats;
    
    // ========== STEP 11: SUPPLY CHAIN & MANUFACTURING ==========
    @Field("manufacturing_facilities")
    private List<ManufacturingFacility> manufacturingFacilities;
    
    @Field("manufacturing_capabilities")
    private List<String> manufacturingCapabilities;
    
    @Field("quality_certifications")
    private List<String> qualityCertifications;
    
    @Field("suppliers")
    private List<Supplier> suppliers;
    
    @Field("distribution_centers")
    private List<DistributionCenter> distributionCenters;
    
    @Field("supply_chain_technologies")
    private List<String> supplyChainTechnologies;
    
    @Field("sourcing_strategies")
    private List<String> sourcingStrategies;
    
    @Field("distribution_models")
    private List<String> distributionModels;
    
    @Field("lead_times_logistics")
    private String leadTimesLogistics;
    
    @Field("supply_chain_risks")
    private String supplyChainRisks;
    
    @Field("strategic_partnerships")
    private String strategicPartnerships;
    
    // ========== STEP 12: SUSTAINABILITY & ESG ==========
    @Field("environmental_initiatives")
    private List<String> environmentalInitiatives;
    
    @Field("environmental_certifications")
    private List<String> environmentalCertifications;
    
    @Field("carbon_metrics")
    private List<CarbonMetric> carbonMetrics;
    
    @Field("sustainability_goals")
    private List<SustainabilityGoal> sustainabilityGoals;
    
    @Field("social_responsibility_areas")
    private List<String> socialResponsibilityAreas;
    
    @Field("social_programs")
    private List<SocialProgram> socialPrograms;
    
    @Field("governance_frameworks")
    private List<String> governanceFrameworks;
    
    @Field("sustainable_packaging")
    private List<String> sustainablePackaging;
    
    @Field("circular_economy_practices")
    private List<String> circularEconomyPractices;
    
    @Field("esg_strategy_vision")
    private String esgStrategyVision;
    
    @Field("stakeholder_engagement")
    private String stakeholderEngagement;
    
    @Field("esg_awards")
    private String esgAwards;
    
    // ========== STEP 13: DATA QUALITY & TRACKING ==========
    @Field("data_readiness_status")
    private String dataReadinessStatus;  // draft, qc-pending, qc-in-review, approved, rejected
    
    @Field("completion_percentage")
    private Integer completionPercentage;
    
    @Field("last_updated")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date lastUpdated;
    
    @Field("data_sources")
    private String dataSources;
    
    @Field("data_verified_by")
    private String dataVerifiedBy;
    
    // ========== WORKFLOW METADATA ==========
    @Field("data_collection_method")
    private String dataCollectionMethod;  // manual, document-upload, ai-extraction
    
    @Field("uploaded_documents")
    private UploadedDocumentsMeta uploadedDocuments;
    
    @Field("ai_extraction_confidence")
    private Double aiExtractionConfidence;
    
    @Field("created_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Date createdAt;
    
    @Field("created_by")
    private String createdBy;
    
    @Field("qc_submitted_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Date qcSubmittedAt;
    
    @Field("qc_reviewed_by")
    private String qcReviewedBy;
    
    @Field("qc_reviewed_at")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private Date qcReviewedAt;
    

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CategoryMapping {
        @Field("vertical_id")
        private String verticalId;
        
        @Field("category_ids")
        private List<String> categoryIds;
        
        @Field("subcategory_ids")
        private List<String> subcategoryIds;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RevenueHistory {
        @Field("year")
        private String year;
        @Field("revenue")
        private String revenue;
        @Field("currency")
        private String currency;
        @Field("growth_percent")
        private String growthPercent;
        @Field("data_source")
        private String dataSource;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FundingRound {
        @Field("date")
        private String date;
        @Field("round_type")
        private String roundType;
        @Field("amount")
        private String amount;
        @Field("lead_investors")
        private String leadInvestors;
        @Field("valuation")
        private String valuation;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Competitor {
        @Field("name")
        private String name;
        @Field("website")
        private String website;
        @Field("market_position")
        private String marketPosition;
        @Field("estimated_revenue")
        private String estimatedRevenue;
        @Field("strengths")
        private String strengths;
        @Field("weaknesses")
        private String weaknesses;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CompetitiveAdvantage {
        @Field("category")
        private String category;
        @Field("description")
        private String description;
        @Field("strength_level")
        private String strengthLevel;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ManufacturingFacility {
        @Field("name")
        private String name;
        @Field("type")
        private String type;
        @Field("address")
        private String address;
        @Field("city")
        private String city;
        @Field("state")
        private String state;
        @Field("country")
        private String country;
        @Field("pincode")
        private String pincode;
        @Field("capacity")
        private String capacity;
        @Field("employee_count")
        private Integer employeeCount;
        @Field("certifications")
        private String certifications;
        @Field("verified")
        private Boolean verified;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Supplier {
        @Field("name")
        private String name;
        @Field("type")
        private String type;
        @Field("materials")
        private String materials;
        @Field("country")
        private String country;
        @Field("relationship")
        private String relationship;
        @Field("tier")
        private String tier;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DistributionCenter {
        @Field("name")
        private String name;
        @Field("address")
        private String address;
        @Field("city")
        private String city;
        @Field("state")
        private String state;
        @Field("country")
        private String country;
        @Field("pincode")
        private String pincode;
        @Field("size")
        private String size;
        @Field("coverage_area")
        private String coverageArea;
        @Field("verified")
        private Boolean verified;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CarbonMetric {
        @Field("year")
        private Integer year;
        @Field("scope1")
        private Double scope1;
        @Field("scope2")
        private Double scope2;
        @Field("scope3")
        private Double scope3;
        @Field("total")
        private Double total;
        @Field("reduction_target")
        private String reductionTarget;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SustainabilityGoal {
        @Field("category")
        private String category;
        @Field("goal")
        private String goal;
        @Field("target_value")
        private String targetValue;
        @Field("target_date")
        private String targetDate;
        @Field("progress")
        private String progress;
        @Field("status")
        private String status;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SocialProgram {
        @Field("name")
        private String name;
        @Field("type")
        private String type;
        @Field("beneficiaries")
        private String beneficiaries;
        @Field("investment")
        private String investment;
        @Field("impact")
        private String impact;
        @Field("start_date")
        private String startDate;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UploadedDocumentsMeta {
        @Field("document_urls")
        private List<String> documentUrls;
        @Field("document_types")
        private List<String> documentTypes;
        @Field("upload_date")
        private Date uploadDate;
    }

    @Field("qc_feedback")
    private String qcFeedback;
}
