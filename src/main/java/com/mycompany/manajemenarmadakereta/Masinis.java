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


public class Masinis implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nip;
    private String nama;
    private String email;

    public Masinis(String nip, String nama) {
        this(nip, nama, "-");
    }

    public Masinis(String nip, String nama, String email) {
        this.nip = nip;
        this.nama = nama;
        this.email = email;
    }

    public String getNip() {
        return nip;
    }

    public String getNama() {
        return nama;
    }

    public String getEmail() {
        return (email == null || email.isBlank()) ? "-" : email;
    }
}