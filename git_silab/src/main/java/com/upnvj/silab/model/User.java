package com.upnvj.silab.model;

public class User {
    private int id;
    private String nama;
    private String nimNip;
    private String email;
    private String password;
    private String peran;

    public User() {}

    public User(int id, String nama, String nimNip, String email, String password, String peran) {
        this.id = id;
        this.nama = nama;
        this.nimNip = nimNip;
        this.email = email;
        this.password = password;
        this.peran = peran;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNimNip() {
        return nimNip;
    }

    public void setNimNip(String nimNip) {
        this.nimNip = nimNip;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPeran() {
        return peran;
    }

    public void setPeran(String peran) {
        this.peran = peran;
    }
}
