package DAO;
import java.sql.*;

public class debugData {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            String[] tables = {"Utilisateur", "Etudiant", "Enseignant"};
            for (String table : tables) {
                System.out.println("\n--- Data in " + table + " ---");
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM " + table);
                ResultSetMetaData md = rs.getMetaData();
                int cols = md.getColumnCount();
                while (rs.next()) {
                    for (int i = 1; i <= cols; i++) {
                        System.out.print(md.getColumnName(i) + ": " + rs.getObject(i) + " | ");
                    }
                    System.out.println();
                }
            }
            
            System.out.println("\n--- Testing Etudiant JOIN ---");
            String sql = "Select numInsc, numCin From Utilisateur U, Etudiant E where U.numCin=E.numcin";
            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println("Found Etudiant: " + rs.getInt(1) + " CIN: " + rs.getInt(2));
                }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
