package com.example.healthbraceletserver.dto;

import lombok.Builder;

import java.time.LocalDateTime;
@Builder
public record PatientLocationPayload(Long id, Double latitude, Double longitude, LocalDateTime createdAt) {
}
