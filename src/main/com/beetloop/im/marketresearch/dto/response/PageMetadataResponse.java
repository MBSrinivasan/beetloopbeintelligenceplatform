package com.beetloop.im.marketresearch.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Response DTO for Page Metadata
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageMetadataResponse {
    
    private String pageKey;
    private String title;
    private String description;
    private List<TabResponse> tabs;
    
    /**
     * Tab Response DTO
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TabResponse {
        private String key;
        private String label;
    }
    
   
}

