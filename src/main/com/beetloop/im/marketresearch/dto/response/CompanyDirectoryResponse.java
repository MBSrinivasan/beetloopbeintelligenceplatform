package com.beetloop.im.marketresearch.dto.response;

import java.util.List;

/**
 * Response for Company Directory listing (e.g. "Showing 4 of 4 companies").
 */
public class CompanyDirectoryResponse {
    private List<CompanyDto> companies;
    private int totalCount;
    private int showingCount;

    public CompanyDirectoryResponse() {}

    public CompanyDirectoryResponse(List<CompanyDto> companies, int totalCount, int showingCount) {
        this.companies = companies;
        this.totalCount = totalCount;
        this.showingCount = showingCount;
    }

    public List<CompanyDto> getCompanies() { return companies; }
    public void setCompanies(List<CompanyDto> companies) { this.companies = companies; }
    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }
    public int getShowingCount() { return showingCount; }
    public void setShowingCount(int showingCount) { this.showingCount = showingCount; }
}
