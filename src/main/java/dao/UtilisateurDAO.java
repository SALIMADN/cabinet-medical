package dao;

import model.Utilisateur;
import org.bson.Document;

import static com.mongodb.client.model.Filters.eq;

public class UtilisateurDAO extends BaseDAO<Utilisateur> {

    public UtilisateurDAO() { super("utilisateurs"); }

    public Utilisateur trouverParEmail(String email) {
        Document doc = collection().find(eq("email", email.toLowerCase())).first();
        return doc == null ? null : depuisDocument(doc);
    }

    public long compterDocteurs() {
        return collection().countDocuments(eq("role", Utilisateur.DOCTEUR));
    }

    @Override
    protected Document versDocument(Utilisateur u) {
        return new Document("nom", u.getNom())
                .append("email", u.getEmail())
                .append("motDePasse", u.getMotDePasse())
                .append("role", u.getRole());
    }

    @Override
    protected Utilisateur depuisDocument(Document d) {
        Utilisateur u = new Utilisateur();
        u.setId(d.getObjectId("_id").toHexString());
        u.setNom(d.getString("nom"));
        u.setEmail(d.getString("email"));
        u.setMotDePasse(d.getString("motDePasse"));
        u.setRole(d.getString("role"));
        return u;
    }
}
