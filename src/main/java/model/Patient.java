package model;

import java.time.LocalDate;
import java.time.Period;

public class Patient {
    private String id;
    private String nom;
    private String prenom;
    private String cin;
    private String telephone;
    private String dateNaissance;   // format AAAA-MM-JJ
    private String sexe;
    private String adresse;
    private String antecedents;     // information médicale : réservée au docteur

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(String dateNaissance) { this.dateNaissance = dateNaissance; }
    public String getSexe() { return sexe; }
    public void setSexe(String sexe) { this.sexe = sexe; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public String getAntecedents() { return antecedents; }
    public void setAntecedents(String antecedents) { this.antecedents = antecedents; }

    public String getNomComplet() { return prenom + " " + nom; }

    public Integer getAge() {
        if (dateNaissance == null || dateNaissance.isEmpty()) return null;
        return Period.between(LocalDate.parse(dateNaissance), LocalDate.now()).getYears();
    }
}
