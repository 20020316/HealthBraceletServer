package com.example.healthbraceletserver.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SensorData {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Patient patient;

    private double accX, accY, accZ;

    private double gyroX, gyroY, gyroZ;

    private double temperature;

    private double heartbeat;

    private double latitude;

    private double longitude;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
