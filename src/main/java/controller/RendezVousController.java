package controller;

import model.RendezVous;
import service.PatientService;
import service.RendezVousService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/rendezvous")
public class RendezVousController extends BaseController {

    private final RendezVousService service = new RendezVousService();
    private final PatientService patients = new PatientService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = param(req, "action");
        if (action.equals("new") || action.equals("edit")) {
            RendezVous r = action.equals("edit") ? service.trouver(param(req, "id")) : new RendezVous();
            if (r == null) r = new RendezVous();
            if (action.equals("new")) r.setPatientId(param(req, "patientId"));
            formulaire(req, resp, r);
            return;
        }
        req.setAttribute("liste", service.rechercher(param(req, "q"), param(req, "date")));
        vue(req, resp, "rendezvous");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (param(req, "action").equals("delete")) {
            service.supprimer(param(req, "id"));
            rediriger(req, resp, "/rendezvous", "Rendez-vous supprimé.");
            return;
        }

        RendezVous r = new RendezVous();
        r.setId(paramOuNull(req, "id"));
        r.setPatientId(param(req, "patientId"));
        r.setDate(param(req, "date"));
        r.setHeure(param(req, "heure"));
        r.setMotif(param(req, "motif"));
        r.setStatut(param(req, "statut").isEmpty() ? RendezVous.PLANIFIE : param(req, "statut"));

        try {
            service.enregistrer(r);
            rediriger(req, resp, "/rendezvous", "Rendez-vous enregistré.");
        } catch (IllegalArgumentException e) {
            req.setAttribute("erreur", e.getMessage());
            formulaire(req, resp, r);
        }
    }

    private void formulaire(HttpServletRequest req, HttpServletResponse resp, RendezVous r)
            throws ServletException, IOException {
        req.setAttribute("rdv", r);
        req.setAttribute("patients", patients.rechercher(""));
        vue(req, resp, "rendezvous-form");
    }
}
