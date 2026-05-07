package DAO;

import java.util.*;

import Classe. Matiere;
import java.sql.*;

public class MatiereDAO implements DAO< Matiere> {

	@Override
	public List<Matiere> getAll() {
		String sql="Select codeMatiere ,nomMatiere ,Coefficient,idEns From Matiere";
		List<Matiere>l =new ArrayList<>();
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ResultSet res=ps.executeQuery();
			while(res.next()) {
				int code=res.getInt("codeMatiere");
				String nom=res.getString("nomMatiere");
				double Coef=res.getDouble("Coefficient");
				int idEns=res.getInt("idEns");
				l.add(new Matiere(code,nom,Coef,idEns));
				
			}
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return l;
	}

	@Override
	public Matiere get(int id) {
		
		String sql="Select codeMatiere ,nomMatiere ,Coefficient,idEns  From Matiere where codeMatiere=?";
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ps.setInt(1, id);
			ResultSet res=ps.executeQuery();
			
			if(res.next()) {
				int code=res.getInt("codeMatiere");
				String nom=res.getString("nomMatiere");
				double Coef=res.getDouble("Coefficient");
				int idEns=res.getInt("idEns");
				Matiere M=(new Matiere(code,nom,Coef,idEns));
				return M;
				
			}
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int insert(Matiere t) {
			String sql="insert into Matiere(codeMatiere,nomMatiere,Coefficient,idEns)values(?,?,?,?)";
			int res=0;
			Connection C=SingletonConnection.getInstence();
			try(PreparedStatement ps=C.prepareStatement(sql);) {
				
				ps.setInt(1,t.getCodeMatiere());
				ps.setString(2,t.getNomMatiere());
				ps.setDouble(3,t.getCoefficient());
				ps.setInt(4,t.getIdEns());
				res=ps.executeUpdate();
				
				
			}
			catch(Exception e) {
				throw new RuntimeException(e.getMessage());
			}
			
		return res;
	}

	@Override
	public int update(Matiere t) {
		String sql="update Matiere set nomMatiere=?,Coefficient=?,idEns=? where codeMatiere=?";
		int res=0;
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ps.setString(1,t.getNomMatiere());
			ps.setDouble(2,t.getCoefficient());
			ps.setInt(3,t.getIdEns());
			ps.setInt(4,t.getCodeMatiere());
			res=ps.executeUpdate();
			
		}
		catch(Exception e) {
			throw new RuntimeException(e.getMessage());
		}
		
		return res;
	}

	@Override
	public int delete(Matiere t) {
		String sql="delete from Matiere where codeMatiere =? ";
		int res=0;
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ps.setInt(1,t.getCodeMatiere());
			res=ps.executeUpdate();
			
		}
		catch(Exception e) {
			throw new RuntimeException(e.getMessage());
		}
				
		return res;
	}

}
