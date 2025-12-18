/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import javax.swing.JOptionPane;
import model.Enkripsi;
import model.Karyawan;
import view.FormLihatKaryawan;
import view.FormUtama;

/**
 *
 * @author FAUZI RAHMAT
 */
public class KaryawanController {
    private final Karyawan karyawan = new Karyawan();
    private FormLihatKaryawan formLihatKaryawan;
    private final Enkripsi enkripsi = new Enkripsi();
    private boolean hashed = false;
    
    public void setHashed(boolean hashed) {
        this.hashed = hashed;
    }
    
    public void simpan(javax.swing.JTextField ktpTextField, 
            javax.swing.JTextField namaTextField, 
            javax.swing.JComboBox ruangComboBox, 
            javax.swing.JPasswordField passwordField) {

        if (!ktpTextField.getText().equals("")) {
            karyawan.setKtp(ktpTextField.getText());
            karyawan.setNama(namaTextField.getText());
            karyawan.setRuang(Integer.parseInt(ruangComboBox.getSelectedItem().toString()));

            // ❌ HAPUS bagian yang melakukan hashing di sini
            // Gunakan password asli saja, biar model yang urus hash-nya
            karyawan.setPassword(new String(passwordField.getPassword()));

            if (karyawan.simpan()) {
                FormUtama.formKaryawan.setKtp("");
                FormUtama.formKaryawan.setNama("");
                FormUtama.formKaryawan.setRuang(1);
                FormUtama.formKaryawan.setPassword("");
            } else {
                if (karyawan.getPesan().length() > 0) {
                    JOptionPane.showMessageDialog(null, 
                            karyawan.getPesan(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "KTP tidak boleh kosong", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    
    public void hapus(javax.swing.JTextField ktpTextField) {
        if (!ktpTextField.getText().equals("")) {
            if (karyawan.hapus(ktpTextField.getText())) {
                FormUtama.formKaryawan.setKtp("");
                FormUtama.formKaryawan.setNama("");
                FormUtama.formKaryawan.setRuang(1);
                FormUtama.formKaryawan.setPassword("");
            } else {
                JOptionPane.showMessageDialog(null, karyawan.getPesan(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "KTP tidak boleh kosong", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void cari(javax.swing.JTextField ktpTextField) {
        if (!ktpTextField.getText().equals("")) {
            if (karyawan.baca(ktpTextField.getText())) {
                FormUtama.formKaryawan.setNama(karyawan.getNama());
                FormUtama.formKaryawan.setRuang(karyawan.getRuang());
                FormUtama.formKaryawan.setPassword(karyawan.getPassword());
                hashed = true;
            } else {
                FormUtama.formKaryawan.setNama("");
                FormUtama.formKaryawan.setRuang(1);
                FormUtama.formKaryawan.setPassword("");
                JOptionPane.showMessageDialog(null, karyawan.getPesan(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(null, "KTP tidak boleh kosong", "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void tampilkanFormLihatKaryawan() {
        formLihatKaryawan = new FormLihatKaryawan(null, true);

        if (karyawan.bacaData()) {
            formLihatKaryawan.tampilkanData((Object[][]) karyawan.getList());
            formLihatKaryawan.setVisible(true);

            String ktpDipilih = formLihatKaryawan.getKtpDipilih();
            if (!ktpDipilih.equals("")) {
                FormUtama.formKaryawan.setKtp(ktpDipilih);

                if (karyawan.baca(ktpDipilih)) {
                    FormUtama.formKaryawan.setNama(karyawan.getNama());
                    FormUtama.formKaryawan.setRuang(karyawan.getRuang());
                    FormUtama.formKaryawan.setPassword("");
                    hashed = true;
                } else {
                    JOptionPane.showMessageDialog(null, karyawan.getPesan(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, karyawan.getPesan(), "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }
}