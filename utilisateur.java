import java.time.LocalDate;

public abstract class Utilisateur {
    protected int id;
    protected String nom;
    protected String prenom;
    protected String email;
    protected LocalDate dateInscription;

    public abstract String getRole();
    public abstract void calculerStatistiques();

    public void seConnecter() {
        System.out.println("Connexion de " + email);
    }



    public int hashCode() {
        return Objects.hash(super.hashCode(), id, nom, prenom, email, dateInscription);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDateInscription() {
        return dateInscription;
    }

    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }

    public void seDeconnecter() {
        System.out.println("Déconnexion de " + email);
    }

    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        Utilisateur that = (Utilisateur) object;
        return id == that.id && java.util.Objects.equals(nom, that.nom) && java.util.Objects.equals(prenom, that.prenom) && java.util.Objects.equals(email, that.email) && java.util.Objects.equals(dateInscription, that.dateInscription);
    }

    @Override
    public String toString() {
        return "ID: " + id + "\nNom: " + nom + "\nPrénom: " + prenom + 
               "\nEmail: " + email + "\nInscrit le: " + dateInscription;
    }
}