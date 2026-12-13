package telecom_suport.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import telecom_suport.domain.*;
import telecom_suport.repository.*;
import telecom_suport.service.SolicitareWorkflowService;

import java.time.LocalDateTime;

// Sprint 4 - REST-RPC Services
@RestController
@RequestMapping("/api/workflow")
@Transactional
public class SolicitareWorkflowController {

    @Autowired
    private SolicitareWorkflowService workflowService;

    @Autowired
    private SolicitareRepository solicitareRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private UtilizatorRepository utilizatorRepository;

    // Inregistrarea unei solicitari
    @PostMapping("/inregistrare")
    public ResponseEntity<Solicitare> inregistreaza(
            @RequestParam Long clientId,
            @RequestParam Long categorieId,
            @RequestParam String descriere,
            @RequestParam Canal canal,
            @RequestParam Prioritate prioritate) {

        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Client inexistent"));

        Categorie categorie = categorieRepository.findById(categorieId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categorie inexistenta"));

        Solicitare solicitare = workflowService.inregistreazaSolicitare(
                client, descriere, categorie, canal, prioritate);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(solicitare);
    }

    // Atribuirea unei solicitari
    @PostMapping("/{id}/atribuire")
    public ResponseEntity<Solicitare> atribuie(
            @PathVariable Long id,
            @RequestParam Long responsabilId,
            @RequestParam Long autorId,
            @RequestParam LocalDateTime termen) {

        Solicitare solicitare = cautaSolicitare(id);

        Utilizator responsabil = cautaUtilizator(responsabilId);
        Utilizator autor = cautaUtilizator(autorId);

        workflowService.atribuieSolicitare(
                solicitare, responsabil, termen, autor);

        return ResponseEntity.ok(solicitare);
    }

    // Actualizarea starii unei solicitari
    @PostMapping("/{id}/stare")
    public ResponseEntity<Solicitare> actualizeazaStare(
            @PathVariable Long id,
            @RequestParam StareSolicitare stare,
            @RequestParam String observatii,
            @RequestParam Long autorId) {

        Solicitare solicitare = cautaSolicitare(id);
        Utilizator autor = cautaUtilizator(autorId);

        workflowService.actualizeazaStare(
                solicitare, stare, observatii, autor);

        return ResponseEntity.ok(solicitare);
    }

    // Solutionarea unei solicitari
    @PostMapping("/{id}/solutionare")
    public ResponseEntity<Solicitare> solutioneaza(
            @PathVariable Long id,
            @RequestParam String solutie,
            @RequestParam Long autorId) {

        Solicitare solicitare = cautaSolicitare(id);
        Utilizator autor = cautaUtilizator(autorId);

        workflowService.solutioneaza(
                solicitare, solutie, autor);

        return ResponseEntity.ok(solicitare);
    }

    // Metode auxiliare
    private Solicitare cautaSolicitare(Long id) {

        return solicitareRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Solicitare inexistenta"));
    }

    private Utilizator cautaUtilizator(Long id) {

        return utilizatorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Utilizator inexistent"));
    }
}