import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {

    private ArrayList<Employe> employes = new ArrayList<>();

    // Ajouter un employé
    @Override
    public void ajouterEmploye(Employe e) {
        employes.add(e);
        System.out.println("Employé ajouté : " + e.getNom());
    }

    // Rechercher un employé par nom
    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : employes) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    // Rechercher un employé par objet
    @Override
    public boolean rechercherEmploye(Employe e) {
        return employes.contains(e);
    }

    // Supprimer un employé
    @Override
    public void supprimerEmploye(Employe e) {
        if (employes.remove(e)) {
            System.out.println("Employé supprimé : " + e.getNom());
        } else {
            System.out.println("Employé introuvable !");
        }
    }

    // Afficher tous les employés
    @Override
    public void displayEmploye() {
        if (employes.isEmpty()) {
            System.out.println("Aucun employé trouvé.");
        } else {
            for (Employe e : employes) {
                System.out.println(e);
            }
        }
    }

    @Override
    public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> resultat = new ArrayList<>();
        for (Employe e : employes) {
            if (e.getNomDepartement().equals(nomDepartement)) {
                resultat.add(e);
            }
        }
        return resultat;
    }


}