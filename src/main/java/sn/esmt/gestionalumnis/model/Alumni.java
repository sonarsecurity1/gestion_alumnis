package sn.esmt.gestionalumnis.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Alumni {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String matricule;
    private String nom;
    private String prenom;
    private String promotion;
    private String diplomeSortie;
    private int anneeSoutenance;
    private String sujetMemoire;
    private String sexe;
    private String nationalite;
    private String situationPro;

    public Alumni() {
    }

    public Alumni(String matricule, String nom, String prenom, String promotion, String diplomeSortie, int anneeSoutenance, String sujetMemoire, String sexe, String nationalite, String situationPro) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.promotion = promotion;
        this.diplomeSortie = diplomeSortie;
        this.anneeSoutenance = anneeSoutenance;
        this.sujetMemoire = sujetMemoire;
        this.sexe = sexe;
        this.nationalite = nationalite;
        this.situationPro = situationPro;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getPromotion() {
        return promotion;
    }

    public void setPromotion(String promotion) {
        this.promotion = promotion;
    }

    public String getDiplomeSortie() {
        return diplomeSortie;
    }

    public void setDiplomeSortie(String diplomeSortie) {
        this.diplomeSortie = diplomeSortie;
    }

    public int getAnneeSoutenance() {
        return anneeSoutenance;
    }

    public void setAnneeSoutenance(int anneeSoutenance) {
        this.anneeSoutenance = anneeSoutenance;
    }

    public String getSujetMemoire() {
        return sujetMemoire;
    }

    public void setSujetMemoire(String sujetMemoire) {
        this.sujetMemoire = sujetMemoire;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }

    public String getNationalite() {
        return nationalite;
    }

    public void setNationalite(String nationalite) {
        this.nationalite = nationalite;
    }

    public String getSituationPro() {
        return situationPro;
    }

    public void setSituationPro(String situationPro) {
        this.situationPro = situationPro;
    }
}
