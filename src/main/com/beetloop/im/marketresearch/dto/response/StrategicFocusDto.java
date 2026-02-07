package com.beetloop.im.marketresearch.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Strategic focus: price tier, focus areas.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StrategicFocusDto {
    private String priceTier;       // e.g. "Mixed", "Premium", "Value"
    private List<String> focusAreas;
}
