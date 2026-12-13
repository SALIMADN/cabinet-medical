package service;

import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import dao.ConsultationDAO;
import dao.PatientDAO;
import dao.RendezVousDAO;
import model.Patient;
import org.bson.conversions.Bson;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.regex.Pattern;

public class PatientService {

    private final PatientDAO dao = new PatientDAO();

    /** Recherche par mot-clé sur le nom, le prénom, la CIN ou le téléphone. */
    public List<Patient> rechercher(String motCle) {
        Bson filtre = Filters.empty();
        if (!motCle.isEmpty()) {
            Pattern p = Pattern.compile(Pattern.quote(motCle), Pattern.CASE_INSENSITIVE);
            filtre = Filters.or(Filters.regex("nom", p), Filters.regex("prenom", p),
                    Filters.regex("cin", p), Filters.regex("telephone", p));
        }
        return dao.lister(filtre, Sorts.ascending("nom", "prenom"));
    }

    public Patient trouver(String id) { return dao.trouverParId(id); }

    public long compter() { return dao.compter(); }

    public void enregistrer(Patient p) {
        if (p.getNom().isEmpty() || p.getPrenom().isEmpty()) {
            throw new IllegalArgumentException("Le nom et le prénom sont obligatoires.");
        }
        if (!p.getDateNaissance().isEmpty()) {
            try {
                if (LocalDate.parse(p.getDateNaissance()).isAfter(LocalDate.now())) {
                    throw new IllegalArgumentException("La date de naissance est dans le futur.");
                }
            } catch (DateTimeParseException e) {
                throw new IllegalArgumentException("Date de naissance invalide.");
            }
        }
        if (p.getId() == null) dao.ajouter(p);
        else dao.modifier(p.getId(), p);
    }

    /** Supprimer un patient supprime aussi ses rendez-vous et ses consultations. */
    public void supprimer(String id) {
        new RendezVousDAO().supprimerSi(Filters.eq("patientId", id));
        new ConsultationDAO().supprimerSi(Filters.eq("patientId", id));
        dao.supprimer(id);
    }
}
