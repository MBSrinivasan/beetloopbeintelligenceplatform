package com.beetloop.im.marketresearch.model;

import java.util.List;

public class MarketingStrategy {
    
    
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
 
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<String> getProductDifferentiationFactors() { return productDifferentiationFactors; }
    public void setProductDifferentiationFactors(List<String> productDifferentiationFactors) { this.productDifferentiationFactors = productDifferentiationFactors; }
    public String getQualityClaimsAndStandards() { return qualityClaimsAndStandards; }
    public void setQualityClaimsAndStandards(String qualityClaimsAndStandards) { this.qualityClaimsAndStandards = qualityClaimsAndStandards; }
    public String getPricingStrategy() { return pricingStrategy; }
    public void setPricingStrategy(String pricingStrategy) { this.pricingStrategy = pricingStrategy; }
    public String getTypicalPriceRange() { return typicalPriceRange; }
    public void setTypicalPriceRange(String typicalPriceRange) { this.typicalPriceRange = typicalPriceRange; }

    public String getPromotionalDiscountStrategies() { return promotionalDiscountStrategies; }
    public void setPromotionalDiscountStrategies(String promotionalDiscountStrategies) { this.promotionalDiscountStrategies = promotionalDiscountStrategies; }
    public List<String> getDirectToConsumerChannels() { return directToConsumerChannels; }
    public void setDirectToConsumerChannels(List<String> directToConsumerChannels) { this.directToConsumerChannels = directToConsumerChannels; }
    public List<String> getOnlineMarketplaceChannels() { return onlineMarketplaceChannels; }
    public void setOnlineMarketplaceChannels(List<String> onlineMarketplaceChannels) { this.onlineMarketplaceChannels = onlineMarketplaceChannels; }
    public List<String> getPhysicalRetailChannels() { return physicalRetailChannels; }
    public void setPhysicalRetailChannels(List<String> physicalRetailChannels) { this.physicalRetailChannels = physicalRetailChannels; }
    public List<String> getSpecialtyRetailChannels() { return specialtyRetailChannels; }
    public void setSpecialtyRetailChannels(List<String> specialtyRetailChannels) { this.specialtyRetailChannels = specialtyRetailChannels; }
    public List<String> getB2BChannels() { return B2BChannels; }
    public void setB2BChannels(List<String> B2BChannels) { this.B2BChannels = B2BChannels; }
    public List<String> getWholesaleDistributionChannels() { return wholesaleDistributionChannels; }
    public void setWholesaleDistributionChannels(List<String> wholesaleDistributionChannels) { this.wholesaleDistributionChannels = wholesaleDistributionChannels; }
    public String getMajorRetailPartners() { return majorRetailPartners; }
    public void setMajorRetailPartners(String majorRetailPartners) { this.majorRetailPartners = majorRetailPartners; }
    public List<String> getDigitalMarketingChannels() { return digitalMarketingChannels; }
    public void setDigitalMarketingChannels(List<String> digitalMarketingChannels) { this.digitalMarketingChannels = digitalMarketingChannels; }
    public List<String> getTraditionalMarketingChannels() { return traditionalMarketingChannels; }
    public void setTraditionalMarketingChannels(List<String> traditionalMarketingChannels) { this.traditionalMarketingChannels = traditionalMarketingChannels; }
    public List<String> getEventMarketingChannels() { return eventMarketingChannels; }
    public void setEventMarketingChannels(List<String> eventMarketingChannels) { this.eventMarketingChannels = eventMarketingChannels; }
    public List<String> getExperientialMarketingChannels() { return experientialMarketingChannels; }
    public void setExperientialMarketingChannels(List<String> experientialMarketingChannels) { this.experientialMarketingChannels = experientialMarketingChannels; }
    public List<String> getRetailMarketingChannels() { return retailMarketingChannels; }
    public void setRetailMarketingChannels(List<String> retailMarketingChannels) { this.retailMarketingChannels = retailMarketingChannels; }
    public List<String> getPrMarketingChannels() { return prMarketingChannels; }
    public void setPrMarketingChannels(List<String> prMarketingChannels) { this.prMarketingChannels = prMarketingChannels; }
    public List<String> getActiveSocialMediaPlatforms() { return activeSocialMediaPlatforms; }
    public void setActiveSocialMediaPlatforms(List<String> activeSocialMediaPlatforms) { this.activeSocialMediaPlatforms = activeSocialMediaPlatforms; }
    public String getKeyCampaignsAndMessagingThemes() { return keyCampaignsAndMessagingThemes; }
    public void setKeyCampaignsAndMessagingThemes(String keyCampaignsAndMessagingThemes) { this.keyCampaignsAndMessagingThemes = keyCampaignsAndMessagingThemes; }
    public String getInfluencerBrandAmbassadorPrograms() { return influencerBrandAmbassadorPrograms; }
    public void setInfluencerBrandAmbassadorPrograms(String influencerBrandAmbassadorPrograms) { this.influencerBrandAmbassadorPrograms = influencerBrandAmbassadorPrograms; }
    public String getCustomerSupportChannels() { return customerSupportChannels; }
    public void setCustomerSupportChannels(String customerSupportChannels) { this.customerSupportChannels = customerSupportChannels; }
    public String getExpertTeamCredentials() { return expertTeamCredentials; }
    public void setExpertTeamCredentials(String expertTeamCredentials) { this.expertTeamCredentials = expertTeamCredentials; }
    public String getOnlinePurchaseFeatures() { return onlinePurchaseFeatures; }
    public void setOnlinePurchaseFeatures(String onlinePurchaseFeatures) { this.onlinePurchaseFeatures = onlinePurchaseFeatures; }
    public String getShippingReturnPolicies() { return shippingReturnPolicies; }
    public void setShippingReturnPolicies(String shippingReturnPolicies) { this.shippingReturnPolicies = shippingReturnPolicies; }
    public String getPackagingSustainability() { return packagingSustainability; }
    public void setPackagingSustainability(String packagingSustainability) { this.packagingSustainability = packagingSustainability; }
    public String getPhysicalRetailPresence() { return physicalRetailPresence; }
    public void setPhysicalRetailPresence(String physicalRetailPresence) { this.physicalRetailPresence = physicalRetailPresence; }
}