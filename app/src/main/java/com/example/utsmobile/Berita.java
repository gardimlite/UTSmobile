package com.example.utsmobile;

public class Berita {
    private final String judul;
    private final String deskripsi;
    private final int gambarResId;

    public Berita(String judul, String deskripsi, int gambarResId) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.gambarResId = gambarResId;
    }

    public String getJudul() {
        return judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public int getGambarResId() {
        return gambarResId;
    }
}
