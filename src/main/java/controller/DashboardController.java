package controller;

import service.ConsultationService;
import service.PatientService;
import service.RendezVousService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet({"/dashboard", ""})
public class DashboardController extends BaseController {

    private final RendezVousService rendezVous = new RendezVousService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("duJour", rendezVous.duJour());
        req.setAttribute("aVenir", rendezVous.aVenir());
        req.setAttribute("nbPatients", new PatientService().compter());
        req.setAttribute("nbConsultations", new ConsultationService().compter());
        vue(req, resp, "dashboard");
    }
}
