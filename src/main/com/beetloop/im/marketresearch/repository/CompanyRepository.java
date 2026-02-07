package com.beetloop.im.marketresearch.repository;


import com.beetloop.im.marketresearch.model.Company;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * MONGODB REPOSITORY INTERFACE
 * 
 * Provides data access layer for Company collection
 * Spring Data MongoDB auto-generates implementation
 */

@Repository
public interface CompanyRepository extends MongoRepository<Company, String> {
    
    // ========== BASIC QUERIES ==========
    
    /**
     * Find company by exact name match
     */
    Optional<Company> findByCompanyName(String companyName);
    
    /**
     * Find companies by name containing search term (case-insensitive)
     */
    List<Company> findByCompanyNameContainingIgnoreCase(String searchTerm);
    
    /**
     * Find companies by country
     */
    List<Company> findByCountry(String country);
    
    /**
     * Find companies by industry vertical
     */
    List<Company> findByIndustryVerticalsContaining(String vertical);
    
    /**
     * Find companies by data readiness status
     */
    List<Company> findByDataReadinessStatus(String status);
    
    // ========== WORKFLOW QUERIES ==========
    
    /**
     * Find companies pending QC review
     */
    @Query("{ 'data_readiness_status': 'qc-pending' }")
    List<Company> findCompaniesPendingQC();
    
    /**
     * Find companies by data collection method
     */
    List<Company> findByDataCollectionMethod(String method);
    
    /**
     * Find recently created companies (last N days)
     */
    @Query("{ 'created_at': { $gte: ?0 } }")
    List<Company> findRecentlyCreated(java.util.Date sinceDate);
    
    // ========== ADVANCED QUERIES ==========
    
    /**
     * Find companies with completion percentage above threshold
     */
    @Query("{ 'completion_percentage': { $gte: ?0 } }")
    List<Company> findByCompletionPercentageGreaterThanEqual(Integer threshold);
    
    /**
     * Find companies by multiple industry verticals
     */
    @Query("{ 'industry_verticals': { $in: ?0 } }")
    List<Company> findByIndustryVerticals(List<String> verticals);
    
    /**
     * Find companies with product types
     */
    @Query("{ 'product_types': { $in: ?0 } }")
    List<Company> findByProductTypes(List<String> productTypes);
    
    /**
     * Find companies by market presence (countries covered)
     */
    @Query("{ 'countries_covered': { $in: ?0 } }")
    List<Company> findByMarketPresence(List<String> countries);
    
    /**
     * Find approved companies only
     */
    @Query("{ 'data_readiness_status': 'approved' }")
    List<Company> findApprovedCompanies();
    
    /**
     * Count companies by status
     */
    Long countByDataReadinessStatus(String status);
    
    /**
     * Check if company name exists (for duplicate detection)
     */
    boolean existsByCompanyName(String companyName);
    
    /**
     * Find companies created by specific user
     */
    List<Company> findByCreatedBy(String userId);
    
    /**
     * Find companies with AI extraction confidence above threshold
     */
    @Query("{ 'ai_extraction_confidence': { $gte: ?0 } }")
    List<Company> findByHighAIConfidence(Double confidenceThreshold);
}
