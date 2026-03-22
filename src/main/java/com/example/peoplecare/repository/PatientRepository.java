package com.example.peoplecare.repository;

import com.example.peoplecare.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {

    // checking that email exists or not like every user must have a unique email address
    boolean existsByEmail(String email);

    // e.g if we wanted to update the patient data and want to keep the same email
    // so it will differentiate the patient through id and update the data
    boolean existsByEmailAndIdNot(String email, UUID id);
}
