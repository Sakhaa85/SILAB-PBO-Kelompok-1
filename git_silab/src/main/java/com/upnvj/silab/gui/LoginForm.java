package com.upnvj.silab.gui;

import com.upnvj.silab.db.DatabaseHelper;
import com.upnvj.silab.model.User;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JLabel lblError;
    private JButton btnLogin;

    public LoginForm() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Autentikasi Masuk - SILAB UPNVJ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 520);
        setLocationRelativeTo(null);
        setResizable(false);

        // Main Panel with GridBagLayout for flexible alignment
        JPanel panelMain = new JPanel(new GridBagLayout());
        panelMain.setBackground(new Color(15, 23, 42)); // Slate-900
        panelMain.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        setContentPane(panelMain);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);

        // 1. Application Logo Indicator (represented in beautiful text)
        JLabel lblLogo = new JLabel("SI·LAB", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblLogo.setForeground(new Color(139, 92, 246)); // Violet-500
        gbc.gridy = 0;
        panelMain.add(lblLogo, gbc);

        // 2. Subtitle
        JLabel lblSubtitle = new JLabel("Sistem Layanan Laboratorium Terpusat", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitle.setForeground(new Color(148, 163, 184)); // Slate-400
        gbc.gridy = 1;
        panelMain.add(lblSubtitle, gbc);

        JLabel lblFaculty = new JLabel("Fakultas Ilmu Komputer - UPNVJ", SwingConstants.CENTER);
        lblFaculty.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblFaculty.setForeground(new Color(99, 102, 241)); // Indigo-500
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 24, 0);
        panelMain.add(lblFaculty, gbc);

        // 3. Username Label and Field
        gbc.insets = new Insets(6, 0, 6, 0);
        JLabel lblUsername = new JLabel("NIM / NIP / USERNAME");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblUsername.setForeground(new Color(148, 163, 184));
        gbc.gridy = 3;
        panelMain.add(lblUsername, gbc);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.putClientProperty("JTextField.placeholderText", "Contoh: mahasiswa atau admin");
        gbc.gridy = 4;
        panelMain.add(txtUsername, gbc);

        // 4. Password Label and Field
        JLabel lblPassword = new JLabel("PASSWORD");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblPassword.setForeground(new Color(148, 163, 184));
        gbc.gridy = 5;
        panelMain.add(lblPassword, gbc);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.putClientProperty("JTextField.placeholderText", "Masukkan password Anda");
        gbc.gridy = 6;
        panelMain.add(txtPassword, gbc);

        // 5. Error Message Label
        lblError = new JLabel(" ", SwingConstants.CENTER);
        lblError.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblError.setForeground(new Color(239, 68, 68)); // Red-500
        gbc.gridy = 7;
        gbc.insets = new Insets(10, 0, 10, 0);
        panelMain.add(lblError, gbc);

        // 6. Login Button
        btnLogin = new JButton("Autentikasi Masuk");
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setBackground(new Color(124, 58, 237)); // Violet-600
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.setFocusPainted(false);
        gbc.gridy = 8;
        gbc.insets = new Insets(10, 0, 15, 0);
        panelMain.add(btnLogin, gbc);

        // Hover Effect on Button
        btnLogin.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnLogin.setBackground(new Color(109, 40, 217)); // Violet-700
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnLogin.setBackground(new Color(124, 58, 237));
            }
        });

        // Login Action Listener
        btnLogin.addActionListener(e -> performLogin());
        txtUsername.addActionListener(e -> txtPassword.requestFocusInWindow());
        txtPassword.addActionListener(e -> performLogin());
    }

    private void performLogin() {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            lblError.setText("Username dan Password wajib diisi!");
            return;
        }

        lblError.setText(" ");
        btnLogin.setEnabled(false);
        btnLogin.setText("Memverifikasi...");

        // Run authentication in background thread to avoid UI freezing
        new Thread(() -> {
            try (Connection conn = DatabaseHelper.getConnection()) {
                String sql = "SELECT id, nama, nim_nip, email, peran FROM users WHERE nim_nip = ? AND password = ?;";
                String hashedInput = DatabaseHelper.hashPassword(password);
                
                try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                    pstmt.setString(1, username);
                    pstmt.setString(2, hashedInput);
                    
                    try (ResultSet rs = pstmt.executeQuery()) {
                        if (rs.next()) {
                            User user = new User(
                                rs.getInt("id"),
                                rs.getString("nama"),
                                rs.getString("nim_nip"),
                                rs.getString("email"),
                                "", // Do not store password in memory
                                rs.getString("peran")
                            );
                            
                            // Success: open dashboard on Event Dispatch Thread
                            java.awt.EventQueue.invokeLater(() -> {
                                DashboardFrame dashboard = new DashboardFrame(user);
                                dashboard.setVisible(true);
                                dispose(); // Close login window
                            });
                        } else {
                            java.awt.EventQueue.invokeLater(() -> {
                                lblError.setText("Username atau password salah!");
                                btnLogin.setEnabled(true);
                                btnLogin.setText("Autentikasi Masuk");
                            });
                        }
                    }
                }
            } catch (Exception ex) {
                java.awt.EventQueue.invokeLater(() -> {
                    lblError.setText("Error database: " + ex.getMessage());
                    btnLogin.setEnabled(true);
                    btnLogin.setText("Autentikasi Masuk");
                    ex.printStackTrace();
                });
            }
        }).start();
    }
}
