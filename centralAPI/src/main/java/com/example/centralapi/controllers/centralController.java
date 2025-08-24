package com.example.centralapi.controllers;

import com.example.centralapi.DTOs.AlumniDTO;
import com.example.centralapi.DTOs.AlumniSearchRequestDTO;
import com.example.centralapi.connector.DatabaseConnector;
import com.example.centralapi.connector.PhantomBusterClient;
import com.example.centralapi.services.AlumniService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@RestController
@RequestMapping("/api/central")
public class centralController {
    public AlumniService alumniService;

    public centralController(AlumniService alumniService) {
        this.alumniService = alumniService;
    }

    @PostMapping("/search-and-save")
    public ResponseEntity<List<AlumniDTO>> saveAndSearch (@RequestBody AlumniSearchRequestDTO requestDTO,
                                                          @RequestParam String agentId) throws JsonProcessingException, InterruptedException {
        List<AlumniDTO> results = alumniService.searchAndSave(requestDTO, agentId);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/search")
    public ResponseEntity<List<AlumniDTO>> searchAlumni(
            @RequestParam String university,
            @RequestParam String role) {
        AlumniSearchRequestDTO requestDTO = new AlumniSearchRequestDTO(university, role);
        List<AlumniDTO> results = alumniService.searchAlumni(requestDTO);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/getAllAlumni")
    public ResponseEntity<List<AlumniDTO>> getAllAlumni () {
        return new ResponseEntity<>(alumniService.getAll(), HttpStatus.OK);
    }
}

