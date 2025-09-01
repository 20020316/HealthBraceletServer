package com.example.healthbraceletserver.Repository;

import com.example.healthbraceletserver.model.PatientLocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientLocationRepository extends JpaRepository<PatientLocation, Long> {
    PatientLocation findFirstByPatientIdOrderByCreatedAtDesc(int id);

}
