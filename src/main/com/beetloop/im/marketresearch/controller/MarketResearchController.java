package com.beetloop.im.marketresearch.controller;

import com.beetloop.im.marketresearch.dto.response.ApiResponse;
import com.beetloop.im.marketresearch.dto.response.CompanyDto;
import com.beetloop.im.marketresearch.service.MarketResearchService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/im/marketresearch")
public class MarketResearchController {

    private static final Logger log = LoggerFactory.getLogger(MarketResearchController.class);
    private final MarketResearchService marketResearchService;

    public MarketResearchController(MarketResearchService marketResearchService) {
        this.marketResearchService = marketResearchService;
    }

    @GetMapping("/get/allcompanyprofiles")
    public ResponseEntity<ApiResponse<?>> getAllCompanyProfiles(@RequestParam("pageName") String pageName) {
        try {
            log.info("Entering controller method get event");
            List<CompanyDto> companyProfilesList = marketResearchService.getAllCompanyProfiles(pageName);
            return ResponseEntity.ok(ApiResponse.success("Success", companyProfilesList, 200));
        } catch (Exception e) {
            log.error("Error in Get Company Profiles", e);
            return ResponseEntity.status(500).body(ApiResponse.error(e.getMessage()));
        }
    }
}
