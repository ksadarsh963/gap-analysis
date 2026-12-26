package com.example.fstpro.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.fstpro.model.UserCredentials;

@Repository 
public interface UserRepository extends JpaRepository<UserCredentials,Long> {

    Optional<UserCredentials> findById(Long cpfNo);
}



