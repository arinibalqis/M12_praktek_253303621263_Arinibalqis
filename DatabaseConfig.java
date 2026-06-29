import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConfig {

    private static final String URL = "jdbc:mysql://localhost:3306/hero_db";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection connect() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("Koneksi Database Berhasil!");

            return conn;

        } catch (Exception e) {

            System.out.println("Koneksi Gagal!");
            System.out.println(e.getMessage());

            return null;

        }

    }

}