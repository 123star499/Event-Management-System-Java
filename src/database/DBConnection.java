package database;
import java.sql.Connection;
import java.sql.DriverManager;
public class DBConnection {
    private static Connection con;
    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.jdbc.Driver");
                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/eventdb",
                        "root",
                        "your_password");
                System.out.println("Database Connected Successfully");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
