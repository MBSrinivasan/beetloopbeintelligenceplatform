package com.beetloop.im.marketresearch.service;

import com.beetloop.im.marketresearch.model.Company;
import com.beetloop.im.marketresearch.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * COMPANY SERVICE LAYER
 * 
 * Business logic for Add Company workflow
 * Handles the complete flow from button click to MongoDB insertion
 */

@Service
public class CompanyService {
    
    @Autowired
    private CompanyRepository companyRepository;
    
    // ========== ADD COMPANY WORKFLOW ==========
    

    private final MongoTemplate mongoTemplate;
    private static final Logger log = LoggerFactory.getLogger(MarketResearchService.class);
    public CompanyService(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }


    /**
     * STEP 1: Check for duplicate company names
     * Called when user enters company name in Step 1
     * 
     * @param companyName - Company name to check
     * @return List of potential duplicates
     */
    public List<Company> checkDuplicateCompanies(String companyName) {
        return companyRepository.findByCompanyNameContainingIgnoreCase(companyName);
    }
    
    /**
     * STEP 2: Save company as draft (initial save)
     * Called when user starts filling the form
     * 
     * @param company - Company object with initial data
     * @return Saved company with generated ID
     */
    @Transactional
    public Company saveDraft(Company company) {
        company.setDataReadinessStatus("draft");
        company.setCreatedAt(new Date());
        company.setLastUpdated(new Date());
        company.setCompletionPercentage(calculateCompletionPercentage(company));
        
        return companyRepository.save(company);
    }

    @Transactional
    public Company addCompany(Company company) {
        Logger logger = LoggerFactory.getLogger(CompanyService.class);
        logger.info("Adding company: {}", company);
        company.setLastUpdated(new Date());
        company.setCreatedAt(new Date());
        try {
            Company savedCompany = mongoTemplate.save(company);
            return savedCompany;
        } catch (Exception e) {
            logger.error("Error adding company", e);
            throw new RuntimeException("Error adding company", e);
        }
     
       
        
        
    }
    
    /**
     * STEP 3: Update company during form filling
     * Called on each step completion
     * 
     * @param companyId - Company ID
     * @param company - Updated company data
     * @return Updated company
     */
    @Transactional
    public Company updateCompany(String companyId, Company company) {
        company.setId(companyId);
        company.setLastUpdated(new Date());
        company.setCompletionPercentage(calculateCompletionPercentage(company));
        
        return companyRepository.save(company);
    }
    
    /**
     * STEP 4: Submit company for QC review
     * Called when user completes all 13 steps and clicks "Submit for QC"
     * 
     * @param companyId - Company ID
     * @param userId - User who submitted
     * @return Updated company with QC pending status
     */
    @Transactional
    public Company submitForQC(String companyId, String userId) {
        Optional<Company> optionalCompany = companyRepository.findById(companyId);
        
        if (optionalCompany.isPresent()) {
            Company company = optionalCompany.get();
            company.setDataReadinessStatus("qc-pending");
            company.setQcSubmittedAt(new Date());
            company.setCreatedBy(userId);
            company.setCompletionPercentage(calculateCompletionPercentage(company));
            
            return companyRepository.save(company);
        }
        
        throw new RuntimeException("Company not found: " + companyId);
    }
    
    /**
     * STEP 5: QC Team reviews and approves/rejects
     * Called by QC team member
     * 
     * @param companyId - Company ID
     * @param approved - True if approved, false if rejected
     * @param qcUserId - QC team member user ID
     * @param feedback - QC feedback/comments
     * @return Updated company
     */
    @Transactional
    public Company reviewCompany(String companyId, boolean approved, String qcUserId, String feedback) {
        Optional<Company> optionalCompany = companyRepository.findById(companyId);
        
        if (optionalCompany.isPresent()) {
            Company company = optionalCompany.get();
            company.setDataReadinessStatus(approved ? "approved" : "rejected");
            company.setQcReviewedBy(qcUserId);
            company.setQcReviewedAt(new Date());
            company.setQcFeedback(feedback);
            
            return companyRepository.save(company);
        }
        
        throw new RuntimeException("Company not found: " + companyId);
    }
    
    // ========== AI EXTRACTION WORKFLOW ==========
    
    /**
     * Save company from AI extraction
     * Called when user uploads documents and AI extracts data
     * 
     * @param company - Company data extracted by AI
     * @param confidence - AI extraction confidence score (0-1)
     * @return Saved company
     */
    @Transactional
    public Company saveFromAIExtraction(Company company, Double confidence) {
        company.setDataCollectionMethod("ai-extraction");
        company.setAiExtractionConfidence(confidence);
        company.setDataReadinessStatus("draft");
        company.setCreatedAt(new Date());
        company.setLastUpdated(new Date());
        company.setCompletionPercentage(calculateCompletionPercentage(company));
        
        return companyRepository.save(company);
    }
    
    // ========== QUERY METHODS ==========
    
    /**
     * Get all companies
     */
    public List<Company> getAllCompanies() {
        return companyRepository.findAll();
    }
    
    /**
     * Get company by ID
     */
    public Optional<Company> getCompanyById(String id) {
        return companyRepository.findById(id);
    }
    
    /**
     * Get companies pending QC review
     */
    public List<Company> getCompaniesPendingQC() {
        return companyRepository.findCompaniesPendingQC();
    }
    
    /**
     * Get approved companies
     */
    public List<Company> getApprovedCompanies() {
        return companyRepository.findApprovedCompanies();
    }
    
    /**
     * Search companies by name
     */
    public List<Company> searchByName(String searchTerm) {
        return companyRepository.findByCompanyNameContainingIgnoreCase(searchTerm);
    }
    
