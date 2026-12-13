package service;

import dao.ConsultationDAO;
import dao.PatientDAO;
import dao.RendezVousDAO;
import model.Consultation;
import model.Patient;
import model.RendezVous;

import java.time.LocalDate;

/** Seeder : remplit une base vide avec des données de démonstration (patients fictifs). */
public class DonneesDemoService {

    private final PatientDAO patients = new PatientDAO();
    private final RendezVousDAO rendezVous = new RendezVousDAO();
    private final ConsultationDAO consultations = new ConsultationDAO();

    public void remplirSiVide() {
        if (patients.compter() > 0) return;   // ne touche jamais à des données existantes

        String youssef = patient("Bennani", "Youssef", "AB123456", "0611111111", "1985-03-14", "M",
                "12 rue Atlas, Rabat", "Allergie à la pénicilline");
        String amina = patient("Tazi", "Amina", "CD234567", "0622222222", "1992-07-02", "F",
                "5 avenue Hassan II, Salé", "Asthme");
        String karim = patient("Idrissi", "Karim", "EF345678", "0633333333", "1970-11-23", "M",
                "8 rue des Orangers, Témara", "Hypertension artérielle");
        String salma = patient("Alaoui", "Salma", "GH456789", "0644444444", "2015-01-30", "F",
                "3 rue Oued Sebou, Rabat", "");
        String hamza = patient("Chraibi", "Hamza", "IJ567890", "0655555555", "2000-09-09", "M",
                "21 boulevard Zerktouni, Kénitra", "");

        LocalDate auj = LocalDate.now();   // dates relatives : la démo reste à jour
        rdv(youssef, auj, "09:00", "Contrôle annuel", RendezVous.PLANIFIE);
        rdv(amina, auj, "10:00", "Toux persistante", RendezVous.PLANIFIE);
        rdv(karim, auj, "11:30", "Suivi tension", RendezVous.PLANIFIE);
        rdv(salma, auj.plusDays(1), "09:30", "Vaccination", RendezVous.PLANIFIE);
        rdv(hamza, auj.plusDays(3), "15:00", "Douleur au genou", RendezVous.PLANIFIE);
        rdv(youssef, auj.plusDays(5), "16:00", "Résultats d'analyses", RendezVous.ANNULE);
        rdv(karim, auj.minusDays(30), "11:00", "Maux de tête", RendezVous.TERMINE);
        rdv(amina, auj.minusDays(12), "14:00", "Crise d'asthme", RendezVous.TERMINE);

        consultation(karim, auj.minusDays(30), "Maux de tête", "Tension élevée (16/10)",
                "Réduire le sel, contrôle dans un mois.",
                "Amlodipine 5 mg - 1 comprimé le matin pendant 30 jours\nParacétamol 1 g - en cas de douleur, 3 fois par jour maximum");
        consultation(amina, auj.minusDays(12), "Crise d'asthme", "Asthme saisonnier",
                "Éviter la poussière.",
                "Salbutamol inhalateur - 2 bouffées en cas de gêne\nBudésonide inhalateur - 1 bouffée matin et soir pendant 1 mois");
        consultation(youssef, auj.minusDays(60), "Fièvre et fatigue", "Grippe",
                "Repos 3 jours.",
                "Paracétamol 1 g - 3 fois par jour pendant 5 jours\nVitamine C 500 mg - 1 par jour pendant 10 jours");
    }

    private String patient(String nom, String prenom, String cin, String telephone, String naissance,
                           String sexe, String adresse, String antecedents) {
        Patient p = new Patient();
        p.setNom(nom);
        p.setPrenom(prenom);
        p.setCin(cin);
        p.setTelephone(telephone);
        p.setDateNaissance(naissance);
        p.setSexe(sexe);
        p.setAdresse(adresse);
        p.setAntecedents(antecedents);
        patients.ajouter(p);
        return new PatientService().rechercher(cin).get(0).getId();
    }

    private void rdv(String patientId, LocalDate date, String heure, String motif, String statut) {
        RendezVous r = new RendezVous();
        r.setPatientId(patientId);
        r.setDate(date.toString());
        r.setHeure(heure);
        r.setMotif(motif);
        r.setStatut(statut);
        rendezVous.ajouter(r);
    }

    private void consultation(String patientId, LocalDate date, String motif, String diagnostic,
                              String notes, String traitement) {
        Consultation c = new Consultation();
        c.setPatientId(patientId);
        c.setDate(date.toString());
        c.setMotif(motif);
        c.setDiagnostic(diagnostic);
        c.setNotes(notes);
        c.setTraitement(traitement);
        c.setMedecin("Dr. Alami");
        consultations.ajouter(c);
    }
}
