package com.example.healthbraceletserver.Service;

import com.example.healthbraceletserver.Repository.HeartRepository;
import com.example.healthbraceletserver.dto.PatientHeartRatePayload;
import com.example.healthbraceletserver.model.HeartData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;

@Service
@Slf4j
public class HeartService {
    private final HeartRepository heartRepository;

    @Autowired
    public HeartService(HeartRepository heartRepository){
        this.heartRepository = heartRepository;
    }


    public void saveHeartData(HeartData data){
        heartRepository.save(data);
    }

    public PatientHeartRatePayload getMostRecentHeartBeat(int id){
        Optional<HeartData> patientHeartRate = heartRepository.findFirstByPatientIdOrderByCreatedAtDesc(id);
        if(patientHeartRate.isPresent()){
            HeartData heartData = patientHeartRate.get();
            return PatientHeartRatePayload.builder()
                    .heartRate(heartData.getHeartRate())
                    .createdAt(heartData.getCreatedAt())
                    .build();
        }
        return null;

    }
    /**
     *
     * @param start the start of the timestamp interval
     * @param end the end of the timestamp interval
     * @return true, if the heart rate is ok, false, if it's dangerous
     */
    public boolean analyzeData(LocalDateTime start, LocalDateTime end){
        ArrayList<HeartData> heartbeats = heartRepository.getInterval(start,end);
        for(int i = 0; i < heartbeats.size(); i++){
            if(heartbeats.get(i).getHeartRate() > 180 || heartbeats.get(i).getHeartRate() < 30){
                return false;
            }
        }
        return true;
    }
}
