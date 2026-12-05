/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenarmadakereta;

import java.io.Serializable;

/**
 *
 * @author masdika
 */


public abstract class Kereta implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String kodeKereta;
    protected String namaKereta;
    protected int tahunOperasi;

    public static int totalKeretaBerhasilDibuat = 0;

    public Kereta(String kodeKereta, String namaKereta, int tahunOperasi) throws Exception {
        if (tahunOperasi < 1800 || tahunOperasi > 2026) {
            throw new Exception("Tahun operasi kereta tidak valid (harus di atas tahun 1800).");
        }
        this.kodeKereta = kodeKereta;
        this.namaKereta = namaKereta;
        this.tahunOperasi = tahunOperasi;
        totalKeretaBerhasilDibuat++;
    }

    public String getKodeKereta() {
        return this.kodeKereta;
    }

    public int getTahunOperasi() {
        return this.tahunOperasi;
    }

    public void tampilkanInfo() {
        System.out.printf("Kode: %-10s | Nama: %-15s | Tahun: %d",
                          this.kodeKereta, this.namaKereta, this.tahunOperasi);
    }

    public void caraOperasional() {
        System.out.println("Armada kereta beroperasi sesuai jalur rel utama.");
    }

    public abstract void hitungBiayaPerawatan();
    
    public String getInfoTeks() {
        return String.format("Kode: %-10s | Nama: %-15s | Tahun: %d",
                             this.kodeKereta, this.namaKereta, this.tahunOperasi);
    }
}