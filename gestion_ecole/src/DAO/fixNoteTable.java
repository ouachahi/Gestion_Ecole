package DAO;
import java.sql.*;

public class fixNoteTable {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            Statement st = cn.createStatement();
            
            System.out.println("Dropping unique index 'numInsc' from Note table...");
            try {
                st.executeUpdate("ALTER TABLE Note DROP INDEX numInsc");
                System.out.println("Index dropped successfully.");
            } catch (SQLException e) {
                System.out.println("Could not drop index: " + e.getMessage());
            }
            
            // Check again
            ResultSet rs = cn.getMetaData().getIndexInfo(null, null, "Note", true, false);
            System.out.println("\nRemaining Unique Indexes for Note:");
            while (rs.next()) {
                System.out.println("Index Name: " + rs.getString("INDEX_NAME") + " | Column: " + rs.getString("COLUMN_NAME"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
