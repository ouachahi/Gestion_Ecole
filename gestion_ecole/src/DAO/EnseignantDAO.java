package DAO;

import java.util.*;

import Classe.Enseignant;
import java.sql.*;
public class EnseignantDAO implements DAO<Enseignant>{

	@Override
	public List<Enseignant> getAll() {
			String sql="Select idEns, specialite,U.numCin,nom,prenom,role,numTel,email,motDePasse From Utilisateur U, Enseignant E where U.numCin=E.numcin";
			List <Enseignant>l=new ArrayList<>();
			
			Connection C=SingletonConnection.getInstence();
			try(PreparedStatement ps=C.prepareStatement(sql);) {
				
				ResultSet res=ps.executeQuery();
				while(res.next()) {
					int Id=res.getInt("idEns");
					String spe=res.getString("specialite");
					int numCin=res.getInt("numCin");
					String nom=res.getString("nom");
					String prenom=res.getString("prenom");
					String role=res.getString("role");
					int numTel=res.getInt("numTel");
					String email=res.getString("email");
					String motDePasse=res.getString("motDePasse");
					l.add(new Enseignant(numCin,nom,prenom,role,email,numTel,motDePasse,Id,spe));

				}
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}

		
		return l;
	}

	@Override
	public Enseignant get(int id) {
		String sql="Select idEns,specialite, U.numCin,nom,prenom,role,numTel,email,motDePasse From Utilisateur U,Enseignant E where U.numCin=E.numcin and E.idEns=?";
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps =C.prepareStatement(sql);) {
			
			ps.setInt(1, id);
			ResultSet res=ps.executeQuery();
			if(res.next()) {
				int Id=res.getInt("idEns");
				int numCin=res.getInt("numCin");
				String nom=res.getString("nom");
				String prenom=res.getString("prenom");
				String role=res.getString("role");
				int numTel=res.getInt("numTel");
				String email=res.getString("email");
				String motDePasse=res.getString("motDePasse");
				String spe=res.getString("specialite");
				Enseignant E=(new Enseignant(numCin,nom,prenom,role,email,numTel,motDePasse,Id,spe));
				return E;
				
				
			}
			

				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		return null;
	}

	@Override
	public int insert(Enseignant t) {
		String sql1="insert into Utilisateur values(?,?,?,?,?,?,?)";
		String sql2="insert into Enseignant(idEns,specialite,numCin) values(?,?,?)";
		int res=0;
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps1=C.prepareStatement(sql1);
			PreparedStatement ps2=C.prepareStatement(sql2);
) {
			
			
			ps1.setInt(1,t.getNumCin());
			ps1.setString(2, t.getNom());
			ps1.setString(3, t.getPrenom());
			ps1.setString(4,t.getRole());
			ps1.setInt(5,t.getNumTel());
			ps1.setString(6, t.getEmail());
			ps1.setString(7, t.getMdpSaisi());
		
			
			
			ps1.executeUpdate();
			
			ps2.setInt(1,t.getIdEns());
			ps2.setString(2,t.getSpecialite());
			ps2.setInt(3, t.getNumCin());
			res =ps2.executeUpdate();
			

			
			
		}
		catch(Exception e ) {
			throw new RuntimeException(e.getMessage());
		}
		return res;
	}

	@Override
	public int update(Enseignant t) {
		int r1 =0;
		int r2=0;
		String sql1="update Utilisateur  set  nom=?,prenom=?,role=?,numTel=?,email=?,motDePasse=? where numCin=?";
		String sql2="update Enseignant set specialite=? where idEns=?";
		
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps1 =C.prepareStatement(sql1);
				PreparedStatement ps2 =C.prepareStatement(sql2);
) {
			
			ps1.setString(1, t.getNom());
			ps1.setString(2, t.getPrenom());
			ps1.setString(3,t.getRole());
			ps1.setInt(4,t.getNumTel());
			ps1.setString(5, t.getEmail());
			ps1.setString(6, t.getMdpSaisi());
			ps1.setInt(7,t.getNumCin());

			ps2.setString(1, t.getSpecialite());
			ps2.setInt(2, t.getIdEns());

			r1=ps1.executeUpdate();
			r2=ps2.executeUpdate();
			
			
			
			
		}
		catch(Exception e) {
			throw new RuntimeException(e.getMessage());
		}
		
		return r1+r2;
	}

	public List<Enseignant> getEnseignantsByEtudiant(int numCinEtudiant) {
		String sql = "SELECT DISTINCT E.idEns, E.specialite, U.numCin, U.nom, U.prenom, U.role, U.numTel, U.email, U.motDePasse " +
					 "FROM Enseignant E " +
					 "JOIN Utilisateur U ON E.numCin = U.numCin " +
					 "JOIN Matiere M ON E.idEns = M.idEns " +
					 "JOIN Note N ON M.codeMatiere = N.idMatiere " +
					 "JOIN Etudiant Et ON N.numInsc = Et.numInsc " +
					 "WHERE Et.numCin = ?";
		List<Enseignant> l = new ArrayList<>();
		Connection C = SingletonConnection.getInstence();
		try (PreparedStatement ps = C.prepareStatement(sql)) {
			ps.setInt(1, numCinEtudiant);
			ResultSet res = ps.executeQuery();
			while (res.next()) {
				int Id = res.getInt("idEns");
				String spe = res.getString("specialite");
				int numCin = res.getInt("numCin");
				String nom = res.getString("nom");
				String prenom = res.getString("prenom");
				String role = res.getString("role");
				int numTel = res.getInt("numTel");
				String email = res.getString("email");
				String motDePasse = res.getString("motDePasse");
				l.add(new Enseignant(numCin, nom, prenom, role, email, numTel, motDePasse, Id, spe));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return l;
	}

	@Override
	public int delete(Enseignant t) {
		int res1=0;
		int res2=0;
		String sql1="delete from Enseignant where idEns=?";
		String sql2="delete from Utilisateur where numCin=?";


		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps1=C.prepareStatement(sql1);			PreparedStatement ps2 = C.prepareStatement(sql2);
) {
			
			ps1.setInt(1, t.getIdEns());
			res1=ps1.executeUpdate();
			
			ps2.setInt(1,t.getNumCin());
			res2=ps2.executeUpdate();
			
			
		}
		catch(Exception e) {
			throw new RuntimeException(e.getMessage());
		}
	
		return res1+res2;
	}
	

	public Enseignant getEnseignantByCin(int cin) {
		String sql = "SELECT E.idEns, E.specialite, U.numCin, U.nom, U.prenom, U.role, U.numTel, U.email, U.motDePasse FROM Utilisateur U, Enseignant E WHERE U.numCin=E.numcin AND U.numCin=?";
		Connection C = SingletonConnection.getInstence();
		try (PreparedStatement ps = C.prepareStatement(sql)) {
			ps.setInt(1, cin);
			ResultSet res = ps.executeQuery();
			if (res.next()) {
				return new Enseignant(res.getInt("numCin"), res.getString("nom"), res.getString("prenom"), res.getString("role"), res.getString("email"), res.getInt("numTel"), res.getString("motDePasse"), res.getInt("idEns"), res.getString("specialite"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
