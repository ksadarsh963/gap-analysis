package com.example.fstpro.controller;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.example.fstpro.model.CoreValuesViewDTO;
import com.example.fstpro.model.EmployeeDetailsViewDTO;
import com.example.fstpro.model.EmployeeGapViewDTO;
import com.example.fstpro.model.GapAnalysis;
import com.example.fstpro.model.GapAnalysisFlow;
import com.example.fstpro.repository.CoreValuesRepository;
import com.example.fstpro.repository.FlowRepository;
import com.example.fstpro.repository.GapAnalysisRepository;
import com.example.fstpro.services.CustomUserDetail;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("adminBean")
@SessionScoped 
public class AdminBean implements Serializable{
    private Long selectedUnitId;
    private String selectedStatus;
    private String selectedRo;
    private String selectedYear;
    private List<EmployeeGapViewDTO> employeeList= new java.util.ArrayList<>();
    private Long selectedEmployeeId;
    private List<EmployeeDetailsViewDTO> empDetails = new java.util.ArrayList<>();
    private Long currentCpfNo;
    private String currentUserRole;
    private int accessLevel;
    private List<String> roList = new java.util.ArrayList<>();
    private List<CoreValuesViewDTO> coreValues;
    private List<String> yearList = new java.util.ArrayList<>();
    private String currYear = String.valueOf(java.time.Year.now().getValue());
    private String selectedLevel;


    @Autowired
    private FlowRepository flowRepo;

    @Autowired 
    private RepoService repoService;

    @Autowired 
    private CoreValuesRepository coreRepo;

    @Autowired 
    private GapAnalysisRepository gapAnalysisRepo;
    
    
    
    //filter table - universal
    public void filterData(){
      if(getCurrentUserRole().equals("ADMIN") || getCurrentUserRole().equals("HOHR")){
       employeeList = flowRepo.filterProg(selectedUnitId,selectedStatus,selectedRo,selectedYear,String.valueOf(java.time.Year.now().getValue()),selectedLevel);
      }
      else if(getCurrentUserRole().equals("RO")){
      currentCpfNo = getCurrentCpfNo();
      GapAnalysisFlow user = flowRepo.findById(currentCpfNo).orElse(null);
      String username = user.getEmpName();
      employeeList = flowRepo.roView(username,selectedStatus,selectedYear,String.valueOf(java.time.Year.now().getValue()));
      }
      else if(getCurrentUserRole().equals("UH")){
         employeeList = flowRepo.filterProg(getCurrentUnitId(),selectedStatus,selectedRo,selectedYear,String.valueOf(java.time.Year.now().getValue()),selectedLevel);
      }

    }
    public String totalView(Long reportSelectedUnitId,String reportSelectedLevel,String reportSelectedYear){
      this.selectedYear=reportSelectedYear;
      this.selectedUnitId = reportSelectedUnitId;
      this.selectedLevel=reportSelectedLevel;
      filterData();
      return "universal_dashboard?faces-redirect=true";
    }
    public void resetFilters(){
      this.selectedLevel=null;
      this.selectedRo=null;
      this.selectedStatus=null;
      this.selectedUnitId=null;
      this.selectedYear=null;
      filterData();
    }
    @PostConstruct 
    public void findYearList(){
      selectedYear = String.valueOf(java.time.Year.now().getValue());
      Long currYear = Long.valueOf(java.time.Year.now().getValue());
      yearList.clear();
      for(Long i=currYear;i>currYear-11;i--){
         yearList.add(""+i);
      }
    }


    //reporting officers list
    public void loadRoList(){
      this.selectedRo=null;
      if(getCurrentUserRole().equals("UH") && roList.isEmpty()){
         roList = flowRepo.findRoByUnitId(getCurrentUnitId());
      }
      else if(selectedUnitId!=null){
         roList = flowRepo.findRoByUnitId(selectedUnitId);
      }
      else{
         roList = flowRepo.findRoByUnitId(null);
      }
    }

