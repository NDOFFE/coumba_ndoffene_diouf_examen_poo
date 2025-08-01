import java.time.LocalDate;

public class Evaluation implements Evaluable {
    private Etudiant etudiant;
    private Cours cours;
    private double note;
    private LocalDate dateEvaluation;
    private String commentaire;

    @Override
    public double calculerNote() {
        return note;
    }

    @Override
    public boolean estValide() {
        return note >= 10;
    }

    @Override
    public String genererCertificat() {
        return "Certificat pour " + etudiant + " - Cours: " + cours;
    }
}