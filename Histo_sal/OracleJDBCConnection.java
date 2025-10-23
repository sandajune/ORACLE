import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class OracleJDBCConnection {
    public static void main(String[] args) {
        String url = "jdbc:oracle:thin:@localhost:1521:EE";
        String username = "scott";
        String password = "tiger";

        Statement stmt = null;
        ResultSet rs = null;
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connexion réussie !");
            stmt = connection.createStatement();
            rs = stmt.executeQuery("SELECT * FROM tab");
            System.out.println("Tables accessibles à l'utilisateur scott :");
            System.out.println("---------------------------------------");
            while (rs.next()) {
                String tableName = rs.getString("TNAME");
                String tableType = rs.getString("TABTYPE");
                System.out.println("Nom : " + tableName + ", Type : " + tableType);
            }

            connection.close();
        } catch (SQLException e) {
            System.err.println("Erreur de connexion : " + e.getMessage());
        }
    }
}
/*
 * compilation et executioon
 * javac -cp /home/sanda/Outils/S3/ORACLE/Histo_sal/lib/ojdbc17.jar OracleJDBCConnection.java
 * java -cp /home/sanda/Outils/S3/ORACLE/Histo_sal/lib/ojdbc17.jar:. OracleJDBCConnection
 */