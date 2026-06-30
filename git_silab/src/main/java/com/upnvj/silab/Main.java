package com.upnvj.silab;

import com.formdev.flatlaf.FlatDarkLaf;
import com.upnvj.silab.db.DatabaseHelper;
import com.upnvj.silab.gui.LoginForm;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        // Inisialisasi database SQLite lokal sebelum program GUI dijalankan
        DatabaseHelper.initializeDatabase();

        // Mengatur properti kustom FlatLaf untuk tampilan borderless yang premium
        System.setProperty("flatlaf.useWindowDecorations", "true");
        System.setProperty("flatlaf.menuBarEmbedded", "true");

        // Jalankan GUI dalam Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(() -> {
            try {
                // Gunakan tema FlatLaf Dark
                FlatDarkLaf.setup();
                
                // Kustomisasi tambahan warna aksen (Violet) agar cocok dengan tema PBO SILAB
                UIManager.put("Button.arc", 12);
                UIManager.put("Component.arc", 12);
                UIManager.put("TextComponent.arc", 12);
                UIManager.put("Component.focusColor", new java.awt.Color(124, 58, 237)); // Violet-600
                UIManager.put("Component.borderColor", new java.awt.Color(75, 85, 99));
                UIManager.put("TableHeader.background", new java.awt.Color(31, 41, 55));
                UIManager.put("Table.alternateRowColor", new java.awt.Color(17, 24, 39));

                // Buka Form Login
                LoginForm loginForm = new LoginForm();
                loginForm.setVisible(true);
            } catch (Exception e) {
                System.err.println("Gagal memuat Look and Feel FlatLaf: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }
}
