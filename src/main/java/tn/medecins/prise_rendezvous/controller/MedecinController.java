package tn.medecins.prise_rendezvous.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.medecins.prise_rendezvous.DTO.MedecinDTO;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.service.MedecinService;

@RestController
@RequestMapping("/api/medecins")
public class MedecinController {
    private final MedecinService medecinService;
    public MedecinController(
            MedecinService medecinService) {
        this.medecinService = medecinService;
    }

    /*@GetMapping("/{id}")
    public Medecin getById(@PathVariable Long id) {
        return medecinService.findMedecinById(id);
    }*/
    @GetMapping("/{id}")
    public MedecinDTO getById(@PathVariable Long id) {
        return medecinService.findDTOById(id);
    }
}
