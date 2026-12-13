package telecom_suport.controller;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import telecom_suport.domain.Categorie;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class CategorieControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    // Verificarea afisarii categoriilor
    @Test
    void testGetCategorii() {

        ResponseEntity<String> response = restTemplate
                .withBasicAuth("admin", "admin123")
                .getForEntity("/api/categorii", String.class);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    // Verificarea adaugarii unei categorii
    @Test
    void testCreateCategorie() {

        Categorie categorie = new Categorie(
                "Internet mobil REST",
                "Probleme privind conexiunea la internet"
        );

        ResponseEntity<JsonNode> response = restTemplate
                .withBasicAuth("admin", "admin123")
                .postForEntity(
                        "/api/categorii",
                        categorie,
                        JsonNode.class
                );

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().hasNonNull("id"));

        assertEquals("Internet mobil REST",
                response.getBody().get("denumire").asText());
    }

    // Verificarea cautarii unei categorii inexistente
    @Test
    void testCategorieInexistenta() {

        ResponseEntity<String> response = restTemplate
                .withBasicAuth("admin", "admin123")
                .getForEntity(
                        "/api/categorii/999999",
                        String.class
                );

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}