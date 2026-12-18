package tn.medecins.prise_rendezvous.Mapper;

import org.springframework.stereotype.Component;
import tn.medecins.prise_rendezvous.DTO.MedecinDTO;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.entity.Specialite;

@Component
public class MedecinMapper {
    public static MedecinDTO toDTO(Medecin medecin) {

        return new MedecinDTO(
                medecin.getId(),
                medecin.getPrenom()
                        + " " + medecin.getNom(),
                medecin.getSpecialites()
                        .stream()
                        .map(Specialite::getNom)
                        .toList()
        );
    }
}
