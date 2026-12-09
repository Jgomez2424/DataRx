package com.datarx.patient;

import org.springframework.data.jpa.repository.JpaRepository;
// CRUD methods are inherited from JpaRepository; Spring Data generates the implementation at startup.
public interface PatientRepository extends JpaRepository<Patient, Long> {
}
