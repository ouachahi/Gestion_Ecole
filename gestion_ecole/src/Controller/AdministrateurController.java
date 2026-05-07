package Controller;

import DAO.AdministrateurDAO;
import Classe.Administrateur;
import java.util.List;

public class AdministrateurController {
    private AdministrateurDAO adminDAO;

    public AdministrateurController() {
        this.adminDAO = new AdministrateurDAO();
    }

    public List<Administrateur> getAllAdministrateurs() {
        return adminDAO.getAll();
    }

    public Administrateur getAdministrateur(int id) {
        return adminDAO.get(id);
    }

    public int insertAdministrateur(Administrateur admin) {
        return adminDAO.insert(admin);
    }

    public int updateAdministrateur(Administrateur admin) {
        return adminDAO.update(admin);
    }

    public int deleteAdministrateur(Administrateur admin) {
        return adminDAO.delete(admin);
    }
}
