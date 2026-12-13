package controller;

import model.Patient;
import service.PatientService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/patients")
public class PatientController extends BaseController {

    private final PatientService service = new PatientService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = param(req, "action");
        if (action.equals("new") || action.equals("edit")) {
            req.setAttribute("patient", action.equals("edit") ? service.trouver(param(req, "id")) : new Patient());
            vue(req, resp, "patient-form");
            return;
        }
        req.setAttribute("patients", service.rechercher(param(req, "q")));
        vue(req, resp, "patients");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        boolean docteur = utilisateur(req).isDocteur();

        if (param(req, "action").equals("delete")) {
            if (!docteur) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Réservé au docteur");
                return;
            }
            service.supprimer(param(req, "id"));
            rediriger(req, resp, "/patients", "Patient supprimé.");
            return;
        }

        Patient p = new Patient();
        p.setId(paramOuNull(req, "id"));
        p.setNom(param(req, "nom"));
        p.setPrenom(param(req, "prenom"));
        p.setCin(param(req, "cin"));
        p.setTelephone(param(req, "telephone"));
        p.setDateNaissance(param(req, "dateNaissance"));
        p.setSexe(param(req, "sexe"));
        p.setAdresse(param(req, "adresse"));
        p.setAntecedents(param(req, "antecedents"));

        // L'assistante ne voit pas les antécédents : on garde ceux déjà enregistrés
        if (!docteur) {
            Patient existant = service.trouver(p.getId());
            p.setAntecedents(existant == null ? "" : existant.getAntecedents());
        }

        try {
            service.enregistrer(p);
            rediriger(req, resp, "/patients", "Patient enregistré.");
        } catch (IllegalArgumentException e) {
            req.setAttribute("erreur", e.getMessage());
            req.setAttribute("patient", p);
            vue(req, resp, "patient-form");
        }
    }
}
