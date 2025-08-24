package com.example.centralapi.DTOs;

import lombok.*;

import java.time.Year;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AlumniSearchRequestDTO {
    private String university;
    private String role;
    private Integer passingYear;

    public AlumniSearchRequestDTO(String university, String role) {
        this.university = university;
        this.role = role;
    }
}
