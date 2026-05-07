package Classe;

    public class Administrateur extends Utilisateur {
        private Integer idAdmin;
        public Administrateur(int numCin, String nom, String prenom,String role,String email,int numTel, String mdpSaisi, Integer idAdmin ){
            super(numCin, nom, prenom,role , email, numTel, mdpSaisi);

            this.idAdmin = idAdmin;
        }
        public Integer getIdAdmin() {
            return idAdmin;
        }
        public void setIdAdmin(Integer idAdmin) {
            this.idAdmin = idAdmin;
        }

        @Override
        public String toString() {
            return getNom() + " " + getPrenom();
        }
    }

