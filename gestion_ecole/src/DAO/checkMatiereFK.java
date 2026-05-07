package DAO;
import java.sql.*;

public class checkMatiereFK {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            DatabaseMetaData meta = cn.getMetaData();
            ResultSet rs = meta.getImportedKeys(null, null, "Matiere");
            while (rs.next()) {
                System.out.println("FK Name: " + rs.getString("FK_NAME") + 
                                   " | On Update: " + rs.getString("UPDATE_RULE"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
