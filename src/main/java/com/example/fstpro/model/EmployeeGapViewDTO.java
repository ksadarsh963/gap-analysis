package com.example.fstpro.model;

public class EmployeeGapViewDTO {
    private Long cpfNo;
    private Long unitId;
    private String role;
    private String reportingOfficer;
    private String status;
    private String designation;
    private String empName;
    private String empLevel;

    public EmployeeGapViewDTO(Long cpfNo,Long unitId,String role,String reportingOfficer,String status,String designation,String empName,String empLevel){
        this.cpfNo=cpfNo;
        this.unitId=unitId;
        this.role=role;
        this.reportingOfficer=reportingOfficer;
        if(status==null){
            this.status="Pending Reporting officer Assigning";
        }
        else{
        this.status=status;
        }
        this.designation=designation;
        this.empName=empName;
        this.empLevel=empLevel;
    }


    public Long getCpfNo(){return cpfNo;}
    public void setCpfNo(Long cpfNo){this.cpfNo=cpfNo;}

    public Long getUnitId(){return unitId;}
    public void setUnitId(Long unitId){this.unitId=unitId;}

    public String getRole(){return role;}
    public void setRole(String role){this.role=role;}

    public String getReportingOfficer(){return reportingOfficer;}
    public void setReportingOfficer(String reportingOfficer){this.reportingOfficer=reportingOfficer;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}

    public String getDesignation(){return designation;}
    public void setDesignation(String designation){this.designation=designation;}

    public String getEmpName(){return empName;}
    public void setEmpName(String empName){this.empName=empName;}

    public String getEmpLevel(){return empLevel;}
    public void setEmpLevel(String empLevel){this.empLevel=empLevel;}
    
}
