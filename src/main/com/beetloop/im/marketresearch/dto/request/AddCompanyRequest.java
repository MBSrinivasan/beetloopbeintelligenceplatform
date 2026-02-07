package com.beetloop.im.marketresearch.dto.request;

import com.beetloop.im.marketresearch.dto.response.DataReadinessDto;
import com.beetloop.im.marketresearch.dto.response.MarketFootprintDto;
import com.beetloop.im.marketresearch.dto.response.PortfolioStrengthDto;
import com.beetloop.im.marketresearch.dto.response.StrategicFocusDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Request to add a new company to the directory.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddCompanyRequest {
    private String name;
    private String countryCode;
    private String location;
    private List<String> tags;

    private DataReadinessDto dataReadiness;
    private MarketFootprintDto marketFootprint;
    private PortfolioStrengthDto portfolioStrength;
    private StrategicFocusDto strategicFocus;
}
