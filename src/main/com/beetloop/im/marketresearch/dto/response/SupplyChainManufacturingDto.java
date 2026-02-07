package com.beetloop.im.marketresearch.dto.response;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.List;

@Document
public class SupplyChainManufacturingDto {

    @Id
    @Field(targetType = FieldType.STRING)
    private String id;

    
    private String facilityName;
    private String facilityType;
    private String streetAddress;
    private String city;
    private String stateRegion;
    private String country;
    private String pincodeZip;
    private String productionCapacity;
    private Integer employeeCount;
    private String certifications;
    private Boolean addressVerified;

    // Facility Network Summary (computed or stored)
    private Integer totalFacilities;
    private Integer verifiedAddresses;
    private Integer countriesCount;

    // 11.2 Manufacturing Capabilities (multi-select)
    private List<String> manufacturingCapabilities;

    // 11.3 Quality Certifications & Standards – by category

    // Manufacturing (GMP, cGMP)
    private List<String> manufacturingCertifications;

    // Quality (ISO 9001, ISO 22000, NSF Certified, Non-GMO Verified)
    private List<String> qualityCertifications;

    // Food Safety (HACCP, BRC Food Safety, SQF Certified)
    private List<String> foodSafetyCertifications;

    // Regulatory (FSSAI, FDA Registered)
    private List<String> regulatoryCertifications;

    // Sports Nutrition (Informed Choice)
    private List<String> sportsNutritionCertifications;

    // Sustainability (Organic Certified)
    private List<String> sustainabilityCertifications;

    // Religious (Kosher Certified, Halal Certified)
    private List<String> religiousCertifications;

    // 11.4 Key Suppliers & Supply Chain Partners – list of suppliers
    private List<SupplierEntry> keySuppliers;

    // Supplier Network Summary
    private Integer keySuppliersCount;
    private Integer supplierCountriesCount;

    // 11.5 Distribution Centers & Warehouses – list of distribution centers
    private List<DistributionCenterEntry> distributionCenters;

    // Distribution Network Summary
    private Integer distributionCentersCount;
    private Integer distributionVerifiedAddresses;

    // Inner class for 11.4 Supplier entries
    public static class SupplierEntry {
        private String supplierName;
        private String supplierType;
        private String materialsServicesSupplied;
        private String country;
        private String relationship;
        private String tier;

        public SupplierEntry() {}

        public String getSupplierName() { return supplierName; }
        public void setSupplierName(String supplierName) { this.supplierName = supplierName; }

        public String getSupplierType() { return supplierType; }
        public void setSupplierType(String supplierType) { this.supplierType = supplierType; }

        public String getMaterialsServicesSupplied() { return materialsServicesSupplied; }
        public void setMaterialsServicesSupplied(String materialsServicesSupplied) { this.materialsServicesSupplied = materialsServicesSupplied; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public String getRelationship() { return relationship; }
        public void setRelationship(String relationship) { this.relationship = relationship; }

        public String getTier() { return tier; }
        public void setTier(String tier) { this.tier = tier; }
    }

    // Inner class for 11.5 Distribution Center entries
    public static class DistributionCenterEntry {
        private String locationName;
        private String streetAddress;
        private String city;
        private String stateRegion;
        private String country;
        private String pincodeZip;
        private String warehouseSize;
        private String coverageArea;
        private Boolean addressVerified;

        public DistributionCenterEntry() {}

        public String getLocationName() { return locationName; }
        public void setLocationName(String locationName) { this.locationName = locationName; }

        public String getStreetAddress() { return streetAddress; }
        public void setStreetAddress(String streetAddress) { this.streetAddress = streetAddress; }

        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }

        public String getStateRegion() { return stateRegion; }
        public void setStateRegion(String stateRegion) { this.stateRegion = stateRegion; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public String getPincodeZip() { return pincodeZip; }
        public void setPincodeZip(String pincodeZip) { this.pincodeZip = pincodeZip; }

        public String getWarehouseSize() { return warehouseSize; }
        public void setWarehouseSize(String warehouseSize) { this.warehouseSize = warehouseSize; }

        public String getCoverageArea() { return coverageArea; }
        public void setCoverageArea(String coverageArea) { this.coverageArea = coverageArea; }

        public Boolean getAddressVerified() { return addressVerified; }
        public void setAddressVerified(Boolean addressVerified) { this.addressVerified = addressVerified; }
    }
   
