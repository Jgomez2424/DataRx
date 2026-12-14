package com.datarx.patient;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import java.util.Optional;

import static org.mockito.Mockito.when;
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
}
