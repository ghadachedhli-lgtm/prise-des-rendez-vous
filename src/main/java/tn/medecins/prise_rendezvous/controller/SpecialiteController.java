package tn.medecins.prise_rendezvous.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.medecins.prise_rendezvous.DTO.SpecialiteDTO;
import tn.medecins.prise_rendezvous.entity.Specialite;
import tn.medecins.prise_rendezvous.service.SpecialiteService;

import java.net.URI;
import java.util.List;

@RestController
    @RequestMapping("/api/specialites")
    public class SpecialiteController {
        private final SpecialiteService specialiteService;
        public SpecialiteController(
                SpecialiteService specialiteService) {
            this.specialiteService = specialiteService;
        }

        @GetMapping
        public List<Specialite> getAll(
                @RequestParam(required = false) String nom) {
            if (nom != null && !nom.isBlank()) {
                return specialiteService.searchByNom(nom);
            }
            return specialiteService.getAllSpecialites();
        }

        @GetMapping("/{id}")
        public Specialite getById(
                @PathVariable Long id,
                @RequestHeader(
                        value = "Accept-Language",
                        defaultValue = "fr") String langue) {
            System.out.println("Langue demandée : " + langue);
            return specialiteService.findById(id);
        }
    @PostMapping
    public ResponseEntity<SpecialiteDTO> create(
            @Valid @RequestBody SpecialiteDTO dto) {

        SpecialiteDTO created =
                specialiteService.create(dto);

        URI location = URI.create(
                "/api/specialites/" + created.id()
        );

        return ResponseEntity
                .created(location)
                .body(created);
    }
    }

