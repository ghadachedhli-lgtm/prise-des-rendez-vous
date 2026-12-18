package tn.medecins.prise_rendezvous.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.medecins.prise_rendezvous.entity.Specialite;

import java.util.Optional;

public interface SpecialiteRepository extends JpaRepository<Specialite, Long> {
    Optional<Specialite> findByNomIgnoreCase(String nom);
}
