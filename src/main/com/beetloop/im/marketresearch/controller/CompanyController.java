package com.beetloop.im.marketresearch.controller;

import com.beetloop.im.marketresearch.model.Company;
import com.beetloop.im.marketresearch.service.CompanyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST API CONTROLLER FOR ADD COMPANY WORKFLOW
 * 
 * These endpoints correspond to the Add Company button flow:
 * 
 * 1. Button Click → POST /api/companies/check-duplicate
 * 2. Manual Entry → POST /api/companies/draft
 * 3. Step Updates → PUT /api/companies/{id}
 * 4. QC Submit → POST /api/companies/{id}/submit-qc
 * 5. AI Extraction → POST /api/companies/ai-extract
 * 
 * All endpoints return JSON responses for React frontend consumption
 */

@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins = "*")  // Configure CORS as needed
public class CompanyController {
    
    private static final Logger log = LoggerFactory.getLogger(CompanyController.class);
    
    @Autowired
    private CompanyService companyService;
    
    // ========== ADD COMPANY WORKFLOW ENDPOINTS ==========
    
    /**
     * ENDPOINT 1: Check for duplicate company names
     * Called when user enters company name in Step 1
     * 
     * Frontend: DataCollectionMethod component
     * Request: POST /api/companies/check-duplicate
     * Body: { "companyName": "ABC Corp" }
     * Response: [ { company objects } ]
     */
    @PostMapping("/check-duplicate")
    public ResponseEntity<List<Company>> checkDuplicate(@RequestBody DuplicateCheckRequest request) {
        List<Company> duplicates = companyService.checkDuplicateCompanies(request.getCompanyName());
        return ResponseEntity.ok(duplicates);
    }
    
