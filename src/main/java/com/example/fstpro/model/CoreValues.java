package com.example.fstpro.model;

import jakarta.persistence.*;

@Entity 
@Table(name="INSTP_TNA_GAP_ANALYSIS_CORE_VALUES")
public class CoreValues {
    
    @Id
    @Column(name="VALUE_ID",nullable = false)
    private Long valueId;

    @Column(name="ACRONYM",nullable = false)
    private String acronym;

    @Column(name="CORE_VALUE",nullable = false)
    private String coreValue;

    @Column(name="BEHAVIORAL_INDICATORS",nullable = false)
    private String definition;

    public CoreValues(){}

    public Long getValueId(){return valueId;}
    public void setValueId(Long valueId){this.valueId=valueId;}

    public String getAcronym(){return acronym;}
    public void setAcronym(String acronym){this.acronym=acronym;}

    public String getCoreValue(){return coreValue;}
    public void setCoreValue(String coreValue){this.coreValue=coreValue;}

    public String getDefinition(){return definition;}
    public void setDefinition(String definition){this.definition=definition;}

}
