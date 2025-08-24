package com.example.databaseapi.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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
}
