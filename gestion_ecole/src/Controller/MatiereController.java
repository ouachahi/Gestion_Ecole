package Controller;

import DAO.MatiereDAO;
import Classe.Matiere;
import java.util.List;

public class MatiereController {
    private MatiereDAO matiereDAO;

    public MatiereController() {
        this.matiereDAO = new MatiereDAO();
    }

    public List<Matiere> getAllMatieres() {
        return matiereDAO.getAll();
    }

    public Matiere getMatiere(int id) {
        return matiereDAO.get(id);
    }

    public int insertMatiere(Matiere matiere) {
        return matiereDAO.insert(matiere);
    }

    public int updateMatiere(Matiere matiere) {
        return matiereDAO.update(matiere);
    }

    public int deleteMatiere(Matiere matiere) {
        return matiereDAO.delete(matiere);
    }
}
