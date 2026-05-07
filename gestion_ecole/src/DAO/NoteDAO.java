package DAO;
import java.util.*;
import java.sql.*;
import java.sql.PreparedStatement;
import java.util.List;

import Classe.Etudiant;
import Classe.Matiere;
import Classe.Note;
public class NoteDAO implements DAO<Note> {

	@Override
	public List<Note> getAll() {
		List <Note>l=new ArrayList<>();
		
		
		String sql = "SELECT N.note, " +
                "E.numInsc, E.niveau, E.classe, E.departement, " +
                "U.numCin, U.nom, U.prenom, U.role, U.numTel, U.email, U.motDePasse, " +
                "M.codeMatiere, M.nomMatiere, M.coefficient, M.idEns " +
                "FROM Note N " +
                "JOIN Etudiant E ON N.numInsc = E.numInsc " +
                "JOIN Utilisateur U ON E.numCin = U.numCin " +
                "JOIN Matiere M ON N.idMatiere = M.codeMatiere";
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);ResultSet rs=ps.executeQuery();){
			while(rs.next()) {
				 Etudiant etu = new Etudiant(
	                        rs.getInt("numCin"),
	                        rs.getString("nom"),
	                        rs.getString("prenom"),
	                        rs.getString("role"),
	                        rs.getString("email"),
	                        rs.getInt("numTel"),
	                        rs.getString("motDePasse"),
	                        rs.getInt("numInsc"),
	                        rs.getString("niveau"),
	                        rs.getString("classe"),
	                        rs.getString("departement")
	                );

	                Matiere mat = new Matiere(
	                        rs.getInt("codeMatiere"),
	                        rs.getString("nomMatiere"),
	                        rs.getDouble("coefficient"),
	                        rs.getInt("idEns")
	                );

	                Note note = new Note(
	                        etu,
	                        mat,
	                        rs.getDouble("note")
	                );
	                l.add(note);
	                

				
			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return l;
	}


	
	public Note get(int id1,int id2) {
		String sql = "SELECT N.note, " +
                "E.numInsc, E.niveau, E.classe, E.departement, " +
                "U.numCin, U.nom, U.prenom, U.role, U.numTel, U.email, U.motDePasse, " +
                "M.codeMatiere, M.nomMatiere, M.coefficient, M.idEns " +
                "FROM Note N " +
                "JOIN Etudiant E ON N.numInsc = E.numInsc " +
                "JOIN Utilisateur U ON E.numCin = U.numCin " +
                "JOIN Matiere M ON N.idMatiere = M.codeMatiere where N.idMatiere=? and N.numInsc=?";
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);){
			ps.setInt(1, id1);
			ps.setInt(2, id2);
			ResultSet rs=ps.executeQuery();
			
			if(rs.next()) {
				 Etudiant etu = new Etudiant(
	                        rs.getInt("numCin"),
	                        rs.getString("nom"),
	                        rs.getString("prenom"),
	                        rs.getString("role"),
	                        rs.getString("email"),
	                        rs.getInt("numTel"),
	                        rs.getString("motDePasse"),
	                        rs.getInt("numInsc"),
	                        rs.getString("niveau"),
	                        rs.getString("classe"),
	                        rs.getString("departement")
	                );

	                Matiere mat = new Matiere(
	                        rs.getInt("codeMatiere"),
	                        rs.getString("nomMatiere"),
	                        rs.getDouble("coefficient"),
	                        rs.getInt("idEns")
	                );

	                Note note = new Note(
	                        etu,
	                        mat,
	                        rs.getDouble("note")
	                );
	                return note;
	             

				
			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public int insert(Note t) {
		int rs=0;
		String sql="Insert into Note(idMatiere,numInsc,note) values(?,?,?)";
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);){
			ps.setInt(1,t.getMatiere().getCodeMatiere());
			ps.setInt(2,t.getEtudiant().getNumInsc());
			ps.setDouble(3,t.getValeurNote());
			rs=ps.executeUpdate();
			
		}
		catch(SQLException e) {
			if (e.getErrorCode() != 1062) { // 1062 = Duplicate entry
				e.printStackTrace();
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return rs;
	}

	@Override
	public int update(Note t) {
		int rs=0;
		String sql="update Note set note=? where numInsc=? and idMatiere=?";
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);){
			ps.setInt(2, t.getEtudiant().getNumInsc());
			ps.setInt(3,t.getMatiere().getCodeMatiere());
			ps.setDouble(1,t.getValeurNote());
			rs=ps.executeUpdate();
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return rs;
	}

	@Override
	public int delete(Note t) {
		int res=0;
		String sql="delete from Note where numInsc=? AND idMatiere=?";
		Connection c = SingletonConnection.getInstence();
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, t.getEtudiant().getNumInsc());
			ps.setInt(2, t.getMatiere().getCodeMatiere());
			res = ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public Note get(int id) {
		// TODO Auto-generated method stub
		return null;
	}

}
