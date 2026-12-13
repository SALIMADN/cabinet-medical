package listener;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Compte les utilisateurs actifs. Une session n'est créée qu'à la connexion
 * (login.jsp utilise session="false"), donc 1 session = 1 utilisateur connecté.
 */
public class ActiveUsersListener implements HttpSessionListener {

    private final AtomicInteger actifs = new AtomicInteger();

    @Override
    public void sessionCreated(HttpSessionEvent e) {
        e.getSession().getServletContext().setAttribute("utilisateursActifs", actifs.incrementAndGet());
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent e) {
        int restant = actifs.updateAndGet(n -> Math.max(0, n - 1));
        e.getSession().getServletContext().setAttribute("utilisateursActifs", restant);
    }
}
