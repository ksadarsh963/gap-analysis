package com.example.fstpro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.fstpro.model.Competency;
import com.example.fstpro.model.ReportsViewDTO;

@Repository 
public interface CompRepository extends JpaRepository<Competency,Long>{

    @Query("SELECT new com.example.fstpro.model.ReportsViewDTO(c.compName,g.empLevel,COUNT(g.analysisId)) FROM Competency c " + "LEFT JOIN GapAnalysis g ON c.compId=g.competency.compId " + "AND g.assignedYear=:selectedYear " + "WHERE(:selectedUnitId IS NULL OR g.unitId = :selectedUnitId) " + "AND (:selectedLevel IS NULL OR g.empLevel = :selectedLevel) " + "GROUP BY g.empLevel, c.compName ")
    List<ReportsViewDTO> findCompLevel(@Param("selectedYear") String selectedYear,@Param("selectedUnitId") Long selectedUnitId,@Param("selectedLevel") String selectedLevel);
}
