package com.example.peoplecare.service;

import com.example.peoplecare.dto.PatientRequestDTO;
import com.example.peoplecare.dto.PatientResponseDTO;
import com.example.peoplecare.exception.EmailAlreadyExistsException;
import com.example.peoplecare.exception.PatientNotFoundException;
import com.example.peoplecare.mapper.PatientMapper;
import com.example.peoplecare.model.Patient;
import com.example.peoplecare.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {
    private PatientRepository patientRepository;

    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<PatientResponseDTO> getPatients(){
        List<Patient> patients = patientRepository.findAll();

        return patients.stream().map(PatientMapper::toDTO).toList();
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        if (patientRepository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreadyExistsException("This email is already existing Please Enter another email: "
                    + patientRequestDTO.getEmail());

        }

        Patient newPatient = patientRepository.save(PatientMapper.toModel(patientRequestDTO));
        return PatientMapper.toDTO(newPatient);

    }

    // update patient
    public PatientResponseDTO updatePatient(
            UUID id, PatientRequestDTO patientRequestDTO) {

       Patient patient = patientRepository.findById(id).orElseThrow(
               ()-> new PatientNotFoundException("Patient Not Found with Id: " + id));

        if (patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(),id)) {
            throw new EmailAlreadyExistsException("This email is already existing Please Enter another email: "
                    + patientRequestDTO.getEmail());

        }

        // fields we will update
        patient.setName(patientRequestDTO.getName());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));

        Patient updatedPatient = patientRepository.save(patient);
        return PatientMapper.toDTO(updatedPatient);
    }

    public void deletePatient(UUID id){
        patientRepository.deleteById(id);
    }


}
