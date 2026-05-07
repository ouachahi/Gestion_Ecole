package DAO;
import java.sql.*;

public class checkFK {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            DatabaseMetaData meta = cn.getMetaData();
            ResultSet rs = meta.getImportedKeys(null, null, "Note");
            System.out.println("Foreign Keys for Note:");
            while (rs.next()) {
                System.out.println("FK Name: " + rs.getString("FK_NAME") + 
                                   " | Local Col: " + rs.getString("FKCOLUMN_NAME") + 
                                   " | Ref Table: " + rs.getString("PKTABLE_NAME") + 
                                   " | Ref Col: " + rs.getString("PKCOLUMN_NAME"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
