package com.example.fstpro.model;

public class EmployeeDetailsViewDTO{
    private Long cpfNo;
    private Long compId;
    private Long currLevel;
    private Long reqLevel;
    private Long gap;
    private boolean selected;
    private String status;
    private String compName;
    private String empName;
    private Long unitId;
    private String empLevel;
    private String reportingOfficer;
    private String designation;

    public EmployeeDetailsViewDTO(Long cpfNo,Long compId,Long currLevel,Long reqLevel,String status,String compName,String empName,Long unitId,String empLevel,String reportingOfficer,String designation){
        this.cpfNo=cpfNo;
        this.compId=compId;
        this.currLevel=currLevel;
        this.reqLevel=reqLevel;
        if(currLevel!=null || reqLevel!=null){
            this.selected=true;
        }else{
            this.selected=false;
        }
        recalculateGap();
        if(status==null){
            this.status="Pending Reporting officer Assigning";
        }
        else{
        this.status=status;
        }
        this.compName=compName;
        this.unitId=unitId;
        this.reportingOfficer=reportingOfficer;
        this.empLevel=empLevel;
        this.empName=empName;
        this.designation=designation;
    }

    public void recalculateGap(){
        if(this.reqLevel==null || this.currLevel==null){
            this.gap=null;
        }
        else{
        this.gap=this.reqLevel-this.currLevel; 
    }
    }

    public Long getCpfNo(){return cpfNo;}
    public void setCpfNo(Long crpfNo){this.cpfNo=crpfNo;}

    public Long getCompId(){return compId;}
    public void setCompId(Long compId){this.compId=compId;}

    public Long getCurrLevel(){return currLevel;}
    public void setCurrLevel(Long currLevel){this.currLevel=currLevel;recalculateGap();}

    public Long getReqLevel(){return reqLevel;}
    public void setReqLevel(Long reqLevel){this.reqLevel=reqLevel; recalculateGap();}

    public Long getGap(){
        recalculateGap();
        return this.gap;
        }
    public void setGap(Long gap){this.gap=gap;}

    public boolean getSelected(){return selected;}
    public void setSelected(boolean selected){this.selected=selected;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}

    public String getCompName(){return compName;}
    public void setCompName(String compName){this.compName=compName;}

    public String getEmpName(){return empName;}
    public void setEmpName(String empName){this.empName=empName;}

    public String getDesignation(){return designation;}
    public void setDesignation(String designation){this.designation=designation;}


    public Long getUnitId(){return unitId;}
    public void setUnitId(Long unitId){this.unitId=unitId;}

    public String getReportingOfficer(){return reportingOfficer;}
    public void setReportingOfficer(String reportingOfficer){this.reportingOfficer=reportingOfficer;}

    public String getEmpLevel(){return empLevel;}
    public void setEmpLevel(String empLevel){this.empLevel=empLevel;}


}
    

