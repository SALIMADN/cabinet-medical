package dao;

import model.Consultation;
import org.bson.Document;

public class ConsultationDAO extends BaseDAO<Consultation> {

    public ConsultationDAO() { super("consultations"); }

    @Override
    protected Document versDocument(Consultation c) {
        return new Document("patientId", c.getPatientId())
                .append("date", c.getDate())
                .append("motif", c.getMotif())
                .append("diagnostic", c.getDiagnostic())
                .append("notes", c.getNotes())
                .append("traitement", c.getTraitement())
                .append("medecin", c.getMedecin());
    }

    @Override
    protected Consultation depuisDocument(Document d) {
        Consultation c = new Consultation();
        c.setId(d.getObjectId("_id").toHexString());
        c.setPatientId(d.getString("patientId"));
        c.setDate(d.getString("date"));
        c.setMotif(d.getString("motif"));
        c.setDiagnostic(d.getString("diagnostic"));
        c.setNotes(d.getString("notes"));
        c.setTraitement(d.getString("traitement"));
        c.setMedecin(d.getString("medecin"));
        return c;
    }
}
