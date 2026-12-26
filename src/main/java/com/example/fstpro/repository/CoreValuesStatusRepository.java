package com.example.fstpro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.fstpro.model.CoreValuesStatus;
import com.example.fstpro.model.ReportsViewDTO;

public interface CoreValuesStatusRepository extends JpaRepository<CoreValuesStatus,Long> {
    Optional<CoreValuesStatus> findByCpfNoAndCoreValue(Long cpfNO,String coreValue,String assignedYear);

    @Query("SELECT new com.example.fstpro.model.ReportsViewDTO(v.coreValue,g.empLevel, COUNT(DISTINCT v.cpfNo)) " + "FROM CoreValuesStatus v " + "JOIN GapAnalysis g ON v.cpfNo=g.cpfNo AND g.assignedYear = :selectedYear " + "WHERE v.assignedYear=:selectedYear AND( :selectedUnitId IS NULL OR g.unitId=:selectedUnitId ) " + "AND( :selectedLevel IS NULL OR g.empLevel=:selectedLevel) " + "GROUP BY v.coreValue, g.empLevel " )
    List<ReportsViewDTO> findValueLevel(@Param("selectedYear") String selectedYear,@Param("selectedUnitId") Long selectedUnitId,@Param("selectedLevel") String selectedLevel);
}
