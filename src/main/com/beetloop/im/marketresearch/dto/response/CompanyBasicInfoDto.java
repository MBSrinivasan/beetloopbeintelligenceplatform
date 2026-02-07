package com.beetloop.im.marketresearch.dto.response;

public class CompanyBasicInfoDto {
   
    private String id;
    private String companyName;      // 1.1 Required
    private String companyLogoUrl;    // 1.2 (URL after upload; PNG, JPG up to 2MB)
    private String country;           // 1.3 Required
    private String stateRegion;       // 1.4 Required
    private String city;              // 1.5 Required
    private String headquarters;      // 1.6 Auto-filled from Country/State/City
    private String website;           // 1.7
    private Integer foundedYear;      // 1.8
    private String email;             // 1.9
    private String phoneCountryCode; // 1.10 (e.g. "+1")
    private String phoneNumber;       // 1.10 (e.g. "(555) 123-4567")
    private String linkedInProfile;   // 1.11

    public CompanyBasicInfoDto() {}

    public CompanyBasicInfoDto(String id, String companyName, String companyLogoUrl,
                                String country, String stateRegion, String city,
                                String headquarters, String website, Integer foundedYear,
                                String email, String phoneCountryCode, String phoneNumber,
                                String linkedInProfile) {
                    this.id = id;
                    this.companyName = companyName;
                    this.companyLogoUrl = companyLogoUrl;
                    this.country = country;
                    this.stateRegion = stateRegion;
                    this.city = city;
                    this.headquarters = headquarters;
                    this.website = website;
                    this.foundedYear = foundedYear;
                    this.email = email;
                    this.phoneCountryCode = phoneCountryCode;
                    this.phoneNumber = phoneNumber;
                    this.linkedInProfile = linkedInProfile;
                    }

}




