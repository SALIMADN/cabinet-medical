package controller;

import model.Consultation;
import model.Patient;
import service.ConsultationService;
import service.OrdonnanceService;
import service.PatientService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ordonnance")
public class OrdonnanceController extends BaseController {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Consultation c = new ConsultationService().trouver(param(req, "id"));
        Patient p = c == null ? null : new PatientService().trouver(c.getPatientId());
        if (p == null || c.getTraitement().isEmpty()) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Aucun traitement à prescrire");
            return;
        }
        resp.setContentType("application/pdf");
        resp.setHeader("Content-Disposition", "inline; filename=ordonnance-" + c.getDate() + ".pdf");
        new OrdonnanceService().genererPdf(resp.getOutputStream(), c, p);
    }
}
