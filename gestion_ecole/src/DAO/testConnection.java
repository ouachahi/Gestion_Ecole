package DAO;
import java.sql.*;
public class testConnection {

	public static void main(String[] args) {
		try {
			Connection cn = SingletonConnection.getInstence();
			if (cn == null) {
				System.err.println("Connection failed!");
				return;
			}
			System.out.println("Connection successful!");

			String[] tables = {"Utilisateur", "Etudiant", "Enseignant", "Matiere"};
			for (String table : tables) {
				Statement st = cn.createStatement();
				ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + table);
				if (rs.next()) {
					System.out.println("Table " + table + ": " + rs.getInt(1) + " records");
				}
			}
			
			// Test join query for Etudiant
			String sql = "Select count(*) From Utilisateur U, Etudiant E where U.numCin=E.numcin";
			ResultSet rsJoin = cn.createStatement().executeQuery(sql);
			if (rsJoin.next()) {
				System.out.println("Join Utilisateur-Etudiant: " + rsJoin.getInt(1) + " records");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
