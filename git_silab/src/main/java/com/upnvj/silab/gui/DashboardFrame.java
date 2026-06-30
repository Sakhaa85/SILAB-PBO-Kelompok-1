package com.upnvj.silab.gui;

import com.upnvj.silab.db.DatabaseHelper;
import com.upnvj.silab.model.User;
import com.upnvj.silab.model.Layanan;
import com.upnvj.silab.model.Jadwal;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class DashboardFrame extends JFrame {

    private final User currentUser;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    
    // Panel views
    private JPanel overviewPanel;
    private JPanel reservasiPanel;
    private JPanel permintaanPanel;
    private JPanel keasistenanPanel;
    private JPanel pengaduanPanel;
    private JPanel surveiPanel;

    // Sidebar items mapping
    private final List<JPanel> sidebarMenuItems = new ArrayList<>();
    private JLabel lblHeaderTitle;

    public DashboardFrame(User user) {
        this.currentUser = user;
        initComponents();
    }

    private void initComponents() {
        setTitle("SILAB - Sistem Layanan Laboratorium Terpusat FIK UPNVJ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1150, 720);
        setMinimumSize(new Dimension(1000, 650));
        setLocationRelativeTo(null);

        // Main background panel with BorderLayout
        JPanel mainContainer = new JPanel(new BorderLayout());
        mainContainer.setBackground(new Color(15, 23, 42)); // Slate-900
        setContentPane(mainContainer);

        // ==================== SIDEBAR PANELS ====================
        JPanel sidebarPanel = new JPanel();
        sidebarPanel.setLayout(new BoxLayout(sidebarPanel, BoxLayout.Y_AXIS));
        sidebarPanel.setPreferredSize(new Dimension(250, 720));
        sidebarPanel.setBackground(new Color(9, 15, 29)); // Slate-950
        sidebarPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(30, 41, 59)));

        // 1. Sidebar Header (Logo)
        JPanel logoPanel = new JPanel(new BorderLayout());
        logoPanel.setBackground(new Color(9, 15, 29));
        logoPanel.setMaximumSize(new Dimension(250, 80));
        logoPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel lblLogoText = new JLabel("SI·LAB FIK");
        lblLogoText.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblLogoText.setForeground(new Color(139, 92, 246)); // Violet-500
        logoPanel.add(lblLogoText, BorderLayout.WEST);
        sidebarPanel.add(logoPanel);

        // 2. Sidebar User Profile Info Card
        JPanel userCardPanel = new JPanel();
        userCardPanel.setLayout(new BoxLayout(userCardPanel, BoxLayout.Y_AXIS));
        userCardPanel.setBackground(new Color(17, 24, 39)); // Slate-850/Gray-900
        userCardPanel.setMaximumSize(new Dimension(210, 80));
        userCardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(31, 41, 55), 1),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        JLabel lblUserName = new JLabel(currentUser.getNama());
        lblUserName.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblUserName.setForeground(Color.WHITE);
        lblUserName.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblUserRole = new JLabel(currentUser.getPeran());
        lblUserRole.setFont(new Font("Segoe UI", Font.BOLD, 10));
        lblUserRole.setForeground(new Color(124, 58, 237)); // Violet-600 accent
        lblUserRole.setAlignmentX(Component.LEFT_ALIGNMENT);

        userCardPanel.add(lblUserName);
        userCardPanel.add(Box.createRigidArea(new Dimension(0, 4)));
        userCardPanel.add(lblUserRole);

        sidebarPanel.add(userCardPanel);
        sidebarPanel.add(Box.createRigidArea(new Dimension(0, 20)));

        // 3. Sidebar Menu Options
        addSidebarMenu(sidebarPanel, "Dashboard Overview", "Overview");
        addSidebarMenu(sidebarPanel, "Reservasi Fasilitas", "Reservasi");
        addSidebarMenu(sidebarPanel, "Permintaan Software", "Permintaan");
        addSidebarMenu(sidebarPanel, "Keasistenan Praktikum", "Keasistenan");
        addSidebarMenu(sidebarPanel, "Pengaduan Fasilitas", "Pengaduan");
        addSidebarMenu(sidebarPanel, "Survei Layanan", "Survei");

        sidebarPanel.add(Box.createVerticalGlue());

        // 4. Logout Option
        JPanel logoutPanel = new JPanel(new BorderLayout());
        logoutPanel.setBackground(new Color(9, 15, 29));
        logoutPanel.setMaximumSize(new Dimension(250, 50));
        logoutPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        JButton btnLogout = new JButton("Logout");
        btnLogout.setBackground(new Color(185, 28, 28)); // Red-700
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin keluar?", "Konfirmasi Logout", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                LoginForm loginForm = new LoginForm();
                loginForm.setVisible(true);
                dispose();
            }
        });
        logoutPanel.add(btnLogout, BorderLayout.CENTER);
        sidebarPanel.add(logoutPanel);

        mainContainer.add(sidebarPanel, BorderLayout.WEST);

        // ==================== HEADER BAR ====================
        JPanel headerBar = new JPanel(new BorderLayout());
        headerBar.setBackground(new Color(15, 23, 42)); // Slate-900
        headerBar.setPreferredSize(new Dimension(900, 60));
        headerBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(30, 41, 59)),
                BorderFactory.createEmptyBorder(0, 24, 0, 24)
        ));

        lblHeaderTitle = new JLabel("Dashboard Overview");
        lblHeaderTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblHeaderTitle.setForeground(Color.WHITE);
        headerBar.add(lblHeaderTitle, BorderLayout.WEST);

        mainContainer.add(headerBar, BorderLayout.NORTH);

        // ==================== CONTENT PANEL (CARD LAYOUT) ====================
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(new Color(15, 23, 42)); // Slate-900

        // Create individual panels
        createOverviewPanel();
        createReservasiPanel();
        createPermintaanPanel();
        createKeasistenanPanel();
        createPengaduanPanel();
        createSurveiPanel();

        // Add to card layout
        contentPanel.add(overviewPanel, "Overview");
        contentPanel.add(reservasiPanel, "Reservasi");
        contentPanel.add(permintaanPanel, "Permintaan");
        contentPanel.add(keasistenanPanel, "Keasistenan");
        contentPanel.add(pengaduanPanel, "Pengaduan");
        contentPanel.add(surveiPanel, "Survei");

        mainContainer.add(contentPanel, BorderLayout.CENTER);

        // Select first menu
        selectMenuItem(0);
    }

    private void addSidebarMenu(JPanel sidebar, String label, String cardName) {
        JPanel menuItem = new JPanel(new BorderLayout());
        menuItem.setBackground(new Color(9, 15, 29));
        menuItem.setMaximumSize(new Dimension(250, 45));
        menuItem.setBorder(BorderFactory.createEmptyBorder(10, 24, 10, 24));
        menuItem.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblLabel.setForeground(new Color(148, 163, 184)); // Slate-400
        menuItem.add(lblLabel, BorderLayout.WEST);

        menuItem.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                switchCard(cardName, label);
                for (int i = 0; i < sidebarMenuItems.size(); i++) {
                    if (sidebarMenuItems.get(i) == menuItem) {
                        selectMenuItem(i);
                        break;
                    }
                }
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                if (lblLabel.getForeground() != Color.WHITE) {
                    lblLabel.setForeground(Color.WHITE);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // If it is not selected, revert to original gray
                int selectedIndex = sidebarMenuItems.indexOf(menuItem);
                if (selectedIndex >= 0 && !lblLabel.getFont().isBold()) {
                    lblLabel.setForeground(new Color(148, 163, 184));
                }
            }
        });

        sidebar.add(menuItem);
        sidebar.add(Box.createRigidArea(new Dimension(0, 4)));
        sidebarMenuItems.add(menuItem);
    }

    private void selectMenuItem(int index) {
        for (int i = 0; i < sidebarMenuItems.size(); i++) {
            JPanel pnl = sidebarMenuItems.get(i);
            JLabel lbl = (JLabel) pnl.getComponent(0);
            if (i == index) {
                pnl.setBackground(new Color(17, 24, 39)); // Highlighted dark gray
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
                lbl.setForeground(new Color(139, 92, 246)); // Violet
            } else {
                pnl.setBackground(new Color(9, 15, 29));
                lbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                lbl.setForeground(new Color(148, 163, 184));
            }
        }
    }

    private void switchCard(String cardName, String title) {
        cardLayout.show(contentPanel, cardName);
        lblHeaderTitle.setText(title);

        // Refresh database views depending on card switched
        switch (cardName) {
            case "Overview" -> refreshOverviewData();
            case "Reservasi" -> refreshReservasiData();
            case "Permintaan" -> refreshPermintaanData();
            case "Keasistenan" -> refreshKeasistenanData();
            case "Pengaduan" -> refreshPengaduanData();
        }
    }

    // ==========================================
    // 1. OVERVIEW PANEL VIEW
    // ==========================================
    private DefaultTableModel modelRecentLayanan;
    private DefaultTableModel modelJadwalLab;
    private JLabel lblStatTotal;
    private JLabel lblStatReservasi;
    private JLabel lblStatPending;

    private void createOverviewPanel() {
        overviewPanel = new JPanel(new GridBagLayout());
        overviewPanel.setBackground(new Color(15, 23, 42)); // Slate-900
        overviewPanel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(8, 8, 8, 8);

        // Banner panel
        JPanel bannerPanel = new JPanel(new BorderLayout());
        bannerPanel.setBackground(new Color(30, 41, 59)); // Slate-800
        bannerPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(51, 65, 85), 1),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));

        JLabel lblBannerTitle = new JLabel("Selamat datang kembali di SILAB, " + currentUser.getNama() + "!");
        lblBannerTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblBannerTitle.setForeground(Color.WHITE);
        
        JLabel lblBannerDesc = new JLabel("Portal terpusat Layanan Laboratorium Fakultas Ilmu Komputer UPN Veteran Jakarta.");
        lblBannerDesc.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblBannerDesc.setForeground(new Color(148, 163, 184));

        bannerPanel.add(lblBannerTitle, BorderLayout.NORTH);
        bannerPanel.add(lblBannerDesc, BorderLayout.SOUTH);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        gbc.weighty = 0.05;
        overviewPanel.add(bannerPanel, gbc);

        // Stats card layout
        JPanel statsContainer = new JPanel(new GridLayout(1, 3, 16, 0));
        statsContainer.setBackground(new Color(15, 23, 42));

        lblStatTotal = new JLabel("0", SwingConstants.CENTER);
        JPanel pnlStat1 = createStatCard("Total Layanan Saya", lblStatTotal, new Color(59, 130, 246)); // Blue
        
        lblStatReservasi = new JLabel("0", SwingConstants.CENTER);
        JPanel pnlStat2 = createStatCard("Reservasi Aktif", lblStatReservasi, new Color(16, 185, 129)); // Green
        
        lblStatPending = new JLabel("0", SwingConstants.CENTER);
        JPanel pnlStat3 = createStatCard("Layanan Pending", lblStatPending, new Color(245, 158, 11)); // Amber

        statsContainer.add(pnlStat1);
        statsContainer.add(pnlStat2);
        statsContainer.add(pnlStat3);

        gbc.gridy = 1;
        gbc.weighty = 0.15;
        overviewPanel.add(statsContainer, gbc);

        // Table Panel: Recent services
        JPanel tableLeftPanel = new JPanel(new BorderLayout());
        tableLeftPanel.setBackground(new Color(15, 23, 42));
        tableLeftPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(30, 41, 59)), 
                "Riwayat Pengajuan Tiket Terakhir", 
                0, 0, 
                new Font("Segoe UI", Font.BOLD, 12), 
                Color.WHITE
        ));

        modelRecentLayanan = new DefaultTableModel(new String[]{"No Tiket", "Tipe Layanan", "Status", "Prioritas", "Tanggal"}, 0);
        JTable tblRecentLayanan = new JTable(modelRecentLayanan);
        tblRecentLayanan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tableLeftPanel.add(new JScrollPane(tblRecentLayanan), BorderLayout.CENTER);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 0.65;
        gbc.weighty = 0.8;
        overviewPanel.add(tableLeftPanel, gbc);

        // Right side schedule info
        JPanel schedulePanel = new JPanel(new BorderLayout());
        schedulePanel.setBackground(new Color(15, 23, 42));
        schedulePanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(30, 41, 59)), 
                "Jadwal Penggunaan Lab Hari Ini", 
                0, 0, 
                new Font("Segoe UI", Font.BOLD, 12), 
                Color.WHITE
        ));

        modelJadwalLab = new DefaultTableModel(new String[]{"Kegiatan/Praktikum", "Hari", "Jam"}, 0);
        JTable tblJadwalLab = new JTable(modelJadwalLab);
        schedulePanel.add(new JScrollPane(tblJadwalLab), BorderLayout.CENTER);

        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0.35;
        gbc.weighty = 0.8;
        overviewPanel.add(schedulePanel, gbc);
    }

    private JPanel createStatCard(String labelText, JLabel lblVal, Color highlightColor) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(24, 34, 54)); // Gray-850
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, highlightColor),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        JLabel lblLabel = new JLabel(labelText);
        lblLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        lblLabel.setForeground(new Color(148, 163, 184));

        lblVal.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblVal.setForeground(Color.WHITE);

        card.add(lblLabel, BorderLayout.NORTH);
        card.add(lblVal, BorderLayout.CENTER);
        return card;
    }

    private void refreshOverviewData() {
        // Load metric counts
        try (Connection conn = DatabaseHelper.getConnection()) {
            // Count metrics
            String totalSql = "SELECT COUNT(*) FROM layanan_lab WHERE user_id = ?;";
            String reservasiSql = "SELECT COUNT(*) FROM layanan_lab WHERE user_id = ? AND status = 'DISETUJUI';";
            String pendingSql = "SELECT COUNT(*) FROM layanan_lab WHERE user_id = ? AND status = 'PENDING';";
            
            // For Laboran and Admin, load global stats instead of current user only
            if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN") || currentUser.getPeran().equals("KEPALA_LAB")) {
                totalSql = "SELECT COUNT(*) FROM layanan_lab;";
                reservasiSql = "SELECT COUNT(*) FROM layanan_lab WHERE status = 'DISETUJUI';";
                pendingSql = "SELECT COUNT(*) FROM layanan_lab WHERE status = 'PENDING';";
            }

            try (PreparedStatement pstmt = conn.prepareStatement(totalSql)) {
                if (!currentUser.getPeran().equals("LABORAN") && !currentUser.getPeran().equals("ADMIN") && !currentUser.getPeran().equals("KEPALA_LAB")) {
                    pstmt.setInt(1, currentUser.getId());
                }
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) lblStatTotal.setText(String.valueOf(rs.getInt(1)));
            }

            try (PreparedStatement pstmt = conn.prepareStatement(reservasiSql)) {
                if (!currentUser.getPeran().equals("LABORAN") && !currentUser.getPeran().equals("ADMIN") && !currentUser.getPeran().equals("KEPALA_LAB")) {
                    pstmt.setInt(1, currentUser.getId());
                }
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) lblStatReservasi.setText(String.valueOf(rs.getInt(1)));
            }

            try (PreparedStatement pstmt = conn.prepareStatement(pendingSql)) {
                if (!currentUser.getPeran().equals("LABORAN") && !currentUser.getPeran().equals("ADMIN") && !currentUser.getPeran().equals("KEPALA_LAB")) {
                    pstmt.setInt(1, currentUser.getId());
                }
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) lblStatPending.setText(String.valueOf(rs.getInt(1)));
            }

            // Load Recent Tickets Table
            modelRecentLayanan.setRowCount(0);
            String ticketsSql = "SELECT nomor_tiket, layanan_type, status, prioritas, waktu_pengajuan FROM layanan_lab WHERE user_id = ? ORDER BY waktu_pengajuan DESC LIMIT 5;";
            if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN") || currentUser.getPeran().equals("KEPALA_LAB")) {
                ticketsSql = "SELECT nomor_tiket, layanan_type, status, prioritas, waktu_pengajuan FROM layanan_lab ORDER BY waktu_pengajuan DESC LIMIT 5;";
            }
            
            try (PreparedStatement pstmt = conn.prepareStatement(ticketsSql)) {
                if (!currentUser.getPeran().equals("LABORAN") && !currentUser.getPeran().equals("ADMIN") && !currentUser.getPeran().equals("KEPALA_LAB")) {
                    pstmt.setInt(1, currentUser.getId());
                }
                ResultSet rs = pstmt.executeQuery();
                while (rs.next()) {
                    modelRecentLayanan.addRow(new Object[]{
                            rs.getString("nomor_tiket"),
                            rs.getString("layanan_type"),
                            rs.getString("status"),
                            rs.getString("prioritas"),
                            rs.getString("waktu_pengajuan")
                    });
                }
            }

            // Load Schedules
            modelJadwalLab.setRowCount(0);
            String jadwalSql = "SELECT nama_kegiatan, hari, waktu_mulai || ' - ' || waktu_selesai AS jam FROM jadwal_lab;";
            try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(jadwalSql)) {
                while (rs.next()) {
                    modelJadwalLab.addRow(new Object[]{
                            rs.getString("nama_kegiatan"),
                            rs.getString("hari"),
                            rs.getString("jam")
                    });
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ==========================================
    // 2. RESERVASI PANEL VIEW
    // ==========================================
    private DefaultTableModel modelReservasi;
    private JComboBox<String> cbTipeReservasi;
    private JComboBox<String> cbFasilitas;
    private JComboBox<String> cbHariReservasi;
    private JComboBox<String> cbJamMulai;
    private JComboBox<String> cbJamSelesai;
    private JTextField txtKeperluan;
    private JComboBox<String> cbPrioritasRes;

    private void createReservasiPanel() {
        reservasiPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        reservasiPanel.setBackground(new Color(15, 23, 42));
        reservasiPanel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // Form Section (Left)
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(new Color(24, 34, 54));
        pnlForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)), "Form Pemesanan Reservasi Baru", 0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 0, 6, 0);
        gbc.weightx = 1.0;

        // Tipe Reservasi
        gbc.gridy = 0;
        pnlForm.add(new JLabel("PILIH KATEGORI RESERVASI:"), gbc);
        cbTipeReservasi = new JComboBox<>(new String[]{"Peminjaman Ruang Lab", "Peminjaman 3D Printer", "Penggunaan Sarana Lab"});
        gbc.gridy = 1;
        pnlForm.add(cbTipeReservasi, gbc);

        // Fasilitas / Ruangan
        gbc.gridy = 2;
        pnlForm.add(new JLabel("RUANGAN / SARANA:"), gbc);
        cbFasilitas = new JComboBox<>(new String[]{
            "Lab Komputer Terintegrasi", "Lab Jaringan", "Lab Multimedia", "Lab Robotika", 
            "3D Printer Ender-3", "3D Printer Prusa i3", 
            "Proyektor Portable", "Sound System Lab"
        });
        gbc.gridy = 3;
        pnlForm.add(cbFasilitas, gbc);

        // Hari
        gbc.gridy = 4;
        pnlForm.add(new JLabel("HARI PENGGUNAAN:"), gbc);
        cbHariReservasi = new JComboBox<>(new String[]{"SENIN", "SELASA", "RABU", "KAMIS", "JUMAT"});
        gbc.gridy = 5;
        pnlForm.add(cbHariReservasi, gbc);

        // Waktu Mulai & Selesai
        JPanel pnlTime = new JPanel(new GridLayout(1, 2, 10, 0));
        pnlTime.setBackground(new Color(24, 34, 54));
        
        cbJamMulai = new JComboBox<>(new String[]{"08:00", "09:00", "10:00", "11:00", "13:00", "14:00", "15:00"});
        cbJamSelesai = new JComboBox<>(new String[]{"09:30", "10:30", "11:30", "12:30", "14:30", "15:30", "16:30"});
        
        JPanel pnlTimeSub1 = new JPanel(new BorderLayout());
        pnlTimeSub1.setBackground(new Color(24, 34, 54));
        pnlTimeSub1.add(new JLabel("Mulai:"), BorderLayout.NORTH);
        pnlTimeSub1.add(cbJamMulai, BorderLayout.SOUTH);

        JPanel pnlTimeSub2 = new JPanel(new BorderLayout());
        pnlTimeSub2.setBackground(new Color(24, 34, 54));
        pnlTimeSub2.add(new JLabel("Selesai:"), BorderLayout.NORTH);
        pnlTimeSub2.add(cbJamSelesai, BorderLayout.SOUTH);

        pnlTime.add(pnlTimeSub1);
        pnlTime.add(pnlTimeSub2);
        
        gbc.gridy = 6;
        pnlForm.add(pnlTime, gbc);

        // Keperluan
        gbc.gridy = 7;
        pnlForm.add(new JLabel("KEPERLUAN PENGGUNAAN:"), gbc);
        txtKeperluan = new JTextField();
        gbc.gridy = 8;
        pnlForm.add(txtKeperluan, gbc);

        // Prioritas
        gbc.gridy = 9;
        pnlForm.add(new JLabel("PRIORITAS SLA:"), gbc);
        cbPrioritasRes = new JComboBox<>(new String[]{"LOW", "MEDIUM", "HIGH"});
        gbc.gridy = 10;
        pnlForm.add(cbPrioritasRes, gbc);

        // Submit Button
        JButton btnSubmitRes = new JButton("Ajukan Reservasi");
        btnSubmitRes.setBackground(new Color(139, 92, 246));
        btnSubmitRes.setForeground(Color.WHITE);
        btnSubmitRes.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSubmitRes.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSubmitRes.addActionListener(e -> submitReservasi());
        
        gbc.gridy = 11;
        gbc.insets = new Insets(16, 0, 0, 0);
        pnlForm.add(btnSubmitRes, gbc);

        reservasiPanel.add(pnlForm);

        // Table Section (Right)
        JPanel pnlTable = new JPanel(new BorderLayout());
        pnlTable.setBackground(new Color(15, 23, 42));
        pnlTable.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(30, 41, 59)), "Riwayat & Daftar Reservasi Layanan", 0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE));

        modelReservasi = new DefaultTableModel(new String[]{"Tiket", "Reservasi", "Lokasi/Sarana", "Jadwal", "Status", "User"}, 0);
        JTable tblReservasi = new JTable(modelReservasi);
        tblReservasi.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pnlTable.add(new JScrollPane(tblReservasi), BorderLayout.CENTER);

        // Actions panel for Laboran
        if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN")) {
            JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            pnlActions.setBackground(new Color(15, 23, 42));

            JButton btnApprove = new JButton("Setujui");
            btnApprove.setBackground(new Color(16, 185, 129));
            btnApprove.setForeground(Color.WHITE);
            btnApprove.addActionListener(e -> updateLayananStatus(tblReservasi, "DISETUJUI"));

            JButton btnReject = new JButton("Tolak");
            btnReject.setBackground(new Color(239, 68, 68));
            btnReject.setForeground(Color.WHITE);
            btnReject.addActionListener(e -> updateLayananStatus(tblReservasi, "DITOLAK"));

            pnlActions.add(btnApprove);
            pnlActions.add(btnReject);
            pnlTable.add(pnlActions, BorderLayout.SOUTH);
        }

        reservasiPanel.add(pnlTable);
    }

    private void submitReservasi() {
        String tipe = cbTipeReservasi.getSelectedItem().toString();
        String lokasi = cbFasilitas.getSelectedItem().toString();
        String hari = cbHariReservasi.getSelectedItem().toString();
        String mulai = cbJamMulai.getSelectedItem().toString();
        String selesai = cbJamSelesai.getSelectedItem().toString();
        String keperluan = txtKeperluan.getText().trim();
        String prioritas = cbPrioritasRes.getSelectedItem().toString();

        if (keperluan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Keperluan harus diisi!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Validate time conflict against schedule and other approved reservations
        try (Connection conn = DatabaseHelper.getConnection()) {
            
            // Check conflict 1: Master Schedule (jadwal_lab)
            String sqlCheckJadwal = "SELECT COUNT(*) FROM jadwal_lab WHERE ruangan = ? AND hari = ? AND " +
                    "((waktu_mulai <= ? AND waktu_selesai > ?) OR (waktu_mulai < ? AND waktu_selesai >= ?) OR (waktu_mulai >= ? AND waktu_selesai <= ?));";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlCheckJadwal)) {
                pstmt.setString(1, lokasi);
                pstmt.setString(2, hari);
                pstmt.setString(3, mulai);
                pstmt.setString(4, mulai);
                pstmt.setString(5, selesai);
                pstmt.setString(6, selesai);
                pstmt.setString(7, mulai);
                pstmt.setString(8, selesai);
                
                ResultSet rs = pstmt.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(this, "Reservasi BENTROK dengan jadwal kuliah rutin di lab ini!", "Jadwal Bentrok", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Check conflict 2: Other Approved Reservations (layanan_lab)
            String sqlCheckReservasi = "SELECT COUNT(*) FROM layanan_lab WHERE ruangan = ? AND status = 'DISETUJUI' AND " +
                    "((waktu_mulai <= ? AND waktu_selesai > ?) OR (waktu_mulai < ? AND waktu_selesai >= ?) OR (waktu_mulai >= ? AND waktu_selesai <= ?));";
            try (PreparedStatement pstmt = conn.prepareStatement(sqlCheckReservasi)) {
                pstmt.setString(1, lokasi);
                pstmt.setString(2, mulai);
                pstmt.setString(3, mulai);
                pstmt.setString(4, selesai);
                pstmt.setString(5, selesai);
                pstmt.setString(6, mulai);
                pstmt.setString(7, selesai);
                
                ResultSet rs = pstmt.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    JOptionPane.showMessageDialog(this, "Reservasi BENTROK dengan pemesanan lain yang sudah DISETUJUI!", "Pemesanan Bentrok", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Save to database SQLite
            String ticketNum = "TKT-RE-" + System.currentTimeMillis() % 10000;
            String timeNow = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
            String deadline = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(System.currentTimeMillis() + 86400000)); // 24 hours SLA
            
            String insertSql = "INSERT INTO layanan_lab (nomor_tiket, layanan_type, status, prioritas, waktu_pengajuan, deadline_sla, user_id, ruangan, waktu_mulai, waktu_selesai, saran) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, ticketNum);
                pstmt.setString(2, tipe);
                pstmt.setString(3, "PENDING");
                pstmt.setString(4, prioritas);
                pstmt.setString(5, timeNow);
                pstmt.setString(6, deadline);
                pstmt.setInt(7, currentUser.getId());
                pstmt.setString(8, lokasi);
                // Storing day + time in SQLite start/end time fields for demo
                pstmt.setString(9, hari + " " + mulai);
                pstmt.setString(10, hari + " " + selesai);
                pstmt.setString(11, keperluan); // Keperluan saved in saran field for simplicity
                
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Reservasi berhasil diajukan!\nNomor Tiket: " + ticketNum, "Sukses", JOptionPane.INFORMATION_MESSAGE);
                txtKeperluan.setText("");
                refreshReservasiData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void refreshReservasiData() {
        modelReservasi.setRowCount(0);
        String sql = "SELECT l.nomor_tiket, l.layanan_type, l.ruangan, l.waktu_mulai, l.waktu_selesai, l.status, u.nama FROM layanan_lab l JOIN users u ON l.user_id = u.id WHERE l.layanan_type LIKE 'RESERVASI%' AND l.user_id = ?;";
        if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN") || currentUser.getPeran().equals("KEPALA_LAB")) {
            sql = "SELECT l.nomor_tiket, l.layanan_type, l.ruangan, l.waktu_mulai, l.waktu_selesai, l.status, u.nama FROM layanan_lab l JOIN users u ON l.user_id = u.id WHERE l.layanan_type LIKE 'RESERVASI%';";
        }
        
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (!currentUser.getPeran().equals("LABORAN") && !currentUser.getPeran().equals("ADMIN") && !currentUser.getPeran().equals("KEPALA_LAB")) {
                pstmt.setInt(1, currentUser.getId());
            }
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String scheduleString = rs.getString("waktu_mulai") + " - " + rs.getString("waktu_selesai").substring(rs.getString("waktu_selesai").indexOf(" ") + 1);
                modelReservasi.addRow(new Object[]{
                        rs.getString("nomor_tiket"),
                        rs.getString("layanan_type").replace("RESERVASI_", "Peminjaman "),
                        rs.getString("ruangan"),
                        scheduleString,
                        rs.getString("status"),
                        rs.getString("nama")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ==========================================
    // 3. PERMINTAAN PANEL VIEW (SOFTWARE)
    // ==========================================
    private DefaultTableModel modelPermintaan;
    private JTextField txtNamaSoftware;
    private JTextField txtDeskripsiSoftware;
    private JComboBox<String> cbPrioritasSoft;

    private void createPermintaanPanel() {
        permintaanPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        permintaanPanel.setBackground(new Color(15, 23, 42));
        permintaanPanel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // Form Section (Left)
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(new Color(24, 34, 54));
        pnlForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)), "Form Pengajuan Software Lab Baru", 0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.weightx = 1.0;

        gbc.gridy = 0;
        pnlForm.add(new JLabel("NAMA PERANGKAT LUNAK (SOFTWARE):"), gbc);
        txtNamaSoftware = new JTextField();
        gbc.gridy = 1;
        pnlForm.add(txtNamaSoftware, gbc);

        gbc.gridy = 2;
        pnlForm.add(new JLabel("DESKRIPSI & SPESIFIKASI / LINK DOWNLOAD:"), gbc);
        txtDeskripsiSoftware = new JTextField();
        gbc.gridy = 3;
        pnlForm.add(txtDeskripsiSoftware, gbc);

        gbc.gridy = 4;
        pnlForm.add(new JLabel("PRIORITAS SLA:"), gbc);
        cbPrioritasSoft = new JComboBox<>(new String[]{"LOW", "MEDIUM", "HIGH"});
        gbc.gridy = 5;
        pnlForm.add(cbPrioritasSoft, gbc);

        JButton btnSubmitSoft = new JButton("Kirim Pengajuan Software");
        btnSubmitSoft.setBackground(new Color(139, 92, 246));
        btnSubmitSoft.setForeground(Color.WHITE);
        btnSubmitSoft.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSubmitSoft.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSubmitSoft.addActionListener(e -> submitPermintaanSoftware());
        
        gbc.gridy = 6;
        gbc.insets = new Insets(24, 0, 0, 0);
        pnlForm.add(btnSubmitSoft, gbc);

        permintaanPanel.add(pnlForm);

        // Table Section (Right)
        JPanel pnlTable = new JPanel(new BorderLayout());
        pnlTable.setBackground(new Color(15, 23, 42));
        pnlTable.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(30, 41, 59)), "Riwayat Permintaan Software", 0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE));

        modelPermintaan = new DefaultTableModel(new String[]{"Tiket", "Nama Software", "Prioritas", "Status", "User"}, 0);
        JTable tblPermintaan = new JTable(modelPermintaan);
        tblPermintaan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pnlTable.add(new JScrollPane(tblPermintaan), BorderLayout.CENTER);

        if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN")) {
            JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            pnlActions.setBackground(new Color(15, 23, 42));

            JButton btnApprove = new JButton("Setujui");
            btnApprove.setBackground(new Color(16, 185, 129));
            btnApprove.setForeground(Color.WHITE);
            btnApprove.addActionListener(e -> updateLayananStatus(tblPermintaan, "DISETUJUI"));

            JButton btnReject = new JButton("Tolak");
            btnReject.setBackground(new Color(239, 68, 68));
            btnReject.setForeground(Color.WHITE);
            btnReject.addActionListener(e -> updateLayananStatus(tblPermintaan, "DITOLAK"));

            pnlActions.add(btnApprove);
            pnlActions.add(btnReject);
            pnlTable.add(pnlActions, BorderLayout.SOUTH);
        }

        permintaanPanel.add(pnlTable);
    }

    private void submitPermintaanSoftware() {
        String nama = txtNamaSoftware.getText().trim();
        String deskripsi = txtDeskripsiSoftware.getText().trim();
        String prioritas = cbPrioritasSoft.getSelectedItem().toString();

        if (nama.isEmpty() || deskripsi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama dan Deskripsi software wajib diisi!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseHelper.getConnection()) {
            String ticketNum = "TKT-SW-" + System.currentTimeMillis() % 10000;
            String timeNow = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
            String deadline = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(System.currentTimeMillis() + 172800000)); // 48 Hours SLA
            
            String insertSql = "INSERT INTO layanan_lab (nomor_tiket, layanan_type, status, prioritas, waktu_pengajuan, deadline_sla, user_id, nama_software, deskripsi_software) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?);";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, ticketNum);
                pstmt.setString(2, "PERMINTAAN_SOFTWARE");
                pstmt.setString(3, "PENDING");
                pstmt.setString(4, prioritas);
                pstmt.setString(5, timeNow);
                pstmt.setString(6, deadline);
                pstmt.setInt(7, currentUser.getId());
                pstmt.setString(8, nama);
                pstmt.setString(9, deskripsi);
                
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Permintaan Software berhasil diajukan!\nNomor Tiket: " + ticketNum, "Sukses", JOptionPane.INFORMATION_MESSAGE);
                txtNamaSoftware.setText("");
                txtDeskripsiSoftware.setText("");
                refreshPermintaanData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void refreshPermintaanData() {
        modelPermintaan.setRowCount(0);
        String sql = "SELECT l.nomor_tiket, l.nama_software, l.prioritas, l.status, u.nama FROM layanan_lab l JOIN users u ON l.user_id = u.id WHERE l.layanan_type = 'PERMINTAAN_SOFTWARE' AND l.user_id = ?;";
        if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN") || currentUser.getPeran().equals("KEPALA_LAB")) {
            sql = "SELECT l.nomor_tiket, l.nama_software, l.prioritas, l.status, u.nama FROM layanan_lab l JOIN users u ON l.user_id = u.id WHERE l.layanan_type = 'PERMINTAAN_SOFTWARE';";
        }
        
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (!currentUser.getPeran().equals("LABORAN") && !currentUser.getPeran().equals("ADMIN") && !currentUser.getPeran().equals("KEPALA_LAB")) {
                pstmt.setInt(1, currentUser.getId());
            }
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                modelPermintaan.addRow(new Object[]{
                        rs.getString("nomor_tiket"),
                        rs.getString("nama_software"),
                        rs.getString("prioritas"),
                        rs.getString("status"),
                        rs.getString("nama")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ==========================================
    // 4. KEASISTENAN PANEL VIEW
    // ==========================================
    private DefaultTableModel modelKeasistenan;
    private JComboBox<String> cbMatakuliah;
    private JComboBox<String> cbNilaiMatkul;
    private JTextField txtCV;

    private void createKeasistenanPanel() {
        keasistenanPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        keasistenanPanel.setBackground(new Color(15, 23, 42));
        keasistenanPanel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // Form Section (Left)
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(new Color(24, 34, 54));
        pnlForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)), "Form Pendaftaran Asisten Praktikum", 0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.weightx = 1.0;

        gbc.gridy = 0;
        pnlForm.add(new JLabel("PILIH MATA KULIAH ACUAN:"), gbc);
        cbMatakuliah = new JComboBox<>(new String[]{"Pemrograman Berbasis Objek (PBO)", "Struktur Data", "Jaringan Komputer", "Sistem Operasi"});
        gbc.gridy = 1;
        pnlForm.add(cbMatakuliah, gbc);

        gbc.gridy = 2;
        pnlForm.add(new JLabel("NILAI AKADEMIS MATA KULIAH:"), gbc);
        cbNilaiMatkul = new JComboBox<>(new String[]{"A", "A-", "B+", "B"});
        gbc.gridy = 3;
        pnlForm.add(cbNilaiMatkul, gbc);

        gbc.gridy = 4;
        pnlForm.add(new JLabel("TENTATIVE CV / DOKUMEN PORTODOC LINK:"), gbc);
        txtCV = new JTextField();
        gbc.gridy = 5;
        pnlForm.add(txtCV, gbc);

        JButton btnSubmitAsist = new JButton("Ajukan Sebagai Calon Asisten");
        btnSubmitAsist.setBackground(new Color(139, 92, 246));
        btnSubmitAsist.setForeground(Color.WHITE);
        btnSubmitAsist.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSubmitAsist.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSubmitAsist.addActionListener(e -> submitKeasistenan());
        
        gbc.gridy = 6;
        gbc.insets = new Insets(24, 0, 0, 0);
        pnlForm.add(btnSubmitAsist, gbc);

        keasistenanPanel.add(pnlForm);

        // Table Section (Right)
        JPanel pnlTable = new JPanel(new BorderLayout());
        pnlTable.setBackground(new Color(15, 23, 42));
        pnlTable.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(30, 41, 59)), "Daftar Pendaftar & Status Asisten", 0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE));

        modelKeasistenan = new DefaultTableModel(new String[]{"Tiket", "Mata Kuliah", "Nilai", "Status Seleksi", "Nama Pendaftar"}, 0);
        JTable tblKeasistenan = new JTable(modelKeasistenan);
        tblKeasistenan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pnlTable.add(new JScrollPane(tblKeasistenan), BorderLayout.CENTER);

        if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN") || currentUser.getPeran().equals("KEPALA_LAB")) {
            JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            pnlActions.setBackground(new Color(15, 23, 42));

            JButton btnApprove = new JButton("Loloskan");
            btnApprove.setBackground(new Color(16, 185, 129));
            btnApprove.setForeground(Color.WHITE);
            btnApprove.addActionListener(e -> updateAsistenStatus(tblKeasistenan, "LOLOS"));

            JButton btnReject = new JButton("Gugurkan");
            btnReject.setBackground(new Color(239, 68, 68));
            btnReject.setForeground(Color.WHITE);
            btnReject.addActionListener(e -> updateAsistenStatus(tblKeasistenan, "TIDAK_LOLOS"));

            pnlActions.add(btnApprove);
            pnlActions.add(btnReject);
            pnlTable.add(pnlActions, BorderLayout.SOUTH);
        }

        keasistenanPanel.add(pnlTable);
    }

    private void submitKeasistenan() {
        String matkul = cbMatakuliah.getSelectedItem().toString();
        String nilai = cbNilaiMatkul.getSelectedItem().toString();
        String link = txtCV.getText().trim();

        if (link.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Link portofolio CV wajib diisi!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseHelper.getConnection()) {
            String ticketNum = "TKT-AS-" + System.currentTimeMillis() % 10000;
            String timeNow = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
            String deadline = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(System.currentTimeMillis() + 604800000)); // 7 Days SLA
            
            String insertSql = "INSERT INTO layanan_lab (nomor_tiket, layanan_type, status, prioritas, waktu_pengajuan, deadline_sla, user_id, nama_mata_kuliah, status_seleksi, deskripsi_software) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, ticketNum);
                pstmt.setString(2, "ASISTEN_DAFTAR");
                pstmt.setString(3, "PENDING");
                pstmt.setString(4, "LOW");
                pstmt.setString(5, timeNow);
                pstmt.setString(6, deadline);
                pstmt.setInt(7, currentUser.getId());
                pstmt.setString(8, matkul);
                pstmt.setString(9, "PENDING");
                pstmt.setString(10, "Nilai: " + nilai + " | CV: " + link); // Saved details in deskripsi_software
                
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Pendaftaran Asisten Praktikum berhasil!\nNomor Tiket: " + ticketNum, "Sukses", JOptionPane.INFORMATION_MESSAGE);
                txtCV.setText("");
                refreshKeasistenanData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void refreshKeasistenanData() {
        modelKeasistenan.setRowCount(0);
        String sql = "SELECT l.nomor_tiket, l.nama_mata_kuliah, l.status_seleksi, l.deskripsi_software, u.nama FROM layanan_lab l JOIN users u ON l.user_id = u.id WHERE l.layanan_type = 'ASISTEN_DAFTAR' AND l.user_id = ?;";
        if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN") || currentUser.getPeran().equals("KEPALA_LAB")) {
            sql = "SELECT l.nomor_tiket, l.nama_mata_kuliah, l.status_seleksi, l.deskripsi_software, u.nama FROM layanan_lab l JOIN users u ON l.user_id = u.id WHERE l.layanan_type = 'ASISTEN_DAFTAR';";
        }
        
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (!currentUser.getPeran().equals("LABORAN") && !currentUser.getPeran().equals("ADMIN") && !currentUser.getPeran().equals("KEPALA_LAB")) {
                pstmt.setInt(1, currentUser.getId());
            }
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String detail = rs.getString("deskripsi_software");
                String nilai = detail.contains("Nilai:") ? detail.substring(detail.indexOf("Nilai:") + 7, detail.indexOf(" |")) : "N/A";
                modelKeasistenan.addRow(new Object[]{
                        rs.getString("nomor_tiket"),
                        rs.getString("nama_mata_kuliah"),
                        nilai,
                        rs.getString("status_seleksi"),
                        rs.getString("nama")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateAsistenStatus(JTable table, String newStatus) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ticketNum = table.getValueAt(selectedRow, 0).toString();
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "UPDATE layanan_lab SET status_seleksi = ?, status = 'SELESAI' WHERE nomor_tiket = ?;";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, newStatus);
                pstmt.setString(2, ticketNum);
                pstmt.executeUpdate();
                
                JOptionPane.showMessageDialog(this, "Status seleksi berhasil diubah menjadi: " + newStatus, "Sukses", JOptionPane.INFORMATION_MESSAGE);
                refreshKeasistenanData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }


    // ==========================================
    // 5. PENGADUAN PANEL VIEW (FACILITY PROBLEMS)
    // ==========================================
    private DefaultTableModel modelPengaduan;
    private JComboBox<String> cbLokasiLab;
    private JTextArea txtKerusakan;
    private JComboBox<String> cbUrgensi;

    private void createPengaduanPanel() {
        pengaduanPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        pengaduanPanel.setBackground(new Color(15, 23, 42));
        pengaduanPanel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        // Form Section (Left)
        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(new Color(24, 34, 54));
        pnlForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)), "Form Pengaduan Kerusakan Fasilitas Lab", 0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE),
                BorderFactory.createEmptyBorder(16, 20, 16, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.weightx = 1.0;

        gbc.gridy = 0;
        pnlForm.add(new JLabel("LOKASI LABORATORIUM:"), gbc);
        cbLokasiLab = new JComboBox<>(new String[]{"Lab Komputer Terintegrasi", "Lab Jaringan", "Lab Multimedia", "Lab Robotika"});
        gbc.gridy = 1;
        pnlForm.add(cbLokasiLab, gbc);

        gbc.gridy = 2;
        pnlForm.add(new JLabel("DESKRIPSI KERUSAKAN / MASALAH FASILITAS:"), gbc);
        txtKerusakan = new JTextArea(4, 20);
        txtKerusakan.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtKerusakan.setLineWrap(true);
        txtKerusakan.setWrapStyleWord(true);
        gbc.gridy = 3;
        pnlForm.add(new JScrollPane(txtKerusakan), gbc);

        gbc.gridy = 4;
        pnlForm.add(new JLabel("TINGKAT URGENSI:"), gbc);
        cbUrgensi = new JComboBox<>(new String[]{"Rendah", "Sedang", "Tinggi (Urgensi)"});
        gbc.gridy = 5;
        pnlForm.add(cbUrgensi, gbc);

        JButton btnSubmitCompl = new JButton("Kirim Laporan Pengaduan");
        btnSubmitCompl.setBackground(new Color(139, 92, 246));
        btnSubmitCompl.setForeground(Color.WHITE);
        btnSubmitCompl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSubmitCompl.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSubmitCompl.addActionListener(e -> submitPengaduan());
        
        gbc.gridy = 6;
        gbc.insets = new Insets(24, 0, 0, 0);
        pnlForm.add(btnSubmitCompl, gbc);

        pengaduanPanel.add(pnlForm);

        // Table Section (Right)
        JPanel pnlTable = new JPanel(new BorderLayout());
        pnlTable.setBackground(new Color(15, 23, 42));
        pnlTable.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(30, 41, 59)), "Daftar Pengaduan Masuk", 0, 0, new Font("Segoe UI", Font.BOLD, 12), Color.WHITE));

        modelPengaduan = new DefaultTableModel(new String[]{"Tiket", "Lokasi Lab", "Urgensi", "Status", "User"}, 0);
        JTable tblPengaduan = new JTable(modelPengaduan);
        tblPengaduan.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        pnlTable.add(new JScrollPane(tblPengaduan), BorderLayout.CENTER);

        if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN")) {
            JPanel pnlActions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            pnlActions.setBackground(new Color(15, 23, 42));

            JButton btnSolve = new JButton("Tandai Selesai");
            btnSolve.setBackground(new Color(16, 185, 129));
            btnSolve.setForeground(Color.WHITE);
            btnSolve.addActionListener(e -> updateLayananStatus(tblPengaduan, "SELESAI"));

            pnlActions.add(btnSolve);
            pnlTable.add(pnlActions, BorderLayout.SOUTH);
        }

        pengaduanPanel.add(pnlTable);
    }

    private void submitPengaduan() {
        String lokasi = cbLokasiLab.getSelectedItem().toString();
        String kerusakan = txtKerusakan.getText().trim();
        String urgensi = cbUrgensi.getSelectedItem().toString();

        if (kerusakan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Deskripsi kerusakan wajib diisi!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseHelper.getConnection()) {
            String ticketNum = "TKT-PE-" + System.currentTimeMillis() % 10000;
            String timeNow = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
            String deadline = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(System.currentTimeMillis() + 86400000)); // 24 Hours SLA
            
            String insertSql = "INSERT INTO layanan_lab (nomor_tiket, layanan_type, status, prioritas, waktu_pengajuan, deadline_sla, user_id, ruangan, deskripsi_kerusakan, tingkat_urgensi) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, ticketNum);
                pstmt.setString(2, "PENGADUAN");
                pstmt.setString(3, "PENDING");
                pstmt.setString(4, urgensi.contains("Tinggi") ? "HIGH" : "MEDIUM");
                pstmt.setString(5, timeNow);
                pstmt.setString(6, deadline);
                pstmt.setInt(7, currentUser.getId());
                pstmt.setString(8, lokasi);
                pstmt.setString(9, kerusakan);
                pstmt.setString(10, urgensi);
                
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Pengaduan berhasil dikirim!\nNomor Tiket: " + ticketNum, "Sukses", JOptionPane.INFORMATION_MESSAGE);
                txtKerusakan.setText("");
                refreshPengaduanData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void refreshPengaduanData() {
        modelPengaduan.setRowCount(0);
        String sql = "SELECT l.nomor_tiket, l.ruangan, l.tingkat_urgensi, l.status, u.nama FROM layanan_lab l JOIN users u ON l.user_id = u.id WHERE l.layanan_type = 'PENGADUAN' AND l.user_id = ?;";
        if (currentUser.getPeran().equals("LABORAN") || currentUser.getPeran().equals("ADMIN") || currentUser.getPeran().equals("KEPALA_LAB")) {
            sql = "SELECT l.nomor_tiket, l.ruangan, l.tingkat_urgensi, l.status, u.nama FROM layanan_lab l JOIN users u ON l.user_id = u.id WHERE l.layanan_type = 'PENGADUAN';";
        }
        
        try (Connection conn = DatabaseHelper.getConnection(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            if (!currentUser.getPeran().equals("LABORAN") && !currentUser.getPeran().equals("ADMIN") && !currentUser.getPeran().equals("KEPALA_LAB")) {
                pstmt.setInt(1, currentUser.getId());
            }
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                modelPengaduan.addRow(new Object[]{
                        rs.getString("nomor_tiket"),
                        rs.getString("ruangan"),
                        rs.getString("tingkat_urgensi"),
                        rs.getString("status"),
                        rs.getString("nama")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // ==========================================
    // 6. SURVEI PANEL VIEW (FEEDBACK / SATISFACTION)
    // ==========================================
    private JComboBox<String> cbTipeSurvei;
    private JSlider sldKepuasan;
    private JTextArea txtSaranSurvei;

    private void createSurveiPanel() {
        surveiPanel = new JPanel(new GridBagLayout());
        surveiPanel.setBackground(new Color(15, 23, 42));
        surveiPanel.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        JPanel pnlForm = new JPanel(new GridBagLayout());
        pnlForm.setBackground(new Color(24, 34, 54));
        pnlForm.setPreferredSize(new Dimension(550, 480));
        pnlForm.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(51, 65, 85)), "Kuesioner Kepuasan Layanan Laboratorium", 0, 0, new Font("Segoe UI", Font.BOLD, 13), Color.WHITE),
                BorderFactory.createEmptyBorder(20, 24, 20, 24)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 0, 10, 0);
        gbc.weightx = 1.0;

        // Tipe Survei
        gbc.gridy = 0;
        pnlForm.add(new JLabel("TIPE SURVEI KEPATUHAN:"), gbc);
        cbTipeSurvei = new JComboBox<>(new String[]{"Survei Pelaksanaan Asisten Praktikum", "Survei Layanan Fasilitas Lab"});
        gbc.gridy = 1;
        pnlForm.add(cbTipeSurvei, gbc);

        // Nilai Kepuasan (Slider)
        gbc.gridy = 2;
        pnlForm.add(new JLabel("TINGKAT KEPUASAN LAYANAN (1 - Sangat Buruk, 5 - Sangat Baik):"), gbc);
        sldKepuasan = new JSlider(1, 5, 4);
        sldKepuasan.setBackground(new Color(24, 34, 54));
        sldKepuasan.setMajorTickSpacing(1);
        sldKepuasan.setPaintTicks(true);
        sldKepuasan.setPaintLabels(true);
        gbc.gridy = 3;
        pnlForm.add(sldKepuasan, gbc);

        // Saran
        gbc.gridy = 4;
        pnlForm.add(new JLabel("SARAN, MASUKAN & EVALUASI TAMBAHAN:"), gbc);
        txtSaranSurvei = new JTextArea(4, 20);
        txtSaranSurvei.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        txtSaranSurvei.setLineWrap(true);
        txtSaranSurvei.setWrapStyleWord(true);
        gbc.gridy = 5;
        pnlForm.add(new JScrollPane(txtSaranSurvei), gbc);

        // Button
        JButton btnSubmitSurv = new JButton("Kirim Survei & Penilaian");
        btnSubmitSurv.setBackground(new Color(139, 92, 246));
        btnSubmitSurv.setForeground(Color.WHITE);
        btnSubmitSurv.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSubmitSurv.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSubmitSurv.addActionListener(e -> submitSurvei());
        
        gbc.gridy = 6;
        gbc.insets = new Insets(20, 0, 0, 0);
        pnlForm.add(btnSubmitSurv, gbc);

        surveiPanel.add(pnlForm);
    }

    private void submitSurvei() {
        String tipe = cbTipeSurvei.getSelectedItem().toString();
        int kepuasan = sldKepuasan.getValue();
        String saran = txtSaranSurvei.getText().trim();

        if (saran.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Evaluasi / Masukan wajib diisi!", "Validasi Gagal", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = DatabaseHelper.getConnection()) {
            String ticketNum = "TKT-SV-" + System.currentTimeMillis() % 10000;
            String timeNow = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
            
            String insertSql = "INSERT INTO layanan_lab (nomor_tiket, layanan_type, status, prioritas, waktu_pengajuan, deadline_sla, user_id, jenis_survei, nilai_layanan, saran) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?);";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                pstmt.setString(1, ticketNum);
                pstmt.setString(2, "SURVEI");
                pstmt.setString(3, "SELESAI");
                pstmt.setString(4, "LOW");
                pstmt.setString(5, timeNow);
                pstmt.setString(6, timeNow); // SLA completed immediately
                pstmt.setInt(7, currentUser.getId());
                pstmt.setString(8, tipe);
                pstmt.setInt(9, kepuasan);
                pstmt.setString(10, saran);
                
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Terima kasih! Survei kepuasan Anda telah berhasil dikirim.", "Survei Terkirim", JOptionPane.INFORMATION_MESSAGE);
                txtSaranSurvei.setText("");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }


    // ========================================================
    // HELPER ACTIONS: UPDATE SERVICE STATUS (Approve / Reject)
    // ========================================================
    private void updateLayananStatus(JTable table, String newStatus) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String ticketNum = table.getValueAt(selectedRow, 0).toString();
        try (Connection conn = DatabaseHelper.getConnection()) {
            String sql = "UPDATE layanan_lab SET status = ? WHERE nomor_tiket = ?;";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setString(1, newStatus);
                pstmt.setString(2, ticketNum);
                pstmt.executeUpdate();
                
                JOptionPane.showMessageDialog(this, "Tiket " + ticketNum + " berhasil di-update menjadi: " + newStatus, "Sukses", JOptionPane.INFORMATION_MESSAGE);
                
                // Refresh active tables
                refreshReservasiData();
                refreshPermintaanData();
                refreshPengaduanData();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error database: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}
