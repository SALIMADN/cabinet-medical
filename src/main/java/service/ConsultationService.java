package service;

import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import dao.ConsultationDAO;
import model.Consultation;

import java.util.List;

public class ConsultationService {

    private final ConsultationDAO dao = new ConsultationDAO();

    public List<Consultation> duPatient(String patientId) {
        return dao.lister(Filters.eq("patientId", patientId), Sorts.descending("date"));
    }

    public Consultation trouver(String id) { return dao.trouverParId(id); }

    public long compter() { return dao.compter(); }

    public void enregistrer(Consultation c) {
        if (c.getMotif().isEmpty()) {
            throw new IllegalArgumentException("Le motif de la consultation est obligatoire.");
        }
        if (c.getId() == null) dao.ajouter(c);
        else dao.modifier(c.getId(), c);
    }

    public void supprimer(String id) { dao.supprimer(id); }
}
