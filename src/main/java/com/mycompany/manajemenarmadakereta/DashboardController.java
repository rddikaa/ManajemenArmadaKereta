/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.manajemenarmadakereta;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

/**
 *
 * @author masdika
 */
public class DashboardController {

    private DepoKereta depoUtama;
    private Runnable onLogoutCallback;
    private final List<Integer> indeksTampil = new ArrayList<>();

    @FXML private Label lblJudulDepo;
    @FXML private Label lblPetugasAktif;
    @FXML private Label lblStatusBar;
    @FXML private Label lblStatistik;

    @FXML private ToggleGroup tgJenisArmada;
    @FXML private RadioButton rbListrik;
    @FXML private RadioButton rbDiesel;
    @FXML private RadioButton rbCepat;

    @FXML private TextField tfKode;
    @FXML private Label lblErrorKode;
    @FXML private TextField tfNama;
    @FXML private Label lblErrorNama;
    @FXML private ComboBox<String> cbKategori;
    @FXML private Label lblErrorKategori;
    @FXML private TextField tfTahun;
    @FXML private Label lblErrorTahun;
    @FXML private DatePicker dpTanggalOperasi;
    @FXML private Label lblErrorTanggal;
    @FXML private Label lblKhusus;
    @FXML private TextField tfKhusus;
    @FXML private Label lblErrorKhusus;
    @FXML private TextArea taCatatan;
    @FXML private CheckBox chkTersedia;

    @FXML private TextField tfCariArmada;
    @FXML private ListView<String> lvArmada;

    @FXML private TextField tfNip;
    @FXML private Label lblErrorNip;
    @FXML private TextField tfNamaMasinis;
    @FXML private Label lblErrorNamaMasinis;
    @FXML private TextField tfEmail;
    @FXML private Label lblErrorEmail;
    @FXML private CheckBox chkSetujuTugas;
    @FXML private Label lblErrorSetuju;
    @FXML private ListView<String> lvMasinis;

    @FXML private TextField tfNipTugas;
    @FXML private ComboBox<String> cbPilihArmada;
    @FXML private DatePicker dpTanggalTugas;
    @FXML private TextArea taLogPenugasan;

    
    @FXML
    public void initialize() {
        aturKategoriBerdasarkanJenis();
        dpTanggalOperasi.setValue(LocalDate.now());
        dpTanggalTugas.setValue(LocalDate.now());
    }

    public void initData(DepoKereta depo, String namaPetugas, Runnable onLogout) {
        this.depoUtama = depo;
        this.onLogoutCallback = onLogout;
        lblJudulDepo.setText(depoUtama.getNamaDepo().toUpperCase());
        lblPetugasAktif.setText("Petugas: " + namaPetugas);
        refreshSemuaTampilan();
    }

    @FXML
    private void handlePilihJenis(ActionEvent event) {
        aturKategoriBerdasarkanJenis();
        lblErrorKhusus.setText("");
        tfKhusus.setStyle("");
    }

    private void aturKategoriBerdasarkanJenis() {
        cbKategori.getItems().clear();
        if (rbListrik.isSelected()) {
            lblKhusus.setText("Jumlah Rangkaian:");
            tfKhusus.setPromptText("Contoh: 8");
            cbKategori.getItems().addAll("Komuter / KRL", "Lokal Listrik", "Bandara");
            cbKategori.setValue("Komuter / KRL");
        } else if (rbDiesel.isSelected()) {
            lblKhusus.setText("Kapasitas BBM (Liter):");
            tfKhusus.setPromptText("Contoh: 2500");
            cbKategori.getItems().addAll("Antarkota Penumpang", "Lokal / KRD", "Angkutan Barang");
            cbKategori.setValue("Antarkota Penumpang");
        } else {
            lblKhusus.setText("Kecepatan Maks (km/jam):");
            tfKhusus.setPromptText("Contoh: 350");
            cbKategori.getItems().addAll("Antarkota");
            cbKategori.setValue("Antarkota");
        }
    }

