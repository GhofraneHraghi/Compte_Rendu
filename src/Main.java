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
    }
}
