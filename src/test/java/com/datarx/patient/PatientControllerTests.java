package com.datarx.patient;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PatientController.class)
public class PatientControllerTests {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    PatientRepository patientRepository;

    @Test
    void findById_returns404_whenPatientDoesNotExist() throws Exception {
        when(patientRepository.findById(99L)).thenReturn(Optional.empty());
        mockMvc.perform(get("/patients/99")).andExpect(status().isNotFound());
    }

    @Test
    void findById_returnsPatient_whenPatientExists() throws Exception {
        Patient patient = new Patient("Ana", "Lopez", null, LocalDate.of(1990, 5, 14), null, Gender.FEMALE, "9731234567", null, null, null, null);
        when(patientRepository.findById(99L)).thenReturn(Optional.of(patient));
        mockMvc.perform(get("/patients/99")).andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("Ana"))
                .andExpect(jsonPath("$.lastName").value("Lopez"))
                .andExpect(jsonPath("$.gender").value("FEMALE"))
                .andExpect(jsonPath("$.dateOfBirth").value("1990-05-14"));
    }

    @Test
    void createPatient_returns201_whenPatientIsValid() throws Exception {
        // Arrange: the patient the fake save() will hand back
        Patient patient = new Patient("Ana", "Lopez", null, LocalDate.of(1990, 5, 14), null,
                Gender.FEMALE, "9731234567", null, null, null, null);
        when(patientRepository.save(any(Patient.class))).thenReturn(patient);

        // The request body the client sends
        String json = """
            {
              "firstName": "Ana",
              "lastName": "Lopez",
              "dateOfBirth": "1990-05-14",
              "gender": "FEMALE",
              "phoneNumber": "9731234567"
            }
            """;

        // Act + Assert
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("Ana"));
    }
    @Test
    void createPatient_returns400AndDoesNotSave_whenPhoneIsInvalid() throws Exception{
        String json = """
            {
              "firstName": "Ana",
              "lastName": "Lopez",
              "dateOfBirth": "1990-05-14",
              "gender": "FEMALE",
              "phoneNumber": "973123"
            }
            """;

        // Act + Assert
        mockMvc.perform(post("/patients")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isBadRequest());
        verify(patientRepository, never()).save(any(Patient.class));
    }




}
