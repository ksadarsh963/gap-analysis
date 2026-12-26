package com.example.fstpro.model;

import jakarta.persistence.*;
import jakarta.persistence.Id;

@Entity 
@Table(name="INSTP_TNA_GAP_ANALYSIS_CBAND")
public class BandLevel {

     @Id
     @Column(name="ID")
     private Long id;

     @Column(name="BAND_ID")
     private String bandId;

     @Column(name="empLevel")
     private String empLevel;

     public BandLevel(){}

     public Long getId(){return id;}
     public void setId(Long id){this.id=id;}

     public String getBandId(){return this.bandId;}
     public void setBandId(String bandId){this.bandId=bandId;}

     public String getEmpLevel(){return this.empLevel;}
     public void setEmpLevel(String empLevel){this.empLevel=empLevel;}
}
