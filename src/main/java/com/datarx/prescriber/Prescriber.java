package com.datarx.prescriber;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;


@Entity
public class Prescriber {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotNull(message = "Credential is required")
    @Enumerated(EnumType.STRING)
    private Credential credential;

    @NotBlank(message = "NPI is required")
    @Pattern(regexp = "\\d{10}", message = "NPI must be 10 digits")
    @Column(unique = true)
    private String npi;

    @Pattern(regexp = "[A-Z]{2}\\d{7}", message = "DEA number must be 2 letters followed by 7 digits")
    @Column(unique = true)
    private String deaNumber;

    @Pattern(regexp = "\\d{10}", message = "Fax number must be 10 digits")
    private String faxNumber;

    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    private String address;

    @Pattern(regexp = "\\d{5}", message = "ZIP code must be 5 digits")
    private String zipCode;

    private String city;

    @Pattern(regexp = "[A-Z]{2}", message = "State must be a 2-letter code")
    @Column(length = 2)
    private String state;





}
