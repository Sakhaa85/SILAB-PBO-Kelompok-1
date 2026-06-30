package com.upnvj.silab.model;

public class Jadwal {
    private int id;
    private String ruangan;
    private String namaKegiatan;
    private String hari;
    private String waktuMulai;
    private String waktuSelesai;

    public Jadwal() {}

    public Jadwal(int id, String ruangan, String namaKegiatan, String hari, String waktuMulai, String waktuSelesai) {
        this.id = id;
        this.ruangan = ruangan;
        this.namaKegiatan = namaKegiatan;
        this.hari = hari;
        this.waktuMulai = waktuMulai;
        this.waktuSelesai = waktuSelesai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRuangan() {
        return ruangan;
    }

    public void setRuangan(String ruangan) {
        this.ruangan = ruangan;
    }

    public String getNamaKegiatan() {
        return namaKegiatan;
    }

    public void setNamaKegiatan(String namaKegiatan) {
        this.namaKegiatan = namaKegiatan;
    }

    public String getHari() {
        return hari;
    }

    public void setHari(String hari) {
        this.hari = hari;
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
}
