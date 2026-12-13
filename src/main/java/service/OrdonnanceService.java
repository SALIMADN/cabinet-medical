package service;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.draw.LineSeparator;
import com.lowagie.text.pdf.PdfWriter;
import model.Consultation;
import model.Patient;

import java.io.OutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/** Écrit l'ordonnance d'une consultation au format PDF. */
public class OrdonnanceService {

    public void genererPdf(OutputStream sortie, Consultation c, Patient p) {
        Font titre = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
        Font gras = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
        Font normal = FontFactory.getFont(FontFactory.HELVETICA, 12);
        String date = LocalDate.parse(c.getDate()).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        Document pdf = new Document(PageSize.A5, 40, 40, 40, 40);
        PdfWriter.getInstance(pdf, sortie);
        pdf.open();

        pdf.add(new Paragraph(c.getMedecin(), titre));
        pdf.add(new Paragraph("Cabinet Médical", normal));
        pdf.add(new Chunk(new LineSeparator()));

        Paragraph quand = new Paragraph("Le " + date, normal);
        quand.setAlignment(Element.ALIGN_RIGHT);
        pdf.add(quand);

        String age = p.getAge() == null ? "" : " (" + p.getAge() + " ans)";
        pdf.add(new Paragraph("Patient : " + p.getNomComplet() + age, gras));

        Paragraph entete = new Paragraph("ORDONNANCE", titre);
        entete.setAlignment(Element.ALIGN_CENTER);
        entete.setSpacingBefore(20);
        entete.setSpacingAfter(20);
        pdf.add(entete);

        int numero = 1;
        for (String ligne : c.getTraitement().split("\\R")) {
            if (ligne.isBlank()) continue;
            Paragraph medicament = new Paragraph(numero++ + ". " + ligne.trim(), normal);
            medicament.setSpacingAfter(8);
            pdf.add(medicament);
        }

        Paragraph signature = new Paragraph("Signature et cachet", gras);
        signature.setAlignment(Element.ALIGN_RIGHT);
        signature.setSpacingBefore(50);
        pdf.add(signature);
        pdf.close();
    }
}
