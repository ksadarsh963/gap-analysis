package com.example.fstpro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="INSTP_TNA_COMPETENCY")
public class Competency {
    
    @Id
    @Column(name="COMP_ID")
    private Long compId;

    @Column(name="COMP_NAME")
    private String compName;

    public Competency() {}

    public Long getCompId() { return compId; }
    public void setCompId(Long compId) { this.compId = compId; }

    public String getCompName(){return compName;}
    public void setCompName(String compName){this.compName=compName;}
}