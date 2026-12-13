package service;

import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import dao.UtilisateurDAO;
import model.Utilisateur;
import util.PasswordUtil;

import java.util.List;

/** Couche métier : les règles sur les comptes. */
public class UtilisateurService {

    private final UtilisateurDAO dao = new UtilisateurDAO();

    /** Retourne l'utilisateur si l'e-mail et le mot de passe sont corrects, sinon null. */
    public Utilisateur connecter(String email, String motDePasse) {
        Utilisateur u = dao.trouverParEmail(email);
        if (u == null || !PasswordUtil.verifier(motDePasse, u.getMotDePasse())) return null;
        u.setMotDePasse(null);  // on ne garde jamais le mot de passe en session
        return u;
    }

    public List<Utilisateur> lister() {
        return dao.lister(Filters.empty(), Sorts.ascending("nom"));
    }

    public void ajouter(String nom, String email, String motDePasse, String role) {
        if (nom.isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("Nom et e-mail valides obligatoires.");
        }
        verifierMotDePasse(motDePasse);
        if (dao.trouverParEmail(email) != null) {
            throw new IllegalArgumentException("Cet e-mail est déjà utilisé.");
        }
        Utilisateur u = new Utilisateur();
        u.setNom(nom);
        u.setEmail(email.toLowerCase());
        u.setMotDePasse(PasswordUtil.hash(motDePasse));
        u.setRole(Utilisateur.DOCTEUR.equals(role) ? Utilisateur.DOCTEUR : Utilisateur.ASSISTANTE);
        dao.ajouter(u);
    }

    public void changerMotDePasse(String id, String nouveau) {
        verifierMotDePasse(nouveau);
        Utilisateur u = dao.trouverParId(id);
        if (u == null) throw new IllegalArgumentException("Utilisateur introuvable.");
        u.setMotDePasse(PasswordUtil.hash(nouveau));
        dao.modifier(id, u);
    }

    public void supprimer(String id, String idConnecte) {
        if (idConnecte.equals(id)) {
            throw new IllegalArgumentException("Vous ne pouvez pas supprimer votre propre compte.");
        }
        dao.supprimer(id);
    }

    /** Premier démarrage : crée un docteur et une assistante pour pouvoir se connecter. */
    public void creerComptesParDefaut() {
        if (dao.compter() > 0) return;
        ajouter("Dr. Alami", "docteur@cabinet.ma", "docteur123", Utilisateur.DOCTEUR);
        ajouter("Sara", "assistante@cabinet.ma", "assistante123", Utilisateur.ASSISTANTE);
    }

    private void verifierMotDePasse(String motDePasse) {
        if (motDePasse.length() < 6) {
            throw new IllegalArgumentException("Le mot de passe doit contenir au moins 6 caractères.");
        }
    }
}
