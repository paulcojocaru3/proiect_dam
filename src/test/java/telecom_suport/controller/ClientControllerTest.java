package telecom_suport.controller;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import telecom_suport.domain.Client;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class ClientControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    // Verificarea afisarii clientilor
    @Test
    void testGetClienti() {

        ResponseEntity<String> response = restTemplate
                .withBasicAuth("admin", "admin123")
                .getForEntity("/api/clienti", String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    // Verificarea adaugarii unui client
    @Test
    void testCreateClient() {

        Client client = new Client(
                "Popescu",
                "Maria",
                "maria.rest@example.com",
                "0712345678"
        );

        ResponseEntity<JsonNode> response = restTemplate
                .withBasicAuth("admin", "admin123")
                .postForEntity(
                        "/api/clienti",
                        client,
                        JsonNode.class
                );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().hasNonNull("id"));

        assertEquals("Popescu",
                response.getBody().get("nume").asText());
    }

    // Verificarea cautarii unui client inexistent
    @Test
    void testClientInexistent() {

        ResponseEntity<String> response = restTemplate
                .withBasicAuth("admin", "admin123")
                .getForEntity(
                        "/api/clienti/999999",
                        String.class
                );

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}