package com.zyada.analyticsservice.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Slf4j
@Service
@RequiredArgsConstructor
public class PatientConsumer {

    @KafkaListener(topics = "patient",groupId = "analytics-service")
    public void consumePatientEvent(byte [] event){
        try{
            PatientEvent patientEvent = PatientEvent.parseFrom(event);
            log.info("Received event: patientId : {} , PatientName: {} , PatientEmail: {} ",patientEvent.getPatientId(),patientEvent.getName(),patientEvent.getEmail());
            // toDo

        }
        catch (InvalidProtocolBufferException e){
            log.error("Error while parsing event: {}",e.getMessage());
        }
        catch (Exception e){
            log.error("Error while consuming event: {}",e.getMessage());
        }
    }
}
