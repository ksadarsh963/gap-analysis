package com.example.fstpro.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name="INSTP_TNA_GAP_ANALYSIS")
public class GapAnalysis {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "gap_gen")
    @SequenceGenerator(name = "gap_gen", sequenceName = "GAP_ANALYSIS_SEQ", allocationSize = 1)
    private Long analysisId;

    @Column(name="CPF_NO")
    private Long cpfNo;

    @Column(name="ASSIGNED_YEAR",nullable = false)
    private String assignedYear;

    @ManyToOne
    @JoinColumn(name="COMP_ID", referencedColumnName="COMP_ID")
    private Competency competency;

    @Column(name="CURR_LEVEL", nullable=false)
    private Long currLevel;

    @Column(name="REQ_LEVEL", nullable=false)
    private Long reqLevel;

    @Column(name="GAP")
    private Long gap;

    @Column(name="REPORTING_OFFICER")
    private String reportingOfficer;

    @Column(name="DESIGNITION")
    private String designation;

    @Column(name="UNIT_ID")
    private Long unitId;

    @Column(name="EMP_LEVEL")
    private String empLevel;

    @Column(name="EMP_NAME")
    private String empName;

    @Column(name="STATUS",nullable = false)
    private String status;

    public GapAnalysis() {}

    public Long getCpfNo() { return cpfNo; }
    public void setCpfNo(Long cpfNo) { this.cpfNo = cpfNo; }

    public Competency getCompetency() { return competency; }
    public void setCompetency(Competency competency) { this.competency = competency; }

    public Long getCurrLevel() { return currLevel; }
    public void setCurrLevel(Long currLevel) { this.currLevel = currLevel; }

    public Long getReqLevel() { return reqLevel; }
    public void setReqLevel(Long reqLevel) { this.reqLevel = reqLevel; }

    public Long getGap() { return gap; }
    public void setGap(Long gap) { this.gap = gap; }

    public Long getAnalysisId(){return analysisId;}
    public void setAnalysisId(Long analysisId){this.analysisId=analysisId;}

    public String getEmpName(){return empName;}
    public void setEmpName(String empName){this.empName=empName;}

    public Long getUnitId(){return unitId;}
    public void setUnitId(Long unitId){this.unitId=unitId;}

    public String getDesignation(){return designation;}
    public void setDesignation(String designation){this.designation=designation;}

    public String getReportingOfficer(){return reportingOfficer;}
    public void setReportingOfficer(String reportingOfficer){this.reportingOfficer=reportingOfficer;}

    public String getEmpLevel(){return empLevel;}
    public void setEmpLevel(String empLevel){this.empLevel=empLevel;}

    public String getAssignedYear(){return assignedYear;}
    public void setAssignedYear(String assignedYear){this.assignedYear=assignedYear;}

    public String getStatus(){return this.status;}
    public void setStatus(String status){this.status=status;}
}