import java.util.List;

public class Administrateur extends Utilisateur {
    private List<String> droitsAcces;
    private String departement;

    public List<String> getDroitsAcces() {
        return droitsAcces;
    }

    public void setDroitsAcces(List<String> droitsAcces) {
        this.droitsAcces = droitsAcces;
    }

    public String getDepartement() {
        return departement;
    }

    public void setDepartement(String departement) {
        this.departement = departement;
    }

    @Override
    public String getRole() {
        return "Administrateur";
    }

    @Override
    public void calculerStatistiques() {
        // Calcul des statistiques administratives
        System.out.println("Calcul des stats admin");
    }
}