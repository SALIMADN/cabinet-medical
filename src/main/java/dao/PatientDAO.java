package dao;

import model.Patient;
import org.bson.Document;

public class PatientDAO extends BaseDAO<Patient> {

    public PatientDAO() { super("patients"); }

    @Override
    protected Document versDocument(Patient p) {
        return new Document("nom", p.getNom())
                .append("prenom", p.getPrenom())
                .append("cin", p.getCin())
                .append("telephone", p.getTelephone())
                .append("dateNaissance", p.getDateNaissance())
                .append("sexe", p.getSexe())
                .append("adresse", p.getAdresse())
                .append("antecedents", p.getAntecedents());
    }

    @Override
    protected Patient depuisDocument(Document d) {
        Patient p = new Patient();
        p.setId(d.getObjectId("_id").toHexString());
        p.setNom(d.getString("nom"));
        p.setPrenom(d.getString("prenom"));
        p.setCin(d.getString("cin"));
        p.setTelephone(d.getString("telephone"));
        p.setDateNaissance(d.getString("dateNaissance"));
        p.setSexe(d.getString("sexe"));
        p.setAdresse(d.getString("adresse"));
        p.setAntecedents(d.getString("antecedents"));
        return p;
    }
}
