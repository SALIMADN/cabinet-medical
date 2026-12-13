package listener;

import service.DonneesDemoService;
import service.UtilisateurService;
import util.MongoDBConnection;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

/** Au démarrage : crée les comptes par défaut. À l'arrêt : ferme la connexion. */
public class AppListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent e) {
        try {
            new UtilisateurService().creerComptesParDefaut();
            new DonneesDemoService().remplirSiVide();
        } catch (RuntimeException ex) {
            e.getServletContext().log("MongoDB inaccessible : démarrez-le sur le port 27017", ex);
        }
    }

    @Override
    public void contextDestroyed(ServletContextEvent e) {
        MongoDBConnection.close();
    }
}