    /**
     * ENDPOINT 2: Create new company draft
     * Called when user starts manual entry or after choosing data collection method
     * 
     * Frontend: AddCompanyForm component (Step 1)
     * Request: POST /api/companies/draft
     * Body: { Company object with initial data }
     * Response: { Company object with generated ID }
     */
    @PostMapping("/draft")
    public ResponseEntity<Company> createDraft(@RequestBody Company company) {
        Company savedCompany = companyService.saveDraft(company);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCompany);
    }
    
    /**
     * ENDPOINT 3: Update company (called on each step)
     * Called as user progresses through 13-step form
     * 
     * Frontend: AddCompanyForm component (Steps 1-13)
     * Request: PUT /api/companies/{id}
     * Body: { Updated Company object }
     * Response: { Updated Company object }
     */
    @PutMapping("/{id}")
    public ResponseEntity<Company> updateCompany(
        @PathVariable String id,
        @RequestBody Company company
    ) {
        Company updatedCompany = companyService.updateCompany(id, company);
        return ResponseEntity.ok(updatedCompany);
    }


    @PutMapping("/addcompany")
    public ResponseEntity<Company> addCompany(@RequestBody Company company) {
        try {
            log.info("Adding company: {}", company);
            Company updatedCompany = companyService.addCompany(company);
            return ResponseEntity.ok(updatedCompany);
        } catch (Exception e) {
            log.error("Error adding company", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }
    
    /**
     * ENDPOINT 4: Submit company for QC review
     * Called when user completes all steps and clicks "Submit for QC Review"
     * 
     * Frontend: AddCompanyForm component (Final submission)
     * Request: POST /api/companies/{id}/submit-qc
     * Body: { "userId": "user123" }
     * Response: { Company object with qc-pending status }
     */
    @PostMapping("/{id}/submit-qc")
    public ResponseEntity<Company> submitForQC(
        @PathVariable String id,
        @RequestBody QCSubmitRequest request
    ) {
        Company company = companyService.submitForQC(id, request.getUserId());
        return ResponseEntity.ok(company);
    }
    
    /**
     * ENDPOINT 5: Save company from AI extraction
     * Called after document upload + AI extraction workflow
     * 
     * Frontend: AIExtractionResults component
     * Request: POST /api/companies/ai-extract
     * Body: { Company object + confidence score }
     * Response: { Saved Company object }
     */
    @PostMapping("/ai-extract")
    public ResponseEntity<Company> saveFromAIExtraction(@RequestBody AIExtractionRequest request) {
        Company company = companyService.saveFromAIExtraction(
            request.getCompany(),
            request.getConfidence()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(company);
    }
    
    /**
     * ENDPOINT 6: QC Team review (approve/reject)
     * Called by QC team member
     * 
     * Frontend: QC Dashboard (separate component)
     * Request: POST /api/companies/{id}/qc-review
     * Body: { "approved": true/false, "qcUserId": "qc_user", "feedback": "..." }
     * Response: { Updated Company object }
     */
    @PostMapping("/{id}/qc-review")
    public ResponseEntity<Company> qcReview(
        @PathVariable String id,
        @RequestBody QCReviewRequest request
    ) {
        Company company = companyService.reviewCompany(
            id,
            request.isApproved(),
            request.getQcUserId(),
            request.getFeedback()
        );
        return ResponseEntity.ok(company);
    }
    
    // ========== QUERY ENDPOINTS ==========
    
    /**
     * Get all companies
     * Request: GET /api/companies
     */
    @GetMapping
    public ResponseEntity<List<Company>> getAllCompanies() {
        List<Company> companies = companyService.getAllCompanies();
        return ResponseEntity.ok(companies);
    }
    
    /**
     * Get company by ID
     * Request: GET /api/companies/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Company> getCompanyById(@PathVariable String id) {
        Optional<Company> company = companyService.getCompanyById(id);
        return company.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Get companies pending QC review
     * Request: GET /api/companies/qc/pending
     */
    @GetMapping("/qc/pending")
    public ResponseEntity<List<Company>> getPendingQC() {
        List<Company> companies = companyService.getCompaniesPendingQC();
        return ResponseEntity.ok(companies);
    }
    
    /**
     * Get approved companies only
     * Request: GET /api/companies/approved
     */
    @GetMapping("/approved")
    public ResponseEntity<List<Company>> getApprovedCompanies() {
        List<Company> companies = companyService.getApprovedCompanies();
        return ResponseEntity.ok(companies);
    }
    
    /**
     * Search companies by name
     * Request: GET /api/companies/search?q=searchTerm
     */
    @GetMapping("/search")
    public ResponseEntity<List<Company>> searchCompanies(@RequestParam String q) {
        List<Company> companies = companyService.searchByName(q);
        return ResponseEntity.ok(companies);
    }
    
    /**
     * Filter by industry
     * Request: GET /api/companies/filter/industry?vertical=Food
     */
    @GetMapping("/filter/industry")
    public ResponseEntity<List<Company>> filterByIndustry(@RequestParam String vertical) {
        List<Company> companies = companyService.filterByIndustry(vertical);
        return ResponseEntity.ok(companies);
    }
    
    /**
     * Filter by country
     * Request: GET /api/companies/filter/country?country=USA
     */
    @GetMapping("/filter/country")
    public ResponseEntity<List<Company>> filterByCountry(@RequestParam String country) {
        List<Company> companies = companyService.filterByCountry(country);
        return ResponseEntity.ok(companies);
    }
    
    /**
     * Get companies above completion threshold
     * Request: GET /api/companies/filter/completion?threshold=80
     */
    @GetMapping("/filter/completion")
    public ResponseEntity<List<Company>> filterByCompletion(@RequestParam Integer threshold) {
        List<Company> companies = companyService.getCompaniesAboveCompletion(threshold);
        return ResponseEntity.ok(companies);
    }
    
    /**
     * Get dashboard statistics
     * Request: GET /api/companies/statistics
     */
    @GetMapping("/statistics")
    public ResponseEntity<?> getStatistics() {
        return ResponseEntity.ok(companyService.getStatistics());
    }
    
    /**
     * Delete company (soft delete)
     * Request: DELETE /api/companies/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable String id) {
        companyService.deleteCompany(id);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * Hard delete company (permanent)
     * Request: DELETE /api/companies/{id}/permanent
     */
    @DeleteMapping("/{id}/permanent")
    public ResponseEntity<Void> hardDeleteCompany(@PathVariable String id) {
        companyService.hardDeleteCompany(id);
        return ResponseEntity.noContent().build();
    }
}

// ========== REQUEST/RESPONSE DTOs ==========

/**
 * Request DTO for duplicate check
 */
class DuplicateCheckRequest {
    private String companyName;
    
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
}

/**
 * Request DTO for QC submission
 */
class QCSubmitRequest {
    private String userId;
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}

/**
 * Request DTO for AI extraction
 */
class AIExtractionRequest {
    private Company company;
    private Double confidence;
    
    public Company getCompany() { return company; }
    public void setCompany(Company company) { this.company = company; }
    public Double getConfidence() { return confidence; }
    public void setConfidence(Double confidence) { this.confidence = confidence; }
}

/**
 * Request DTO for QC review
 */
class QCReviewRequest {
    private boolean approved;
    private String qcUserId;
    private String feedback;
    
    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }
    public String getQcUserId() { return qcUserId; }
    public void setQcUserId(String qcUserId) { this.qcUserId = qcUserId; }
    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }
}
