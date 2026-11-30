
package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository
        extends JpaRepository<Vehicule, Long> {

    // Scénario 1
    List<Vehicule> findByMarque(String marque);

    // Scénario 5
    List<Vehicule> findByMarqueContaining(String marque);

    // Scénario 8
    List<Vehicule> findByTarifJournalierGreaterThan(
            BigDecimal tarif);

    // Scénario 11
    List<Vehicule> findByMarqueAndStatut(
            String marque, StatutVehicule statut);

    // Scénario 17
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(
            StatutVehicule statut);
}
