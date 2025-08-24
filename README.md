## Alumni LinkedIn Profile Scraper

A Spring Boot Rest API project to search, store and manage alumni data from LinkedIn
The project consists of two services :
1. DatabaseApi - stores and retreives alumni data.
2. CentralApi - orchestrates searches via PhantomBuster and manages results.

## Features
- Search alumni based on university, role, and optional graduationYear.
- Store scraped data in the database.
- Retrieve all stored alumni data.
- JSON-based request/response.
- Integrated with PhantomBuster agent.
- Robust error handling for invalid requests or missing parameters.
- Fully testable with JUnit and Postman.

## Tech Stack
- Java 17+
- Spring Boot
- Spring Boot JPA
- Maven
- PostgreSQL
- JUnit/Mockito

## Running Locally
1. Configure DatabaseApi properties and database URL in application.properties
2. Configure CentralApi application.properties with PhantomBuster API key, session cookie.
3. Build and run both projects:
     mvn clean install
     mvn spring-boot:run
4. Testing - Unit tests included for service and controller layers.
5. Run Tests : mvn test

## API Endpoints - Central API

1. Search and Save Alumni
   Request:
   curl -X POST "http://localhost:8082/api/central/search-and-save?agentId=1234" \
  -H "Content-Type: application/json" \
  -d '{"university":"IIM", "role":"Developer"}'

   Query Parameter : agentId=<phantombuster_agent_id>

   Response:
   [
    {
      "name": "Suman",
      "jobTitle": "Developer",
      "companyName": "CompanyX",
      "schoolName": "IIM",
      "location": "Bangalore",
      "headline": "Some LinkedIn headline",
      "graduationYear": 2022
    }
   ]

2. Search Alumni
   Request:
   curl -X GET "http://localhost:8082/api/central/search?university=IIM&role=Developer"

   Response:
   [
    {
      "name": "Suman",
      "jobTitle": "Developer",
      "companyName": "CompanyX",
      "schoolName": "IIM",
      "location": "Bangalore",
      "headline": "Some LinkedIn headline",
      "graduationYear": 2022
    }
   ]

3. Get All Alumni
   Request:
   curl -X GET "http://localhost:8082/api/central/getAllAlumni"

   Response:
   [
    {
      "name": "Suman",
      "jobTitle": "Developer",
      "companyName": "CompanyX",
      "schoolName": "IIM",
      "location": "Bangalore",
      "headline": "Some LinkedIn headline",
      "graduationYear": 2022
    },
    {
      "name": "Anita",
      "jobTitle": "Manager",
      "companyName": "CompanyY",
      "schoolName": "IIT",
      "location": "Delhi",
      "headline": "Some LinkedIn headline",
      "graduationYear": 2018
    }
   ]

## Notes
1. There are two services: CentralAPI and DatabaseAPI. Both must be running for the system to function correctly. Make sure DatabaseAPI reachable by CentralAPI.
2. agentId is required for the search-and-save endpoint.
3. When the search-and-save endpoint is called, it will launch the PhantomBuster agent and return a container ID. The function uses a hashing mechanism, so the agent will not launch again for the same search string.
4. The scraping process can take several minutes. While the agent is running, the results will not be stored yet. Only after the agent finishes will the results be saved and a link to the PhantomBuster S3 folder containing the scraped data be available.
5. The data from the provided S3 link will then be imported into the database and can be searched further.

## Error Handling
1. No alumni found -> empty List []
2. Internal Errors -> HTTP 500 with error JSON : { "error": "Description of error" }

## Developed By Pratibha


















