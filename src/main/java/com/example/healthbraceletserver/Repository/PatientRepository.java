package com.example.healthbraceletserver.Repository;

import com.example.healthbraceletserver.model.Client;
import com.example.healthbraceletserver.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PatientRepository  extends JpaRepository<Patient,Integer> {
    @Query("SELECT p FROM Patient p WHERE p.name = :name")
    Patient findPatient(@Param("name") String name);

    @Query("UPDATE Patient SET client = client")
    void updatePatient(@Param("client") Client client);



}
