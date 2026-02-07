package com.beetloop.im.marketresearch.dto.response;


public class ResearchDevelopmentDto {
   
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

    public ResearchDevelopmentDto() {}
    public ResearchDevelopmentDto(String id, Integer clinicalTrialsAndStudiesCount, Double rdInvestmentPercentage, String innovationPipeline, String patentsAndIntellectualProperty, String rdFacilities, String researchPartnershipsAndCollaborations) {
        this.id = id;
        this.clinicalTrialsAndStudiesCount = clinicalTrialsAndStudiesCount;
        this.rdInvestmentPercentage = rdInvestmentPercentage;
        this.innovationPipeline = innovationPipeline;
        this.patentsAndIntellectualProperty = patentsAndIntellectualProperty;
        this.rdFacilities = rdFacilities;
        this.researchPartnershipsAndCollaborations = researchPartnershipsAndCollaborations;
    }
   
}




