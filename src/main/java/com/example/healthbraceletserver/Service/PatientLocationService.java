package com.example.healthbraceletserver.Service;

import com.example.healthbraceletserver.Repository.PatientLocationRepository;
import com.example.healthbraceletserver.dto.PatientLocationPayload;
import com.example.healthbraceletserver.model.PatientLocation;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientLocationService {

    private final PatientLocationRepository patientLocationRepository;

    public PatientLocationPayload getPatientLocation(int patientId){
        PatientLocation patient =
                patientLocationRepository.findFirstByPatientIdOrderByCreatedAtDesc(patientId);

        return PatientLocationPayload.builder()
                .id(patient.getId())
                .latitude(patient.getLatitude())
                .longitude(patient.getLongitude())
                .createdAt(patient.getCreatedAt())
                .build();
    }
}
