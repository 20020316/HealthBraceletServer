package com.example.healthbraceletserver.Controller;

import com.example.healthbraceletserver.Service.HeartService;
import com.example.healthbraceletserver.Service.PatientLocationService;
import com.example.healthbraceletserver.Service.UnoService;
import com.example.healthbraceletserver.model.HeartData;
import com.example.healthbraceletserver.model.PatientLocation;
import com.example.healthbraceletserver.model.SensorData;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/uno")
@RestController
public class UnoController {

    @Getter
    private final UnoService service;

    @Getter
    private final HeartService heartService;

    @Getter
    private final PatientLocationService locationService;

    @Autowired
    public UnoController(UnoService service, HeartService heartService, PatientLocationService locationService, PatientLocationService locationService1) {
        this.service = service;
        this.heartService = heartService;
        this.locationService = locationService1;
    }
    private String status="";

    @GetMapping("/status")
    public String getStatus(){
        this.status = "on";
        System.out.println("Request received");
        return status;
    }

    @PostMapping("/accelerometer")
    public void postAccelerometerSample(@RequestBody String samples) {
        String[] values = samples.split("~");
        SensorData sensorData = SensorData.builder()
                        .accX(Double.parseDouble(values[0].trim().trim()))
                        .accY(Double.parseDouble(values[1].trim().trim()))
                        .accZ(Double.parseDouble(values[2].trim().trim()))
                        .gyroX(Double.parseDouble(values[3].trim().trim()))
                        .gyroY(Double.parseDouble(values[4].trim().trim()))
                        .gyroZ(Double.parseDouble(values[5].trim().trim()))
                        .temperature(Double.parseDouble(values[6].trim().trim()))
                        .build();
        HeartData heartData = HeartData.builder().heartRate(Double.parseDouble(values[7].trim().trim())).build();
        PatientLocation location = PatientLocation.builder().latitude(Double.parseDouble(values[8].trim().trim())).longitude(Double.parseDouble(values[9].trim().trim())).build();
        service.saveSample(sensorData);
        System.out.println("Received: " + values.length + " samples");
        System.out.println("Ax: " + values[0].trim().trim() + " Ay: " + values[1].trim().trim() + " Az: " + values[2].trim().trim() + " Gx: " + values[3].trim().trim() + " Gz: " + values[4].trim().trim() + " Gy: " + values[5].trim().trim() + " Temperature: " + values[6].trim().trim() + "Heartbeat : " + values[7].trim().trim() + "latitude " + values[8].trim().trim() + "longitude " + values[9].trim().trim());
    }



}
