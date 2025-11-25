import java.util.*;

public class AffectationHashMap {

    private Map<Employe, Departement> affectations;

    public AffectationHashMap() {
        affectations = new HashMap<>();
    }

    public void ajouterEmployeDepartement(Employe e, Departement d) {

        if (affectations.containsKey(e)) {
            System.out.println(" Erreur : L'employé " + e.getNom() + " est déjà affecté à : "
                    + affectations.get(e).getNomDepartement());
            return;
        }

        affectations.put(e, d);
        System.out.println("Affectation réussie : " + e.getNom() + " → " + d.getNomDepartement());
    }

    public void afficherEmployesEtDepartements() {

        if (affectations.isEmpty()) {
            System.out.println(" Aucune affectation enregistrée.");
            return;
        }

        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            Employe e = entry.getKey();
            Departement d = entry.getValue();

            System.out.println(e.getNom() + " " + e.getPrenom()
                    + " Département : " + d.getNomDepartement());
        }
    }

    public void supprimerEmploye(Employe e) {

        if (affectations.remove(e) != null)
            System.out.println(" Employé supprimé : " + e.getNom());
        else
            System.out.println(" Employé introuvable !");
    }


    public void supprimerEmployeEtDepartement(Employe e, Departement d) {

        if (!affectations.containsKey(e)) {
            System.out.println(" Aucun employé trouvé.");
            return;
        }

        if (!affectations.get(e).equals(d)) {
            System.out.println(" L’employé est affecté à un autre département !");
            return;
        }

        affectations.remove(e);
        System.out.println(" Affectation supprimée : " + e.getNom() + " → " + d.getNomDepartement());
    }


    public void afficherEmployes() {



        for (Employe e : affectations.keySet()) {
            System.out.println( e);
        }
    }

    public void afficherDepartements() {


        Set<Departement> deps = new HashSet<>(affectations.values());

        for (Departement d : deps) {
            System.out.println(d);
        }
    }


    public boolean rechercherEmploye(Employe e) {
        return affectations.containsKey(e);
    }


    public boolean rechercherDepartement(Departement d) {
        return affectations.containsValue(d);
    }


    public TreeMap<Employe, Departement> trierMap() {

        TreeMap<Employe, Departement> sorted =
                new TreeMap<>(Comparator.comparingInt(Employe::getId));

        sorted.putAll(affectations);

        return sorted;
    }
}
