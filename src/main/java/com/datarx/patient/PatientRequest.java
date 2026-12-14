package com.datarx.patient;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

public record PatientRequest(
        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        String middleName,

        @Email(message = "Invalid Email")
        String email,

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth,

        @NotNull(message = "Gender is required")
        Gender gender,

        @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
        @NotBlank(message = "Phone number is required")
        String phoneNumber,

        String address,

        @Pattern(regexp = "\\d{5}", message = "ZIP code must be 5 digits")
        String zipCode,

        String city,

        @Pattern(regexp = "[A-Z]{2}", message = "State must be a 2-letter code")
        String state
) {
    // Builds a new, unsaved Patient. No id is passed, so it is always null and save() always inserts.
    public Patient toPatient() {
        return new Patient(firstName, lastName, middleName, dateOfBirth, email,
                gender, phoneNumber, address, zipCode, city, state);
    }
}


