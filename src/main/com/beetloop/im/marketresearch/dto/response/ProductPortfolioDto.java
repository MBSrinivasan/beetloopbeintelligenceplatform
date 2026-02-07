package com.beetloop.im.marketresearch.dto.response;

import java.util.List;
public class ProductPortfolioDto {
   
    private String id;
    
    
    // 4.1 Total Number of Products
    private Integer totalNumberOfProducts;

    // 4.2 Product Categories (multi-select)
    private List<String> productCategories;

    // 4.3 Product Formats & Delivery Forms (multi-select)
    private List<String> productFormatsAndDeliveryForms;

    // 4.4 Portfolio Diversity Strategy (select)
    private String portfolioDiversityStrategy;

    // 4.5 Brand Architecture (text)
    private String brandArchitecture;

    // 4.6 Flagship Product Lines (text)
    private String flagshipProductLines;

    // 4.7 Total SKU Count
    private Integer totalSkuCount;

    // 4.8 Product Innovation Velocity (select)
    private String productInnovationVelocity;

    // 4.9 Best-Selling Products (text)
    private String bestSellingProducts;

    public ProductPortfolioDto() {}
    public ProductPortfolioDto(String id, Integer totalNumberOfProducts, List<String> productCategories, List<String> productFormatsAndDeliveryForms, String portfolioDiversityStrategy, String brandArchitecture, String flagshipProductLines, Integer totalSkuCount, String productInnovationVelocity, String bestSellingProducts) {
        this.id = id;
        this.totalNumberOfProducts = totalNumberOfProducts;
        this.productCategories = productCategories;
        this.productFormatsAndDeliveryForms = productFormatsAndDeliveryForms;
        this.portfolioDiversityStrategy = portfolioDiversityStrategy;
        this.brandArchitecture = brandArchitecture;
        this.flagshipProductLines = flagshipProductLines;
        this.totalSkuCount = totalSkuCount;
        this.productInnovationVelocity = productInnovationVelocity;
        this.bestSellingProducts = bestSellingProducts;
    }
}




