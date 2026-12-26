package com.example.fstpro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.fstpro.model.CoreValues;
import com.example.fstpro.model.CoreValuesViewDTO;

public interface CoreValuesRepository extends JpaRepository<CoreValues,Long> {
    @Query("SELECT new com.example.fstpro.model.CoreValuesViewDTO(s.cpfNo,c.acronym,c.coreValue,c.definition) " + "FROM CoreValues c " + "LEFT JOIN CoreValuesStatus s ON c.coreValue=s.coreValue " + "AND s.cpfNo=:cpfNo " + "AND s.assignedYear=:assignedYear")
    List<CoreValuesViewDTO> findByCpfNo(@Param("cpfNo") Long cpfNo,@Param("assignedYear") String assignedYear);

    

}
