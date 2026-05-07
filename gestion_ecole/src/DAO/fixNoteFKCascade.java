package DAO;
import java.sql.*;

public class fixNoteFKCascade {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            Statement st = cn.createStatement();
            
            System.out.println("Updating note_ibfk_2 to ON UPDATE CASCADE ON DELETE CASCADE...");
            st.executeUpdate("ALTER TABLE Note DROP FOREIGN KEY note_ibfk_2");
            st.executeUpdate("ALTER TABLE Note ADD CONSTRAINT note_ibfk_2 FOREIGN KEY (numInsc) REFERENCES Etudiant(numInsc) ON UPDATE CASCADE ON DELETE CASCADE");
            System.out.println("FK updated successfully.");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
