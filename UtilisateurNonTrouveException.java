
public class UtilisateurNonTrouveException extends Exception {

    public UtilisateurNonTrouveException() {
        super("Utilisateur non trouvé");
    }

    public UtilisateurNonTrouveException(String message) {
        super(message);
    }

    public UtilisateurNonTrouveException(String message, Throwable cause) {
        super(message, cause);
    }
}
System.out.println("Description: " + coursJava.getDescription());
        System.out.println("Formateur: " + coursJava.getFormateur().getPrenom() + " " + coursJava.getFormateur().getNom());
        System.out.println("Durée: " + coursJava.getDureeHeures() + " heures");
        System.out.println("Étudiants inscrits: " + coursJava.getEtudiantsInscrits().size());

        System.out.println("\n=== Évaluations ===");
        for (Evaluation eval : plateforme.getEvaluations()) {
            System.out.println("Évaluation de " + eval.getEtudiant().getPrenom() + ": " + eval.getNote() + "/20");
            System.out.println("Commentaire: " + eval.getCommentaire());
        }
