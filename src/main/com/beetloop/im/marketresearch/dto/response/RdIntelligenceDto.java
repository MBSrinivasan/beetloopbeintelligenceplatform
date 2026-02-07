package com.beetloop.im.marketresearch.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * R&D Intelligence: trials count, innovation level (High/Medium/Low).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RdIntelligenceDto {
    private int trialsCount;
    private String innovationLevel;  // "High" | "Medium" | "Low"
}
