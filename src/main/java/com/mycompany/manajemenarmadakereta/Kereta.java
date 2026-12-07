/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenarmadakereta;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author masdika
 */


public abstract class Kereta implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String kodeKereta;
    protected String namaKereta;
    protected int tahunOperasi;

    protected String kategori = "Komuter / KRL";
    protected LocalDate tanggalOperasi;
    protected String catatan = "-";
    protected boolean tersedia = true;

    public static int totalKeretaBerhasilDibuat = 0;

    public Kereta(String kodeKereta, String namaKereta, int tahunOperasi) throws Exception {
        if (tahunOperasi < 1800 || tahunOperasi > 2026) {
            throw new IllegalArgumentException("Tahun operasi kereta harus di antara 1800 dan 2026!");
        }
        this.kodeKereta = kodeKereta;
        this.namaKereta = namaKereta;
        this.tahunOperasi = tahunOperasi;
        totalKeretaBerhasilDibuat++;
    }

    public String getKodeKereta() {
        return this.kodeKereta;
    }

    public String getNamaKereta() {
        return this.namaKereta;
    }

    public int getTahunOperasi() {
        return this.tahunOperasi;
    }

    public String getKategori() {
        return (kategori == null) ? "Komuter / KRL" : kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public LocalDate getTanggalOperasi() {
        return tanggalOperasi;
    }

    public void setTanggalOperasi(LocalDate tanggalOperasi) {
        this.tanggalOperasi = tanggalOperasi;
    }

    public String getCatatan() {
        return (catatan == null || catatan.isBlank()) ? "-" : catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    public void tampilkanInfo() {
        System.out.printf("Kode: %-10s | Nama: %-15s | Tahun: %d",
                          this.kodeKereta, this.namaKereta, this.tahunOperasi);
    }

    public String getInfoTeks() {
        return String.format("Kode: %-10s | Nama: %-15s | Tahun: %d",
                             this.kodeKereta, this.namaKereta, this.tahunOperasi);
    }

    public String getDetailLengkap() {
        String tgl = (tanggalOperasi != null) ? tanggalOperasi.toString() : "-";
        String status = tersedia ? "Siap Operasi" : "Dalam Perawatan / Cadangan";
        return getInfoTeks()
                + "\nKategori        : " + getKategori()
                + "\nTanggal Operasi : " + tgl
                + "\nStatus          : " + status
                + "\nCatatan         : " + getCatatan();
    }

    public void caraOperasional() {
        System.out.println("Armada kereta beroperasi sesuai jalur rel utama.");
    }

    public abstract void hitungBiayaPerawatan();
}