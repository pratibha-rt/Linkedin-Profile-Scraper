package com.example.databaseapi.controllers;

import com.example.databaseapi.DTOs.AlumniDTO;
import com.example.databaseapi.models.Alumni;
import com.example.databaseapi.repository.AlumniRepo;
import com.example.databaseapi.utility.Mapper;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;
@Slf4j
@RestController
@RequestMapping("/api/db")
public class AlumniController {
    AlumniRepo alumniRepo;
    @Autowired
    public AlumniController(AlumniRepo alumniRepo) {
        this.alumniRepo = alumniRepo;
    }

    @GetMapping("/alumni/getAll")
    public List<AlumniDTO> getAllAlumni () {
        List<Alumni> list = alumniRepo.findAll();
        Mapper mapper = new Mapper();
        List<AlumniDTO> dtoList = new ArrayList<>();
        for (Alumni alumni : list) {
            AlumniDTO dto = mapper.toDTO(alumni);
            dtoList.add(dto);
        }
        return dtoList;
    }

    @PostMapping("/save")
    public ResponseEntity<Alumni> saveAlumni(@RequestBody Alumni alumni) {
        log.info("Saving Alumni record of : " + alumni.getName());
        return new ResponseEntity<>(alumniRepo.save(alumni), HttpStatus.CREATED);
    }

    @GetMapping("/search")
    public List<AlumniDTO> searchAlumni (@RequestParam String university,
                                         @RequestParam String currentRole,
                                         @RequestParam(required = false) Integer passingYear) {
        List<Alumni> list;
        System.out.println(university);
        System.out.println(currentRole);
        if (passingYear == null) {
            list =  alumniRepo.findBySchoolNameAndJobTitle(university, currentRole);
        }else {
            list = alumniRepo.findBySchoolNameAndJobTitleAndGraduationYear(university, currentRole, passingYear);
        }
        System.out.println(list.size());
        Mapper mapper = new Mapper();
        List<AlumniDTO> dtoList = new ArrayList<>();
        for (Alumni alumni : list) {
            AlumniDTO dto = mapper.toDTO(alumni);
            dtoList.add(dto);
        }
        return dtoList;
    }


}
