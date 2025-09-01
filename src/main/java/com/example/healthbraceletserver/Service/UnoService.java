package com.example.healthbraceletserver.Service;

import com.example.healthbraceletserver.Repository.SensorRepository;
import com.example.healthbraceletserver.Repository.UserRepository;
import com.example.healthbraceletserver.model.SensorData;
import org.glassfish.jaxb.core.v2.TODO;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Optional;

@Service
public class UnoService {

    private final SensorRepository sensorRep;

    @Autowired
    public UnoService(SensorRepository sensorRep) {
        this.sensorRep = sensorRep;
    }


    public void saveSample(@NotNull SensorData sample){
        sensorRep.save(sample);

    }

    public boolean analyzeMostRecentSample(int id) {
        Optional<SensorData> data = sensorRep.findFirstByPatientIdOrderByCreatedAtDesc(id);
        if (data.isPresent()) {
            if (data.get().getAccZ() >= 8.00 && data.get().getAccZ() < 9.00) {
                if (data.get().getGyroX() > 0 && data.get().getGyroX() < 1
                        && data.get().getGyroY() > 0 && data.get().getGyroY() < 1 &&
                        data.get().getGyroZ() > 0 && data.get().getGyroZ() < 1) {
                    return false;
                }
            }
        }
        return true;
    }


    /**
     *
     * @return all the samples from the database, if they're needed somehow.
     */
   public ArrayList<SensorData> getSamples(){
        return sensorRep.getAllSamples();
   }
   //TODO - analyze this data to detect movement(Sorin & Rebeca)
   public boolean analyzeData(LocalDateTime start, LocalDateTime end){
        ArrayList<SensorData> intervalData = sensorRep.getSamplesInterval(start,end);
        int counter = 0;
       for (SensorData intervalDatum : intervalData) {
           if (intervalDatum.getAccZ() >= 8.00 && intervalDatum.getAccZ() < 9.00) {
               if (intervalDatum.getGyroX() > 0 && intervalDatum.getGyroX() < 1
                       && intervalDatum.getGyroY() > 0 && intervalDatum.getGyroY() < 1 &&
                       intervalDatum.getGyroZ() > 0 && intervalDatum.getGyroZ() < 1) {
                   counter++;
               }
           }
       }
        if(counter  > 0.5 * intervalData.size()){
            return false;
        } else{
            return true;
        }
   }



}
