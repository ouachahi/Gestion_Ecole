package DAO;

import java.util.*;
import Classe.Utilisateur;
import java.sql.*;
public class UtilisateurDAO implements DAO<Utilisateur> {

	@Override
	public List<Utilisateur> getAll() {
		List <Utilisateur> t=new ArrayList<>();
		Utilisateur user=null;
		String sql="Select numCin,nom,prenom,role,numTel,email,motDePasse From Utilisateur";


		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ResultSet res=ps.executeQuery();
			while(res.next()) {
				int numCin=res.getInt("numCin");
				String nom=res.getString("nom");
				String prenom=res.getString("prenom");
				String role=res.getString("role");
				int numTel=res.getInt("numTel");
				String email=res.getString("email");
				String motDePasse=res.getString("motDePasse");
				user=new Utilisateur( numCin,nom,prenom,role,email,numTel,motDePasse);
				t.add(user);
				

			}
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return t;
	}

	@Override
	public Utilisateur get(int id) {
		Utilisateur user=null;
		String sql="Select numCin,nom,prenom,role,numTel,email,motDePasse From Utilisateur Where numCin=?";


		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ps.setInt(1, id);
			ResultSet res=ps.executeQuery();
			if(res.next()) {
				int numCin=res.getInt("numCin");
				String nom=res.getString("nom");
				String prenom=res.getString("prenom");
				String role=res.getString("role");
				int numTel=res.getInt("numTel");
				String email=res.getString("email");
				String motDePasse=res.getString("motDePasse");
				
				user=new Utilisateur( numCin,nom,prenom,role,email,numTel,motDePasse);
				
				
			}
			
			
			
			
			
	

			
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		return  user;
			}
	
	@Override
	public int insert(Utilisateur t) {
		String sql="Insert into Utilisateur(numCin,nom,prenom,role,numTel,email,motDePasse) Values(?,?,?,?,?,?,?)";
		int res=0;
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ps.setInt(1,t.getNumCin());
			ps.setString(2, t.getNom());
			ps.setString(3, t.getPrenom());
			ps.setString(4,t.getRole());
			ps.setInt(5,t.getNumTel());
			ps.setString(6, t.getEmail());
			ps.setString(7, t.getMdpSaisi());
			res=ps.executeUpdate();
			
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
		return res;
	}
	@Override
	public int update(Utilisateur t) {
		int res=0;
		String sql="update Utilisateur set  numCin=?,nom=?,prenom=?,role=?,numTel=?,email=?,motDePasse=? where numCin=?";

		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps =C.prepareStatement(sql);) {
			ps.setInt(1,t.getNumCin());
			ps.setString(2, t.getNom());
			ps.setString(3, t.getPrenom());
			ps.setString(4,t.getRole());
			ps.setInt(5,t.getNumTel());
			ps.setString(6, t.getEmail());
			ps.setString(7, t.getMdpSaisi());
			ps.setInt(8,t.getNumCin());

			res=ps.executeUpdate();
			
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	

	@Override
	public int delete(Utilisateur t) {
		int res=0;
		String sql="delete from Utilisateur where numCin=?";

		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ps.setInt(1, t.getNumCin());
			res=ps.executeUpdate();
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	
		return res;
	}

}
