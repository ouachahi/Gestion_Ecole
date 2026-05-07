package DAO;
import java.sql.*;

public class checkTables {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            DatabaseMetaData md = cn.getMetaData();
            
            String[] tables = {"Etudiant", "Enseignant", "Utilisateur", "Matiere"};
            for (String table : tables) {
                System.out.println("\nColumns in " + table + ":");
                ResultSet rs = md.getColumns(null, null, table, "%");
                while (rs.next()) {
                    System.out.println("  " + rs.getString("COLUMN_NAME"));
                }
            }
            
            // Try explicit join test
            System.out.println("\nTesting Etudiant Join:");
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery("Select count(*) From Utilisateur U, Etudiant E where U.numCin=E.numCin");
            if (rs.next()) System.out.println("Count: " + rs.getInt(1));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
