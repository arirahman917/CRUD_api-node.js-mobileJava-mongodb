package com.example.api_mahasiswa.model;

public class Mahasiswa {
    private String _id;
    private String nim;
    private String nama;
    private String jk;
    private int usia;

    public Mahasiswa() {}

    public Mahasiswa(String nim, String nama, String jk, int usia) {
        this.nim = nim;
        this.nama = nama;
        this.jk = jk;
        this.usia = usia;
    }

    public String getId() { return _id; }
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public String getJk() { return jk; }
    public int getUsia() { return usia; }
}