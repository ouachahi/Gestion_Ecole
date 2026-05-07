package Controller;

import DAO.EtudiantDAO;
import Classe.Etudiant;
import java.util.List;

public class EtudiantController {
    private EtudiantDAO etudiantDAO;

    public EtudiantController() {
        this.etudiantDAO = new EtudiantDAO();
    }

    public List<Etudiant> getAllEtudiants() {
        return etudiantDAO.getAll();
    }

    public Etudiant getEtudiant(int id) {
        return etudiantDAO.get(id);
    }

    public int insertEtudiant(Etudiant etudiant) {
        return etudiantDAO.insert(etudiant);
    }

    public int updateEtudiant(Etudiant etudiant) {
        return etudiantDAO.update(etudiant);
    }

    public int deleteEtudiant(Etudiant etudiant) {
        return etudiantDAO.delete(etudiant);
    }

    public List<Etudiant> getEtudiantsByEnseignant(int idEns) {
        return etudiantDAO.getEtudiantsByEnseignant(idEns);
    }
}
