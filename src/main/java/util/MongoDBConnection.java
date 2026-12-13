package util;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/** Une seule connexion MongoDB partagée par toute l'application. */
public class MongoDBConnection {

    private static MongoClient client;

    public static synchronized MongoDatabase getDatabase() {
        if (client == null) {
            client = MongoClients.create("mongodb://localhost:27017");
        }
        return client.getDatabase("cabinet");
    }

    public static synchronized void close() {
        if (client != null) {
            client.close();
            client = null;
        }
    }
}
