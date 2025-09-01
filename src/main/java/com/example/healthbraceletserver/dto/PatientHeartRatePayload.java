package com.example.healthbraceletserver.dto;

import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record PatientHeartRatePayload (Double heartRate, LocalDateTime createdAt){
}
