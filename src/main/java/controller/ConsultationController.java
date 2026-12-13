package controller;

import model.Consultation;
import model.Patient;
import model.RendezVous;
import service.ConsultationService;
import service.PatientService;
import service.RendezVousService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;

/** Dossier patient et consultations (docteur uniquement, voir AuthFilter). */
@WebServlet({"/dossier", "/consultations"})
public class ConsultationController extends BaseController {

    private final ConsultationService service = new ConsultationService();
    private final PatientService patients = new PatientService();
    private final RendezVousService rendezVous = new RendezVousService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Consultation c = service.trouver(param(req, "id"));
        Patient patient = patients.trouver(c != null ? c.getPatientId() : param(req, "patientId"));
        if (patient == null) {
            resp.sendRedirect(req.getContextPath() + "/patients");
            return;
        }
        req.setAttribute("patient", patient);

        if (req.getServletPath().equals("/dossier")) {
            req.setAttribute("consultations", service.duPatient(patient.getId()));
            vue(req, resp, "dossier");
            return;
        }

        if (c == null) {
            c = new Consultation();
            c.setPatientId(patient.getId());
            c.setDate(LocalDate.now().toString());
            RendezVous r = rendezVous.trouver(param(req, "rdvId"));
            if (r != null) c.setMotif(r.getMotif());
        }
        req.setAttribute("consultation", c);
        vue(req, resp, "consultation-form");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String patientId = param(req, "patientId");
        if (patients.trouver(patientId) == null) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Patient inconnu");
            return;
        }
        String dossier = "/dossier?patientId=" + patientId;

        if (param(req, "action").equals("delete")) {
            service.supprimer(param(req, "id"));
            rediriger(req, resp, dossier, "Consultation supprimée.");
            return;
        }

        Consultation c = new Consultation();
        c.setId(paramOuNull(req, "id"));
        c.setPatientId(patientId);
        c.setMotif(param(req, "motif"));
        c.setDiagnostic(param(req, "diagnostic"));
        c.setNotes(param(req, "notes"));
        c.setTraitement(param(req, "traitement"));

        Consultation existante = service.trouver(c.getId());
        c.setDate(existante == null ? LocalDate.now().toString() : existante.getDate());
        c.setMedecin(existante == null ? utilisateur(req).getNom() : existante.getMedecin());

        try {
            service.enregistrer(c);
            rendezVous.terminer(param(req, "rdvId"));
            rediriger(req, resp, dossier, "Consultation enregistrée.");
        } catch (IllegalArgumentException e) {
            req.setAttribute("erreur", e.getMessage());
            req.setAttribute("patient", patients.trouver(patientId));
            req.setAttribute("consultation", c);
            vue(req, resp, "consultation-form");
        }
    }
}
