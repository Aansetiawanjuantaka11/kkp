package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDatabase {

    private Connection conn;

    public Connection connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver berhasil dimuat");
        } catch (ClassNotFoundException ex) {
            System.out.println("Driver tidak ditemukan: " + ex.getMessage());
        }

        String url = "jdbc:mysql://localhost:3306/kkp";
        String user = "root";
        String pass = "";

        try {
            conn = DriverManager.getConnection(url, user, pass);
            System.out.println("Berhasil konek database");
        } catch (SQLException ex) {
            System.out.println("Gagal konek: " + ex.getMessage());
        }

        return conn;
    }
}
