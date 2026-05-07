package Controller;

import DAO.EnseignantDAO;
import Classe.Enseignant;
import java.util.List;

public class EnseignantController {
    private EnseignantDAO enseignantDAO;

    public EnseignantController() {
        this.enseignantDAO = new EnseignantDAO();
    }

    public List<Enseignant> getAllEnseignants() {
        return enseignantDAO.getAll();
    }

    public Enseignant getEnseignant(int id) {
        return enseignantDAO.get(id);
    }

    public int insertEnseignant(Enseignant enseignant) {
        return enseignantDAO.insert(enseignant);
    }

    public int updateEnseignant(Enseignant enseignant) {
        return enseignantDAO.update(enseignant);
    }

    public int deleteEnseignant(Enseignant enseignant) {
        return enseignantDAO.delete(enseignant);
    }

    public List<Enseignant> getEnseignantsByEtudiant(int numCinEtudiant) {
        return enseignantDAO.getEnseignantsByEtudiant(numCinEtudiant);
    }

    public Enseignant getEnseignantByCin(int cin) {
        return enseignantDAO.getEnseignantByCin(cin);
    }
}
