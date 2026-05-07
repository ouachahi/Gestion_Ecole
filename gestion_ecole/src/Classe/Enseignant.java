package Classe;
public class Enseignant extends Utilisateur{
    private int idEns;
    private String specialite;

    public Enseignant(int numCin, String nom, String prenom,String role,String email,int numTel, String mdpSaisi, int idEns, String specialite) {
        super(numCin, nom, prenom,role , email, numTel, mdpSaisi);
        this.idEns = idEns;
        this.specialite = specialite;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public int getIdEns() {
        return idEns;
    }

    public void setIdEns(int idEns) {
        this.idEns = idEns;
    }

    @Override
    public String toString() {
        return getNom() + " " + getPrenom() + " (" + idEns + ")";
    }
}
