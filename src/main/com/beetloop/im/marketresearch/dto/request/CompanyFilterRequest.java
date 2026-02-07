package com.beetloop.im.marketresearch.dto.request;

import java.util.List;

/**
 * Filter criteria for company directory search.
 */
public class CompanyFilterRequest {
    private String searchQuery;           // Search companies by name
    private List<String> tags;            // Filter by tags (Food, Dairy, etc.)
    private List<String> regions;         // Filter by primary regions (APAC, EU, NA)
    private List<String> dataReadinessStatus; // Research Ready, Partial Data, Basic Listing Only
    private String priceTier;             // Mixed, Premium, Value
    private Integer page;
    private Integer size;

    public CompanyFilterRequest() {}

    public CompanyFilterRequest(String searchQuery, List<String> tags, List<String> regions,
                                List<String> dataReadinessStatus, String priceTier, Integer page, Integer size) {
        this.searchQuery = searchQuery;
        this.tags = tags;
        this.regions = regions;
        this.dataReadinessStatus = dataReadinessStatus;
        this.priceTier = priceTier;
        this.page = page;
        this.size = size;
    }

    public String getSearchQuery() { return searchQuery; }
    public void setSearchQuery(String searchQuery) { this.searchQuery = searchQuery; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }
    public List<String> getRegions() { return regions; }
    public void setRegions(List<String> regions) { this.regions = regions; }
    public List<String> getDataReadinessStatus() { return dataReadinessStatus; }
    public void setDataReadinessStatus(List<String> dataReadinessStatus) { this.dataReadinessStatus = dataReadinessStatus; }
    public String getPriceTier() { return priceTier; }
    public void setPriceTier(String priceTier) { this.priceTier = priceTier; }
    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }
    public Integer getSize() { return size; }
    public void setSize(Integer size) { this.size = size; }
}
