package DAO;

import java.util.*;
import java.sql.*;


import Classe.Administrateur;

public class AdministrateurDAO implements DAO <Administrateur> {

	@Override
	public List<Administrateur> getAll() {
		String sql="Select idAdmin, U.numCin,nom,prenom,role,numTel,email,motDePasse From Utilisateur U,Administrateur Ad where U.numCin=Ad.numcin";
		
		List<Administrateur> l=new ArrayList<>();
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps =C.prepareStatement(sql);) {
		
		ResultSet res=ps.executeQuery();
		while(res.next()) {
			int Id=res.getInt("idAdmin");
			int numCin=res.getInt("numCin");
			String nom=res.getString("nom");
			String prenom=res.getString("prenom");
			String role=res.getString("role");
			int numTel=res.getInt("numTel");
			String email=res.getString("email");
			String motDePasse=res.getString("motDePasse");
			l.add(new Administrateur(numCin,nom,prenom,role,email,numTel,motDePasse,Id));
			
			
		}
		

			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return l;
		
		
	}

	@Override
	public Administrateur get(int id) {
		String sql="Select idAdmin, U.numCin,nom,prenom,role,numTel,email,motDePasse From Utilisateur U,Administrateur Ad where U.numCin=Ad.numcin and Ad.idAdmin=?";
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps =C.prepareStatement(sql);) {
			
			ps.setInt(1, id);
			ResultSet res=ps.executeQuery();
			if(res.next()) {
				int Id=res.getInt("idAdmin");
				int numCin=res.getInt("numCin");
				String nom=res.getString("nom");
				String prenom=res.getString("prenom");
				String role=res.getString("role");
				int numTel=res.getInt("numTel");
				String email=res.getString("email");
				String motDePasse=res.getString("motDePasse");
				Administrateur Ad=(new Administrateur(numCin,nom,prenom,role,email,numTel,motDePasse,Id));
				return Ad;
				
				
			}
			

				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		
				return null;
	}

	@Override
	public int insert(Administrateur t) {
		String sql1="insert into Utilisateur values(?,?,?,?,?,?,?)";
		String sql2="insert into Administrateur values(?,?)";
		int res=0;
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps1=C.prepareStatement(sql1);
			PreparedStatement ps2=C.prepareStatement(sql2);) {
			

			
			ps1.setInt(1,t.getNumCin());
			ps1.setString(2, t.getNom());
			ps1.setString(3, t.getPrenom());
			ps1.setString(4,t.getRole());
			ps1.setInt(5,t.getNumTel());
			ps1.setString(6, t.getEmail());
			ps1.setString(7, t.getMdpSaisi());
		
			
			
			ps1.executeUpdate();
			
			ps2.setInt(1,t.getIdAdmin());
			ps2.setInt(2,t.getNumCin());
			res =ps2.executeUpdate();
			

			
			
		}
		catch(Exception e ) {
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public int update(Administrateur t) {
		int res =0;
		String sql="update Utilisateur  set  nom=?,prenom=?,role=?,numTel=?,email=?,motDePasse=? where numCin=?";
		
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps =C.prepareStatement(sql);) {
			
			ps.setString(1, t.getNom());
			ps.setString(2, t.getPrenom());
			ps.setString(3,t.getRole());
			ps.setInt(4,t.getNumTel());
			ps.setString(5, t.getEmail());
			ps.setString(6, t.getMdpSaisi());
			ps.setInt(7,t.getNumCin());

			res=ps.executeUpdate();
			
			
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return res;
	}

	@Override
	public int delete(Administrateur t) {
		int res1=0;
		int res2=0;
		String sql1="delete from Administrateur where idAdmin=?";
		String sql2="delete from Utilisateur where numCin=?";


		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps1=C.prepareStatement(sql1);	
				PreparedStatement ps2 = C.prepareStatement(sql2);
) {
			
			ps1.setInt(1, t.getIdAdmin());
			res1=ps1.executeUpdate();
			
			ps2.setInt(1,t.getNumCin());
			res2=ps2.executeUpdate();
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
			
		}
	
		return res1+res2;
	}
		
	

}
