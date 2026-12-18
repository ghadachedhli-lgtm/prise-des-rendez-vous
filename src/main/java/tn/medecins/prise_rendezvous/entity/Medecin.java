package tn.medecins.prise_rendezvous.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
@Entity
@Table(name = "medecin")
public class Medecin {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        @Column(nullable = false)
        private String nom;
        @Column(nullable = false)
        private String prenom;
        @Column(nullable = false, unique = true)
        private String matricule;
        @ManyToMany
        @JoinTable(
                name = "medecin_specialite",
                joinColumns = @JoinColumn(name = "medecin_id"),
                inverseJoinColumns = @JoinColumn(name = "specialite_id")
        )
        private List<Specialite> specialites = new ArrayList<>();
    //constructeur

    public Medecin(Long id, String nom, String prenom, String matricule) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.matricule = matricule;
    }
    public Medecin() {
    }
    //getter

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getMatricule() {
        return matricule;
    }

    public List<Specialite> getSpecialites() {
        return specialites;
    }

    public void addSpecialite(Specialite specialite) {
        specialites.add(specialite);
    }

    //setter

    public void setId(Long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }
}
