import java.util.List;

public class Main {
    public static void main(String[] args) {
        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(3, "Ali", "Ben Salah", "IT", 2);
        Employe e2 = new Employe(1, "Sana", "Trabelsi", "RH", 1);
        Employe e3 = new Employe(2, "Ahmed", "Hammami", "IT", 3);
        Employe e4 = new Employe(4, "Mouna", "Jaziri", "Finance", 2);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);
        societe.ajouterEmploye(e4);


        societe.displayEmploye();


        List<Employe> itEmployes = societe.rechercherParDepartement("IT");
        if (itEmployes.isEmpty()) {
            System.out.println("Aucun employé trouvé dans le département IT.");
        } else {
            for (Employe e : itEmployes) {
                System.out.println(e);
            }
        }

        DepartementHashSet gestion = new DepartementHashSet();

        Departement d1 = new Departement(1, "Informatique", 25);
        Departement d2 = new Departement(2, "Comptabilité", 10);
        Departement d3 = new Departement(3, "Informatique", 15);

        gestion.ajouterDepartement(d1);
        gestion.ajouterDepartement(d2);
        gestion.ajouterDepartement(d3);

        System.out.println(" Liste des départements :");
        gestion.afficherDepartements();

        System.out.println("Recherche 'Informatique' : " + gestion.rechercherDepartement("Informatique"));

        System.out.println(" Tri par ID :");
        gestion.trierDepartementsParId();

        System.out.println("Tri par Nom et Nombre d'employés :");
        gestion.trierDepartementsParNomEtNombreEmployes();

        // Gestion des affectations
        AffectationHashMap gestion2 = new AffectationHashMap();

        // Affectations correctes
        gestion2.ajouterEmployeDepartement(e1, d1);
        gestion2.ajouterEmployeDepartement(e2, d2);
        gestion2.ajouterEmployeDepartement(e3, d3);

        // Affichage
        gestion2.afficherEmployesEtDepartements();

        // Test : essayer d’affecter deux fois le même employé
        gestion2.ajouterEmployeDepartement(e1, d3);
    }


}
