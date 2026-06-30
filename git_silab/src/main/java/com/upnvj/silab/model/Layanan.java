package com.upnvj.silab.model;

public class Layanan {
    private int id;
    private String nomorTiket;
    private String layananType; // RESERVASI_RUANG, RESERVASI_3D, RESERVASI_SARANA, PERMINTAAN_SOFTWARE, ASISTEN_DAFTAR, PENGADUAN, SURVEI
    private String status; // PENDING, DISETUJUI, DITOLAK, SELESAI
    private String prioritas; // LOW, MEDIUM, HIGH
    private String waktuPengajuan;
    private String deadlineSla;
    private int userId;
    private String userName; // Helper field

    // Reservasi Ruang & 3D Printer & Sarana
    private String ruangan;
    private String waktuMulai;
    private String waktuSelesai;

    // Permintaan Software
    private String namaSoftware;
    private String deskripsiSoftware;

    // Keasistenan
    private String namaMataKuliah;
    private String statusSeleksi; // PENDING, LOLOS, TIDAK_LOLOS

    // Pengaduan
    private String deskripsiKerusakan;
    private String tingkatUrgensi;

    // Survei
    private String jenisSurvei; // LAYANAN, ASISTEN
    private int nilaiLayanan; // 1 to 5
    private String saran;

    public Layanan() {}

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomorTiket() {
        return nomorTiket;
    }

    public void setNomorTiket(String nomorTiket) {
        this.nomorTiket = nomorTiket;
    }

    public String getLayananType() {
        return layananType;
    }

    public void setLayananType(String layananType) {
        this.layananType = layananType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPrioritas() {
        return prioritas;
    }

    public void setPrioritas(String prioritas) {
        this.prioritas = prioritas;
    }

    public String getWaktuPengajuan() {
        return waktuPengajuan;
    }

    public void setWaktuPengajuan(String waktuPengajuan) {
        this.waktuPengajuan = waktuPengajuan;
    }

    public String getDeadlineSla() {
        return deadlineSla;
    }

    public void setDeadlineSla(String deadlineSla) {
        this.deadlineSla = deadlineSla;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getRuangan() {
        return ruangan;
    }

    public void setRuangan(String ruangan) {
        this.ruangan = ruangan;
    }

    public String getWaktuMulai() {
        return waktuMulai;
    }

    public void setWaktuMulai(String waktuMulai) {
        this.waktuMulai = waktuMulai;
    }

    public String getWaktuSelesai() {
        return waktuSelesai;
    }

    public void setWaktuSelesai(String waktuSelesai) {
        this.waktuSelesai = waktuSelesai;
    }

    public String getNamaSoftware() {
        return namaSoftware;
    }

    public void setNamaSoftware(String namaSoftware) {
        this.namaSoftware = namaSoftware;
    }

    public String getDeskripsiSoftware() {
        return deskripsiSoftware;
    }

    public void setDeskripsiSoftware(String deskripsiSoftware) {
        this.deskripsiSoftware = deskripsiSoftware;
    }

    public String getNamaMataKuliah() {
        return namaMataKuliah;
    }

    public void setNamaMataKuliah(String namaMataKuliah) {
        this.namaMataKuliah = namaMataKuliah;
    }

    public String getStatusSeleksi() {
        return statusSeleksi;
    }

    public void setStatusSeleksi(String statusSeleksi) {
        this.statusSeleksi = statusSeleksi;
    }

    public String getDeskripsiKerusakan() {
        return deskripsiKerusakan;
    }

    public void setDeskripsiKerusakan(String deskripsiKerusakan) {
        this.deskripsiKerusakan = deskripsiKerusakan;
    }

    public String getTingkatUrgensi() {
        return tingkatUrgensi;
    }

    public void setTingkatUrgensi(String tingkatUrgensi) {
        this.tingkatUrgensi = tingkatUrgensi;
    }

    public String getJenisSurvei() {
        return jenisSurvei;
    }

    public void setJenisSurvei(String jenisSurvei) {
        this.jenisSurvei = jenisSurvei;
    }

    public int getNilaiLayanan() {
        return nilaiLayanan;
    }

    public void setNilaiLayanan(int nilaiLayanan) {
        this.nilaiLayanan = nilaiLayanan;
    }

    public String getSaran() {
        return saran;
    }

    public void setSaran(String saran) {
        this.saran = saran;
    }
}
