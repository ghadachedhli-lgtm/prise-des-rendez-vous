package tn.medecins.prise_rendezvous.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.medecins.prise_rendezvous.entity.Creneau;
import tn.medecins.prise_rendezvous.entity.StatutCreneau;

import java.util.List;

public interface CreneauRepository extends JpaRepository<Creneau, Long> {
    List<Creneau> findByMedecinId(Long medecinId);
    List<Creneau> findByMedecinIdAndStatut(
            Long medecinId, StatutCreneau statut);

}