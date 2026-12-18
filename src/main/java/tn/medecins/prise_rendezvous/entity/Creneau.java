package tn.medecins.prise_rendezvous.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(name = "creneau")
public class Creneau {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false)
        private LocalDate date;
        @Column(nullable = false)
        private LocalTime heureDebut;
        @Column(nullable = false)
        private LocalTime heureFin;
        @Enumerated(EnumType.STRING)
        @Column(nullable = false)
        private StatutCreneau statut = StatutCreneau.DISPONIBLE;
        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "medecin_id", nullable = false)
        private Medecin medecin;

    //constructeur

    public Creneau(Long id, LocalDate date, LocalTime heureDebut, LocalTime heureFin, StatutCreneau statut) {
        this(id, date, heureDebut, heureFin, statut, null);
    }

    public Creneau(Long id, LocalDate date, LocalTime heureDebut, LocalTime heureFin, StatutCreneau statut, Medecin medecin) {
        this.id = id;
        this.date = date;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.statut = statut;
        this.medecin = medecin;
    }

    public Creneau() {
    }
    //getter

    public Long getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public LocalTime getHeureFin() {
        return heureFin;
    }

    public StatutCreneau getStatut() {
        return statut;
    }

    public Medecin getMedecin() {
        return medecin;
    }

    //setter

    public void setId(Long id) {
        this.id = id;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public void setHeureFin(LocalTime heureFin) {
        this.heureFin = heureFin;
    }

    public void setStatut(StatutCreneau statut) {
        this.statut = statut;
    }

    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }
}
