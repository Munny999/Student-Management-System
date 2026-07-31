import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {
            String url = "jdbc:mysql://localhost:3306/studentdb";
            String username = "root";
            String password = "YOUR_MYSQL_PASSWORD";

            Connection con = DriverManager.getConnection(
                url,
                username,
                password
            );

            System.out.println("Database connected successfully!");

            return con;

        } catch (Exception e) {

            System.out.println("Database connection failed!");
            System.out.println(e.getMessage());

            return null;
        }
    }
}