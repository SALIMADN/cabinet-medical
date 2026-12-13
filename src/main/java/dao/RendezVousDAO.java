package dao;

import model.RendezVous;
import org.bson.Document;

public class RendezVousDAO extends BaseDAO<RendezVous> {

    public RendezVousDAO() { super("rendezvous"); }

    @Override
    protected Document versDocument(RendezVous r) {
        return new Document("patientId", r.getPatientId())
                .append("date", r.getDate())
                .append("heure", r.getHeure())
                .append("motif", r.getMotif())
                .append("statut", r.getStatut());
    }

    @Override
    protected RendezVous depuisDocument(Document d) {
        RendezVous r = new RendezVous();
        r.setId(d.getObjectId("_id").toHexString());
        r.setPatientId(d.getString("patientId"));
        r.setDate(d.getString("date"));
        r.setHeure(d.getString("heure"));
        r.setMotif(d.getString("motif"));
        r.setStatut(d.getString("statut"));
        return r;
    }
}
