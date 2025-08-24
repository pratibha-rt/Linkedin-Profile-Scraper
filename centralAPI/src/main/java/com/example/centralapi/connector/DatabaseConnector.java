package com.example.centralapi.connector;

import com.example.centralapi.DTOs.AlumniDTO;
import com.example.centralapi.DTOs.AlumniSearchRequestDTO;
import com.example.centralapi.models.Alumni;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class DatabaseConnector {

    @Value("${databaseAPI.url}")
    String dbURL;

    public AlumniDTO saveAlumni (AlumniDTO alumniDTO) {
        System.out.println("Saving Alumni");
        System.out.println(dbURL);

        RestTemplate restTemplate = new RestTemplate();
        String url = dbURL + "/save";

        return restTemplate.postForObject(
                url,
                alumniDTO,
                AlumniDTO.class
        );
    }

    public List<AlumniDTO> searchAlumni (AlumniSearchRequestDTO searchRequestDTO) {
        System.out.println(dbURL);
        System.out.println(searchRequestDTO);

        RestTemplate restTemplate = new RestTemplate();

        String university = searchRequestDTO.getUniversity();
        String currentRole = searchRequestDTO.getRole();
        String url = String.format(
                 dbURL +  "/search?university=%s&currentRole=%s",
                university, currentRole
        );

        ResponseEntity<AlumniDTO[]> response = restTemplate.getForEntity(url, AlumniDTO[].class);

        List<AlumniDTO> alumniList = Arrays.asList(response.getBody());
        alumniList.forEach(a -> System.out.println(a.getName() + " | " + a.getJobTitle()));
        return alumniList;
    }

    public List<AlumniDTO> getAllAlumni () {
        RestTemplate restTemplate = new RestTemplate();
        String url = dbURL + "/alumni/getAll";
        ResponseEntity<AlumniDTO[]> response = restTemplate.getForEntity(url, AlumniDTO[].class);

        return Arrays.asList(response.getBody());
    }


}
