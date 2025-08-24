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
}
