package com.zyada.patientservice.service;

import com.zyada.patientservice.dto.PatientRequestDto;
import com.zyada.patientservice.dto.PatientResponseDto;
import com.zyada.patientservice.exception.EmailAlreadyExistException;
import com.zyada.patientservice.exception.PatientNotFoundException;
import com.zyada.patientservice.grpc.BillingServiceGrpcClient;
import com.zyada.patientservice.kafka.KafkaProducer;
import com.zyada.patientservice.mapper.PatientMapper;
import com.zyada.patientservice.model.Patient;
import com.zyada.patientservice.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository repo;
    private final PatientMapper mapper;
    private final BillingServiceGrpcClient billingServiceGrpcClient;
    private final KafkaProducer kafkaProducer;

    @Transactional
    public PatientResponseDto createPatient(PatientRequestDto requestDto) {
        if (repo.existsByEmail(requestDto.getEmail())) {
            throw new EmailAlreadyExistException("Patient With Email: " + requestDto.getEmail() + " already exist");
        }
        var patient = mapper.toEntity(requestDto);
        patient = repo.save(patient);
        billingServiceGrpcClient.createBillingAccount(patient.getId().toString(), patient.getName(), patient.getEmail());
        kafkaProducer.sendEvent(patient);
        return mapper.toDto(patient);
    }

    public Page<PatientResponseDto> findAllPatients(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    public PatientResponseDto findById(UUID id) {
        var patient = repo.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient with ID: " + id + " not found"));
        return mapper.toDto(patient);
    }

    public PatientResponseDto update(UUID id, PatientRequestDto requestDto) {
        var patient = repo.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient with ID: " + id + " not found"));
        if (repo.existsByEmailAndIdNot(requestDto.getEmail(), id)) {
            throw new EmailAlreadyExistException("Patient with Email: " + requestDto.getEmail() + " already exist");
        }
        patient = mapper.updateEntity(patient, requestDto);
        return mapper.toDto(repo.save(patient));
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }
}
