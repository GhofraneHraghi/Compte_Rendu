import java.util.*;

public class DepartementHashSet implements IDepartement<Departement> {

    private Set<Departement> departements = new HashSet<>();

    // Ajouter un département
    @Override
    public void ajouterDepartement(Departement d) {
        departements.add(d); // HashSet empêche les doublons
    }

    // Rechercher un département par nom
    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement)) {
                return true;
            }
        }
        return false;
    }

    // rechercher un département par objet (utilise equals)
    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    // Supprimer un département
    @Override
    public void supprimerDepartement(Departement d) {
        departements.remove(d);
    }

    // Afficher tous les départements
    @Override
    public void afficherDepartements() {
        for (Departement d : departements) {
            System.out.println(d);
        }
    }

    // Trier les départements par id
    @Override
    public void trierDepartementsParId() {
        List<Departement> list = new ArrayList<>(departements);
        Collections.sort(list, Comparator.comparingInt(Departement::getId));
        list.forEach(System.out::println);
    }

    // Trier par nom puis nombre d’employés
    @Override
    public void trierDepartementsParNomEtNombreEmployes() {
        List<Departement> list = new ArrayList<>(departements);
        Collections.sort(list, new Comparator<Departement>() {
            @Override
            public int compare(Departement d1, Departement d2) {
                int compNom = d1.getNomDepartement().compareToIgnoreCase(d2.getNomDepartement());
                if (compNom == 0) {
                    return Integer.compare(d1.getNombreEmployes(), d2.getNombreEmployes());
                }
                return compNom;
            }
        });
        list.forEach(System.out::println);
    }
}
