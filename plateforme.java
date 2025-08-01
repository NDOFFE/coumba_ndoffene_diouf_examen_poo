 java.util.ArrayList;
import java.import java.util.ArrayList;
import java.util.List;

public class Plateforme {
    private String nom;
    private List<Utilisateur> utilisateurs = new ArrayList<>();
    private List<Cours> cours = new ArrayList<>();
    private List<Evaluation> evaluations = new ArrayList<>();

    public Utilisateur authentifier(String email, String password) {
        for(Utilisateur user : utilisateurs) {
            if(user.getEmail().equals(email)) {
                user.seConnecter();
                return user;
            }
        }
        return null;
    }
}
        System.out.println("Calcul des statistiques pour le formateur " + getNom());
    }

    public void ajouterCours(String cours) {
        coursEnseignes.add(cours);
    }

public List<Utilisateur> getUtilisateurs()
    { return utilisateurs; }
    public List<Cours> getCours()
     { return cours; }
    public List<Evaluation> getEvaluations()
     { return evaluations; }


    public Utilisateur authentifier(String email, String password) {
        for(Utilisateur user : utilisateurs) {
            // En réel: vérifier le mot de passe haché
            if(user.getEmail().equals(email)) {
                user.seConnecter();
                return user;
            }
        }
        return null;
    }
    public void ajouterUtilisateur(Utilisateur utilisateur) {
        utilisateurs.add(utilisateur);
    }

@java.lang.Override
public java.lang.String toString() {
    return "plateforme{}";
}