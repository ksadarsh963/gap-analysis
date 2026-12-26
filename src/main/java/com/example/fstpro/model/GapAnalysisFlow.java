package com.example.fstpro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity 
@Table(name="INSTP_TNA_GAP_ANALYSIS_FLOW")
public class GapAnalysisFlow{
    @Id
    @Column(name="CPF_NO",nullable=false) 
    private Long cpfNo;

    @Column(name="EMP_NAME")
    private String empName;

    @Column(name="EMP_ROLE",nullable=false)
    private String role;

    @Column(name="REPORTING_OFFICER")
    private String reportingOfficer;

    @Column(name="UNIT_ID",nullable=false)
    private Long unitId;

    @Column(name="EMP_LEVEL",nullable=false)
    private String empLevel;

    @Column(name="DESIGNATION")
    private String designation;


    public GapAnalysisFlow(){}



    public GapAnalysisFlow(Long cpfNo,String role,Long unitId,String reportingOfficer,String empLevel,String designation,String empName){
        this.cpfNo=cpfNo;
        this.role=role;
        this.unitId=unitId;
        this.reportingOfficer=reportingOfficer;
        this.empLevel=empLevel;
        this.empName=empName;
        this.designation=designation;
    }

    public Long getCpfNo(){return cpfNo;}
    public void setCpfNo(Long cpfNo){this.cpfNo=cpfNo;}

    public String getRole(){return role;}
    public void setRole(String role){this.role=role;}

    public Long getUnitId(){return unitId;}
    public void setUnitId(Long unitId){this.unitId=unitId;}

    public String getReportingOfficer(){return reportingOfficer;}
    public void setReportingOfficer(String reportingOfficer){this.reportingOfficer=reportingOfficer;}

    public String getEmpLevel(){return empLevel;}
    public void setEmpLevel(String empLevel){this.empLevel=empLevel;}

    public String getEmpName(){return empName;}
    public void setEmpName(String empName){this.empName=empName;}

    public String getDesignation(){return designation;}
    public void setDesignation(String designation){this.designation=designation;}


}

