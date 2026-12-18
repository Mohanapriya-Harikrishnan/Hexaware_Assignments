package bank;
import java.sql.*;
public class DBConnection {
    public static Connection get() throws SQLException {
        return DriverManager.getConnection(System.getenv().getOrDefault("BANK_URL","jdbc:mysql://localhost:3306/bank_transfer_db"),System.getenv().getOrDefault("BANK_USER","root"),System.getenv().getOrDefault("BANK_PASSWORD",""));
    }
}
