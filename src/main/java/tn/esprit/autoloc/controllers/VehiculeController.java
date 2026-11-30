package tn.esprit.autoloc.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;
import tn.esprit.autoloc.service.IVehiculeService;
import tn.esprit.autoloc.service.VehiculeServiceImpl;


import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {

    private final IVehiculeService service;

    public VehiculeController(IVehiculeService service) {
        this.service = service;
    }

    // CREATE : POST /api/vehicules
    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody Vehicule entity) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(entity));
    }

    // READ (liste) : GET /api/vehicules
    @GetMapping
    public List<Vehicule> getAll() {
        return service.getAll();
    }

    // READ (un élément) : GET /api/vehicules/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE : PUT /api/vehicules/{id}
    @PutMapping("/{id}")
    public Vehicule update(@PathVariable Long id, @RequestBody Vehicule entity) {
        return service.update(id, entity);
    }

    // DELETE : DELETE /api/vehicules/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{idVehicule}/affecter-equipement/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return service.affecterEquipement(
                idVehicule, idEquipement);
    }

    @PutMapping("/{idVehicule}/desaffecter-equipement/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return service.desaffecterEquipement(
                idVehicule, idEquipement);
    }
    // Scénario 1
    @GetMapping("/marque")
    public List<Vehicule> rechercherParMarque(
            @RequestParam String marque) {
        return service.rechercherParMarque(marque);
    }

    // Scénario 5
    @GetMapping("/marque/contient")
    public List<Vehicule> rechercherParMarqueContenant(
            @RequestParam String marque) {
        return service.rechercherParMarqueContenant(marque);
    }

    // Scénario 8
    @GetMapping("/tarif/superieur")
    public List<Vehicule> rechercherTarifSuperieur(
            @RequestParam BigDecimal tarif) {
        return service.rechercherTarifSuperieur(tarif);
    }

    // Scénario 11
    @GetMapping("/marque-statut")
    public List<Vehicule> rechercherParMarqueEtStatut(
            @RequestParam String marque,
            @RequestParam StatutVehicule statut) {
        return service.rechercherParMarqueEtStatut(marque, statut);
    }

    // Scénario 17
    @GetMapping("/disponibles/tarif-croissant")
    public List<Vehicule> rechercherDisponiblesParTarifCroissant() {
        return service.rechercherDisponiblesParTarifCroissant();
    }

}

