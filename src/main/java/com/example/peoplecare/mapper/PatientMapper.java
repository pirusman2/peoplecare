package com.example.peoplecare.mapper;

import com.example.peoplecare.dto.PatientRequestDTO;
import com.example.peoplecare.dto.PatientResponseDTO;
import com.example.peoplecare.model.Patient;

import java.time.LocalDate;

public class PatientMapper {
    // this toDto method wil send specific data to the client
    public static PatientResponseDTO toDTO(Patient patient){
        PatientResponseDTO patientDTO  = new PatientResponseDTO();

        patientDTO.setId(patient.getId().toString());
        patientDTO.setName(patient.getName().toString());
        patientDTO.setEmail(patient.getEmail().toString());
        patientDTO.setAddress(patient.getAddress().toString());
        patientDTO.setDateOfBirth(patient.getDateOfBirth().toString());
        return patientDTO;
    }

    // this method will take data specific data from the user
    public static Patient toModel(PatientRequestDTO patientRequestDTO){
        Patient patient = new Patient();
        patient.setName(patientRequestDTO.getName());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patient.setRegisterDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
        return patient;

    }
}
