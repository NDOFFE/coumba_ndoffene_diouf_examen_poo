import java.util.ArrayList;
import java.util.List;

public class Etudiant extends Utilisateur {
    private String numeroEtudiant;
    private String niveau;
    private List<Cours> coursInscrits = new ArrayList<>();
    private double moyenneGenerale;

    public String getNumeroEtudiant() {
        return numeroEtudiant;
    }

    public void setNumeroEtudiant(String numeroEtudiant) {
        this.numeroEtudiant = numeroEtudiant;
    }

    public String getNiveau() {
        return niveau;
    }

    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }

    public List<Cours> getCoursInscrits() {
        return coursInscrits;
    }

    public void setCoursInscrits(List<Cours> coursInscrits) {
        this.coursInscrits = coursInscrits;
    }

    public double getMoyenneGenerale() {
        return moyenneGenerale;
    }

    public void setMoyenneGenerale(double moyenneGenerale) {
        this.moyenneGenerale = moyenneGenerale;
    }

    @Override
    public String getRole() {
        return "Étudiant";
    }

    @Override
    public void calculerStatistiques() {
        // Calcul de la moyenne générale
        double total = 0;
        for(Cours cours : coursInscrits) {
            total += cours.getMoyenneCours();
        }
        moyenneGenerale = coursInscrits.isEmpty() ? 0 : total / coursInscrits.size();
    }
}