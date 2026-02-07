package com.beetloop.im.marketresearch.service;

import com.beetloop.im.marketresearch.Exception.CustomException;
import com.beetloop.im.marketresearch.dto.response.*;
import com.beetloop.im.marketresearch.model.CompanyDetails;
import com.beetloop.im.marketresearch.model.IndustryClassification;
import com.beetloop.im.marketresearch.model.Dropdown;
import com.beetloop.im.marketresearch.model.CompanyBasicInfo;
import com.beetloop.im.marketresearch.model.MarketPresence;
import com.beetloop.im.marketresearch.model.ProductPortfolio;
import com.beetloop.im.marketresearch.model.StrategicPositioning;
import com.beetloop.im.marketresearch.model.ResearchDevelopment;
import com.beetloop.im.marketresearch.model.MarketingStrategy;
import com.beetloop.im.marketresearch.model.RegulatoryCompliance;
import com.beetloop.im.marketresearch.model.CompetitiveIntelligence;
import com.beetloop.im.marketresearch.model.SupplyChainManufacturing;
import com.beetloop.im.marketresearch.model.SustainabilityESG;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.*;

@Service
public class MarketResearchService {

    private final MongoTemplate mongoTemplate;
    private static final Logger log = LoggerFactory.getLogger(MarketResearchService.class);
    public MarketResearchService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    public List<DropdownDto> getDropdownList(String pageName) throws CustomException {
        try {
            Query query = new Query(Criteria.where("pageName").is(pageName));
            Dropdown dropdown = mongoTemplate.findOne(query, Dropdown.class);
            if (dropdown == null) {
                return Collections.emptyList();
            }
            return dropdown.getDropDowns();
        } catch (Exception e) {
            throw new CustomException("Error in get Dropdown List for " + pageName + ": " + e.getMessage());
        }
    }

    public List<CompanyDto> getAllCompanyProfiles(String pageName) throws CustomException {
        try {
            Query query = new Query(Criteria.where("pageName").is(pageName));
            List<CompanyDetails> companyDetailsList = mongoTemplate.find(query, CompanyDetails.class);
            if (companyDetailsList == null || companyDetailsList.isEmpty()) {
                return Collections.emptyList();
            }
           List<CompanyDto> result = new ArrayList<>();
            for (CompanyDetails companyDetails : companyDetailsList) {
                CompanyDto dto = new CompanyDto();
                dto.setId(companyDetails.getId());
                dto.setLogoUrl(companyDetails.getLogoUrl());
                dto.setName(companyDetails.getName());
                dto.setCountryCode(companyDetails.getCountryCode());
                dto.setLocation(companyDetails.getLocation());
                dto.setTags(companyDetails.getTags());
                dto.setPortfolioStrength(companyDetails.getPortfolioStrength());
                dto.setStrategicFocus(companyDetails.getStrategicFocus());
                dto.setRdIntelligence(companyDetails.getRdIntelligence());
                dto.setDataReadiness(companyDetails.getDataReadiness());
                dto.setMarketFootprint(companyDetails.getMarketFootprint());
                result.add(dto);
            }
            return result;
        } catch (Exception e) {
            throw new CustomException("Error in get All Company Profiles for " + pageName + ": " + e.getMessage());
        }
    }

    @SuppressWarnings("unused")
    public String updateCompanyBasicInfo(CompanyBasicInfo companyBasicInfo) {
        try {
            if (companyBasicInfo == null ) {
                return null;
            }
            Query query = new Query(Criteria.where("id").is(companyBasicInfo.getId()));
            CompanyBasicInfo companyBasicInformation = mongoTemplate.findOne(query, CompanyBasicInfo.class);
            if (companyBasicInformation != null) {
                return "Company basic information already exists";
            }else if (companyBasicInformation == null) {
                mongoTemplate.save(companyBasicInfo);
                return "Company basic information saved successfully";
            }else{
                Update update = new Update()
                                .set("companyName", companyBasicInfo.getCompanyName())
                                .set("companyLogoUrl", companyBasicInfo.getCompanyLogoUrl())
                                .set("country", companyBasicInfo.getCountry())
                                .set("stateRegion", companyBasicInfo.getStateRegion())
                                .set("city", companyBasicInfo.getCity())
                                .set("headquarters", companyBasicInfo.getHeadquarters())
                                .set("website", companyBasicInfo.getWebsite())
                                .set("foundedYear", companyBasicInfo.getFoundedYear())
                                .set("email", companyBasicInfo.getEmail())
                                .set("phoneCountryCode", companyBasicInfo.getPhoneCountryCode())
                                .set("phoneNumber", companyBasicInfo.getPhoneNumber())
                                .set("linkedInProfile", companyBasicInfo.getLinkedInProfile());
             mongoTemplate.updateFirst(query, update, CompanyBasicInfo.class);
             return "Company basic information updated successfully";
            }
        
        } catch (Exception e) {
            log.error("Exception in service method updateCompanyBasicInfo ",e);
            return "Failed to update company basic info";
        }
    }

