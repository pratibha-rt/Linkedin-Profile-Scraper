package com.example.databaseapi.utility;

import com.example.databaseapi.DTOs.AlumniDTO;
import com.example.databaseapi.models.Alumni;
import org.springframework.stereotype.Component;

@Component
public class Mapper {
    public AlumniDTO toDTO (Alumni alumni) {
        return new AlumniDTO(
                alumni.getId(),
                alumni.getName(),
                alumni.getJobTitle(),
                alumni.getCompanyName(),
                alumni.getSchoolName(),
                alumni.getLocation(),
                alumni.getHeadline(),
                alumni.getGraduationYear()
        );
    }

    public  Alumni toModel (AlumniDTO dto) {
        Alumni alumni = new Alumni();
        alumni.setId(dto.getId());
        alumni.setName(dto.getName());
        alumni.setSchoolName(dto.getSchoolName());
        alumni.setLocation(dto.getLocation());
        alumni.setGraduationYear(dto.getGraduationYear());
        alumni.setJobTitle(dto.getJobTitle());
        alumni.setHeadline(dto.getHeadline());
        return alumni;
    }
}
