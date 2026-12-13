package filter;

import model.Utilisateur;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Set;

/** Tout est privé sauf /login. Les pages médicales sont réservées au docteur. */
public class AuthFilter implements Filter {

    private static final Set<String> RESERVE_DOCTEUR =
            Set.of("/dossier", "/consultations", "/ordonnance", "/utilisateurs");

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        String chemin = request.getServletPath();

        if (chemin.equals("/login")) {
            chain.doFilter(req, res);
            return;
        }

        HttpSession session = request.getSession(false);
        Utilisateur u = session == null ? null : (Utilisateur) session.getAttribute("utilisateur");
        if (u == null) {
            response.sendRedirect(request.getContextPath() + "/login");
        } else if (RESERVE_DOCTEUR.contains(chemin) && !u.isDocteur()) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Réservé au docteur");
        } else {
            response.setHeader("Cache-Control", "no-store"); // pas de retour arrière après déconnexion
            chain.doFilter(req, res);
        }
    }
}
