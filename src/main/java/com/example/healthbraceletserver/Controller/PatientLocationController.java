package com.example.healthbraceletserver.Controller;

import com.example.healthbraceletserver.Service.PatientLocationService;
import com.example.healthbraceletserver.dto.PatientLocationPayload;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="bracelet/locations/")
@RequiredArgsConstructor
@CrossOrigin(maxAge = 3600)
public class    PatientLocationController {

    private final PatientLocationService patientLocationService;

    @GetMapping("/{id}")
    public ResponseEntity<PatientLocationPayload> getPatientLocation(@PathVariable int id){
        return ResponseEntity.ok(patientLocationService.getPatientLocation(id));
    }
}
