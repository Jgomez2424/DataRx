package com.datarx.patient;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/patients")
public class PatientController {
    // All database access for patients goes through this repository.
    private final PatientRepository patientRepository;

    // Constructor injection: Spring passes in the repository it generated at startup.
    public PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @GetMapping
    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> findById(@PathVariable Long id) {
        Optional<Patient> patient = patientRepository.findById(id);
        // findById returns an Optional so empty means no such patient, so respond 404 instead of crashing with a 500.
        if (patient.isPresent()) {
            return ResponseEntity.ok(patient.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Patient> createPatient(@Valid @RequestBody PatientRequest request) {
        //variable savedPatient containing that saved patient that was inputting from user input
        Patient savedPatient = patientRepository.save(request.toPatient());
        //returning the http status
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPatient);
    }


}
