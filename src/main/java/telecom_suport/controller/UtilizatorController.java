package telecom_suport.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import telecom_suport.domain.Utilizator;
import telecom_suport.repository.UtilizatorRepository;

import java.util.List;

// Sprint 4 - RESTful Resource Service
@RestController
@RequestMapping("/api/utilizatori")
public class UtilizatorController {

    @Autowired
    private UtilizatorRepository utilizatorRepository;

    // Afisarea tuturor utilizatorilor
    @GetMapping
    public List<Utilizator> getAll() {
        return utilizatorRepository.findAll();
    }

    // Afisarea unui utilizator dupa ID
    @GetMapping("/{id}")
    public ResponseEntity<Utilizator> getById(@PathVariable Long id) {

        return utilizatorRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Adaugarea unui utilizator
    @PostMapping
    public ResponseEntity<Utilizator> create(
            @Valid @RequestBody Utilizator utilizator) {

        Utilizator utilizatorSalvat =
                utilizatorRepository.save(utilizator);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(utilizatorSalvat);
    }

    // Actualizarea unui utilizator
    @PutMapping("/{id}")
    public ResponseEntity<Utilizator> update(
            @PathVariable Long id,
            @Valid @RequestBody Utilizator utilizatorNou) {

        return utilizatorRepository.findById(id)
                .map(utilizator -> {

                    utilizator.setNume(utilizatorNou.getNume());
                    utilizator.setEmail(utilizatorNou.getEmail());
                    utilizator.setActiv(utilizatorNou.isActiv());
                    utilizator.setRol(utilizatorNou.getRol());

                    return ResponseEntity.ok(
                            utilizatorRepository.save(utilizator)
                    );
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Stergerea unui utilizator
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (!utilizatorRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        utilizatorRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}