package tn.medecins.prise_rendezvous.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.medecins.prise_rendezvous.entity.RendezVous;

import java.util.List;

public interface RendezVousRepository extends JpaRepository<RendezVous, Long> {
    boolean existsByCreneauId(Long creneauId);

    List<RendezVous> findByCreneauMedecinId(Long medecinId);
}