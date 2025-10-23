/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugaspert10;

import java.sql.Connection;

public class Connector {

    private static final String URL = "jdbc:postgresql://localhost:5432/PBO_Pert10";
    private static final String USER = "postgres";
    private static final String PASSWORD = "ABCDE12345";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("org.postgresql.Driver");
            conn = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Koneksi berhasil!");
        } catch (Exception e) {
            System.err.println("Koneksi gagal!");
            e.printStackTrace();
        }
        return conn;
    }

    public static void main(String[] args) {
        Connection conn = getConnection();
        if (conn != null) {
            try {
                conn.close();
                System.out.println("Koneksi ditutup.");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
