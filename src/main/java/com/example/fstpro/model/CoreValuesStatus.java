package com.example.fstpro.model;

import jakarta.persistence.*;

@Entity 
@Table(name="INSTP_TNA_GAP_ANALYSIS_CORE_VALUES_STATUS")
public class CoreValuesStatus {
    
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="core_value_seq")
    @SequenceGenerator (name="core_value_seq",sequenceName = "CORE_VALUE_SEQ",allocationSize = 1)
    private Long valueStatusId;

    @Column(name="CPF_NO",nullable = false)
    private Long cpfNo;

    @Column(name="ASSIGNED_YEAR",nullable = false)
    private String assignedYear;

    @Column(name="CORE_VALUE",nullable = false)
    private String coreValue;

    public CoreValuesStatus(){}

    public Long getValueStatusId(){return valueStatusId;}

    public Long getCpfNo(){return cpfNo;}
    public void setCpfNo(Long cpfNo){this.cpfNo=cpfNo;}

    public String getCoreValue(){return coreValue;}
    public void setCoreValue(String coreValue){this.coreValue=coreValue;}

    public String getAssignedYear(){return assignedYear;}
    public void setAssignedYear(String assignedYear){this.assignedYear=assignedYear;}

}
