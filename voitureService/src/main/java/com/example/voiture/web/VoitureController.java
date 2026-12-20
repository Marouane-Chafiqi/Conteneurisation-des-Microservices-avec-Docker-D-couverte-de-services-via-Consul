package com.example.voiture.web;

import com.example.voiture.entities.Voiture;
import com.example.voiture.repositories.VoitureRepository;
import com.example.voiture.services.ClientApi;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voitures")
public class VoitureController {

    private final VoitureRepository repo;
    private final ClientApi clientApi;

    public VoitureController(VoitureRepository repo, ClientApi clientApi) {
        this.repo = repo;
        this.clientApi = clientApi;
    }

    @PostMapping
    public Voiture save(@RequestBody Voiture v) {
        return repo.save(v);
    }

    @GetMapping
    public List<Voiture> findAll() {
        List<Voiture> voitures = repo.findAll();
        for (Voiture v : voitures) {
            if (v.getClientId() != null) {
                v.setClient(clientApi.findClientById(v.getClientId()));
            }
        }
        return voitures;
    }

    @GetMapping("/{id}")
    public Voiture findById(@PathVariable Long id) {
        Voiture v = repo.findById(id).orElse(null);
        if (v != null && v.getClientId() != null) {
            v.setClient(clientApi.findClientById(v.getClientId()));
        }
        return v;
    }

    @GetMapping("/byClient/{clientId}")
    public List<Voiture> findByClient(@PathVariable Long clientId) {
        List<Voiture> voitures = repo.findByClientId(clientId);
        for (Voiture v : voitures) {
            v.setClient(clientApi.findClientById(clientId));
        }
        return voitures;
    }
}