    public Long getCurrentUnitId(){
         Long currentUnitId = flowRepo.findByCpfNo(getCurrentCpfNo());
         return currentUnitId;
      }


    
    public Long getCurrentCpfNo(){
      Authentication auth = SecurityContextHolder.getContext().getAuthentication();
      if(auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof CustomUserDetail){
         CustomUserDetail user = (CustomUserDetail) auth.getPrincipal();
         currentCpfNo = user.getCpfNo();
         return currentCpfNo;
      }
      return null;
   }
   public String getCurrentUserRole(){
      Authentication auth = SecurityContextHolder.getContext().getAuthentication();
      if(auth != null && auth.isAuthenticated()){
         currentUserRole = auth.getAuthorities().iterator().next().getAuthority();
         return currentUserRole.replace("ROLE_", "");
      }
      return null;
   }

   //EMP role view
   public void initEmployeeDetails(){
      if(getCurrentUserRole().equals("EMP")){
      this.selectedEmployeeId = getCurrentCpfNo();
         employeeDetailsScreen(selectedEmployeeId,selectedYear);
      }
   }

    
    //employee details table - universal
   public String employeeDetailsScreen(Long cpfNo,String selectedYear){
      this.selectedYear=selectedYear;
      this.selectedEmployeeId=cpfNo;
      empDetailsAccess();
      viewEmployeeDetails(cpfNo);
      viewEmployeeCoreValues(cpfNo);
      return "employee_details?faces-redirect=true";
   }
   public List<EmployeeDetailsViewDTO> viewEmployeeDetails(Long cpfNo){
      int presentYear = java.time.Year.now().getValue();
      List<String> prevYearList = new java.util.ArrayList<>();
      prevYearList.add(String.valueOf(presentYear-1));
      prevYearList.add(String.valueOf(presentYear-2));
      if(selectedYear.equals(String.valueOf(presentYear))){
      empDetails = flowRepo.userDetailsView(cpfNo,String.valueOf(selectedYear),prevYearList);
      }
      else{
         empDetails= gapAnalysisRepo.userDetailsView(cpfNo,selectedYear);
      }
      if( accessLevel != 4){
         empDetails.removeIf(dto -> !dto.getSelected());
   }
      return empDetails;
   }
   // core values view
   public List<CoreValuesViewDTO> viewEmployeeCoreValues(Long cpfNo){
      coreValues = coreRepo.findByCpfNo(cpfNo,selectedYear);
      if( accessLevel != 4){
         coreValues.removeIf(dto->!dto.getValueSelected());
      }
      return coreValues;
   }

   //reqlevel lists
   public void loadReqLevelList(EmployeeDetailsViewDTO dto){
      if(dto.getCurrLevel() != null && dto.getReqLevel() != null){
      if(dto.getCurrLevel() >= dto.getReqLevel()){
      dto.setReqLevel(null);
      }}
      else{
         dto.setReqLevel(null);
      }}
      public List<Long> renderReqLevelList(Long currLevel){
      if(currLevel == null){
         return  new java.util.ArrayList<>();
      }
      else{
      List<Long> reqLevelList = new java.util.ArrayList<>();
      for(Long i = currLevel + 1 ; i <= 5 ;i++){
         reqLevelList.add(i);
      }
      return reqLevelList;
   }
}

   //competency count
   public int selectedCount(){
      int count=0;
      if(empDetails == null){
         return 0;
      }
      else{
         for(EmployeeDetailsViewDTO dto:empDetails){
            if(dto.getSelected()){
               count++;
            }
         }
      }
      return count;
   }
   //core value selected count
   public int valueSelectedCount(){
      int count=0;
      if(coreValues == null){
         return 0;
      }
      else{
         for(CoreValuesViewDTO dto:coreValues){
            if(dto.getValueSelected()){
               count++;
            }
         }
         return count;
      }
   }

