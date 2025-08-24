package com.example.databaseapi;

import com.example.databaseapi.controllers.AlumniController;
import com.example.databaseapi.models.Alumni;
import com.example.databaseapi.repository.AlumniRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AlumniController.class)
class AlumniControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AlumniRepo alumniRepo;

    @Test
    void testSearchBySchoolNameAndJobTitle() throws Exception {
        Alumni alumni = new Alumni();
        alumni.setName("Suman");
        alumni.setSchoolName("IIM");
        alumni.setJobTitle("Developer");

        when(alumniRepo.findBySchoolNameAndJobTitle("IIM", "Developer"))
                .thenReturn(List.of(alumni));

        mockMvc.perform(get("/api/db/search")
                        .param("university", "IIM")
                        .param("role", "Developer"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Suman"));
    }

    @Test
    void testSearchBySchoolNameJobTitleAndGraduationYear() throws Exception {
        Alumni alumni = new Alumni();
        alumni.setName("Amit");
        alumni.setSchoolName("IIT");
        alumni.setJobTitle("Engineer");
        alumni.setGraduationYear(2022);

        when(alumniRepo.findBySchoolNameAndJobTitleAndGraduationYear("IIT", "Engineer", 2022))
                .thenReturn(List.of(alumni));

        mockMvc.perform(get("/api/db/search")
                        .param("university", "IIT")
                        .param("role", "Engineer")
                        .param("passingYear", "2022"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Amit"));
    }
}