    public String updateIndustryClassificationDetails(IndustryClassification industryClassificationDetails) {
        try {
            if (industryClassificationDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(industryClassificationDetails);
            return "Industry classification details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateIndustryClassificationDetails ",e);
            return "Failed to update industry classification details";
        }
    }

    public String updateMarketPresenceDetails(MarketPresence marketPresenceDetails) {
        try {
            if (marketPresenceDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(marketPresenceDetails);
            return "Market presence details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateMarketPresenceDetails ",e);
            return "Failed to update market presence details";
        }
    }

    public String updateProductPortfolioDetails(ProductPortfolio productPortfolioDetails) {
        try {
            if (productPortfolioDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(productPortfolioDetails);
            return "Product portfolio details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateProductPortfolioDetails ",e);
            return "Failed to update product portfolio details";
        }
    }
    
    public String updateStrategicPositioningDetails(StrategicPositioning strategicPositioningDetails) {
        try {
            if (strategicPositioningDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(strategicPositioningDetails);
            return "Strategic positioning details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateStrategicPositioningDetails ",e);
            return "Failed to update strategic positioning details";
        }
    }

    public String updateResearchDevelopmentDetails(ResearchDevelopment researchDevelopmentDetails) {
        try {
            if (researchDevelopmentDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(researchDevelopmentDetails);
            return "Research development details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateResearchDevelopmentDetails ",e);
            return "Failed to update research development details";
        }
    }


    public String updateMarketingStrategyDetails(MarketingStrategy marketingStrategyDetails) {
        try {
            if (marketingStrategyDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(marketingStrategyDetails);
            return "Marketing strategy details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateMarketingStrategyDetails ",e);
            return "Failed to update marketing strategy details";
        }
    }

    public String updateRegulatoryComplianceDetails(RegulatoryCompliance regulatoryComplianceDetails) {
        try {
            if (regulatoryComplianceDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(regulatoryComplianceDetails);
            return "Regulatory compliance details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateMarketingStrategyDetails ",e);
            return "Failed to update regulatory compliance details";
        }
    }

    public String updateFinancialPerformanceDetails(FinancialPerformanceDto financialPerformanceDetails) {
        try {
            if (financialPerformanceDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(financialPerformanceDetails);
            return "Financial performance details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateFinancialPerformanceDetails ",e);
            return "Failed to update financial performance details";
        }
    }

    public String updateCompetitiveIntelligenceDetails(CompetitiveIntelligence competitiveIntelligenceDetails) {
        try {
            if (competitiveIntelligenceDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(competitiveIntelligenceDetails);
            return "Competitive intelligence details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateCompetitiveIntelligenceDetails ",e);
            return "Failed to update competitive intelligence details";
        }
    }

    public String updateSupplyChainManufacturingDetails(SupplyChainManufacturing supplyChainManufacturingDetails) {
        try {       
            if (supplyChainManufacturingDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(supplyChainManufacturingDetails);
            return "Supply chain manufacturing details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateCompetitiveIntelligenceDetails ",e);
            return "Failed to update competitive intelligence details";
        }
    }

    public String updateSustainabilityESGDetails(SustainabilityESG sustainabilityESGDetails) {
        try {       
            if (sustainabilityESGDetails == null ) {
                return null;
            }
                 
            mongoTemplate.save(sustainabilityESGDetails);
            return "Sustainability ESG details updated successfully";
        } catch (Exception e) {
            log.error("Exception in service method updateSustainabilityESGDetails ",e);
            return "Failed to update sustainability ESG details";
        }
    }

}
