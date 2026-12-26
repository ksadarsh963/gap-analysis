package com.example.fstpro.model;

public class ReportsViewDTO {
    private String label;
    private String label2;
    private Long count;
    private Double doubleCount;

    public ReportsViewDTO(String label,String label2,Long count){this.label=label;this.label2=label2;this.count=count;}

    public ReportsViewDTO(String label,Long count){this.label=label;this.count=count;}

    public ReportsViewDTO(String label,Double doubleCount){
        this.label=label;
        if(doubleCount == null){
        this.doubleCount=doubleCount;}
        else{
            this.doubleCount =(Math.round(doubleCount * 100.0) / 100.0);
        }
    }

    public String getLabel(){return label;}
    public void setLabel(String label){this.label=label;}

    public String getLabel2(){return label2;}
    public void setLabel2(String label2){this.label2=label2;}

    public Long getCount(){return count;}
    public void setCount(Long count){this.count=count;}

    public Double getDoubleCount() {return doubleCount;}
    public void setDoubleCount(Double doubleCount) {this.doubleCount = doubleCount;}
}
