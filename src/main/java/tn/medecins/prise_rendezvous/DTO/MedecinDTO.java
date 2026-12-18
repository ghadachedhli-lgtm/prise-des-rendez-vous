package tn.medecins.prise_rendezvous.DTO;

import java.util.List;

public record MedecinDTO(Long id, String nomComplet, List<String> specialites) {

}
