package com.beetloop.im.marketresearch.model;


public class ResearchDevelopment {
   
    private String id;

    // 6.1 Clinical Trials & Studies
    private Integer clinicalTrialsAndStudiesCount;

    // 6.2 R&D Investment (% of Revenue)
    private Double rdInvestmentPercentage;

    // 6.3 Innovation Pipeline (text)
    private String innovationPipeline;

    // 6.4 Patents & Intellectual Property (text)
    private String patentsAndIntellectualProperty;

    // 6.5 R&D Facilities (text)
    private String rdFacilities;

    // 6.6 Research Partnerships & Collaborations (text)
    private String researchPartnershipsAndCollaborations;   

   
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Integer getClinicalTrialsAndStudiesCount() { return clinicalTrialsAndStudiesCount; }
    public void setClinicalTrialsAndStudiesCount(Integer clinicalTrialsAndStudiesCount) { this.clinicalTrialsAndStudiesCount = clinicalTrialsAndStudiesCount; }
    public Double getRdInvestmentPercentage() { return rdInvestmentPercentage; }
    public void setRdInvestmentPercentage(Double rdInvestmentPercentage) { this.rdInvestmentPercentage = rdInvestmentPercentage; }
    public String getInnovationPipeline() { return innovationPipeline; }
    public void setInnovationPipeline(String innovationPipeline) { this.innovationPipeline = innovationPipeline; }
    public String getPatentsAndIntellectualProperty() { return patentsAndIntellectualProperty; }
    public void setPatentsAndIntellectualProperty(String patentsAndIntellectualProperty) { this.patentsAndIntellectualProperty = patentsAndIntellectualProperty; }
    public String getRdFacilities() { return rdFacilities; }
    public void setRdFacilities(String rdFacilities) { this.rdFacilities = rdFacilities; }
    public String getResearchPartnershipsAndCollaborations() { return researchPartnershipsAndCollaborations; }
    public void setResearchPartnershipsAndCollaborations(String researchPartnershipsAndCollaborations) { this.researchPartnershipsAndCollaborations = researchPartnershipsAndCollaborations; }
}




