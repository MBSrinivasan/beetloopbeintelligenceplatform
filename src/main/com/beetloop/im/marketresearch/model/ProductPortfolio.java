package com.beetloop.im.marketresearch.model;

import java.util.List;
public class ProductPortfolio {
   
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

    
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Integer getTotalNumberOfProducts() { return totalNumberOfProducts; }
    public void setTotalNumberOfProducts(Integer totalNumberOfProducts) { this.totalNumberOfProducts = totalNumberOfProducts; }
    public List<String> getProductCategories() { return productCategories; }
    public void setProductCategories(List<String> productCategories) { this.productCategories = productCategories; }
    public List<String> getProductFormatsAndDeliveryForms() { return productFormatsAndDeliveryForms; }
    public void setProductFormatsAndDeliveryForms(List<String> productFormatsAndDeliveryForms) { this.productFormatsAndDeliveryForms = productFormatsAndDeliveryForms; }
    public String getPortfolioDiversityStrategy() { return portfolioDiversityStrategy; }
    public void setPortfolioDiversityStrategy(String portfolioDiversityStrategy) { this.portfolioDiversityStrategy = portfolioDiversityStrategy; }
    public String getBrandArchitecture() { return brandArchitecture; }
    public void setBrandArchitecture(String brandArchitecture) { this.brandArchitecture = brandArchitecture; }
    public String getFlagshipProductLines() { return flagshipProductLines; }
    public void setFlagshipProductLines(String flagshipProductLines) { this.flagshipProductLines = flagshipProductLines; }
    public Integer getTotalSkuCount() { return totalSkuCount; }
    public void setTotalSkuCount(Integer totalSkuCount) { this.totalSkuCount = totalSkuCount; }
    public String getProductInnovationVelocity() { return productInnovationVelocity; }
    public void setProductInnovationVelocity(String productInnovationVelocity) { this.productInnovationVelocity = productInnovationVelocity; }
    public String getBestSellingProducts() { return bestSellingProducts; }
    public void setBestSellingProducts(String bestSellingProducts) { this.bestSellingProducts = bestSellingProducts; }  
}




