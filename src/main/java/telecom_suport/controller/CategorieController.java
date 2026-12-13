package telecom_suport.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import telecom_suport.domain.Categorie;
import telecom_suport.repository.CategorieRepository;

import java.util.List;

// Sprint 4 - RESTful Resource Service
@RestController
@RequestMapping("/api/categorii")
public class CategorieController {

    @Autowired
    private CategorieRepository categorieRepository;

    // Afisarea tuturor categoriilor
    @GetMapping
    public List<Categorie> getAll() {
        return categorieRepository.findAll();
    }

    // Afisarea unei categorii dupa ID
    @GetMapping("/{id}")
    public ResponseEntity<Categorie> getById(@PathVariable Long id) {

        return categorieRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Adaugarea unei categorii
    @PostMapping
    public ResponseEntity<Categorie> create(
            @Valid @RequestBody Categorie categorie) {

        Categorie categorieSalvata =
                categorieRepository.save(categorie);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(categorieSalvata);
    }

    // Actualizarea unei categorii
    @PutMapping("/{id}")
    public ResponseEntity<Categorie> update(
            @PathVariable Long id,
            @Valid @RequestBody Categorie categorieNoua) {

        return categorieRepository.findById(id)
                .map(categorie -> {

                    categorie.setDenumire(categorieNoua.getDenumire());
                    categorie.setDescriere(categorieNoua.getDescriere());

                    return ResponseEntity.ok(
                            categorieRepository.save(categorie)
                    );
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Stergerea unei categorii
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (!categorieRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        categorieRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}