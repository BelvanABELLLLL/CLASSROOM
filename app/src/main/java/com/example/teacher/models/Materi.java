package com.example.teacher.models;

import java.net.URL;

public class Materi {
    private int id;
    private String judul;
    private String deskripsi;
    private String konten;
    private int guruId;
    private String tanggalDibuat;
    private String tipe; // video, pdf, link
    private int isNew; // 1 = baru, 0 = sudah dilihat

    // Constructors
    public Materi() {}

    public Materi(String judul, String deskripsi, String konten, String tipe, int guruId) {
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.konten = konten;
        this.tipe = tipe;
        this.guruId = guruId;
        this.isNew = 1;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getKonten() {
        return konten;
    }

    public void setKonten(String konten) {
        this.konten = konten;
    }

    public int getGuruId() {
        return guruId;
    }

    public void setGuruId(int guruId) {
        this.guruId = guruId;
    }

    public String getTanggalDibuat() {
        return tanggalDibuat;
    }

    public void setTanggalDibuat(String tanggalDibuat) {
        this.tanggalDibuat = tanggalDibuat;
    }

    public String getTipe() {
        return tipe;
    }

    public void setTipe(String tipe) {
        this.tipe = tipe;
    }

    public int getIsNew() {
        return isNew;
    }

    public void setIsNew(int isNew) {
        this.isNew = isNew;
    }

    // Helper methods
    public boolean isNew() {
        return isNew == 1;
    }

    public String getTipeDisplay() {
        if (tipe == null) return "Materi";

        switch (tipe) {
            case "video":
                return "Video Pembelajaran";
            case "pdf":
                return "PDF Materi";
            case "link":
                return "Link Referensi";
            default:
                return "Materi";
        }
    }

    // TAMBAHKAN METHOD INI UNTUK FORMAT LINK YANG LEBIH BAIK
    public String getDisplayKonten() {
        if (konten == null || konten.trim().isEmpty()) {
            return "";
        }

        if ("link".equals(tipe)) {
            try {
                URL url = new URL(konten);
                String host = url.getHost();
                // Hilangkan "www." jika ada
                if (host.startsWith("www.")) {
                    host = host.substring(4);
                }
                // Ambil hanya domain utama
                return "🔗 " + host;
            } catch (Exception e) {
                // Jika bukan URL valid, tampilkan teks pendek
                return "🔗 " + getShortLink(konten, 30);
            }
        } else if ("video".equals(tipe)) {
            return "▶️ " + getShortLink(konten, 30);
        } else if ("pdf".equals(tipe)) {
            return "📄 " + getShortLink(konten, 30);
        }
        return getShortLink(konten, 40);
    }

    private String getShortLink(String text, int maxLength) {
        if (text == null || text.isEmpty()) return "";
        if (text.length() <= maxLength) return text;
        return text.substring(0, maxLength) + "...";
    }
}