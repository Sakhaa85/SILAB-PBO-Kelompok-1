package com.upnvj.silab.db;

import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseHelper {
    private static final String DB_URL = "jdbc:sqlite:database.db";

    public static Connection getConnection() throws Exception {
        Class.forName("org.sqlite.JDBC");
        return DriverManager.getConnection(DB_URL);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            // Enable Foreign Keys
            stmt.execute("PRAGMA foreign_keys = ON;");

            // 1. Create table users
            stmt.execute("CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nama TEXT NOT NULL, " +
                    "nim_nip TEXT UNIQUE NOT NULL, " +
                    "email TEXT NOT NULL, " +
                    "password TEXT NOT NULL, " +
                    "peran TEXT NOT NULL" +
                    ");");

            // 2. Create table jadwal_lab
            stmt.execute("CREATE TABLE IF NOT EXISTS jadwal_lab (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "ruangan TEXT NOT NULL, " +
                    "nama_kegiatan TEXT NOT NULL, " +
                    "hari TEXT NOT NULL, " +
                    "waktu_mulai TEXT NOT NULL, " +
                    "waktu_selesai TEXT NOT NULL" +
                    ");");

            // 3. Create table layanan_lab
            stmt.execute("CREATE TABLE IF NOT EXISTS layanan_lab (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nomor_tiket TEXT UNIQUE NOT NULL, " +
                    "layanan_type TEXT NOT NULL, " +
                    "status TEXT NOT NULL, " +
                    "prioritas TEXT NOT NULL, " +
                    "waktu_pengajuan TEXT NOT NULL, " +
                    "deadline_sla TEXT NOT NULL, " +
                    "user_id INTEGER NOT NULL, " +
                    "ruangan TEXT, " +
                    "waktu_mulai TEXT, " +
                    "waktu_selesai TEXT, " +
                    "nama_software TEXT, " +
                    "deskripsi_software TEXT, " +
                    "nama_mata_kuliah TEXT, " +
                    "status_seleksi TEXT, " +
                    "deskripsi_kerusakan TEXT, " +
                    "tingkat_urgensi TEXT, " +
                    "jenis_survei TEXT, " +
                    "nilai_layanan INTEGER, " +
                    "saran TEXT, " +
                    "FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE" +
                    ");");

            // Seed initial data if users table is empty
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users;");
            if (rs.next() && rs.getInt(1) == 0) {
                seedData(conn);
            }
        } catch (Exception e) {
            System.err.println("Gagal menginisialisasi database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void seedData(Connection conn) throws Exception {
        System.out.println("Menyemai (seeding) data awal database...");

        // Insert initial users
        String insertUserSql = "INSERT INTO users (nama, nim_nip, email, password, peran) VALUES (?, ?, ?, ?, ?);";
        String defaultHashedPassword = hashPassword("password");

        try (PreparedStatement pstmt = conn.prepareStatement(insertUserSql)) {
            // 1. Mahasiswa
            pstmt.setString(1, "Budi Santoso");
            pstmt.setString(2, "mahasiswa");
            pstmt.setString(3, "mahasiswa@upnvj.ac.id");
            pstmt.setString(4, defaultHashedPassword);
            pstmt.setString(5, "MAHASISWA");
            pstmt.executeUpdate();

            // 2. Calon Asisten
            pstmt.setString(1, "Siti Aminah");
            pstmt.setString(2, "asisten");
            pstmt.setString(3, "asisten@upnvj.ac.id");
            pstmt.setString(4, defaultHashedPassword);
            pstmt.setString(5, "CALON_ASISTEN");
            pstmt.executeUpdate();

            // 3. Laboran
            pstmt.setString(1, "Hendro Wibowo");
            pstmt.setString(2, "laboran");
            pstmt.setString(3, "laboran@upnvj.ac.id");
            pstmt.setString(4, defaultHashedPassword);
            pstmt.setString(5, "LABORAN");
            pstmt.executeUpdate();

            // 4. Kepala Lab
            pstmt.setString(1, "Dr. Ir. Wahyu Utama");
            pstmt.setString(2, "kepala");
            pstmt.setString(3, "kepalalab@upnvj.ac.id");
            pstmt.setString(4, defaultHashedPassword);
            pstmt.setString(5, "KEPALA_LAB");
            pstmt.executeUpdate();

            // 5. Admin
            pstmt.setString(1, "Super Admin SILAB");
            pstmt.setString(2, "admin");
            pstmt.setString(3, "admin@upnvj.ac.id");
            pstmt.setString(4, defaultHashedPassword);
            pstmt.setString(5, "ADMIN");
            pstmt.executeUpdate();
        }

        // Insert initial schedules
        String insertJadwalSql = "INSERT INTO jadwal_lab (ruangan, nama_kegiatan, hari, waktu_mulai, waktu_selesai) VALUES (?, ?, ?, ?, ?);";
        try (PreparedStatement pstmt = conn.prepareStatement(insertJadwalSql)) {
            pstmt.setString(1, "Lab Komputer Terintegrasi");
            pstmt.setString(2, "Praktikum Pemrograman Berbasis Objek (PBO)");
            pstmt.setString(3, "SENIN");
            pstmt.setString(4, "08:00");
            pstmt.setString(5, "10:30");
            pstmt.executeUpdate();

            pstmt.setString(1, "Lab Komputer Terintegrasi");
            pstmt.setString(2, "Praktikum Struktur Data");
            pstmt.setString(3, "SENIN");
            pstmt.setString(4, "13:00");
            pstmt.setString(5, "15:30");
            pstmt.executeUpdate();

            pstmt.setString(1, "Lab Jaringan");
            pstmt.setString(2, "Praktikum Jaringan Komputer");
            pstmt.setString(3, "SELASA");
            pstmt.setString(4, "10:00");
            pstmt.setString(5, "12:30");
            pstmt.executeUpdate();

            pstmt.setString(1, "Lab Multimedia");
            pstmt.setString(2, "Praktikum Grafika Komputer");
            pstmt.setString(3, "RABU");
            pstmt.setString(4, "08:00");
            pstmt.setString(5, "10:30");
            pstmt.executeUpdate();
        }

        // Insert mock lab requests
        String insertLayananSql = "INSERT INTO layanan_lab (nomor_tiket, layanan_type, status, prioritas, waktu_pengajuan, deadline_sla, user_id, ruangan, waktu_mulai, waktu_selesai, deskripsi_kerusakan, tingkat_urgensi) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
        try (PreparedStatement pstmt = conn.prepareStatement(insertLayananSql)) {
            // Ticket 1: Ruangan Lab
            pstmt.setString(1, "TKT-RE-001");
            pstmt.setString(2, "RESERVASI_RUANG");
            pstmt.setString(3, "DISETUJUI");
            pstmt.setString(4, "MEDIUM");
            pstmt.setString(5, "2026-06-28 09:00");
            pstmt.setString(6, "2026-06-29 09:00");
            pstmt.setInt(7, 1); // Budi Santoso
            pstmt.setString(8, "Lab Komputer Terintegrasi");
            pstmt.setString(9, "2026-06-30 13:00");
            pstmt.setString(10, "2026-06-30 16:00");
            pstmt.setNull(11, java.sql.Types.VARCHAR);
            pstmt.setNull(12, java.sql.Types.VARCHAR);
            pstmt.executeUpdate();

            // Ticket 2: Pengaduan Fasilitas
            pstmt.setString(1, "TKT-PE-002");
            pstmt.setString(2, "PENGADUAN");
            pstmt.setString(3, "PENDING");
            pstmt.setString(4, "HIGH");
            pstmt.setString(5, "2026-06-28 10:15");
            pstmt.setString(6, "2026-06-29 10:15");
            pstmt.setInt(7, 1); // Budi Santoso
            pstmt.setNull(8, java.sql.Types.VARCHAR);
            pstmt.setNull(9, java.sql.Types.VARCHAR);
            pstmt.setNull(10, java.sql.Types.VARCHAR);
            pstmt.setString(11, "AC di Lab Jaringan bocor dan mengeluarkan bunyi berisik.");
            pstmt.setString(12, "Tinggi (Urgensi)");
            pstmt.executeUpdate();
        }
        System.out.println("Penyemaian data berhasil.");
    }

    public static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes("UTF-8"));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }
}
