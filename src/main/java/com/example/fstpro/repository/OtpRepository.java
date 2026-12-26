package com.example.fstpro.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.fstpro.model.OtpVerify;

public interface OtpRepository extends JpaRepository<OtpVerify,Long> {
    Optional<OtpVerify> findByCpfNo(Long cpfNO);
}
