/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.JOptionPane;
import model.Pekerjaan;
import view.FormLihatPekerjaan;
import view.FormUtama;

/**
 * 
 * @author FAUZI RAHMAT
 */
public class PekerjaanController {

    private final Pekerjaan pekerjaan = new Pekerjaan();
    private FormLihatPekerjaan formLihatPekerjaan;

    /** Simpan data pekerjaan baru */
    public void simpan(javax.swing.JTextField kodeTextField,
                   javax.swing.JTextField namaTextField,
                   javax.swing.JComboBox jumlahTugasComboBox) {

        if (kodeTextField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kode pekerjaan tidak boleh kosong",
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
            return;
        }

        pekerjaan.setKodePekerjaan(kodeTextField.getText());
        pekerjaan.setNamaPekerjaan(namaTextField.getText());
        pekerjaan.setJumlahTugas(Integer.parseInt(jumlahTugasComboBox.getSelectedItem().toString()));

        if (pekerjaan.simpan()) {
            JOptionPane.showMessageDialog(null, "Data pekerjaan berhasil disimpan.");
            FormUtama.formPekerjaan.resetForm();
        } else {
            JOptionPane.showMessageDialog(null,
                    pekerjaan.getPesan(),
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }


    /** Hapus data pekerjaan berdasarkan kode */
    public void hapus(javax.swing.JTextField kodeTextField) {
        if (kodeTextField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Kode pekerjaan tidak boleh kosong",
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (pekerjaan.hapus(kodeTextField.getText())) {
            JOptionPane.showMessageDialog(null, "Data pekerjaan berhasil dihapus.");
            FormUtama.formPekerjaan.resetForm();
        } else {
            JOptionPane.showMessageDialog(null,
                    pekerjaan.getPesan(),
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Cari data pekerjaan berdasarkan kode */
    public void cari(javax.swing.JTextField kodeTextField) {
        if (kodeTextField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Kode pekerjaan tidak boleh kosong",
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (pekerjaan.baca(kodeTextField.getText())) {
            FormUtama.formPekerjaan.tampilkanData(pekerjaan);
        } else {
            JOptionPane.showMessageDialog(null,
                    pekerjaan.getPesan(),
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
            FormUtama.formPekerjaan.resetForm();
        }
    }

    /** Tampilkan form daftar pekerjaan */
    public void tampilkanFormLihatPekerjaan() {
        formLihatPekerjaan = new FormLihatPekerjaan(null, true);

        if (pekerjaan.bacaData()) {
            formLihatPekerjaan.tampilkanData(pekerjaan.getList());
            formLihatPekerjaan.setVisible(true);

            String kodeDipilih = (String) formLihatPekerjaan.getKodePekerjaanDipilih();
            if (kodeDipilih != null && !kodeDipilih.isEmpty()) {
                if (pekerjaan.baca(kodeDipilih)) {
                    FormUtama.formPekerjaan.tampilkanData(pekerjaan);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null,
                    pekerjaan.getPesan(),
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }
}
