package com.beetloop.im.marketresearch.model;

import com.beetloop.im.marketresearch.dto.response.DropdownDto;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.List;

@Document
public class RegulatoryCompliance {

    @Id
    @Field(targetType = FieldType.STRING)
    private String id;

    
    // 8.1 Operating Licenses (multi-select)
    private List<String> operatingLicenses;

    // 8.2 Quality & Safety Certifications – by category

    // Quality (GMP, ISO 9001)
    private List<String> qualityCertifications;

    // Food Safety (ISO 22000, HACCP, BRC Food Safety, FSSC 22000, SQF)
    private List<String> foodSafetyCertifications;

    // Third Party (NSF Certified, Informed Choice, Informed Sport, USP Verified, ConsumerLab Approved)
    private List<String> thirdPartyCertifications;

    // Organic (USDA Organic, EU Organic)
    private List<String> organicCertifications;

    // Clean Label (Non-GMO Project Verified)
    private List<String> cleanLabelCertifications;

    // Diet Specific (Vegan, Kosher, Halal, Gluten-Free Certified)
    private List<String> dietSpecificCertifications;

    // Regulatory (FDA Registered Facility, FDA NDI Notification)
    private List<String> regulatoryCertifications;

    // 8.3 Regulatory Authorities – by region

    // North America (FDA, Health Canada, COFEPRIS)
    private List<String> regulatoryAuthoritiesNorthAmerica;

    // Europe (EFSA, MHRA)
    private List<String> regulatoryAuthoritiesEurope;

    // Asia (FSSAI, NMPA, MFDS, PMDA)
    private List<String> regulatoryAuthoritiesAsia;

    // Oceania (TGA)
    private List<String> regulatoryAuthoritiesOceania;

    // South America (ANVISA)
    private List<String> regulatoryAuthoritiesSouthAmerica;

    // Middle East (SFDA)
    private List<String> regulatoryAuthoritiesMiddleEast;

    // 8.4 Overall Compliance Status (select)
    private String overallComplianceStatus;

    // 8.5 Key Registration Numbers (text)
    private String keyRegistrationNumbers;

    // 8.6 Legal Entity Details

    // Legal Entity Name (text)
    private String legalEntityName;

    // Legal Entity Type (select)
    private String legalEntityType;

    // Tax ID / EIN / VAT Number (text)
    private String taxIdEinVatNumber;


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<String> getOperatingLicenses() { return operatingLicenses; }
    public void setOperatingLicenses(List<String> operatingLicenses) { this.operatingLicenses = operatingLicenses; }
    public List<String> getQualityCertifications() { return qualityCertifications; }
    public void setQualityCertifications(List<String> qualityCertifications) { this.qualityCertifications = qualityCertifications; }
    public List<String> getFoodSafetyCertifications() { return foodSafetyCertifications; }
    public void setFoodSafetyCertifications(List<String> foodSafetyCertifications) { this.foodSafetyCertifications = foodSafetyCertifications; }
    public List<String> getThirdPartyCertifications() { return thirdPartyCertifications; }

    public List<String> getOrganicCertifications() { return organicCertifications; }
    public void setOrganicCertifications(List<String> organicCertifications) { this.organicCertifications = organicCertifications; }
    public List<String> getCleanLabelCertifications() { return cleanLabelCertifications; }
    public void setCleanLabelCertifications(List<String> cleanLabelCertifications) { this.cleanLabelCertifications = cleanLabelCertifications; }
    public List<String> getDietSpecificCertifications() { return dietSpecificCertifications; }
    public void setDietSpecificCertifications(List<String> dietSpecificCertifications) { this.dietSpecificCertifications = dietSpecificCertifications; }
    public List<String> getRegulatoryCertifications() { return regulatoryCertifications; }
    public void setRegulatoryCertifications(List<String> regulatoryCertifications) { this.regulatoryCertifications = regulatoryCertifications; }
    public List<String> getRegulatoryAuthoritiesNorthAmerica() { return regulatoryAuthoritiesNorthAmerica; }
    public void setRegulatoryAuthoritiesNorthAmerica(List<String> regulatoryAuthoritiesNorthAmerica) { this.regulatoryAuthoritiesNorthAmerica = regulatoryAuthoritiesNorthAmerica; }
    public List<String> getRegulatoryAuthoritiesEurope() { return regulatoryAuthoritiesEurope; }
    public void setRegulatoryAuthoritiesEurope(List<String> regulatoryAuthoritiesEurope) { this.regulatoryAuthoritiesEurope = regulatoryAuthoritiesEurope; }
    public List<String> getRegulatoryAuthoritiesAsia() { return regulatoryAuthoritiesAsia; }
    public void setRegulatoryAuthoritiesAsia(List<String> regulatoryAuthoritiesAsia) { this.regulatoryAuthoritiesAsia = regulatoryAuthoritiesAsia; }
    public List<String> getRegulatoryAuthoritiesOceania() { return regulatoryAuthoritiesOceania; }
    public void setRegulatoryAuthoritiesOceania(List<String> regulatoryAuthoritiesOceania) { this.regulatoryAuthoritiesOceania = regulatoryAuthoritiesOceania; }
    public List<String> getRegulatoryAuthoritiesSouthAmerica() { return regulatoryAuthoritiesSouthAmerica; }
    public void setRegulatoryAuthoritiesSouthAmerica(List<String> regulatoryAuthoritiesSouthAmerica) { this.regulatoryAuthoritiesSouthAmerica = regulatoryAuthoritiesSouthAmerica; }
    public List<String> getRegulatoryAuthoritiesMiddleEast() { return regulatoryAuthoritiesMiddleEast; }
    public void setRegulatoryAuthoritiesMiddleEast(List<String> regulatoryAuthoritiesMiddleEast) { this.regulatoryAuthoritiesMiddleEast = regulatoryAuthoritiesMiddleEast; }
    public String getOverallComplianceStatus() { return overallComplianceStatus; }
    public void setOverallComplianceStatus(String overallComplianceStatus) { this.overallComplianceStatus = overallComplianceStatus; }
    public String getKeyRegistrationNumbers() { return keyRegistrationNumbers; }
    public void setKeyRegistrationNumbers(String keyRegistrationNumbers) { this.keyRegistrationNumbers = keyRegistrationNumbers; }
    public String getLegalEntityName() { return legalEntityName; }
    public void setLegalEntityName(String legalEntityName) { this.legalEntityName = legalEntityName; }
    public String getLegalEntityType() { return legalEntityType; }
    public void setLegalEntityType(String legalEntityType) { this.legalEntityType = legalEntityType; }
    public String getTaxIdEinVatNumber() { return taxIdEinVatNumber; }
    public void setTaxIdEinVatNumber(String taxIdEinVatNumber) { this.taxIdEinVatNumber = taxIdEinVatNumber; }
}
