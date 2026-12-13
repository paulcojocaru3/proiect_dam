package telecom_suport.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import telecom_suport.domain.Client;
import telecom_suport.repository.ClientRepository;

import java.util.List;

// Sprint 4 - RESTful Resource Service
@RestController
@RequestMapping("/api/clienti")
public class ClientController {

    @Autowired
    private ClientRepository clientRepository;

    // Afisarea tuturor clientilor
    @GetMapping
    public List<Client> getAll() {
        return clientRepository.findAll();
    }

    // Afisarea unui client dupa ID
    @GetMapping("/{id}")
    public ResponseEntity<Client> getById(@PathVariable Long id) {

        return clientRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Inregistrarea unui client
    @PostMapping
    public ResponseEntity<Client> create(
            @Valid @RequestBody Client client) {

        Client clientSalvat = clientRepository.save(client);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(clientSalvat);
    }

    // Actualizarea unui client
    @PutMapping("/{id}")
    public ResponseEntity<Client> update(
            @PathVariable Long id,
            @Valid @RequestBody Client clientNou) {

        return clientRepository.findById(id)
                .map(client -> {

                    client.setNume(clientNou.getNume());
                    client.setPrenume(clientNou.getPrenume());
                    client.setEmail(clientNou.getEmail());
                    client.setTelefon(clientNou.getTelefon());

                    Client clientActualizat =
                            clientRepository.save(client);

                    return ResponseEntity.ok(clientActualizat);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Stergerea unui client
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        if (!clientRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        clientRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}