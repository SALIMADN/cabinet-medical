package controller;

import model.Utilisateur;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Petites méthodes partagées par tous les contrôleurs. */
public abstract class BaseController extends HttpServlet {

    /** Paramètre nettoyé, jamais null. */
    protected String param(HttpServletRequest req, String nom) {
        String valeur = req.getParameter(nom);
        return valeur == null ? "" : valeur.trim();
    }

    protected String paramOuNull(HttpServletRequest req, String nom) {
        String valeur = param(req, nom);
        return valeur.isEmpty() ? null : valeur;
    }

    protected Utilisateur utilisateur(HttpServletRequest req) {
        return (Utilisateur) req.getSession().getAttribute("utilisateur");
    }

    protected void vue(HttpServletRequest req, HttpServletResponse resp, String page)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/" + page + ".jsp").forward(req, resp);
    }

    /** Redirection avec un message de succès affiché sur la page suivante. */
    protected void rediriger(HttpServletRequest req, HttpServletResponse resp, String chemin, String message)
            throws IOException {
        req.getSession().setAttribute("flash", message);
        resp.sendRedirect(req.getContextPath() + chemin);
    }
}
