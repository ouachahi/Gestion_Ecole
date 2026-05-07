package Classe;
import java.util.List;

 public class Etudiant extends Utilisateur {
    private String niveau;
    private String departement;
    private int numInsc;
    private String classe;

    public void consulterListeMatiere() {}
    public void consulterListeEtudiant() { }

    public String getNiveau() { return niveau; }
    public void setNiveau(String niveau) { this.niveau = niveau; }
     public Etudiant(int numCin, String nom, String prenom,String role,String email,int numTel, String mdpSaisi, int numInsc,String niveau ,String classe,String departement) {
         super(numCin, nom, prenom,role , email, numTel, mdpSaisi);

         this.numInsc = numInsc;
         this.classe = classe;
         this.departement=departement;
         this.niveau=niveau;
         
     }

     public void setDepartement(String departement) {
         this.departement = departement;
     }

     public void setClasse(String classe) {
         this.classe = classe;
     }

     public void setNumInsc(int numInsc) {
         this.numInsc = numInsc;
     }

     public String getDepartement() {
         return departement;
     }

     public int getNumInsc() {
         return numInsc;
     }

     public String getClasse() {
         return classe;
     }

     @Override
     public String toString() {
         return getNom() + " " + getPrenom() + " (" + numInsc + ")";
     }
 }
