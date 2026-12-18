package tn.medecins.prise_rendezvous.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "rendez_vous")
public class RendezVous {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private LocalDateTime dateCreation;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutRendezVous statut;
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "creneau_id",
            nullable = false,
            unique = true
    )
    private Creneau creneau;
    //constructeur

    public RendezVous(Long id, LocalDateTime dateCreation, StatutRendezVous statut) {
        this(id, dateCreation, statut, null);
    }
    public RendezVous(){

    }

    public RendezVous(Long id, LocalDateTime dateCreation, StatutRendezVous statut, Creneau creneau) {
        this.id = id;
        this.dateCreation = dateCreation;
        this.statut = statut;
        this.creneau = creneau;
    }
    //getter

    public Long getId() {
        return id;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public StatutRendezVous getStatut() {
        return statut;
    }

    public Creneau getCreneau() {
        return creneau;
    }

    //setter

    public void setId(Long id) {
        this.id = id;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public void setStatut(StatutRendezVous statut) {
        this.statut = statut;
    }

    public void setCreneau(Creneau creneau) {
        this.creneau = creneau;
    }
}
