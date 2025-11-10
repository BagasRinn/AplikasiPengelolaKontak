/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lenov
 */

package aplikasiPengelolaanKontak; // ganti dengan nama package kamu

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class database {
    private static Connection conn = null;

    // 🔹 Method untuk mendapatkan koneksi aktif
    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("org.sqlite.JDBC");
                conn = DriverManager.getConnection("jdbc:sqlite:kontak.db");
                System.out.println("Koneksi ke database berhasil!");

                // 🔹 Pastikan tabel dibuat jika belum ada
                try (Statement stmt = conn.createStatement()) {
                    String sql = "CREATE TABLE IF NOT EXISTS kontak (" +
                                 "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                                 "nama TEXT NOT NULL, " +
                                 "nomor TEXT NOT NULL, " +
                                 "kategori TEXT NOT NULL)";
                    stmt.execute(sql);
                }
            }
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}


