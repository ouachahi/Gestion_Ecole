package Controller;

import DAO.NoteDAO;
import Classe.Note;
import java.util.List;

public class NoteController {
    private NoteDAO noteDAO;

    public NoteController() {
        this.noteDAO = new NoteDAO();
    }

    public List<Note> getAllNotes() {
        return noteDAO.getAll();
    }

    public Note getNote(int idMatiere, int numInsc) {
        return noteDAO.get(idMatiere, numInsc);
    }

    public int insertNote(Note note) {
        return noteDAO.insert(note);
    }

    public int updateNote(Note note) {
        return noteDAO.update(note);
    }

    public int deleteNote(Note note) {
        return noteDAO.delete(note);
    }
}
