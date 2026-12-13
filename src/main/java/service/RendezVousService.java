package service;

import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import dao.PatientDAO;
import dao.RendezVousDAO;
import model.Patient;
import model.RendezVous;
import org.bson.conversions.Bson;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.stream.Collectors;

public class RendezVousService {

    private final RendezVousDAO dao = new RendezVousDAO();
    private final PatientDAO patientDAO = new PatientDAO();

    /** Liste filtrée par date (facultative) et par mot-clé (patient ou motif). */
    public List<RendezVous> rechercher(String motCle, String date) {
        Bson filtre = date.isEmpty() ? Filters.empty() : Filters.eq("date", date);
        String mot = motCle.toLowerCase();
        return avecNoms(dao.lister(filtre, Sorts.ascending("date", "heure"))).stream()
                .filter(r -> (r.getPatientNom() + " " + r.getMotif()).toLowerCase().contains(mot))
                .collect(Collectors.toList());
    }

    public List<RendezVous> duJour() {
        return rechercher("", LocalDate.now().toString());
    }

    public List<RendezVous> aVenir() {
        return avecNoms(dao.lister(
                Filters.and(Filters.gt("date", LocalDate.now().toString()),
                        Filters.eq("statut", RendezVous.PLANIFIE)),
                Sorts.ascending("date", "heure")));
    }

    public RendezVous trouver(String id) { return dao.trouverParId(id); }

    public void enregistrer(RendezVous r) {
        if (patientDAO.trouverParId(r.getPatientId()) == null) {
            throw new IllegalArgumentException("Choisissez un patient.");
        }
        try {
            LocalDate.parse(r.getDate());
            LocalTime.parse(r.getHeure());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Date ou heure invalide.");
        }
        // Règle métier : pas deux rendez-vous actifs au même moment
        boolean occupe = !RendezVous.ANNULE.equals(r.getStatut()) && dao.lister(
                        Filters.and(Filters.eq("date", r.getDate()), Filters.eq("heure", r.getHeure()),
                                Filters.ne("statut", RendezVous.ANNULE)),
                        Sorts.ascending("heure")).stream()
                .anyMatch(autre -> !autre.getId().equals(r.getId()));
        if (occupe) throw new IllegalArgumentException("Ce créneau est déjà réservé.");

        if (r.getId() == null) dao.ajouter(r);
        else dao.modifier(r.getId(), r);
    }

    public void terminer(String id) {
        RendezVous r = dao.trouverParId(id);
        if (r != null) {
            r.setStatut(RendezVous.TERMINE);
            dao.modifier(id, r);
        }
    }

    public void supprimer(String id) { dao.supprimer(id); }

    private List<RendezVous> avecNoms(List<RendezVous> liste) {
        for (RendezVous r : liste) {
            Patient p = patientDAO.trouverParId(r.getPatientId());
            r.setPatientNom(p == null ? "(supprimé)" : p.getNomComplet());
        }
        return liste;
    }
}
