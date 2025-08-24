package com.example.databaseapi.repository;

import com.example.databaseapi.DTOs.AlumniDTO;
import com.example.databaseapi.models.Alumni;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Year;
import java.util.List;

@Repository
public interface AlumniRepo extends JpaRepository<Alumni, String> {


    List<Alumni> findBySchoolNameAndJobTitle(String schoolName, String jobTitle);
    List<Alumni> findBySchoolNameAndJobTitleAndGraduationYear(String schoolName, String jobTitle, Integer graduationYear);
}
