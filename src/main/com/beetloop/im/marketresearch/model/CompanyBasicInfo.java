package com.beetloop.im.marketresearch.model;

public class CompanyBasicInfo {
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
    private String linkedInProfile;


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    
    public String getCompanyLogoUrl() { return companyLogoUrl; }
    public void setCompanyLogoUrl(String companyLogoUrl) { this.companyLogoUrl = companyLogoUrl; }
    
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    
    public String getStateRegion() { return stateRegion; }
    public void setStateRegion(String stateRegion) { this.stateRegion = stateRegion; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    public String getHeadquarters() { return headquarters; }
    public void setHeadquarters(String headquarters) { this.headquarters = headquarters; }
    
    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }
    
    public Integer getFoundedYear() { return foundedYear; }
    public void setFoundedYear(Integer foundedYear) { this.foundedYear = foundedYear; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhoneCountryCode() { return phoneCountryCode; }
    public void setPhoneCountryCode(String phoneCountryCode) { this.phoneCountryCode = phoneCountryCode; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getLinkedInProfile() { return linkedInProfile; }
    public void setLinkedInProfile(String linkedInProfile) { this.linkedInProfile = linkedInProfile; }

}
