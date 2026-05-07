package DAO;
import java.sql.*;

public class checkKeys {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            DatabaseMetaData meta = cn.getMetaData();
            ResultSet rs = meta.getPrimaryKeys(null, null, "Note");
            System.out.println("Primary Keys for Note:");
            while (rs.next()) {
                System.out.println("Column: " + rs.getString("COLUMN_NAME"));
            }
            
            rs = meta.getIndexInfo(null, null, "Note", true, false);
            System.out.println("\nUnique Indexes for Note:");
            while (rs.next()) {
                System.out.println("Index Name: " + rs.getString("INDEX_NAME") + " | Column: " + rs.getString("COLUMN_NAME"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
