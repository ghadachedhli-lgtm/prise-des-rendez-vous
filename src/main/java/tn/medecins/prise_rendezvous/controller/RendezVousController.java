package tn.medecins.prise_rendezvous.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.medecins.prise_rendezvous.entity.RendezVous;
import tn.medecins.prise_rendezvous.service.RendezVousService;

import java.util.List;

@RestController
@RequestMapping({"/api/rendezvous", "/api/RendezVous"})
@Tag(name = "Rendez-vous", description = "Gestion des rendez-vous")
public class RendezVousController {

    private final RendezVousService rendezVousService;

    public RendezVousController(RendezVousService rendezVousService) {
        this.rendezVousService = rendezVousService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un rendez-vous")
    public RendezVous createRendezVous(
            @RequestParam Long medecinId,
            @RequestParam Long creneauId) {
        return rendezVousService.createRendezVous(
                medecinId, creneauId);
    }

    @GetMapping
    @Operation(summary = "Lister tous les rendez-vous")
    public List<RendezVous> getAllRendezVous() {
        return rendezVousService.getAllRendezVous();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Rechercher un rendez-vous par identifiant")
    public RendezVous getRendezVousById(@PathVariable Long id) {
        return rendezVousService.getRendezVousById(id);
    }

    @GetMapping("/medecin/{medecinId}")
    @Operation(summary = "Lister les rendez-vous d'un médecin")
    public List<RendezVous> getRendezVousByMedecin(
            @PathVariable Long medecinId) {
        return rendezVousService.getRendezVousByMedecin(medecinId);
    }

    @PutMapping("/{id}/annuler")
    @Operation(summary = "Annuler un rendez-vous")
    public RendezVous annulerRendezVous(@PathVariable Long id) {
        return rendezVousService.annulerRendezVous(id);
    }
}
