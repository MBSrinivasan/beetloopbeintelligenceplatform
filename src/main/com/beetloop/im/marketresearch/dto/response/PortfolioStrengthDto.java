package com.beetloop.im.marketresearch.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Portfolio strength: products, categories, formats counts.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PortfolioStrengthDto {
    private int productsCount;
    private int categoriesCount;
    private int formatsCount;
}
