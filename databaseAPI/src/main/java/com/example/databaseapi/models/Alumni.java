package com.example.databaseapi.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "alumni")
@Entity
public class Alumni {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String jobTitle;       // maps to Alumni.currentRole
    private String companyName;    // can be used if needed
    private String schoolName;     // maps to Alumni.university
    private String location;
    private String headline;       // maps to Alumni.linkedinHeadline
    private Integer graduationYear;
}
