package com.zyada.patientservice.mapper;

import com.zyada.patientservice.dto.PatientRequestDto;
import com.zyada.patientservice.dto.PatientResponseDto;
import com.zyada.patientservice.model.Patient;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PatientMapper {
    Patient toEntity(PatientRequestDto requestDto);
    PatientResponseDto toDto(Patient patient);
    Patient updateEntity(@MappingTarget Patient patient, PatientRequestDto requestDto);
}
