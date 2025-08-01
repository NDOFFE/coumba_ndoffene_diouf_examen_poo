import java.time.LocalDate;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Création des utilisateurs
        Etudiant etudiant1 = new Etudiant();
        etudiant1.setId(1);
        etudiant1.setNom("Diouf");
        etudiant1.setPrenom("Ndoffe");
        etudiant1.setEmail("dioufndoffe00@gmail.com");
        etudiant1.setDateInscription(LocalDate.now());

        Formateur formateur1 = new Formateur();
        formateur1.setId(2);
        formateur1.setNom("Ba");
        formateur1.setPrenom("amadou");
        formateur1.setEmail("baamadou0@gmail.com");
        formateur1.setDateInscription(LocalDate.now().minusMonths(3));

        Administrateur admin1 = new Administrateur();
        admin1.setId(3);
        admin1.setNom("ndoye");
        admin1.setPrenom("astou");
        admin1.setEmail("astoungmail.com");
        admin1.setDateInscription(LocalDate.now().minusYears(1));


        Cours coursJava = new Cours();
        coursJava.setCode("JAVA101");
        coursJava.setTitre("Programmation Java Avancée");
        coursJava.setDescription("Cours complet sur Java POO");
        coursJava.setFormateur(formateur1);
        coursJava.setDureeHeures(40);


        coursJava.inscrireEtudiant(etudiant1);

        Evaluation eval1 = new Evaluation();
        eval1.setEtudiant(etudiant1);
        eval1.setCours(coursJava);
        eval1.setNote(16.5);
        eval1.setDateEvaluation(LocalDate.now());
        eval1.setCommentaire("Excellent travail !");


        Plateforme plateforme = new Plateforme();
        plateforme.setNom("E-Learning");
        plateforme.getUtilisateurs().addAll(Arrays.asList(etudiant1, formateur1, admin1));
        plateforme.getCours().add(coursJava);
        plateforme.getEvaluations().add(eval1);


        System.out.println("=== Authentification ===");
        Utilisateur userConnecte = plateforme.authentifier("ndoffediouf00gmail.com", "pass123");
        System.out.println("Utilisateur connecté: " + userConnecte.getPrenom() + " (" + userConnecte.getRole() + ")");


        System.out.println("\n=== Information cours ===");
        System.out.println("Cours: " + coursJava.getTitre());
        System.out.println("Formateur: " + coursJava.getFormateur().getNom());
        System.out.println("Étudiants inscrits: " + coursJava.getEtudiants().size());

        System.out.println("\n=== Évaluation ===");
        System.out.println("Étudiant: " + eval1.getEtudiant().getNom());
        System.out.println("Note: " + eval1.calculerNote());
        System.out.println("Validation: " + (eval1.estValide() ? "Validé" : "Échec"));
        System.out.println("Certificat: " + eval1.genererCertificat());


        System.out.println("\n=== Statistiques étudiant ===");
        etudiant1.calculerStatistiques();
        System.out.println("Moyenne générale: " + etudiant1.getMoyenneGenerale());
    }
}