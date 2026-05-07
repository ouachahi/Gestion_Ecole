package Classe;

public class Utilisateur {
    private  int numCin;
    private  String nom;
    private  String prenom;
    private String role;
    private int numTel;
    private  String email;
    private String mdpSaisi;

     public String getNom() {
         return nom;
     }
     public int getNumCin() {
         return numCin;
     }
     public String getPrenom() {
         return prenom;
     }
     public String getRole() {
         return role;
     }
     public int getNumTel() {
         return numTel;
     }
     public String getEmail() {
         return email;
     }
     public String getMdpSaisi() {
         return mdpSaisi;
     }
     public void setNumCin(int numCin) {
         this.numCin = numCin;
     }

     public void setNom(String nom) {
         this.nom = nom;
     }

     public void setPrenom(String prenom) {
         this.prenom = prenom;
     }

     public void setRole(String profession) {
         this.role  = profession;
     }

     public void setNumTel(int numTel) {
         this.numTel = numTel;
     }

     public void setEmail(String email) {
         this.email = email;
     }
     public void setMdpSaisi(String mdpSaisi) {
         this.mdpSaisi = mdpSaisi;
     }
     public boolean connecter(int cinTentative, String mdpTentative) {
         if (mdpTentative != null) {
             return (cinTentative == this.numCin) && mdpTentative.equals(this.mdpSaisi);
         }
         return false;
     }
     public Utilisateur(int numCin, String nom, String prenom,String role,String email,int numTel, String mdpSaisi) {
         this.numCin = numCin;
         this.nom = nom;
         this.prenom = prenom;
         this.mdpSaisi = mdpSaisi;
         this.email=email;
         this.numTel=numTel;
         this.role=role;
     }
	

 }
