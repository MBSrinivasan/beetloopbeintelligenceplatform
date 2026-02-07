package com.beetloop.im.marketresearch.dto.response;


import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.util.List;

@Document
public class RegulatoryComplianceDto {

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


    public RegulatoryComplianceDto() {}
    public RegulatoryComplianceDto(String id, List<String> operatingLicenses, List<String> qualityCertifications, List<String> foodSafetyCertifications, List<String> thirdPartyCertifications, List<String> organicCertifications, List<String> cleanLabelCertifications, List<String> dietSpecificCertifications, List<String> regulatoryCertifications, List<String> regulatoryAuthoritiesNorthAmerica, List<String> regulatoryAuthoritiesEurope, List<String> regulatoryAuthoritiesAsia, List<String> regulatoryAuthoritiesOceania, List<String> regulatoryAuthoritiesSouthAmerica, List<String> regulatoryAuthoritiesMiddleEast, String overallComplianceStatus, String keyRegistrationNumbers, String legalEntityName, String legalEntityType, String taxIdEinVatNumber) {
        this.id = id;
        this.operatingLicenses = operatingLicenses;
        this.qualityCertifications = qualityCertifications;
        this.foodSafetyCertifications = foodSafetyCertifications;
        this.thirdPartyCertifications = thirdPartyCertifications;
        this.organicCertifications = organicCertifications;
        this.cleanLabelCertifications = cleanLabelCertifications;
        this.dietSpecificCertifications = dietSpecificCertifications;
        this.regulatoryCertifications = regulatoryCertifications;
        this.regulatoryAuthoritiesNorthAmerica = regulatoryAuthoritiesNorthAmerica;
        this.regulatoryAuthoritiesEurope = regulatoryAuthoritiesEurope;
        this.regulatoryAuthoritiesAsia = regulatoryAuthoritiesAsia;
        this.regulatoryAuthoritiesOceania = regulatoryAuthoritiesOceania;
        this.regulatoryAuthoritiesSouthAmerica = regulatoryAuthoritiesSouthAmerica;
        this.regulatoryAuthoritiesMiddleEast = regulatoryAuthoritiesMiddleEast;
        this.overallComplianceStatus = overallComplianceStatus;
        this.keyRegistrationNumbers = keyRegistrationNumbers;
        this.legalEntityName = legalEntityName;
        this.legalEntityType = legalEntityType;
        this.taxIdEinVatNumber = taxIdEinVatNumber;
    }
}
