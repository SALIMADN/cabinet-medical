package model;

public class RendezVous {
    public static final String PLANIFIE = "PLANIFIE";
    public static final String TERMINE = "TERMINE";
    public static final String ANNULE = "ANNULE";

    private String id;
    private String patientId;
    private String date;        // AAAA-MM-JJ
    private String heure;       // HH:MM
    private String motif;
    private String statut = PLANIFIE;
    private String patientNom;  // rempli pour l'affichage, non enregistré

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getHeure() { return heure; }
    public void setHeure(String heure) { this.heure = heure; }
    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public String getPatientNom() { return patientNom; }
    public void setPatientNom(String patientNom) { this.patientNom = patientNom; }
}
