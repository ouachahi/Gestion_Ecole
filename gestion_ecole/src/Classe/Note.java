package Classe;
    public class Note {
        private double valeurNote;
        private Etudiant etudiant;
        private Matiere matiere;

        public Note( Etudiant etudiant, Matiere matiere,double valeurNote) {
            this.valeurNote = valeurNote;
            this.etudiant = etudiant;
            this.matiere = matiere;
        }

        public Etudiant getEtudiant() {
            return etudiant;
        }

        public void setEtudiant(Etudiant etudiant) {
            this.etudiant = etudiant;
        }

        public double getValeurNote() {
            return valeurNote;
        }

        public void setValeurNote(double valeurNote) {
            this.valeurNote = valeurNote;
        }

        public Matiere getMatiere() {
            return matiere;
        }

        public void setMatiere(Matiere matiere) {
            this.matiere = matiere;
        }
    }

