package tn.medecins.prise_rendezvous.service;

import org.springframework.stereotype.Service;
import tn.medecins.prise_rendezvous.DTO.SpecialiteDTO;
import tn.medecins.prise_rendezvous.entity.Specialite;
import tn.medecins.prise_rendezvous.exception.ResourceNotFoundException;
import tn.medecins.prise_rendezvous.repository.SpecialiteRepository;
import java.util.List;

@Service
public class SpecialiteService {
    private final SpecialiteRepository specialiteRepository;
    public SpecialiteService(
            SpecialiteRepository specialiteRepository) {
        this.specialiteRepository = specialiteRepository;
    }
    public Specialite addSpecialite(
            String nom, String description) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException(
                    "Le nom de la spécialité est obligatoire."
            );
        }
        if (specialiteRepository
                .findByNomIgnoreCase(nom).isPresent()) {
            throw new IllegalArgumentException(
                    "Cette spécialité existe déjà."
            );
        }
        Specialite specialite =
                new Specialite(null, nom, description);
        return specialiteRepository.save(specialite);
    }
    public List<Specialite> getAllSpecialites() {
        return specialiteRepository.findAll();
    }

    public Specialite findById(Long id) {
        return specialiteRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Spécialité introuvable."));
    }
    public List<Specialite> searchByNom(String nom) {
        return specialiteRepository
                .findByNomIgnoreCase(nom)
                .stream()
                .toList();
    }
    public SpecialiteDTO create(SpecialiteDTO dto) {
        Specialite specialite = addSpecialite(
                dto.nom(),
                dto.description()
        );

        return new SpecialiteDTO(
                specialite.getId(),
                specialite.getNom(),
                specialite.getDescription()
        );
    }
}