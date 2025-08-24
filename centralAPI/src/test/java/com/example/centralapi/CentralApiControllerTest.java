package com.example.centralapi;

import com.example.centralapi.DTOs.AlumniDTO;
import com.example.centralapi.DTOs.AlumniSearchRequestDTO;
import com.example.centralapi.controllers.centralController;
import com.example.centralapi.services.AlumniService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.RestTemplate;

import java.util.List;


import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(centralController.class)
class CentralApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AlumniService alumniService;

    @MockitoBean
    private RestTemplate restTemplate;

    @Test
    void testSearchAlumniDelegatesToDatabaseApi() throws Exception {

        List<AlumniDTO> mockResponse = List.of(
                new AlumniDTO("Suman", "Developer", "CompanyX", "IIM", "Bangalore", "headline", 2022)
        );

        when(alumniService.searchAlumni(any(AlumniSearchRequestDTO.class)))
                .thenReturn(mockResponse);

        when(alumniService.searchAlumni(any(AlumniSearchRequestDTO.class)))
                .thenReturn(mockResponse);

        mockMvc.perform(get("/api/central/search")
                        .param("university", "IIM")
                        .param("role", "Developer"))
                .andExpect(status().isOk())
                .andExpect(content().json("[{\"name\":\"Suman\",\"jobTitle\":\"Developer\",\"companyName\":\"CompanyX\",\"schoolName\":\"IIM\",\"location\":\"Bangalore\",\"headline\":\"headline\",\"graduationYear\":2022}]"));

    }
}

