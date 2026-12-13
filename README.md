# Cabinet Médical : application JEE de consultations

Servlets + JSP (JSTL) + MongoDB, projet Maven, style Tailwind CSS.

## Lancer le projet

1. **MongoDB** sur `localhost:27017` : `docker start pharma-mongo` (ou un MongoDB installé). La base `cabinet` est créée toute seule.
2. **Construire** : `mvn clean package`
3. **Tomcat 9** : dans VS Code, clic droit sur `target/cabinet.war` > *Run on Server*.
4. Ouvrir `http://localhost:18080/cabinet/` (18080 = le port de votre Tomcat 9, 8080 par défaut).

Attention : n'utilisez pas en même temps le service Windows `Tomcat9` et le Tomcat de VS Code (même port).
Internet est nécessaire pour le style (Tailwind est chargé depuis un CDN).

### Comptes créés au premier démarrage
| Rôle | E-mail | Mot de passe |
|---|---|---|
| Docteur | docteur@cabinet.ma | docteur123 |
| Assistante | assistante@cabinet.ma | assistante123 |

### Données de démonstration (seeder)
Au démarrage, si la base ne contient aucun patient, `service/DonneesDemoService` ajoute
5 patients fictifs, 8 rendez-vous (dates relatives à aujourd'hui) et 3 consultations.
Pour repartir de zéro : `docker exec pharma-mongo mongosh cabinet --eval "db.dropDatabase()"`,
puis redémarrer Tomcat.

## Qui peut faire quoi

| Action | Docteur | Assistante |
|---|---|---|
| Ajouter / modifier / chercher un patient | oui | oui |
| Gérer les rendez-vous | oui | oui |
| Dossier médical, consultations, ordonnance PDF | oui | non |
| Supprimer un patient | oui | non |
| Gérer les utilisateurs | oui | non |
| Changer son mot de passe | oui | oui |

## Architecture MVC (à expliquer au professeur)

```
Navigateur -> Filtres -> Controller (Servlet) -> Service (règles) -> DAO -> MongoDB
                              |
                              v
                           Vue (JSP)
```

| Dossier | Rôle |
|---|---|
| `model/` | les objets : Utilisateur, Patient, RendezVous, Consultation |
| `dao/` | accès à la base. `BaseDAO` contient le CRUD commun |
| `service/` | couche métier : validations et règles |
| `controller/` | servlets : lisent la requête, appellent un service, choisissent la JSP |
| `filter/` | authentification et journal |
| `listener/` | démarrage de l'application et compteur d'utilisateurs |
| `webapp/WEB-INF/views/` | pages JSP (inaccessibles directement par URL) |
| `webapp/WEB-INF/tags/` | morceaux réutilisés : mise en page, tableau des rendez-vous |

### Exemple à raconter : ajouter un rendez-vous
1. Le formulaire `rendezvous-form.jsp` envoie un POST à `/rendezvous`.
2. `LoggingFilter` puis `AuthFilter` voient la requête.
3. `RendezVousController.doPost` crée un objet `RendezVous`.
4. `RendezVousService.enregistrer` vérifie le patient, la date et que le créneau est libre.
5. `RendezVousDAO` l'enregistre, puis redirection avec un message de succès
   (redirection après POST : F5 ne renvoie pas le formulaire).

## Où est chaque exigence du sujet

| Exigence | Fichiers |
|---|---|
| 1. MVC en couches | `controller/`, `service/`, `dao/`, `model/`, JSP |
| 2. Base de données, CRUD | `dao/BaseDAO.java`, `util/MongoDBConnection.java` |
| 3. Recherche par mot-clé | `PatientService.rechercher`, `RendezVousService.rechercher` |
| 4. Authentification par session | `AuthController`, `filter/AuthFilter.java` |
| 5. Journal avec un Filter | `filter/LoggingFilter.java`, fichier `<dossier utilisateur>/cabinet-logs/actions.log` |
| 6. Utilisateurs actifs | `listener/ActiveUsersListener.java` (affiché en bas du menu) |
| 7. Gestion des utilisateurs | `UtilisateurController`, `UtilisateurService` |

Bonus : ordonnance PDF (`OrdonnanceService`, bibliothèque OpenPDF).

## Sécurité
- Mots de passe hachés (PBKDF2 + sel) : `util/PasswordUtil.java`.
- Affichage des données avec `<c:out>` / `fn:escapeXml` contre l'injection HTML (XSS).
- Suppressions en POST uniquement.
- Limites : pas de jeton CSRF, comptes par défaut à changer pour un usage réel.
