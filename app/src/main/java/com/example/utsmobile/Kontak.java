package com.example.utsmobile;

public class Kontak {
    private final String nama;
    private final String nomorTelepon;
    private final int fotoProfilResId; // ID resource gambar (misal: R.drawable.nama_gambar)

    public Kontak(String nama, String nomorTelepon, int fotoProfilResId) {
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
        this.fotoProfilResId = fotoProfilResId;
    }

    public String getNama() {
        return nama;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public int getFotoProfilResId() {
        return fotoProfilResId;
    }
}
