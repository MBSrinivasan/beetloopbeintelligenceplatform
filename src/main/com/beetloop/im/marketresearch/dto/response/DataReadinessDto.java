package com.beetloop.im.marketresearch.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data readiness metrics for a company (Product Data %, Market Data %, Overall Readiness).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DataReadinessDto {
    private String status;           // "Research Ready" | "Partial Data" | "Basic Listing Only"
    private int productDataPercent;
    private int marketDataPercent;
    private int overallReadinessPercent;
}
