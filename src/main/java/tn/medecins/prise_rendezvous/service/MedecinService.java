package tn.medecins.prise_rendezvous.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.medecins.prise_rendezvous.DTO.MedecinDTO;
import tn.medecins.prise_rendezvous.Mapper.MedecinMapper;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.entity.Specialite;
import tn.medecins.prise_rendezvous.exception.ResourceNotFoundException;
import tn.medecins.prise_rendezvous.repository.MedecinRepository;
import java.util.List;
import java.util.Objects;

@Service
public class MedecinService {
    private final MedecinRepository medecinRepository;

    public MedecinService(
            MedecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }

    @Transactional
    public Medecin addMedecin(
            String nom,
            String prenom,
            String matricule,
            List<Specialite> specialites) {
        if (nom == null || nom.isBlank()
                || prenom == null || prenom.isBlank()
                || matricule == null || matricule.isBlank()) {
            throw new IllegalArgumentException(
                    "Les informations du médecin sont obligatoires."
            );
        }
        if (specialites == null || specialites.isEmpty()
                || specialites.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(
                    "Un médecin doit avoir au moins une spécialité valide"
            );
        }
        if (medecinRepository.existsByMatricule(matricule)) {
            throw new IllegalArgumentException(
                    "Ce matricule existe déjà."
            );
        }
        Medecin medecin =
                new Medecin(null, nom, prenom, matricule);
        for (Specialite specialite : specialites) {
            medecin.addSpecialite(specialite);
        }
        return medecinRepository.save(medecin);
    }

    public Medecin findMedecinById(Long id) {
        return medecinRepository.findById(id).orElse(null);
    }
    //Travail à faire
    public Medecin findByMatricule(String matricule) {
        return medecinRepository.findByMatricule(matricule).orElse(null);
    }
    public List<Medecin> findAll() {
        return medecinRepository.findAll();
    }
    //Injecter MedecinMapper par constructeur dans MedecinService

    @Transactional(readOnly = true)
    public MedecinDTO findDTOById(Long id) {
        Medecin medecin = medecinRepository
                .findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Médecin introuvable."));

        return MedecinMapper.toDTO(medecin);
    }
}