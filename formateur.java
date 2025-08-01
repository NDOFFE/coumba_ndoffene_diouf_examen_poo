import java.util.ArrayList;
import java.util.List;

public class Formateur extends Utilisateur {
    private String numeroEmploye;
    private String specialite;
    private List<Cours> coursEnseignes = new ArrayList<>();
    private double salaire;

    public String getNumeroEmploye() {
        return numeroEmploye;
    }

    public void setNumeroEmploye(String numeroEmploye) {
        this.numeroEmploye = numeroEmploye;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public List<Cours> getCoursEnseignes() {
        return coursEnseignes;
    }

    public void setCoursEnseignes(List<Cours> coursEnseignes) {
        this.coursEnseignes = coursEnseignes;
    }

    public double getSalaire() {
        return salaire;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }

    @Override
    public String getRole() {
        return "Formateur";
    }

    @Override
    public void calculerStatistiques() {
        // Calcul des statistiques d'enseignement
        System.out.println("Calcul des stats pour formateur");
    }
}