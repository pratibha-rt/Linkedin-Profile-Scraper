package com.example.centralapi.services;

import com.example.centralapi.DTOs.AlumniDTO;
import com.example.centralapi.DTOs.AlumniSearchRequestDTO;
import com.example.centralapi.DTOs.PhantomSearchQuery;
import com.example.centralapi.connector.DatabaseConnector;
import com.example.centralapi.connector.PhantomBusterClient;
import com.example.centralapi.models.Alumni;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Slf4j
@Service
public class AlumniService {
    @Value("${session.cookie}")
    private String cookie;
    public PhantomBusterClient phantomBusterClient;
    public DatabaseConnector databaseConnector;
    public ObjectMapper objectMapper;

    HashSet<String> hashes = new HashSet<>();

    public static String hashString(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));

            // Convert bytes to hex
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }

            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error hashing string", e);
        }
    }

    public AlumniService(PhantomBusterClient phantomBusterClient, DatabaseConnector databaseConnector,
                         ObjectMapper objectMapper) {
        this.phantomBusterClient = phantomBusterClient;
        this.databaseConnector = databaseConnector;
        this.objectMapper = objectMapper;
    }


    public List<AlumniDTO> searchAndSave (AlumniSearchRequestDTO request, String agentId) throws JsonProcessingException, InterruptedException {
        String searchString = request.getRole() + " " + request.getUniversity();
        if (request.getPassingYear() != null) {
            searchString += " " + request.getPassingYear();
        }

        String s = hashString(searchString);

        String encodedSearch = URLEncoder.encode(searchString, StandardCharsets.UTF_8);
        String searchURL = "https://www.linkedin.com/search/results/people/?keywords=" + encodedSearch;

        PhantomSearchQuery query = new PhantomSearchQuery();
        query.setSearch(searchURL);
        query.setNumberOfResults(50);
        query.setSessionCookie(cookie);



        String data ="";
        boolean isRunning;
        JsonNode root;


        if(!hashes.contains(s)) {

            try {
                phantomBusterClient.runLinkedinSearch(agentId, query);
            } catch (WebClientResponseException.TooManyRequests e) {
                log.warn("Agent launch throttled (429): {}", e.getMessage());
            } catch (Exception e) {
                log.error("Failed to launch LinkedIn search: {}", e.getMessage());
            }
        }
        hashes.add(s);
        System.out.println("HASH: " + s);


        int maxRetries = 20;
        int retryCount = 0;
        do {
            try {
                data = phantomBusterClient.fetchAlumniProfiles(agentId);
                log.info("Raw fetch response: {}", data);
                if (data != null && !data.isEmpty() && !data.equals("{}")) {
                    root = objectMapper.readTree(data);
                    isRunning = root.path("isAgentRunning").asBoolean(false);
                    if (!isRunning) {
                        break; // Exit early if agent finished
                    }
                }
            } catch (Exception e) {
                log.warn("Fetch attempt {} failed: {}", retryCount + 1, e.getMessage());
            }
            retryCount ++;
        }
        while ((data == null || data.isEmpty() || data.equals("{}")) && retryCount < maxRetries);

        if (data == null || data.isEmpty() || data.equals("{}")) {
            throw new RuntimeException("PhantomBuster agent did not return the data in time");
        }

        Pattern pattern = Pattern.compile("https://phantombuster\\.s3\\.amazonaws\\.com/[^\\s]+/result\\.json");
        Matcher matcher = pattern.matcher(data);
        String jsonUrl = "";
        if (matcher.find()) {
            jsonUrl = matcher.group();
        } else {
            log.info("Url match not found!");
        }

        if (!Objects.equals(jsonUrl, "")) {
            List<AlumniDTO> alumniDTOS = fetchAndSaveJsonFromUrl(jsonUrl);
            return alumniDTOS;

        } else {
            System.out.println("Json url string is still empty");
            return new ArrayList<>();
        }


    }

    public List<AlumniDTO> searchAlumni (AlumniSearchRequestDTO requestDTO) {
        return databaseConnector.searchAlumni(requestDTO);
    }

    public List<AlumniDTO> fetchAndSaveJsonFromUrl (String jsonUrl) throws JsonProcessingException {
        if (jsonUrl == null || jsonUrl.isEmpty()) {
            throw new IllegalArgumentException("JSON Url cannot be null or empty");
        }
        System.out.println(jsonUrl);
        WebClient webClient = WebClient.create();
        System.out.println("TRyiing to fetch");
        String jsonContent
                = webClient.get()
                .uri(jsonUrl)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        if (jsonContent == null || jsonContent.isEmpty()) {
            throw new RuntimeException("Failed to fetch JSON from URL: " + jsonUrl);
        }
        System.out.println(jsonContent);
        JsonNode root = objectMapper.readTree(jsonContent);

        List<AlumniDTO> alumniList = new ArrayList<>();
        System.out.println(root.isArray());
        if (root.isArray()) {
            for (JsonNode result : root) {
                AlumniDTO dto = objectMapper.treeToValue(result, AlumniDTO.class);
                System.out.println("Saving dao" + dto );
                AlumniDTO saved = databaseConnector.saveAlumni(dto); // Save to DB
                alumniList.add(saved);
                log.info("Saved alumni: {}", saved.getName());
            }
        }

        return alumniList;

    }

    public List<AlumniDTO> getAll () {
        return databaseConnector.getAllAlumni();
    }


}