    // 11.6 Supply Chain Technology & Systems (multi-select)
    private List<String> supplyChainTechnologySystems;

    // 11.7 Sourcing Strategies (multi-select)
    private List<String> sourcingStrategies;

    // 11.8 Distribution Models (multi-select)
    private List<String> distributionModels;

    // 11.9 Additional Supply Chain Intelligence

    // 11.9.1 Lead Times & Logistics (text)
    private String leadTimesAndLogistics;

    // 11.9.2 Supply Chain Challenges & Risks (text)
    private String supplyChainChallengesAndRisks;

    // 11.9.3 Strategic Partnerships (text)
    private String strategicPartnerships;

    // Supply Chain Network Summary (computed or stored)
    private Integer summaryManufacturingFacilities;
    private Integer summaryKeySuppliers;
    private Integer summaryDistributionCenters;
    private Integer summaryQualityCertifications;

    public SupplyChainManufacturingDto() {}
    public SupplyChainManufacturingDto(String id, String facilityName, String facilityType, String streetAddress, String city, String stateRegion, String country, String pincodeZip, String productionCapacity, Integer employeeCount, String certifications, Boolean addressVerified, Integer totalFacilities, Integer verifiedAddresses, Integer countriesCount, List<String> manufacturingCapabilities, List<String> manufacturingCertifications, List<String> qualityCertifications, List<String> foodSafetyCertifications, List<String> regulatoryCertifications, List<String> sportsNutritionCertifications, List<String> sustainabilityCertifications, List<String> religiousCertifications, List<SupplierEntry> keySuppliers, Integer keySuppliersCount, Integer supplierCountriesCount, List<DistributionCenterEntry> distributionCenters, Integer distributionCentersCount, Integer distributionVerifiedAddresses, List<String> supplyChainTechnologySystems, List<String> sourcingStrategies, List<String> distributionModels, String leadTimesAndLogistics, String supplyChainChallengesAndRisks, String strategicPartnerships, Integer summaryManufacturingFacilities, Integer summaryKeySuppliers, Integer summaryDistributionCenters, Integer summaryQualityCertifications) {
        this.id = id;
        this.facilityName = facilityName;
        this.facilityType = facilityType;
        this.streetAddress = streetAddress;
        this.city = city;
        this.stateRegion = stateRegion;
        this.country = country;
        this.pincodeZip = pincodeZip;
        this.productionCapacity = productionCapacity;
        this.employeeCount = employeeCount;
        this.certifications = certifications;
        this.addressVerified = addressVerified;
        this.totalFacilities = totalFacilities;
        this.verifiedAddresses = verifiedAddresses;
        this.countriesCount = countriesCount;
        this.manufacturingCapabilities = manufacturingCapabilities;
        this.manufacturingCertifications = manufacturingCertifications;
        this.qualityCertifications = qualityCertifications;
        this.foodSafetyCertifications = foodSafetyCertifications;
        this.regulatoryCertifications = regulatoryCertifications;
        this.sportsNutritionCertifications = sportsNutritionCertifications;
        this.sustainabilityCertifications = sustainabilityCertifications;
        this.religiousCertifications = religiousCertifications;
        this.keySuppliers = keySuppliers;
        this.keySuppliersCount = keySuppliersCount;
        this.supplierCountriesCount = supplierCountriesCount;
        this.distributionCenters = distributionCenters;
        this.distributionCentersCount = distributionCentersCount;
        this.distributionVerifiedAddresses = distributionVerifiedAddresses;
        this.supplyChainTechnologySystems = supplyChainTechnologySystems;
        this.sourcingStrategies = sourcingStrategies;
        this.distributionModels = distributionModels;
        this.leadTimesAndLogistics = leadTimesAndLogistics;
        this.supplyChainChallengesAndRisks = supplyChainChallengesAndRisks;
        this.strategicPartnerships = strategicPartnerships;
        this.summaryManufacturingFacilities = summaryManufacturingFacilities;
        this.summaryKeySuppliers = summaryKeySuppliers;
        this.summaryDistributionCenters = summaryDistributionCenters;
        this.summaryQualityCertifications = summaryQualityCertifications;
    }
}