    /**
     * Filter companies by industry
     */
    public List<Company> filterByIndustry(String vertical) {
        return companyRepository.findByIndustryVerticalsContaining(vertical);
    }
    
    /**
     * Filter companies by country
     */
    public List<Company> filterByCountry(String country) {
        return companyRepository.findByCountry(country);
    }
    
    /**
     * Get companies by completion percentage threshold
     */
    public List<Company> getCompaniesAboveCompletion(Integer percentage) {
        return companyRepository.findByCompletionPercentageGreaterThanEqual(percentage);
    }
    
    /**
     * Delete company (soft delete by setting status to deleted)
     */
    @Transactional
    public void deleteCompany(String companyId) {
        Optional<Company> optionalCompany = companyRepository.findById(companyId);
        
        if (optionalCompany.isPresent()) {
            Company company = optionalCompany.get();
            company.setDataReadinessStatus("deleted");
            companyRepository.save(company);
        }
    }
    
    /**
     * Hard delete company (permanent deletion)
     */
    @Transactional
    public void hardDeleteCompany(String companyId) {
        companyRepository.deleteById(companyId);
    }
    
    // ========== UTILITY METHODS ==========
    
    /**
     * Calculate completion percentage based on filled fields
     * 
     * @param company - Company object
     * @return Completion percentage (0-100)
     */
    private Integer calculateCompletionPercentage(Company company) {
        int totalFields = 0;
        int filledFields = 0;
        
        // Step 1: Basic Information (11 fields)
        totalFields += 11;
        if (isNotEmpty(company.getCompanyName())) filledFields++;
        if (isNotEmpty(company.getLogoUrl())) filledFields++;
        if (isNotEmpty(company.getHeadquarters())) filledFields++;
        if (isNotEmpty(company.getCountry())) filledFields++;
        if (isNotEmpty(company.getState())) filledFields++;
        if (isNotEmpty(company.getCity())) filledFields++;
        if (isNotEmpty(company.getWebsite())) filledFields++;
        if (isNotEmpty(company.getFoundedYear())) filledFields++;
        if (isNotEmpty(company.getEmail())) filledFields++;
        if (isNotEmpty(company.getPhone())) filledFields++;
        if (isNotEmpty(company.getLinkedIn())) filledFields++;
        
        // Step 2: Industry & Classification (14 fields)
        totalFields += 14;
        if (isListNotEmpty(company.getIndustryVerticals())) filledFields++;
        if (isListNotEmpty(company.getCategoryMappings())) filledFields++;
        if (isNotEmpty(company.getPrimaryBusinessRole())) filledFields++;
        if (isListNotEmpty(company.getProductTypes())) filledFields++;
        if (isListNotEmpty(company.getManufacturingModels())) filledFields++;
        if (isNotEmpty(company.getBrandOwnership())) filledFields++;
        if (isListNotEmpty(company.getSupplyRoles())) filledFields++;
        if (isNotEmpty(company.getSourceControl())) filledFields++;
        if (isListNotEmpty(company.getPackagingTypes())) filledFields++;
        if (isNotEmpty(company.getPackagingRole())) filledFields++;
        if (isNotEmpty(company.getMachineryRole())) filledFields++;
        if (isListNotEmpty(company.getCapabilityTags())) filledFields++;
        if (isNotEmpty(company.getCompanySize())) filledFields++;
        if (isNotEmpty(company.getEmployeeCount())) filledFields++;
        
        // Step 3: Market Presence (5 fields)
        totalFields += 5;
        if (isListNotEmpty(company.getCountriesCovered())) filledFields++;
        if (isListNotEmpty(company.getRegionalPresence())) filledFields++;
        if (isNotEmpty(company.getMarketDepth())) filledFields++;
        if (isNotEmpty(company.getExpansionPlans())) filledFields++;
        if (isNotEmpty(company.getInternationalStrategy())) filledFields++;
        
        // Step 4-12: Additional fields (simplified count)
        // Add similar checks for remaining steps...
        
        // Calculate percentage
        if (totalFields == 0) return 0;
        return (int) Math.round((filledFields * 100.0) / totalFields);
    }
    
    /**
     * Check if string is not empty
     */
    private boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }
    
    /**
     * Check if list is not empty
     */
    private boolean isListNotEmpty(List<?> list) {
        return list != null && !list.isEmpty();
    }
    
    /**
     * Get statistics for dashboard
     */
    public CompanyStatistics getStatistics() {
        List<Company> allCompanies = companyRepository.findAll();
        
        long totalCompanies = allCompanies.size();
        long approvedCompanies = companyRepository.countByDataReadinessStatus("approved");
        long pendingQC = companyRepository.countByDataReadinessStatus("qc-pending");
        long drafts = companyRepository.countByDataReadinessStatus("draft");
        
        return new CompanyStatistics(
            totalCompanies,
            approvedCompanies,
            pendingQC,
            drafts
        );
    }
}

/**
 * Statistics DTO
 */
class CompanyStatistics {
    private long totalCompanies;
    private long approvedCompanies;
    private long pendingQC;
    private long drafts;
    
    public CompanyStatistics(long totalCompanies, long approvedCompanies, long pendingQC, long drafts) {
        this.totalCompanies = totalCompanies;
        this.approvedCompanies = approvedCompanies;
        this.pendingQC = pendingQC;
        this.drafts = drafts;
    }
    
    // Getters
    public long getTotalCompanies() { return totalCompanies; }
    public long getApprovedCompanies() { return approvedCompanies; }
    public long getPendingQC() { return pendingQC; }
    public long getDrafts() { return drafts; }
}
