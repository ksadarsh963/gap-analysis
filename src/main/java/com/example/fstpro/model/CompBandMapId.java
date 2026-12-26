package com.example.fstpro.model;

import java.io.Serializable;
import java.util.Objects;

public class CompBandMapId implements Serializable {
    private Long compId;
    private String bandId;

    public CompBandMapId(){}

    @Override 
    public boolean equals(Object o){
        if(this == o){
            return true;
        }
        else if(o==null || getClass() != o.getClass()){
            return false;
        }
        CompBandMapId that = (CompBandMapId) o;
        return Objects.equals(compId, that.compId) && Objects.equals(bandId, that.bandId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(compId, bandId);
    }
}
