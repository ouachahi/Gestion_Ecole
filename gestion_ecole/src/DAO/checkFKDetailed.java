package DAO;
import java.sql.*;

public class checkFKDetailed {
    public static void main(String[] args) {
        try {
            Connection cn = SingletonConnection.getInstence();
            DatabaseMetaData meta = cn.getMetaData();
            ResultSet rs = meta.getImportedKeys(null, null, "Note");
            while (rs.next()) {
                System.out.println("FK Name: " + rs.getString("FK_NAME") + 
                                   " | On Update: " + getRuleName(rs.getShort("UPDATE_RULE")) +
                                   " | On Delete: " + getRuleName(rs.getShort("DELETE_RULE")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private static String getRuleName(short rule) {
        switch (rule) {
            case DatabaseMetaData.importedKeyCascade: return "CASCADE";
            case DatabaseMetaData.importedKeySetNull: return "SET NULL";
            case DatabaseMetaData.importedKeyRestrict: return "RESTRICT";
            case DatabaseMetaData.importedKeyNoAction: return "NO ACTION";
            default: return "UNKNOWN";
        }
    }
}
