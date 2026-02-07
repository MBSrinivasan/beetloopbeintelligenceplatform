package com.beetloop.im.marketresearch.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Market footprint: countries covered, regions.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarketFootprintDto {
    private int countriesCovered;
    private List<String> countryCodes;   // e.g. IN, US, GB, AU, DE
    private List<String> primaryRegions; // e.g. APAC, EMEA, NA

    public List<String> getPrimaryRegions() { return primaryRegions; }
}