    @FXML
    private void handleAksiArmada(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnTambahArmada".equals(sumber.getId())) {
            prosesTambahArmada();
        } else if ("btnResetArmada".equals(sumber.getId())) {
            resetFormArmada();
            lblStatusBar.setText("Form armada dibersihkan.");
        }
    }

    @FXML
    private void handleKeyFormArmada(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            prosesTambahArmada();
        }
    }

    private void prosesTambahArmada() {
        bersihkanErrorArmada();
        boolean isValid = true;

        String kode = tfKode.getText().trim();
        String nama = tfNama.getText().trim();
        String kategori = cbKategori.getValue();
        String teksTahun = tfTahun.getText().trim();
        LocalDate tglOperasi = dpTanggalOperasi.getValue();
        String teksKhusus = tfKhusus.getText().trim();

        if (kode.isEmpty()) {
            setErrorField(tfKode, lblErrorKode, "Kode kereta wajib diisi.");
            isValid = false;
        } else if (kode.length() < 3) {
            setErrorField(tfKode, lblErrorKode, "Kode kereta minimal 3 karakter.");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNama, lblErrorNama, "Nama kereta wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNama, lblErrorNama, "Nama kereta minimal 3 karakter.");
            isValid = false;
        }

        if (kategori == null) {
            cbKategori.setStyle("-fx-border-color: #dc2626;");
            lblErrorKategori.setText("Pilih salah satu kategori.");
            isValid = false;
        }

        if (tglOperasi == null) {
            dpTanggalOperasi.setStyle("-fx-border-color: #dc2626;");
            lblErrorTanggal.setText("Tanggal operasi wajib dipilih.");
            isValid = false;
        }

        if (teksTahun.isEmpty()) {
            setErrorField(tfTahun, lblErrorTahun, "Tahun operasi wajib diisi.");
            isValid = false;
        }

        if (teksKhusus.isEmpty()) {
            setErrorField(tfKhusus, lblErrorKhusus, "Kolom ini wajib diisi.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Gagal",
                    "Data Armada Belum Lengkap",
                    "Periksa kembali kolom yang ditandai warna merah.");
            return;
        }

        try {
            int tahun = Integer.parseInt(teksTahun);
            Kereta armadaBaru;

            if (rbListrik.isSelected()) {
                int rangkaian = Integer.parseInt(teksKhusus);
                armadaBaru = new KeretaListrik(kode, nama, tahun, rangkaian);
            } else if (rbDiesel.isSelected()) {
                int bbm = Integer.parseInt(teksKhusus);
                armadaBaru = new KeretaDiesel(kode, nama, tahun, bbm);
            } else {
                int kecepatan = Integer.parseInt(teksKhusus);
                armadaBaru = new KeretaCepat(kode, nama, tahun, kecepatan);
            }

            armadaBaru.setKategori(kategori);
            armadaBaru.setTanggalOperasi(tglOperasi);
            armadaBaru.setCatatan(taCatatan.getText().trim());
            armadaBaru.setTersedia(chkTersedia.isSelected());

            depoUtama.tambahArmada(armadaBaru);
            resetFormArmada();
            refreshSemuaTampilan();
            lblStatusBar.setText("Armada \"" + nama + "\" berhasil ditambahkan.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Berhasil",
                    "Armada berhasil ditambahkan ke " + depoUtama.getNamaDepo() + ".");
        } catch (NumberFormatException e) {
            setErrorField(tfTahun, lblErrorTahun, "Pastikan tahun dan nilai numerik berupa angka bulat.");
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Tipe Data",
                    "NumberFormatException Terdeteksi",
                    "Tahun operasi dan atribut numerik harus diisi angka bulat.");
        } catch (IllegalArgumentException e) {
            setErrorField(tfTahun, lblErrorTahun, e.getMessage());
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Aturan Bisnis Dilanggar",
                    "Nilai Di Luar Batas", e.getMessage());
        } catch (Exception e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Kesalahan Sistem",
                    "Gagal Menambahkan Armada", e.getMessage());
        }
    }

    @FXML
    private void handleLiveSearch(KeyEvent event) {
        muatListArmada(tfCariArmada.getText());
        lblStatusBar.setText("Filter aktif: \"" + tfCariArmada.getText() + "\"");
    }

    @FXML
    private void handleKlikDaftarArmada(MouseEvent event) {
        int idxList = lvArmada.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            return;
        }
        Kereta terpilih = depoUtama.getKeretaInt(indeksTampil.get(idxList));

        if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Detail Armada",
                    terpilih.getNamaKereta(), terpilih.getDetailLengkap());
        } else if (event.getButton() == MouseButton.SECONDARY) {
            lblStatusBar.setText(String.format(
                    "Klik kanan pada '%s' di koordinat (%.0f, %.0f).",
                    terpilih.getKodeKereta(), event.getX(), event.getY()));
        }
    }

    @FXML
    private void handleCariKode(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Cari Armada", "Pencarian Kode Kereta",
                "Masukkan kode kereta lengkap:", "");

        hasil.ifPresent(kodeCari -> {
            if (kodeCari.trim().isEmpty()) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Input Kosong",
                        "Kode pencarian tidak boleh kosong.");
                return;
            }
            try {
                Kereta ditemukan = depoUtama.cariKeretaObjek(kodeCari);
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Armada Ditemukan",
                        ditemukan.getNamaKereta(), ditemukan.getDetailLengkap());
            } catch (KeretaTidakDitemukanException e) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Tidak Ditemukan",
                        "Custom Exception Tertangkap", e.getMessage());
            }
        });
    }

    @FXML
    private void handlePilihPrioritas(ActionEvent event) {
        try {
            int idxList = lvArmada.getSelectionModel().getSelectedIndex();
            if (idxList < 0 || idxList >= indeksTampil.size()) {
                throw new NullPointerException("Pilih terlebih dahulu satu armada pada daftar.");
            }
            Kereta terpilih = depoUtama.getKeretaInt(indeksTampil.get(idxList));
            List<String> opsiPrioritas = List.of("Prioritas Utama", "Reguler", "Cadangan");

            Optional<String> hasil = DialogHelper.tampilkanPilihan(
                    "Atur Kategori Prioritas",
                    "Armada: " + terpilih.getKodeKereta() + " - " + terpilih.getNamaKereta(),
                    "Pilih kategori operasi:",
                    terpilih.getKategori(),
                    opsiPrioritas);

            hasil.ifPresent(prioritasBaru -> {
                terpilih.setKategori(prioritasBaru);
                refreshSemuaTampilan();
                lblStatusBar.setText("Kategori " + terpilih.getKodeKereta() + " diubah menjadi " + prioritasBaru + ".");
                DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Diperbarui",
                        "Kategori armada diperbarui menjadi: " + prioritasBaru);
            });
        } catch (NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Ada Pilihan", e.getMessage());
        }
    }

    @FXML
    private void handleHapusArmada(ActionEvent event) {
        int idxList = lvArmada.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih armada yang ingin dihapus terlebih dahulu.");
            return;
        }

        int idxAsli = indeksTampil.get(idxList);
        Kereta target = depoUtama.getKeretaInt(idxAsli);

        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Penghapusan",
                "Hapus Armada: " + target.getKodeKereta(),
                "Apakah Anda yakin ingin menghapus armada ini?");

        if (setuju) {
            depoUtama.hapusArmada(idxAsli);
            refreshSemuaTampilan();
            lblStatusBar.setText("Armada \"" + target.getKodeKereta() + "\" telah dihapus.");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Terhapus",
                    "Data armada berhasil dihapus.");
        }
    }

    @FXML
    private void handleAksiMasinis(ActionEvent event) {
        Button sumber = (Button) event.getSource();
        if ("btnResetMasinis".equals(sumber.getId())) {
            resetFormMasinis();
            return;
        }

        bersihkanErrorMasinis();
        boolean isValid = true;

        String nip = tfNip.getText().trim();
        String nama = tfNamaMasinis.getText().trim();
        String email = tfEmail.getText().trim();

        if (nip.isEmpty()) {
            setErrorField(tfNip, lblErrorNip, "NIP wajib diisi.");
            isValid = false;
        } else if (!nip.matches("\\d{8,12}")) {
            setErrorField(tfNip, lblErrorNip, "NIP harus terdiri dari 8 hingga 12 digit angka.");
            isValid = false;
        } else if (depoUtama.isNipTerdaftar(nip)) {
            setErrorField(tfNip, lblErrorNip, "NIP " + nip + " sudah terdaftar.");
            isValid = false;
        }

        if (nama.isEmpty()) {
            setErrorField(tfNamaMasinis, lblErrorNamaMasinis, "Nama masinis wajib diisi.");
            isValid = false;
        } else if (nama.length() < 3) {
            setErrorField(tfNamaMasinis, lblErrorNamaMasinis, "Nama minimal 3 karakter.");
            isValid = false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            setErrorField(tfEmail, lblErrorEmail, "Format email tidak valid (cth: masinis@kai.id).");
            isValid = false;
        }

        if (!chkSetujuTugas.isSelected()) {
            lblErrorSetuju.setText("Wajib mencentang persetujuan penugasan.");
            isValid = false;
        }

        if (!isValid) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Validasi Masinis Gagal",
                    "Periksa kembali isian formulir masinis.");
            return;
        }

        depoUtama.tambahMasinis(new Masinis(nip, nama, email));
        resetFormMasinis();
        refreshSemuaTampilan();
        lblStatusBar.setText("Masinis baru terdaftar: " + nama + " (" + nip + ")");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Pendaftaran Sukses",
                "Masinis " + nama + " berhasil didaftarkan.");
    }

    @FXML
    private void handleProsesTugas(ActionEvent event) {
        String nip = tfNipTugas.getText().trim();
        int idxArmada = cbPilihArmada.getSelectionModel().getSelectedIndex();
        LocalDate tglTugas = dpTanggalTugas.getValue();

        if (nip.isEmpty() || idxArmada < 0 || tglTugas == null) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Form Belum Lengkap",
                    "Lengkapi NIP masinis, pilihan armada, dan tanggal tugas.");
            return;
        }

        Masinis petugas = depoUtama.getMasinis(nip);
        if (petugas == null) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Masinis Tidak Ditemukan",
                    "NIP \"" + nip + "\" belum terdaftar.");
            return;
        }

        Kereta armada = depoUtama.getKeretaInt(idxArmada);
        if (!armada.isTersedia()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Armada Tidak Tersedia",
                    "Armada \"" + armada.getKodeKereta() + "\" berstatus tidak siap operasi.");
            return;
        }

        String struk = PenugasanMasinis.prosesTugasGUI(petugas, armada, tglTugas);
        taLogPenugasan.setText(depoUtama.bacaLogPenugasanTeks());
        lblStatusBar.setText("Penugasan dicatat untuk " + petugas.getNama() + ".");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Surat Tugas",
                "Penugasan Berhasil", struk);
    }

    @FXML
    private void handleMuatLog(ActionEvent event) {
        taLogPenugasan.setText(depoUtama.bacaLogPenugasanTeks());
        lblStatusBar.setText("File log_penugasan.txt berhasil dimuat ulang.");
    }

    @FXML
    private void handleUbahNamaDepo(ActionEvent event) {
        Optional<String> hasil = DialogHelper.tampilkanInputTeks(
                "Ubah Nama Depo", "Pembaruan Identitas Depo",
                "Masukkan nama depo baru:", depoUtama.getNamaDepo());

        hasil.ifPresent(namaBaru -> {
            if (namaBaru.trim().length() < 3) {
                DialogHelper.tampilkanAlert(AlertType.WARNING, "Nama Terlalu Pendek",
                        "Nama depo minimal 3 karakter.");
                return;
            }
            depoUtama.setNamaDepo(namaBaru.trim());
            lblJudulDepo.setText(depoUtama.getNamaDepo().toUpperCase());
            lblStatusBar.setText("Nama depo diubah menjadi: " + namaBaru.trim());
        });
    }

    @FXML
    public void handleSimpanData() {
        depoUtama.simpanDataKeFile();
        lblStatusBar.setText("Data disimpan ke data_depo.dat.");
        DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Penyimpanan Berhasil",
                "Seluruh data armada dan masinis telah disimpan ke data_depo.dat.");
    }

    @FXML
    private void handleLogout(ActionEvent event) {
        boolean setuju = DialogHelper.tampilkanKonfirmasi(
                "Konfirmasi Logout", "Keluar dari Dashboard",
                "Data akan disimpan otomatis sebelum kembali ke halaman Login. Lanjutkan?");
        if (setuju && onLogoutCallback != null) {
            depoUtama.simpanDataKeFile();
            onLogoutCallback.run();
        }
    }
    
    @FXML
    private void handleUbahStatus(ActionEvent event) {
        int idxList = lvArmada.getSelectionModel().getSelectedIndex();
        if (idxList < 0 || idxList >= indeksTampil.size()) {
            DialogHelper.tampilkanAlert(AlertType.WARNING, "Belum Dipilih",
                    "Pilih terlebih dahulu armada yang ingin diubah statusnya.");
            return;
        }

        Kereta terpilih = depoUtama.getKeretaInt(indeksTampil.get(idxList));
        String statusSaatIni = terpilih.isTersedia() ? "Siap Operasi" : "Dalam Perawatan / Cadangan";
        List<String> opsiStatus = List.of("Siap Operasi", "Dalam Perawatan / Cadangan");

        Optional<String> hasil = DialogHelper.tampilkanPilihan(
                "Ubah Status Operasional",
                "Armada: " + terpilih.getKodeKereta() + " - " + terpilih.getNamaKereta(),
                "Pilih status operasional baru:",
                statusSaatIni,
                opsiStatus);

        hasil.ifPresent(statusBaru -> {
            boolean siapOperasi = "Siap Operasi".equals(statusBaru);
            terpilih.setTersedia(siapOperasi);
            refreshSemuaTampilan();
            lblStatusBar.setText("Status " + terpilih.getKodeKereta() + " diubah menjadi: " + statusBaru + ".");
            DialogHelper.tampilkanAlert(AlertType.INFORMATION, "Status Diperbarui",
                    "Status armada " + terpilih.getKodeKereta() + " sekarang: " + statusBaru);
        });
    }

    private void refreshSemuaTampilan() {
        muatListArmada(tfCariArmada != null ? tfCariArmada.getText() : "");

        lvMasinis.getItems().clear();
        for (Masinis m : depoUtama.getDaftarMasinis()) {
            lvMasinis.getItems().add(m.getNip() + " - " + m.getNama() + " (" + m.getEmail() + ")");
        }

        cbPilihArmada.getItems().clear();
        for (Kereta k : depoUtama.getDaftarArmada()) {
            cbPilihArmada.getItems().add(k.getKodeKereta() + " - " + k.getNamaKereta());
        }

        taLogPenugasan.setText(depoUtama.bacaLogPenugasanTeks());
        lblStatistik.setText("Armada: " + depoUtama.getJumlahArmada()
                + " | Masinis: " + depoUtama.getJumlahMasinis());
    }

    private void muatListArmada(String filter) {
        lvArmada.getItems().clear();
        indeksTampil.clear();

        String kunci = (filter == null) ? "" : filter.trim().toLowerCase();
        ArrayList<Kereta> semua = depoUtama.getDaftarArmada();

        for (int i = 0; i < semua.size(); i++) {
            Kereta k = semua.get(i);
            if (kunci.isEmpty()
                    || k.getKodeKereta().toLowerCase().contains(kunci)
                    || k.getNamaKereta().toLowerCase().contains(kunci)) {
                String labelStatus = k.isTersedia() ? "Siap Operasi" : "Cadangan";
                lvArmada.getItems().add((indeksTampil.size() + 1) + ". " + k.getInfoTeks()
                        + " [" + k.getKategori() + " | " + labelStatus + "]");
//                lvArmada.getItems().add((indeksTampil.size() + 1) + ". " + k.getInfoTeks()
//                        + " [" + k.getKategori() + "]");
                indeksTampil.add(i);
            }
        }
    }

    private void setErrorField(TextField field, Label labelError, String pesan) {
        field.setStyle("-fx-border-color: #dc2626;");
        labelError.setText(pesan);
    }

    private void bersihkanErrorArmada() {
        tfKode.setStyle("");
        lblErrorKode.setText("");
        tfNama.setStyle("");
        lblErrorNama.setText("");
        cbKategori.setStyle("");
        lblErrorKategori.setText("");
        tfTahun.setStyle("");
        lblErrorTahun.setText("");
        dpTanggalOperasi.setStyle("");
        lblErrorTanggal.setText("");
        tfKhusus.setStyle("");
        lblErrorKhusus.setText("");
    }

    private void bersihkanErrorMasinis() {
        tfNip.setStyle("");
        lblErrorNip.setText("");
        tfNamaMasinis.setStyle("");
        lblErrorNamaMasinis.setText("");
        tfEmail.setStyle("");
        lblErrorEmail.setText("");
        lblErrorSetuju.setText("");
    }

    private void resetFormArmada() {
        bersihkanErrorArmada();
        tfKode.clear();
        tfNama.clear();
        aturKategoriBerdasarkanJenis();
        tfTahun.clear();
        dpTanggalOperasi.setValue(LocalDate.now());
        tfKhusus.clear();
        taCatatan.clear();
        chkTersedia.setSelected(true);
    }

    private void resetFormMasinis() {
        bersihkanErrorMasinis();
        tfNip.clear();
        tfNamaMasinis.clear();
        tfEmail.clear();
        chkSetujuTugas.setSelected(false);
    }
}
