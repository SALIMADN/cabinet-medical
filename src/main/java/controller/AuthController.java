package controller;

import model.Utilisateur;
import service.UtilisateurService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet({"/login", "/logout"})
public class AuthController extends BaseController {

    private final UtilisateurService service = new UtilisateurService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getServletPath().equals("/logout")) {
            HttpSession session = req.getSession(false);
            if (session != null) session.invalidate();
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        vue(req, resp, "login");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Utilisateur u = service.connecter(param(req, "email"), param(req, "motDePasse"));
        if (u == null) {
            req.setAttribute("erreur", "E-mail ou mot de passe incorrect.");
            vue(req, resp, "login");
            return;
        }
        HttpSession ancienne = req.getSession(false);
        if (ancienne != null) ancienne.invalidate();
        req.getSession(true).setAttribute("utilisateur", u);
        resp.sendRedirect(req.getContextPath() + "/dashboard");
    }
}
