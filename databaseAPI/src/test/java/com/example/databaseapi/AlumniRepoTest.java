package com.example.databaseapi;

import com.example.databaseapi.models.Alumni;
import com.example.databaseapi.repository.AlumniRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AlumniRepoTest {

    @Autowired
    private AlumniRepo alumniRepo;

    @Test
    void testFindBySchoolNameAndJobTitle() {
        Alumni alumni = new Alumni();
        alumni.setName("Suman");
        alumni.setSchoolName("IIM");
        alumni.setJobTitle("Developer");
        alumni.setGraduationYear(2024);

        alumniRepo.save(alumni);

        List<Alumni> result = alumniRepo.findBySchoolNameAndJobTitle("IIM", "Developer");
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Suman");
    }

    @Test
    void testFindBySchoolNameJobTitleAndGraduationYear() {
        Alumni alumni = new Alumni();
        alumni.setName("Amit");
        alumni.setSchoolName("IIT");
        alumni.setJobTitle("Engineer");
        alumni.setGraduationYear(2022);

        alumniRepo.save(alumni);

        List<Alumni> result = alumniRepo.findBySchoolNameAndJobTitleAndGraduationYear("IIT", "Engineer", 2022);
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Amit");
    }
}
