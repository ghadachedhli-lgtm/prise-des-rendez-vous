package tn.medecins.prise_rendezvous;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import tn.medecins.prise_rendezvous.entity.Creneau;
import tn.medecins.prise_rendezvous.entity.Medecin;
import tn.medecins.prise_rendezvous.entity.RendezVous;
import tn.medecins.prise_rendezvous.entity.Specialite;
import tn.medecins.prise_rendezvous.repository.MedecinRepository;
import tn.medecins.prise_rendezvous.repository.RendezVousRepository;
import tn.medecins.prise_rendezvous.service.CreneauService;
import tn.medecins.prise_rendezvous.service.MedecinService;
import tn.medecins.prise_rendezvous.service.RendezVousService;
import tn.medecins.prise_rendezvous.service.SpecialiteService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@SpringBootApplication
public class PriseRendezvousApplication {

	public static void main(String[] args) {
		SpringApplication.run(PriseRendezvousApplication.class, args);
	}

	@Bean
	CommandLineRunner demo(
			SpecialiteService specialiteService,
			MedecinService medecinService,
			CreneauService creneauService,
			RendezVousService rendezVousService,
			MedecinRepository medecinRepository,
			RendezVousRepository rendezVousRepository) {
		return args -> {
			if (medecinRepository.existsByMatricule("MED001")) {
				System.out.println("Données déjà présentes.");
				System.out.println("Nombre de rendez-vous : "
						+ rendezVousRepository.count());
				return;
			}
// 1. Créer une spécialité
			Specialite specialite =
					specialiteService.addSpecialite(
							"Cardiologie",

							"Spécialité médicale du cœur"

					);
// 2. Créer un médecin
			Medecin medecin = medecinService.addMedecin(
					"Ben Ali",
					"Amine",
					"MED001",
					List.of(specialite)
			);
// 3. Créer un créneau
			Creneau creneau = creneauService.addCreneauToMedecin(
					medecin,
					LocalDate.now().plusDays(2),
					LocalTime.of(9, 0),
					LocalTime.of(9, 30)
			);
// 4. Réserver le créneau
			RendezVous rdv = null;
			try {
				rdv = rendezVousService.addRendezVous(
						medecin.getId(),
						creneau.getId()

				);
			} catch (IllegalArgumentException
					 | IllegalStateException e) {
				System.err.println("Erreur métier : " + e.getMessage());
			}
// 5. Afficher le résultat
			if (rdv != null) {
				System.out.println("===== RENDEZ-VOUS CRÉÉ =====");
				System.out.println("Identifiant : " + rdv.getId());
				System.out.println("Médecin : "
						+ medecin.getPrenom() + " " + medecin.getNom());
				System.out.println("Spécialité : " + specialite.getNom());
				System.out.println("Date : " + creneau.getDate());
				System.out.println("Horaire : "
						+ creneau.getHeureDebut()
						+ " - " + creneau.getHeureFin());

				System.out.println("Statut : " + rdv.getStatut());
			}
		};
	}
}