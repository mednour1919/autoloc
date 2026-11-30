package tn.esprit.autoloc.service;

import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;



public interface IVehiculeService {
    Vehicule create(Vehicule entity);

    List<Vehicule> getAll();

    Optional<Vehicule> getById(Long id);

    Vehicule update(Long id, Vehicule entity);

    void delete(Long id);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);

    List<Vehicule> rechercherParMarque(String marque);

    List<Vehicule> rechercherParMarqueContenant(String marque);

    List<Vehicule> rechercherTarifSuperieur(BigDecimal tarif);

    List<Vehicule> rechercherParMarqueEtStatut(
            String marque, StatutVehicule statut);

    List<Vehicule> rechercherDisponiblesParTarifCroissant();
}
