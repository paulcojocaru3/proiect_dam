package telecom_suport.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import telecom_suport.domain.IstoricSolicitare;
import telecom_suport.repository.IstoricSolicitareRepository;

import java.util.List;

// Sprint 4 - RESTful Resource Service
@RestController
@RequestMapping("/api/istoric")
public class IstoricSolicitareController {

    @Autowired
    private IstoricSolicitareRepository istoricSolicitareRepository;

    // Afisarea intregului istoric
    @GetMapping
    public List<IstoricSolicitare> getAll() {
        return istoricSolicitareRepository.findAll();
    }

    // Afisarea unei inregistrari din istoric dupa ID
    @GetMapping("/{id}")
    public ResponseEntity<IstoricSolicitare> getById(
            @PathVariable Long id) {

        return istoricSolicitareRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}