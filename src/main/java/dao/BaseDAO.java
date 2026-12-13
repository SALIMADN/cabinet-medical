package dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import util.MongoDBConnection;

import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

/** CRUD commun à toutes les collections. Chaque DAO dit seulement comment convertir son objet. */
public abstract class BaseDAO<T> {

    private final String nomCollection;

    protected BaseDAO(String nomCollection) {
        this.nomCollection = nomCollection;
    }

    protected abstract Document versDocument(T objet);

    protected abstract T depuisDocument(Document doc);

    protected MongoCollection<Document> collection() {
        return MongoDBConnection.getDatabase().getCollection(nomCollection);
    }

    public T trouverParId(String id) {
        if (id == null || !ObjectId.isValid(id)) return null;
        Document doc = collection().find(eq("_id", new ObjectId(id))).first();
        return doc == null ? null : depuisDocument(doc);
    }

    public List<T> lister(Bson filtre, Bson tri) {
        List<T> resultat = new ArrayList<>();
        for (Document doc : collection().find(filtre).sort(tri)) {
            resultat.add(depuisDocument(doc));
        }
        return resultat;
    }

    public void ajouter(T objet) {
        collection().insertOne(versDocument(objet));
    }

    public void modifier(String id, T objet) {
        collection().replaceOne(eq("_id", new ObjectId(id)), versDocument(objet));
    }

    public void supprimer(String id) {
        if (id != null && ObjectId.isValid(id)) {
            collection().deleteOne(eq("_id", new ObjectId(id)));
        }
    }

    public void supprimerSi(Bson filtre) {
        collection().deleteMany(filtre);
    }

    public long compter() {
        return collection().countDocuments();
    }
}
