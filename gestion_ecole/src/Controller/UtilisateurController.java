package Controller;

import DAO.UtilisateurDAO;
import Classe.Utilisateur;
import java.util.List;

public class UtilisateurController {
    private UtilisateurDAO utilisateurDAO;

    public UtilisateurController() {
        this.utilisateurDAO = new UtilisateurDAO();
    }

    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurDAO.getAll();
    }

    public Utilisateur getUtilisateur(int id) {
        return utilisateurDAO.get(id);
    }

    public int insertUtilisateur(Utilisateur utilisateur) {
        return utilisateurDAO.insert(utilisateur);
    }

    public int updateUtilisateur(Utilisateur utilisateur) {
        return utilisateurDAO.update(utilisateur);
    }

    public int deleteUtilisateur(Utilisateur utilisateur) {
        return utilisateurDAO.delete(utilisateur);
    }
}
