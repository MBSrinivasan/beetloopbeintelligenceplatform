package com.beetloop.im.marketresearch.dto.response;

import java.util.List;

public class MarketingStrategyDto {
    
        // 7.0 Identifier
        private String id;

        // 7.1 Product Strategy

        // 7.1.1 Product Differentiation Factors (multi‑select)
        private List<String> productDifferentiationFactors;

        // 7.1.2 Quality Claims & Standards (text)
        private String qualityClaimsAndStandards;

        // 7.2 Price Strategy

        // 7.2.1 Pricing Strategy (select)
        private String pricingStrategy;

        // 7.2.2 Typical Price Range (free‑text, e.g. "$19.99–$29.99 per unit")
        private String typicalPriceRange;

        // 7.2.3 Promotional / Discount Strategies (text)
        private String promotionalDiscountStrategies;

        // 7.3 Place (Distribution Channels)

        // 7.3.1 Where Products Are Sold – by channel group
        // Direct-to-Consumer (e.g., Own E‑commerce Website, Subscription Box Services)
        private List<String> directToConsumerChannels;

        // Online Marketplaces (e.g., Amazon, Walmart.com, Vitacost, eBay, iHerb, Thrive Market)
        private List<String> onlineMarketplaceChannels;

        // Physical Retail (e.g., Supermarkets, Pharmacies, Whole Foods, Costco, Walmart, Target)
        private List<String> physicalRetailChannels;

        // Specialty / Other (e.g., Gyms, Clinics, etc.)
        private List<String> specialtyRetailChannels;

        // Specialty / Other (e.g., Gyms, Clinics, etc.)
        private List<String> B2BChannels;

        // Wholesale Distributors
        private List<String> wholesaleDistributionChannels;

        // 7.3.2 Major Retail Partners (free‑text)
        private String majorRetailPartners;

        // 7.4 Promotion (Marketing & Advertising)

        // 7.4.1 Digital Marketing Channels (multi-select)
        private List<String> digitalMarketingChannels;

        // 7.4.2 Traditional Marketing Channels (multi-select)
        private List<String> traditionalMarketingChannels;

        // 7.4.3 Event-Based Marketing Channels (multi-select)
        private List<String> eventMarketingChannels;

        // 7.4.4 Experiential (multi-select, e.g. Sampling Programs)
        private List<String> experientialMarketingChannels;

        // 7.4.5 Retail (multi-select, e.g. In-Store Promotions)
        private List<String> retailMarketingChannels;

        // 7.4.6 PR (multi-select, e.g. PR / Media Relations)
        private List<String> prMarketingChannels;

        // 7.4.2 Active Social Media Platforms (multi-select)
        private List<String> activeSocialMediaPlatforms;

        // 7.4.3 Key Campaigns & Messaging Themes (text)
        private String keyCampaignsAndMessagingThemes;

        // 7.4.4 Influencer / Brand Ambassador Programs (text)
        private String influencerBrandAmbassadorPrograms;

        // 7.5 People (Customer Experience)

        // 7.5.1 Customer Support Channels
        private String customerSupportChannels;

        // 7.5.2 Expert Team / Credentials
        private String expertTeamCredentials;

        // 7.6 Process (Purchase Experience)

        // 7.6.1 Online Purchase Features
        private String onlinePurchaseFeatures;

        // 7.6.2 Shipping & Return Policies
        private String shippingReturnPolicies;

        // 7.7 Physical Evidence (Brand Touchpoints)

        // 7.7.1 Packaging & Sustainability
        private String packagingSustainability;

        // 7.7.2 Physical Retail Presence
        private String physicalRetailPresence;

        public MarketingStrategyDto() {}
        public MarketingStrategyDto(String id, List<String> productDifferentiationFactors, String qualityClaimsAndStandards, String pricingStrategy, String typicalPriceRange, String promotionalDiscountStrategies, List<String> directToConsumerChannels, List<String> onlineMarketplaceChannels, List<String> physicalRetailChannels, List<String> specialtyRetailChannels, List<String> B2BChannels, List<String> wholesaleDistributionChannels, String majorRetailPartners, List<String> digitalMarketingChannels, List<String> traditionalMarketingChannels, List<String> eventMarketingChannels, List<String> experientialMarketingChannels, List<String> retailMarketingChannels, List<String> prMarketingChannels, List<String> activeSocialMediaPlatforms, String keyCampaignsAndMessagingThemes, String influencerBrandAmbassadorPrograms, String customerSupportChannels, String expertTeamCredentials, String onlinePurchaseFeatures, String shippingReturnPolicies, String packagingSustainability, String physicalRetailPresence) {
            this.id = id;
            this.productDifferentiationFactors = productDifferentiationFactors;
            this.qualityClaimsAndStandards = qualityClaimsAndStandards;
            this.pricingStrategy = pricingStrategy;
            this.typicalPriceRange = typicalPriceRange;
            this.promotionalDiscountStrategies = promotionalDiscountStrategies;
            this.directToConsumerChannels = directToConsumerChannels;
            this.onlineMarketplaceChannels = onlineMarketplaceChannels;
            this.physicalRetailChannels = physicalRetailChannels;
            this.specialtyRetailChannels = specialtyRetailChannels;
            this.B2BChannels = B2BChannels;
            this.wholesaleDistributionChannels = wholesaleDistributionChannels;
            this.majorRetailPartners = majorRetailPartners;
            this.digitalMarketingChannels = digitalMarketingChannels;
            this.traditionalMarketingChannels = traditionalMarketingChannels;
            this.eventMarketingChannels = eventMarketingChannels;
            this.experientialMarketingChannels = experientialMarketingChannels;
            this.retailMarketingChannels = retailMarketingChannels;
            this.prMarketingChannels = prMarketingChannels;
            this.activeSocialMediaPlatforms = activeSocialMediaPlatforms;
            this.keyCampaignsAndMessagingThemes = keyCampaignsAndMessagingThemes;
            this.influencerBrandAmbassadorPrograms = influencerBrandAmbassadorPrograms;
            this.customerSupportChannels = customerSupportChannels;
            this.expertTeamCredentials = expertTeamCredentials;
            this.onlinePurchaseFeatures = onlinePurchaseFeatures;
            this.shippingReturnPolicies = shippingReturnPolicies;
            this.packagingSustainability = packagingSustainability;
            this.physicalRetailPresence = physicalRetailPresence;
        }
        
}