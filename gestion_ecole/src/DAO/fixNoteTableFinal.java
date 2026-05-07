package DAO;
import java.sql.*;

public class fixNoteTableFinal {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            Statement st = cn.createStatement();
            
            System.out.println("Step 1: Dropping foreign key note_ibfk_2...");
            try {
                st.executeUpdate("ALTER TABLE Note DROP FOREIGN KEY note_ibfk_2");
                System.out.println("FK dropped.");
            } catch (SQLException e) {
                System.out.println("Error dropping FK: " + e.getMessage());
            }
            
            System.out.println("Step 2: Dropping unique index numInsc...");
            try {
                st.executeUpdate("ALTER TABLE Note DROP INDEX numInsc");
                System.out.println("Index dropped.");
            } catch (SQLException e) {
                System.out.println("Error dropping index: " + e.getMessage());
            }
            
            System.out.println("Step 3: Re-adding foreign key note_ibfk_2 (non-unique index will be created)...");
            try {
                st.executeUpdate("ALTER TABLE Note ADD CONSTRAINT note_ibfk_2 FOREIGN KEY (numInsc) REFERENCES Etudiant(numInsc)");
                System.out.println("FK added back.");
            } catch (SQLException e) {
                System.out.println("Error adding FK: " + e.getMessage());
            }
            
            System.out.println("\nVerification:");
            ResultSet rs = cn.getMetaData().getIndexInfo(null, null, "Note", false, false);
            while (rs.next()) {
                System.out.println("Index Name: " + rs.getString("INDEX_NAME") + " | Unique: " + !rs.getBoolean("NON_UNIQUE") + " | Column: " + rs.getString("COLUMN_NAME"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
