package com.example.healthbraceletserver.Repository;

import com.example.healthbraceletserver.model.HeartData;
import com.example.healthbraceletserver.model.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

@Repository
public interface HeartRepository extends JpaRepository<HeartData,Integer> {

    @Query("Select h from HeartData h")
    ArrayList<HeartData> getAllSamples();

    @Query("SELECT h from HeartData h Where h.createdAt>= :start AND h.createdAt <= :end")
    ArrayList<HeartData> getInterval(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);

    @Query("SELECT h.heartRate from HeartData h ORDER BY h.createdAt DESC LIMIT 1")
    double getHeartBeat();

    Optional<HeartData> findFirstByPatientIdOrderByCreatedAtDesc(int id);


}
