package tn.medecins.prise_rendezvous.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.medecins.prise_rendezvous.entity.Utilisateur;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
        Optional<Utilisateur> findByUsername(
                String username
);
        boolean existsByUsername(String username);
        boolean existsByEmail(String email);
}
