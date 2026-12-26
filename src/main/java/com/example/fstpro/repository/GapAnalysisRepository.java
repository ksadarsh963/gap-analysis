package com.example.fstpro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.fstpro.model.EmployeeDetailsViewDTO;
import com.example.fstpro.model.GapAnalysis;
import com.example.fstpro.model.ReportsViewDTO;

@Repository 
public interface GapAnalysisRepository extends JpaRepository<GapAnalysis,Long>{
    Optional<GapAnalysis> findByCpfNoAndCompetencyCompId( Long cpfNo,Long compId,String assignedYear);

    List<GapAnalysis> findByCpfNoAndAssignedYear(Long cpfNo,String assignedYear);

    Long countByCpfNo(Long cpfNo);

    @Modifying(clearAutomatically = true, flushAutomatically = true) 
    @Query("UPDATE GapAnalysis f SET f.status=:status " + "WHERE(f.cpfNo=:cpfNo)")
    void updateStatus(@Param("status") String status,@Param("cpfNo") Long cpfNo);

    @Query("SELECT new com.example.fstpro.model.EmployeeDetailsViewDTO(g.cpfNo,g.competency.compId,g.currLevel,g.reqLevel,g.status,c.compName,g.empName,g.unitId,g.empLevel,g.reportingOfficer,g.designation) " + "FROM Competency c " + "LEFT JOIN GapAnalysis g " + "ON g.competency.compId=c.compId " + "WHERE g.cpfNo=:cpfNo" + " AND g.assignedYear = :assignedYear")
    List<EmployeeDetailsViewDTO> userDetailsView(@Param("cpfNo") Long cpfNo,@Param("assignedYear") String assignedYear);

    @Query("SELECT  COUNT(DISTINCT cpfNo) FROM GapAnalysis g WHERE g.assignedYear=:selectedYear AND( :selectedUnitId IS NULL OR g.unitId=:selectedUnitId ) " + "AND( :selectedLevel IS NULL OR g.empLevel=:selectedLevel) ")
    Long submittedEmp(@Param("selectedYear") String selectedYear,@Param("selectedUnitId") Long selectedUnitId,@Param("selectedLevel") String selectedLevel);

    @Query("SELECT new com.example.fstpro.model.ReportsViewDTO(c.compName,COUNT(g.analysisId)) " + " FROM Competency c " + " LEFT JOIN GapAnalysis g ON g.competency.compId=c.compId AND g.assignedYear=:selectedYear " + "WHERE( :selectedUnitId IS NULL OR g.unitId=:selectedUnitId ) " + "AND( :selectedLevel IS NULL OR g.empLevel=:selectedLevel) " + "GROUP BY c.compName, g.assignedYear ")
    List<ReportsViewDTO> findCompCounts(@Param("selectedYear") String selectedYear,@Param("selectedUnitId") Long selectedUnitId,@Param("selectedLevel") String selectedLevel);

    @Query("SELECT new com.example.fstpro.model.ReportsViewDTO(g.empLevel,AVG(g.gap)) FROM GapAnalysis g WHERE g.assignedYear=:selectedYear " + "AND( :selectedUnitId IS NULL OR g.unitId=:selectedUnitId ) " + "AND( :selectedLevel IS NULL OR g.empLevel=:selectedLevel) " + " GROUP BY g.empLevel ")
    List<ReportsViewDTO> findEmpLevelGapCounts(@Param("selectedYear") String selectedYear,@Param("selectedUnitId") Long selectedUnitId,@Param("selectedLevel") String selectedLevel);

    @Query("SELECT MAX(g.gap) FROM GapAnalysis g WHERE g.assignedYear = :selectedYear AND( :selectedUnitId IS NULL OR g.unitId=:selectedUnitId ) AND( :selectedLevel IS NULL OR g.empLevel=:selectedLevel) ")
    Long findHighestGap(@Param("selectedYear") String selectedYear,@Param("selectedUnitId") Long selectedUnitId,@Param("selectedLevel") String selectedLevel);

    @Query("SELECT new com.example.fstpro.model.ReportsViewDTO(g.empLevel,count(DISTINCT g.empLevel)) " + " FROM GapAnalysis g " + "WHERE g.assignedYear=:selectedYear " + "AND (:selectedUnitId IS NULL OR g.unitId = :selectedUnitId) " + "AND (:selectedLevel IS NULL OR g.empLevel = :selectedLevel) " + "GROUP BY g.empLevel ")
    List<ReportsViewDTO> findEmpLevelCounts(@Param("selectedYear") String selectedYear,@Param("selectedUnitId") Long selectedUnitId,@Param("selectedLevel") String selectedLevel);

}
