package com.example.healthbraceletserver.Repository;

import com.example.healthbraceletserver.model.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

@Repository
public interface SensorRepository extends JpaRepository<SensorData,Long> {

    @Query("SELECT s from SensorData s")
     ArrayList<SensorData> getAllSamples();

    @Query("SELECT s from SensorData s Where s.createdAt>= :start AND s.createdAt<= :end")
    ArrayList<SensorData> getSamplesInterval(@Param("start")LocalDateTime start,@Param("end") LocalDateTime end);


    Optional<SensorData> findFirstByPatientIdOrderByCreatedAtDesc(int patient_id);


}
