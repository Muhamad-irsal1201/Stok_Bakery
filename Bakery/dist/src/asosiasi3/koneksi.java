/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package asosiasi3;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author USER HP
 */
public class koneksi {
      private static final String URL = "jdbc:mysql://localhost:3306/bakery";
    private static final String USER = "root";
    private static final String PASS = ""; // Ganti jika MySQL Anda pakai password

    public static Connection getConnection(String jdbcmysqllocalhost3306asosiasi, String admin, String admin1) throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // untuk MySQL 8.x ke atas
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC tidak ditemukan: " + e.getMessage());
        }
    }
}
