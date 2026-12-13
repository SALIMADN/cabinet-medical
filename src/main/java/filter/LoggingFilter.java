package filter;

import model.Utilisateur;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Journalise chaque action : date/heure | utilisateur | action | méthode et URL. */
public class LoggingFilter implements Filter {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private Path fichier;

    @Override
    public void init(FilterConfig config) throws ServletException {
        fichier = Path.of(System.getProperty("user.home"), "cabinet-logs", "actions.log");
        try {
            Files.createDirectories(fichier.getParent());
        } catch (IOException e) {
            throw new ServletException(e);
        }
        config.getServletContext().log("Journal des actions : " + fichier);
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        request.setCharacterEncoding("UTF-8");

        // Lu avant ET après : la déconnexion détruit la session, la connexion la crée
        String avant = utilisateur(request);
        try {
            chain.doFilter(req, res);
        } finally {
            String qui = avant != null ? avant : utilisateur(request);
            String url = request.getRequestURI()
                    + (request.getQueryString() == null ? "" : "?" + request.getQueryString());
            ecrire(String.format("%s | %s | %s | %s %s%n",
                    LocalDateTime.now().format(FORMAT), qui == null ? "anonyme" : qui,
                    action(request), request.getMethod(), url));
        }
    }

    private String utilisateur(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        Utilisateur u = (Utilisateur) session.getAttribute("utilisateur");
        return u == null ? null : u.getEmail();
    }

    private String action(HttpServletRequest r) {
        String chemin = r.getServletPath();
        if (chemin.equals("/logout")) return "DECONNEXION";
        if (r.getMethod().equals("POST")) {
            if (chemin.equals("/login")) return "CONNEXION";
            if ("delete".equals(r.getParameter("action"))) return "SUPPRESSION";
            if (chemin.equals("/profil") || "password".equals(r.getParameter("action"))) return "CHANGEMENT_MOT_DE_PASSE";
            String id = r.getParameter("id");
            return id == null || id.isEmpty() ? "AJOUT" : "MODIFICATION";
        }
        if (chemin.equals("/ordonnance")) return "IMPRESSION_ORDONNANCE";
        String q = r.getParameter("q");
        return q != null && !q.isEmpty() ? "RECHERCHE" : "CONSULTATION";
    }

    private synchronized void ecrire(String ligne) throws IOException {
        Files.writeString(fichier, ligne, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
