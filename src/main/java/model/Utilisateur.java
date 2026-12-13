package model;

import java.io.Serializable;

public class Utilisateur implements Serializable {
    public static final String DOCTEUR = "DOCTEUR";
    public static final String ASSISTANTE = "ASSISTANTE";

    private String id;
    private String nom;
    private String email;
    private String motDePasse;
    private String role;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMotDePasse() { return motDePasse; }
    public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public boolean isDocteur() { return DOCTEUR.equals(role); }
}
