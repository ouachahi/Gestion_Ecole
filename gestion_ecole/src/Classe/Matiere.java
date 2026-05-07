package Classe;
    public class Matiere {
        private int codeMatiere;
        private String nomMatiere;
        private double coefficient;
        private int idEns;

        public Matiere(int codeMatiere, String nomMatiere, double coefficient,int idEns) {
            this.codeMatiere = codeMatiere;
            this.nomMatiere = nomMatiere;
            this.coefficient = coefficient;
            this.idEns=idEns;
        }

        public int getCodeMatiere() {
            return codeMatiere;
        }

        public void setCodeMatiere(int codeMatiere) {
            this.codeMatiere = codeMatiere;
        }

        public String getNomMatiere() {
            return nomMatiere;
        }

        public void setNomMatiere(String nomMatiere) {
            this.nomMatiere = nomMatiere;
        }

        public double getCoefficient() {
            return coefficient;
        }

        public void setCoefficient(double coefficient) {
            this.coefficient = coefficient;
        }

		public int  getIdEns() {
			return idEns;
		}

		public void setIdEns(int idEns) {
			this.idEns = idEns;
		}

        @Override
        public String toString() {
            return nomMatiere + " (" + codeMatiere + ")";
        }
    }
