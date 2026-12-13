package controller;

import service.UtilisateurService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * /utilisateurs : gestion des comptes (docteur).
 * /profil : chacun change son propre mot de passe.
 */
@WebServlet({"/utilisateurs", "/profil"})
public class UtilisateurController extends BaseController {

    private final UtilisateurService service = new UtilisateurService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        afficher(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String chemin = req.getServletPath();
        String moi = utilisateur(req).getId();
        try {
            if (chemin.equals("/profil")) {
                service.changerMotDePasse(moi, param(req, "motDePasse"));
                rediriger(req, resp, chemin, "Mot de passe modifié.");
                return;
            }
            switch (param(req, "action")) {
                case "delete":
                    service.supprimer(param(req, "id"), moi);
                    rediriger(req, resp, chemin, "Utilisateur supprimé.");
                    break;
                case "password":
                    service.changerMotDePasse(param(req, "id"), param(req, "motDePasse"));
                    rediriger(req, resp, chemin, "Mot de passe modifié.");
                    break;
                default:
                    service.ajouter(param(req, "nom"), param(req, "email"),
                            param(req, "motDePasse"), param(req, "role"));
                    rediriger(req, resp, chemin, "Utilisateur ajouté.");
            }
        } catch (IllegalArgumentException e) {
            req.setAttribute("erreur", e.getMessage());
            afficher(req, resp);
        }
    }

    private void afficher(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getServletPath().equals("/profil")) {
            vue(req, resp, "profil");
        } else {
            req.setAttribute("utilisateurs", service.lister());
            vue(req, resp, "utilisateurs");
        }
    }
}
