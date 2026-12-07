# Sistem Manajemen Armada Kereta

Aplikasi desktop berbasis **Java**, **Apache Maven**, dan **JavaFX (Java Programmatic + FXML & Controller)** untuk mengelola data armada kereta (`KeretaListrik`, `KeretaDiesel`, `KeretaCepat`), registrasi masinis (`Masinis`), penugasan masinis ke armada (`PenugasanMasinis`), serta pencatatan log dan serialisasi data pada depo (`DepoKereta`).

## Fitur Utama

- **Arsitektur Hybrid JavaFX & FXML**:
  - Halaman *Login* petugas berbasis JavaFX programmatic (`ManajemenArmadaKereta.java`) dengan pintasan keyboard (`Enter` untuk masuk, `ESC` untuk mereset form) serta penanganan `WindowEvent` saat menutup aplikasi.
  - Halaman *Dashboard Utama* deklaratif (`DashboardView.fxml`) yang dikendalikan oleh `DashboardController.java` melalui `FXMLLoader`.
- **Variasi Form Input & Kategori Dinamis**:
  - Menggunakan `RadioButton` + `ToggleGroup`, `TextField`, `ComboBox`, `DatePicker`, `TextArea`, `CheckBox`, dan `ListView`.
  - Pilihan kategori pada `ComboBox` menyesuaikan jenis armada (`Listrik`, `Diesel`, dan `Cepat` dengan kategori `Antarkota`).
- **Event Handling & Parameter Event**:
  - Penanganan `ActionEvent` (termasuk `event.getSource()` untuk membedakan aksi tombol), `KeyEvent` (`KeyCode.ENTER` pada form dan *live search* pada pencarian), serta `MouseEvent` (`getClickCount()` untuk klik ganda detail dan `MouseButton.SECONDARY` untuk klik kanan beserta koordinat `getX()`, `getY()`).
- **Validasi Input & Error Handling Berlapis**:
  - Validasi *presence*, panjang karakter, pilihan wajib (`ComboBox`/`DatePicker`), format *Regex* (email & NIP), aturan keunikan NIP, serta persetujuan `CheckBox` dengan indikator visual pesan error.
  - Penanganan *exception* (`NumberFormatException`, `NullPointerException`, `IllegalArgumentException`, `IOException`, dan *custom exception* `KeretaTidakDitemukanException`) menggunakan blok `try-catch` agar aplikasi tetap stabil.
- **Alert & Dialog (`DialogHelper.java`)**:
  - Menyediakan utilitas *reusable* untuk `Alert` (`INFORMATION`, `WARNING`, `ERROR`, `CONFIRMATION` dengan `Optional<ButtonType>`), `TextInputDialog` (`Optional<String>`), dan `ChoiceDialog` (`Optional<T>`).
- **Penyimpanan & Log File I/O**:
  - Serialisasi data objek ke berkas `.dat` dan pencatatan riwayat transaksi/penugasan ke berkas log teks.

## Struktur Direktori Proyek

```text
.
├── pom.xml
└── src
    └── main
        ├── java
        │   └── com
        │       └── mycompany
        │           └── manajemenarmadakereta
        │               ├── Launcher.java
        │               ├── ManajemenArmadaKereta.java
        │               ├── DashboardController.java
        │               ├── DialogHelper.java
        │               ├── DepoKereta.java
        │               ├── Kereta.java
        │               ├── KeretaListrik.java
        │               ├── KeretaDiesel.java
        │               ├── KeretaCepat.java
        │               ├── Masinis.java
        │               ├── PenugasanMasinis.java
        │               └── KeretaTidakDitemukanException.java
        └── resources
            └── com
                └── mycompany
                    └── manajemenarmadakereta
                        └── DashboardView.fxml
