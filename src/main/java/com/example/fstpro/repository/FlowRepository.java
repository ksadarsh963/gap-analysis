package com.example.fstpro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.fstpro.model.GapAnalysisFlow;
import com.example.fstpro.model.ReportsViewDTO;
import com.example.fstpro.model.EmployeeDetailsViewDTO;
import com.example.fstpro.model.EmployeeGapViewDTO;

@Repository 
public interface FlowRepository extends JpaRepository<GapAnalysisFlow,Long> {
    @Query("SELECT DISTINCT new com.example.fstpro.model.EmployeeGapViewDTO(f.cpfNo,f.unitId,f.role,f.reportingOfficer,g.status,f.designation,f.empName,f.empLevel) "+"FROM GapAnalysisFlow f " +"LEFT JOIN GapAnalysis g " + "ON f.cpfNo=g.cpfNo " + "AND g.assignedYear=:year " +  "WHERE(:unitId IS NULL OR f.unitId=:unitId) "+"AND(:status IS NULL OR COALESCE(g.status, 'Pending Reporting officer Assigning')=:status) " + "AND(:reportingOfficer IS NULL OR f.reportingOfficer=:reportingOfficer) " + "AND(f.role='EMP')" + " AND( :year=:currYear OR g.assignedYear IS NOT NULL) " + "AND(:selectedLevel IS NULL OR f.empLevel=:selectedLevel) ")
    List<EmployeeGapViewDTO> filterProg(@Param("unitId") Long unitId,@Param("status") String status,@Param("reportingOfficer") String reportingOfficer,@Param("year") String year,@Param("currYear") String currYear,@Param("selectedLevel") String selectedLevel);
        
    @Query("SELECT DISTINCT new com.example.fstpro.model.EmployeeGapViewDTO(f.cpfNo,f.unitId,f.role,f.reportingOfficer,g.status,f.designation,f.empName,f.empLevel) "+"FROM GapAnalysisFlow f " +"LEFT JOIN GapAnalysis g " + "ON f.cpfNo=g.cpfNo " + "AND g.assignedYear=:assignedYear " + "WHERE(f.role='EMP') " + "AND f.reportingOfficer=:reportingOfficer " + "AND(:status IS NULL OR COALESCE(g.status, 'Pending Reporting officer Assigning')=:status)" + " AND (:assignedYear = :currYear OR g.assignedYear IS NOT NULL)")
    List<EmployeeGapViewDTO> roView(@Param("reportingOfficer") String reportingOfficer,@Param("status") String status,@Param("assignedYear") String assignedYear,@Param("currYear") String currYear);
    
    @Query("SELECT DISTINCT new com.example.fstpro.model.EmployeeDetailsViewDTO(f.cpfNo,c.compId,g.currLevel,g.reqLevel,g.status,c.compName,f.empName,f.unitId,f.empLevel,f.reportingOfficer,f.designation) " + "FROM GapAnalysisFlow f " + "LEFT JOIN BandLevel b ON f.empLevel=b.empLevel " + "LEFT JOIN CompBandMap m on b.bandId=m.bandId " + "LEFT JOIN  Competency c ON m.compId=c.compId " + "LEFT JOIN GapAnalysis g ON f.cpfNo=g.cpfNo " + "AND g.assignedYear=:assignedYear " + "AND c.compId=g.competency.compId "  +"WHERE f.cpfNo=:cpfNo " + "AND ( c.compId NOT IN (SELECT prev.competency.compId FROM GapAnalysis prev WHERE prev.cpfNo=:cpfNo AND prev.assignedYear IN (:prevYearList))) " )
    List<EmployeeDetailsViewDTO> userDetailsView(@Param("cpfNo") Long cpfNo,@Param("assignedYear") String assignedYear,@Param("prevYearList") List<String> prevYearList);
    
    @Query("SELECT f.unitId " + "FROM GapAnalysisFlow f " + "WHERE f.cpfNo=:cpfNo ")
    Long findByCpfNo(Long cpfNo);

    Optional<GapAnalysisFlow> findById(Long cpfNo);

    @Query("SELECT DISTINCT f.reportingOfficer FROM GapAnalysisFlow f " + " WHERE (:unitId IS NULL OR f.unitId=:unitId )" + " AND( f.role='EMP')")
    List<String> findRoByUnitId(@Param("unitId") Long unitId);

    @Query("SELECT COUNT(cpfNo) FROM GapAnalysisFlow f WHERE f.role='EMP'")
    Long findEmpCount();

    @Query("SELECT DISTINCT new com.example.fstpro.model.EmployeeGapViewDTO(f.cpfNo,f.unitId,f.role,f.reportingOfficer,g.status,f.designation,f.empName,f.empLevel) " + " FROM GapAnalysisFlow f " + "LEFT JOIN GapAnalysis g ON f.cpfNo=g.cpfNo " + " WHERE g.gap=:gap AND g.assignedYear=:selectedYear")
    List<EmployeeGapViewDTO> findEmpList(@Param("gap") Long gap,@Param("selectedYear") String selectedYear);

    @Query("SELECT new com.example.fstpro.model.ReportsViewDTO(f.empLevel,count(f.empLevel)) " + " FROM GapAnalysisFlow f " + "WHERE f.role='EMP' " + "AND (:selectedUnitId IS NULL OR f.unitId = :selectedUnitId) " + "AND (:selectedLevel IS NULL OR f.empLevel = :selectedLevel) " + "GROUP BY f.empLevel ")
    List<ReportsViewDTO> findEmpLevelCounts(@Param("selectedUnitId") Long selectedUnitId,@Param("selectedLevel") String selectedLevel);

    @Query("SELECT DISTINCT new com.example.fstpro.model.EmployeeGapViewDTO(f.cpfNo,f.unitId,f.role,f.reportingOfficer,g.status,f.designation,f.empName,f.empLevel) "+"FROM GapAnalysisFlow f " +"LEFT JOIN GapAnalysis g " + "ON f.cpfNo=g.cpfNo " + "AND g.assignedYear=:selectedYear " +  "WHERE(:unitId IS NULL OR f.unitId=:unitId) "+"AND(:status IS NULL OR COALESCE(g.status, 'Pending Reporting officer Assigning')=:status) " + "AND(:selectedLevel IS NULL OR f.empLevel=:selectedLevel) " + "AND(f.role='EMP')" )
    List<EmployeeGapViewDTO> pendingEmp(@Param("unitId") Long unitId,@Param("status") String status,@Param("selectedLevel") String selectedLevel,@Param("selectedYear") String selectedYear,@Param("currYear") String currYear);
    }