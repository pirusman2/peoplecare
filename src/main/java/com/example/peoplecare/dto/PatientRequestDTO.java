package com.example.peoplecare.dto;

import com.example.peoplecare.dto.validators.CreatePatientValidationGroup;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class PatientRequestDTO {

    @NotBlank(message = "Name is required must to proceed")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be a valid one")
    private String email;

    @NotBlank(message = "Address is required ")
    private String address;

    @NotBlank(message = "Date of birth is required")
    private String dateOfBirth;

    // so we are confirming by createvalidation that registereddate is must while creating patient
    @NotBlank(groups = CreatePatientValidationGroup.class , message = "Registered date is required")
    private String registeredDate;

    public PatientRequestDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getRegisteredDate() {
        return registeredDate;
    }

    public void setRegisteredDate(String registeredDate) {
        this.registeredDate = registeredDate;
    }
}
