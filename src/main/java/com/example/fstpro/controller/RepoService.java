package com.example.fstpro.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.fstpro.model.CoreValuesStatus;
import com.example.fstpro.model.CoreValuesViewDTO;
import com.example.fstpro.model.EmployeeDetailsViewDTO;
import com.example.fstpro.model.GapAnalysis;
import com.example.fstpro.repository.CompRepository;
import com.example.fstpro.repository.CoreValuesStatusRepository;
import com.example.fstpro.repository.GapAnalysisRepository;

import jakarta.transaction.Transactional;

@Service 
public class RepoService {

    
    @Autowired 
    private GapAnalysisRepository gapAnalysisRepo;

    @Autowired
    private CompRepository compRepo;

    @Autowired 
    private CoreValuesStatusRepository coreStatusRepo;

    public String getCurrentUserRole(){
      Authentication auth = SecurityContextHolder.getContext().getAuthentication();
      if(auth != null && auth.isAuthenticated()){
         String currentUserRole = auth.getAuthorities().iterator().next().getAuthority();
         return currentUserRole.replace("ROLE_", "");
      }
      return null;
   }
   
    @Transactional 
    public void saveEmployeeGapAnalysis(List<EmployeeDetailsViewDTO> empDetails,Long cpfNo){
      for(EmployeeDetailsViewDTO dto:empDetails){
         Optional<GapAnalysis> empCheck = gapAnalysisRepo.findByCpfNoAndCompetencyCompId(dto.getCpfNo(),dto.getCompId(),String.valueOf(java.time.Year.now().getValue()));
         if(!empCheck.isPresent() && dto.getSelected()){
            GapAnalysis newRecord = new GapAnalysis();
            newRecord.setCpfNo(dto.getCpfNo());
            newRecord.setCompetency(compRepo.getReferenceById(dto.getCompId()));
            newRecord.setCurrLevel(dto.getCurrLevel());
            newRecord.setReqLevel(dto.getReqLevel());
            newRecord.setGap(dto.getGap());
            newRecord.setEmpName(dto.getEmpName());
            newRecord.setUnitId(dto.getUnitId());
            newRecord.setDesignation(dto.getDesignation());
            newRecord.setEmpLevel(dto.getEmpLevel());
            newRecord.setReportingOfficer(dto.getReportingOfficer());
            newRecord.setAssignedYear(String.valueOf(java.time.Year.now().getValue()));
            newRecord.setStatus("Approved");
            gapAnalysisRepo.save(newRecord);
         }
         
      }
      
   }

   @Transactional 
   public void uhApprove(Long cpfNo){
      gapAnalysisRepo.updateStatus("Approved ",cpfNo);
   }

   @Transactional 
   public void saveEmployeeCoreValues(List<CoreValuesViewDTO> coreValues,Long cpfNo){
      for(CoreValuesViewDTO dto:coreValues){
         Optional<CoreValuesStatus> empCheck = coreStatusRepo.findByCpfNoAndCoreValue(cpfNo,dto.getCoreValue(),String.valueOf(java.time.Year.now().getValue()));
          if(!empCheck.isPresent() && dto.getValueSelected()){
            CoreValuesStatus newRecord = new CoreValuesStatus() ;
            newRecord.setAssignedYear(String.valueOf(java.time.Year.now().getValue()));
            newRecord.setCoreValue(dto.getCoreValue());
            newRecord.setCpfNo(cpfNo);
            coreStatusRepo.save(newRecord);
         }
      }
   }

   @Transactional 
   public void removeEmployeeRecord(List<CoreValuesViewDTO> coreValues,List<EmployeeDetailsViewDTO> empDetails,Long cpfNo){
      for(EmployeeDetailsViewDTO dto:empDetails){
         Optional<GapAnalysis> empCheck = gapAnalysisRepo.findByCpfNoAndCompetencyCompId(dto.getCpfNo(),dto.getCompId(),String.valueOf(java.time.Year.now().getValue()));
         if(empCheck.isPresent() && dto.getSelected()){
         GapAnalysis existing = empCheck.get();
         gapAnalysisRepo.delete(existing);
         }
      }

      for(CoreValuesViewDTO dto:coreValues){
         Optional<CoreValuesStatus> emp = coreStatusRepo.findByCpfNoAndCoreValue(cpfNo, dto.getCoreValue(),String.valueOf(java.time.Year.now().getValue()));
         if(emp.isPresent() && dto.getValueSelected()){
            CoreValuesStatus existing = emp.get();
            coreStatusRepo.delete(existing);
         }
      }
   }
}