   //save data in db
   public void saveEmployeeData(){
      if(selectedCount()>3 || valueSelectedCount()>2){
         FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"Only three Competencies and two core values can be selected",""));
            return;}
      for(EmployeeDetailsViewDTO dto:empDetails){
         if(dto.getSelected()){
            if(dto.getCurrLevel() == null || dto.getReqLevel()==null){
               FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,"Please fill the required fields",""));
               return;
            }
         }
      }
      repoService.saveEmployeeCoreValues(coreValues,selectedEmployeeId);
      repoService.saveEmployeeGapAnalysis(empDetails,selectedEmployeeId);
      empDetailsAccess();
      viewEmployeeDetails(selectedEmployeeId);
      viewEmployeeCoreValues(selectedEmployeeId);
      FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,"Gap Analysis saved",""));
}

//delete record
public void deleteEmployeeData(){
   repoService.removeEmployeeRecord(coreValues,empDetails,selectedEmployeeId);
   empDetailsAccess();
      viewEmployeeDetails(selectedEmployeeId);
      viewEmployeeCoreValues(selectedEmployeeId);
      FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,"Employee Record Deleted",""));
}

//Manipulation access
public void empDetailsAccess(){
   if(getCurrentUserRole().equals("ADMIN")){
      this.accessLevel=1;
   }
   else if(getCurrentUserRole().equals("RO")){
      List<GapAnalysis> empData = gapAnalysisRepo.findByCpfNoAndAssignedYear(selectedEmployeeId,selectedYear);
      if(empData.isEmpty() && selectedYear.equals(String.valueOf(java.time.Year.now().getValue()))){
      this.accessLevel=4;
      }else{
         this.accessLevel=0;
      }
   }
   else if(getCurrentUserRole().equals("UH")){
      List<GapAnalysis> empData = gapAnalysisRepo.findByCpfNoAndAssignedYear(selectedEmployeeId,selectedYear);
      if(!empData.isEmpty()){
         if(empData.get(0).getStatus().equals("Approved"))
      this.accessLevel=3;
   }
   else{
      this.accessLevel=0;
   }
} else if(getCurrentUserRole().equals("HOHR")){
   this.accessLevel=2;
}
   else{
      this.accessLevel=0;
   }
}

//UH apprval
public void empApprove(){
   repoService.uhApprove(selectedEmployeeId);
   FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO,"Approved successfully",""));
   empDetailsAccess();
}

   public String getCurrYear() { return currYear; }
   
    public Long getSelectedUnitId() {return selectedUnitId;}
    public void setSelectedUnitId(Long selectedUnitId) {this.selectedUnitId = selectedUnitId;}

    public String getSelectedStatus() { return selectedStatus;}
    public void setSelectedStatus(String selectedStatus) { this.selectedStatus = selectedStatus;}

    public String getSelectedRo(){return selectedRo;}
    public void setSelectedRo(String selectedRo){this.selectedRo=selectedRo;}

    public String getSelectedYear(){return selectedYear;}
    public void setSelectedYear(String selectedYear){this.selectedYear=selectedYear;}

    public List<EmployeeGapViewDTO> getEmployeeList() {return employeeList;}
    public void setEmployeeList(List<EmployeeGapViewDTO> employeeList) {this.employeeList = employeeList;}

    public List<String> getRoList(){return roList;}
    public void setRoList(List<String> roList){this.roList=roList;}

    public List<String> getYearList(){return yearList;}
    public void setyearList(List<String> yearList){this.yearList=yearList;}

    public Long getSelectedEmployeeId(){return selectedEmployeeId;}
    public void setSelectedEmployeeId(Long selectedEmployeeId){this.selectedEmployeeId=selectedEmployeeId;}

    public List<EmployeeDetailsViewDTO> getEmpDetails() {return empDetails;}
    public void setEmpDetails(List<EmployeeDetailsViewDTO> empDetails) {this.empDetails = empDetails;}

    public int getAccessLevel(){return this.accessLevel;}
    public void setAccessLevel(int accessLevel){this.accessLevel=accessLevel;}

    public List<CoreValuesViewDTO> getCoreValues(){return coreValues;}
    public void setCoreValues(List<CoreValuesViewDTO> coreValues){this.coreValues=coreValues;}

    public String getSelectedLevel() {return selectedLevel;}
    public void setSelectedLevel(String selectedLevel) {this.selectedLevel = selectedLevel;}

}
