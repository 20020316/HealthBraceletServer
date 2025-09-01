package com.example.healthbraceletserver.Controller;

import com.example.healthbraceletserver.Service.HeartService;
import com.example.healthbraceletserver.Service.UnoService;
import com.example.healthbraceletserver.dto.PatientHeartRatePayload;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path="bracelet/sensors")
@CrossOrigin(maxAge = 3600)
public class SensorController {
     private final HeartService heartService;
     private final UnoService unoService;

     @Autowired
     public SensorController(HeartService heartService, UnoService unoService) {
        this.heartService = heartService;
        this.unoService = unoService;
    }

    //show the recent heartbeat
    @GetMapping(path="/heart/{id}")
    public PatientHeartRatePayload sendHeartBeat(@PathVariable int id){
         return heartService.getMostRecentHeartBeat(id);
    }

    //for the movement in the frontend
    @GetMapping(path="/movement/{id}")
    public String sendMovement(@PathVariable int id){
        System.out.println("I RECEIVED THIS");
         boolean truth = unoService.analyzeMostRecentSample(id);
         if(!truth){
             return "No Movement";
         } else{
             return "Movement";
         }
    }
}
