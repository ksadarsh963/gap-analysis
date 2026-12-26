package com.example.fstpro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "INSTP_TNA_COMP_BAND_MAP")
@IdClass(CompBandMapId.class)
public class CompBandMap {

    @Id
    @Column(name = "COMP_ID")
    private Long compId;

    @Id
    @Column(name = "BAND_ID")
    private String bandId;

    public Long getCompId() {
        return compId;
    }

    public void setCompId(Long compId) {
        this.compId = compId;
    }

    public String getBandId() {
        return bandId;
    }

    public void setBandId(String bandId) {
        this.bandId = bandId;
    }
}