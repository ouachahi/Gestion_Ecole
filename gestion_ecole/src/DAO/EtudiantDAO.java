package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Classe.Etudiant;
public class EtudiantDAO implements DAO<Etudiant> {

	@Override
	public List<Etudiant> getAll() {
		String sql="Select numInsc, niveau,classe,departement,U.numCin,nom,prenom,role,numTel,email,motDePasse From Utilisateur U, Etudiant E where U.numCin=E.numcin";
		List <Etudiant>l=new ArrayList<>();
		
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps=C.prepareStatement(sql);) {
			
			ResultSet res=ps.executeQuery();
			while(res.next()) {
				int Id=res.getInt("numInsc");
				String niv=res.getString("niveau");
				String dep=res.getString("departement");
				String cl=res.getString("classe");
				int numCin=res.getInt("numCin");
				String nom=res.getString("nom");
				String prenom=res.getString("prenom");
				String role=res.getString("role");
				int numTel=res.getInt("numTel");
				String email=res.getString("email");
				String motDePasse=res.getString("motDePasse");
				l.add(new Etudiant(numCin,nom,prenom,role,email,numTel,motDePasse,Id,niv,cl,dep));

			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}

			return l;
	}

	@Override
	public Etudiant get(int id) {
		String sql="Select numInsc, niveau,classe,departement,U.numCin,nom,prenom,role,numTel,email,motDePasse From Utilisateur U, Etudiant E where U.numCin=E.numcin and E.numInsc=?";
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps =C.prepareStatement(sql);) {
			
			ps.setInt(1, id);
			ResultSet res=ps.executeQuery();
			if(res.next()) {
				int Id=res.getInt("numInsc");
				String niv=res.getString("niveau");
				String dep=res.getString("departement");
				String cl=res.getString("classe");
				int numCin=res.getInt("numCin");
				String nom=res.getString("nom");
				String prenom=res.getString("prenom");
				String role=res.getString("role");
				int numTel=res.getInt("numTel");
				String email=res.getString("email");
				String motDePasse=res.getString("motDePasse");
				Etudiant E=(new Etudiant(numCin,nom,prenom,role,email,numTel,motDePasse,Id,niv,cl,dep));
				return E;
				
				
			}
			

				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		return null;
	}

	@Override
	public int insert(Etudiant t) {
		String sql1="insert into Utilisateur values(?,?,?,?,?,?,?)";
		String sql2="insert into Etudiant  values(?,?,?,?,?)";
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
			
			ps2.setInt(1,t.getNumInsc());
			ps2.setString(2,t.getNiveau());
			ps2.setString(3,t.getClasse());
			ps2.setString(4, t.getDepartement());
			ps2.setInt(5,t.getNumCin());
			res =ps2.executeUpdate();
			

			
			
		}
		catch(Exception e ) {
			throw new RuntimeException(e.getMessage());
		}
		return res;
	}

	@Override
	public int update(Etudiant t) {
		int r1 =0;
		int r2=0;
		String sql1="update Utilisateur  set  nom=?,prenom=?,role=?,numTel=?,email=?,motDePasse=? where numCin=?";
		String sql2="update Etudiant set niveau=?,classe=?,departement=?,numCin=? where numInsc=?";
		
		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps1 =C.prepareStatement(sql1);PreparedStatement ps2 =C.prepareStatement(sql2);) {
			
			ps1.setString(1, t.getNom());
			ps1.setString(2, t.getPrenom());
			ps1.setString(3,t.getRole());
			ps1.setInt(4,t.getNumTel());
			ps1.setString(5, t.getEmail());
			ps1.setString(6, t.getMdpSaisi());
			ps1.setInt(7,t.getNumCin());
			

			ps2.setString(1,t.getNiveau());
			ps2.setString(2,t.getClasse());
			ps2.setString(3,t.getDepartement());
			ps2.setInt(4,t.getNumCin());
			ps2.setInt(5,t.getNumInsc());

			r1=ps1.executeUpdate();
			r2=ps2.executeUpdate();
			
			
			
			
		}
		catch(Exception e) {
			throw new RuntimeException(e.getMessage());
		}
		
		return r1+r2;
	}

	@Override
	public int delete(Etudiant t) {
		int res1=0;
		int res2=0;
		String sql1="delete from Etudiant where numInsc=?";
		String sql2="delete from Utilisateur where numCin=?";


		Connection C=SingletonConnection.getInstence();
		try(PreparedStatement ps1=C.prepareStatement(sql1);			PreparedStatement ps2 = C.prepareStatement(sql2);
) {
			
			ps1.setInt(1, t.getNumInsc());
			res1=ps1.executeUpdate();
			
			ps2.setInt(1,t.getNumCin());
			res2=ps2.executeUpdate();
			
			
		}
		catch(Exception e) {
			throw new RuntimeException(e.getMessage());
		}
	
		return res1+res2;
	}
	
	

	public List<Etudiant> getEtudiantsByEnseignant(int idEns) {
		String sql = "SELECT DISTINCT E.numInsc, E.niveau, E.classe, E.departement, U.numCin, U.nom, U.prenom, U.role, U.numTel, U.email, U.motDePasse " +
					 "FROM Etudiant E " +
					 "JOIN Utilisateur U ON E.numCin = U.numCin " +
					 "JOIN Note N ON E.numInsc = N.numInsc " +
					 "JOIN Matiere M ON N.idMatiere = M.codeMatiere " +
					 "WHERE M.idEns = ?";
		List<Etudiant> l = new ArrayList<>();
		Connection C = SingletonConnection.getInstence();
		try (PreparedStatement ps = C.prepareStatement(sql)) {
			ps.setInt(1, idEns);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				l.add(new Etudiant(rs.getInt("numCin"), rs.getString("nom"), rs.getString("prenom"), rs.getString("role"), rs.getString("email"), rs.getInt("numTel"), rs.getString("motDePasse"), rs.getInt("numInsc"), rs.getString("niveau"), rs.getString("classe"), rs.getString("departement")));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return l;
	}
}
