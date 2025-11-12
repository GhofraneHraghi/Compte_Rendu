public class Departement {
    int id;
    String nomDepartement;
    int nombreEmployes;


    public Departement(){}

    public Departement(int id,String nomDepartement,int nombreEmployes){
        this.id =id;
        this.nomDepartement=nomDepartement;
        this.nombreEmployes=nombreEmployes;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public void setNomDepartement(String nom) {
        this.nomDepartement = nomDepartement;
    }

    public int getNombreEmployes() {
        return nombreEmployes;
    }

    public void setNombreEmployes(String prenom) {
        this.nombreEmployes = nombreEmployes;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Departement d = (Departement) obj;
        return this.id == d.id &&
                this.nomDepartement.equalsIgnoreCase(d.nomDepartement);
    }

    @Override
    public String toString() {
        return "Département{" +
                "id=" + id +
                ", nom='" + nomDepartement + '\'' +
                ", nombreEmployes=" + nombreEmployes +
                '}';
    }

}
