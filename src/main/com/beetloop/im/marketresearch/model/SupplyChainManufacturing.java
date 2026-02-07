package com.beetloop.im.marketresearch.model;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.List;

@Document
public class SupplyChainManufacturing {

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

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getFacilityName() { return facilityName; }
    public void setFacilityName(String facilityName) { this.facilityName = facilityName; }
    public String getFacilityType() { return facilityType; }
    public void setFacilityType(String facilityType) { this.facilityType = facilityType; }
    public String getStreetAddress() { return streetAddress; }
    public void setStreetAddress(String streetAddress) { this.streetAddress = streetAddress; }
    public String getCity() { return city; }

    public String getStateRegion() { return stateRegion; }
    public void setStateRegion(String stateRegion) { this.stateRegion = stateRegion; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getPincodeZip() { return pincodeZip; }
    public void setPincodeZip(String pincodeZip) { this.pincodeZip = pincodeZip; }
    public String getProductionCapacity() { return productionCapacity; }
    public void setProductionCapacity(String productionCapacity) { this.productionCapacity = productionCapacity; }
    public Integer getEmployeeCount() { return employeeCount; }
    public void setEmployeeCount(Integer employeeCount) { this.employeeCount = employeeCount; }
    public String getCertifications() { return certifications; }
    public void setCertifications(String certifications) { this.certifications = certifications; }
    public Boolean getAddressVerified() { return addressVerified; }
    public void setAddressVerified(Boolean addressVerified) { this.addressVerified = addressVerified; }
    public Integer getTotalFacilities() { return totalFacilities; }
    public void setTotalFacilities(Integer totalFacilities) { this.totalFacilities = totalFacilities; }
    public Integer getVerifiedAddresses() { return verifiedAddresses; }
    public void setVerifiedAddresses(Integer verifiedAddresses) { this.verifiedAddresses = verifiedAddresses; }
    public Integer getCountriesCount() { return countriesCount; }
    public void setCountriesCount(Integer countriesCount) { this.countriesCount = countriesCount; }
    public List<String> getManufacturingCapabilities() { return manufacturingCapabilities; }
    public void setManufacturingCapabilities(List<String> manufacturingCapabilities) { this.manufacturingCapabilities = manufacturingCapabilities; }
    public List<String> getManufacturingCertifications() { return manufacturingCertifications; }
    public void setManufacturingCertifications(List<String> manufacturingCertifications) { this.manufacturingCertifications = manufacturingCertifications; }
    public List<String> getQualityCertifications() { return qualityCertifications; }
    public void setQualityCertifications(List<String> qualityCertifications) { this.qualityCertifications = qualityCertifications; }
    public List<String> getFoodSafetyCertifications() { return foodSafetyCertifications; }
    public void setFoodSafetyCertifications(List<String> foodSafetyCertifications) { this.foodSafetyCertifications = foodSafetyCertifications; }
    public List<String> getRegulatoryCertifications() { return regulatoryCertifications; }
    public void setRegulatoryCertifications(List<String> regulatoryCertifications) { this.regulatoryCertifications = regulatoryCertifications; }
    public List<String> getSportsNutritionCertifications() { return sportsNutritionCertifications; }
    public void setSportsNutritionCertifications(List<String> sportsNutritionCertifications) { this.sportsNutritionCertifications = sportsNutritionCertifications; }
    public List<String> getSustainabilityCertifications() { return sustainabilityCertifications; }
    public void setSustainabilityCertifications(List<String> sustainabilityCertifications) { this.sustainabilityCertifications = sustainabilityCertifications; }
    public List<String> getReligiousCertifications() { return religiousCertifications; }
    public void setReligiousCertifications(List<String> religiousCertifications) { this.religiousCertifications = religiousCertifications; }
    public List<SupplierEntry> getKeySuppliers() { return keySuppliers; }
    public void setKeySuppliers(List<SupplierEntry> keySuppliers) { this.keySuppliers = keySuppliers; }
    public Integer getKeySuppliersCount() { return keySuppliersCount; } 
    public void setKeySuppliersCount(Integer keySuppliersCount) { this.keySuppliersCount = keySuppliersCount; }
    public Integer getSupplierCountriesCount() { return supplierCountriesCount; }
    public void setSupplierCountriesCount(Integer supplierCountriesCount) { this.supplierCountriesCount = supplierCountriesCount; }
    public List<DistributionCenterEntry> getDistributionCenters() { return distributionCenters; }
    public void setDistributionCenters(List<DistributionCenterEntry> distributionCenters) { this.distributionCenters = distributionCenters; }
    public Integer getDistributionCentersCount() { return distributionCentersCount; }
    public void setDistributionCentersCount(Integer distributionCentersCount) { this.distributionCentersCount = distributionCentersCount; }
    public Integer getDistributionVerifiedAddresses() { return distributionVerifiedAddresses; }
    public void setDistributionVerifiedAddresses(Integer distributionVerifiedAddresses) { this.distributionVerifiedAddresses = distributionVerifiedAddresses; }
    public List<String> getSupplyChainTechnologySystems() { return supplyChainTechnologySystems; }
    public void setSupplyChainTechnologySystems(List<String> supplyChainTechnologySystems) { this.supplyChainTechnologySystems = supplyChainTechnologySystems; }
    public List<String> getSourcingStrategies() { return sourcingStrategies; }
    public void setSourcingStrategies(List<String> sourcingStrategies) { this.sourcingStrategies = sourcingStrategies; }
    public List<String> getDistributionModels() { return distributionModels; }
    public void setDistributionModels(List<String> distributionModels) { this.distributionModels = distributionModels; }
    public String getLeadTimesAndLogistics() { return leadTimesAndLogistics; }
    public void setLeadTimesAndLogistics(String leadTimesAndLogistics) { this.leadTimesAndLogistics = leadTimesAndLogistics; }
    public String getSupplyChainChallengesAndRisks() { return supplyChainChallengesAndRisks; }
    public void setSupplyChainChallengesAndRisks(String supplyChainChallengesAndRisks) { this.supplyChainChallengesAndRisks = supplyChainChallengesAndRisks; }
    public String getStrategicPartnerships() { return strategicPartnerships; }
    public void setStrategicPartnerships(String strategicPartnerships) { this.strategicPartnerships = strategicPartnerships; }
    public Integer getSummaryManufacturingFacilities() { return summaryManufacturingFacilities; }
    public void setSummaryManufacturingFacilities(Integer summaryManufacturingFacilities) { this.summaryManufacturingFacilities = summaryManufacturingFacilities; }
    public Integer getSummaryKeySuppliers() { return summaryKeySuppliers; }             
    public void setSummaryKeySuppliers(Integer summaryKeySuppliers) { this.summaryKeySuppliers = summaryKeySuppliers; }
    public Integer getSummaryDistributionCenters() { return summaryDistributionCenters; }
    public void setSummaryDistributionCenters(Integer summaryDistributionCenters) { this.summaryDistributionCenters = summaryDistributionCenters; }
    public Integer getSummaryQualityCertifications() { return summaryQualityCertifications; }
    public void setSummaryQualityCertifications(Integer summaryQualityCertifications) { this.summaryQualityCertifications = summaryQualityCertifications; }   
}
