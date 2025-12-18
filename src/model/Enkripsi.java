/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.security.MessageDigest;

/**
 * 
 * 
 *
 * @author FAUZI RAHMAT
 */
public class Enkripsi {

    /**
     *
     * @param teks String yang akan diubah menjadi hash MD5
     * @return Nilai hash dalam bentuk heksadesimal
     * @throws Exception jika terjadi kesalahan proses enkripsi
     */
    public String hashMD5(String teks) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] messageDigest = md.digest(teks.getBytes());

        
        StringBuilder sb = new StringBuilder();
        for (byte b : messageDigest) {
            sb.append(String.format("%02x", b & 0xff));
        }

        return sb.toString();
    }
    
    public boolean cocok(String teks, String hash) throws Exception {
        String hashedText = hashMD5(teks);
        return hashedText.equalsIgnoreCase(hash);
    }
}
