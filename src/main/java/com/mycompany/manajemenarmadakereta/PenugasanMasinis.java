/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenarmadakereta;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

/**
 *
 * @author masdika
 */


public class PenugasanMasinis {
    public static void prosesTugas(Masinis masinis, Kereta kereta) {
        prosesTugasGUI(masinis, kereta, LocalDate.now());
    }

    public static String prosesTugasGUI(Masinis masinis, Kereta kereta, LocalDate tanggalTugas) {
        StringBuilder struk = new StringBuilder();
        struk.append("Masinis : ").append(masinis.getNama()).append(" (NIP: ").append(masinis.getNip()).append(")\n");
        struk.append("Armada  : ").append(kereta.getKodeKereta()).append(" - ").append(kereta.getNamaKereta()).append("\n");
        struk.append("Tanggal : ").append(tanggalTugas).append("\n");
        struk.append("Status  : Penugasan berhasil dicatat di sistem pusat.");

        System.out.println("\n==================================================");
        System.out.println("          SURAT TUGAS OPERASIONAL MASINIS         ");
        System.out.println("==================================================");
        System.out.println(struk);
        System.out.println("==================================================");

        try (FileWriter pipaTulis = new FileWriter("log_penugasan.txt", true)) {
            String log = "[" + tanggalTugas + "] Masinis: " + masinis.getNama()
                       + " (" + masinis.getNip() + ") | Armada: " + kereta.getKodeKereta() + "\n";
            pipaTulis.write(log);
        } catch (IOException e) {
            struk.append("\n[Peringatan Log] Gagal menulis log_penugasan.txt: ").append(e.getMessage());
        }

        return struk.toString();
    }
}