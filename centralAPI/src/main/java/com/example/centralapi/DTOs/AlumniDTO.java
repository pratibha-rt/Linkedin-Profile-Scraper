package com.example.centralapi.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlumniDTO {
    private Long id;
    private String name;
    private String jobTitle;       // maps to Alumni.currentRole
    private String companyName;    // can be used if needed
    private String schoolName;     // maps to Alumni.university
    private String location;
    private String headline;       // maps to Alumni.linkedinHeadline
    private Integer graduationYear;

    public AlumniDTO(String name, String jobTitle, String companyName,
                     String schoolName, String location, String headline, Integer graduationYear) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.companyName = companyName;
        this.schoolName = schoolName;
        this.location = location;
        this.headline = headline;
        this.graduationYear = graduationYear;
    }
}
