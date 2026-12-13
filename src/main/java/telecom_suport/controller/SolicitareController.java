package telecom_suport.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import telecom_suport.domain.Solicitare;
import telecom_suport.repository.SolicitareRepository;

import java.util.List;

// Sprint 4 - RESTful Resource Service
@RestController
@RequestMapping("/api/solicitari")
public class SolicitareController {

    @Autowired
    private SolicitareRepository solicitareRepository;

    // Afisarea tuturor solicitarilor
    @GetMapping
    public List<Solicitare> getAll() {
        return solicitareRepository.findAll();
    }

    // Afisarea unei solicitari dupa ID
    @GetMapping("/{id}")
    public ResponseEntity<Solicitare> getById(
            @PathVariable Long id) {

        return solicitareRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}