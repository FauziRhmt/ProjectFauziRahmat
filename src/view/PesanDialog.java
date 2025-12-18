/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.JOptionPane;

/**
 *
 * @author FAUZI RAHMAT
 */
public class PesanDialog {
    public int tampilkanPilihan(String pesan, String judul, Object[] pilihan) {
        return JOptionPane.showOptionDialog(
           null, 
            pesan, 
            judul, 
            JOptionPane.DEFAULT_OPTION, 
            JOptionPane.QUESTION_MESSAGE, 
            null, 
            pilihan, 
            pilihan[0]
        );
    }
    
    public void tampilkanPesan(String pesan, String judul) {
        JOptionPane.showMessageDialog(null, pesan, judul, JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void tampilkanError(String pesan, String judul) {
        JOptionPane.showMessageDialog(null, pesan, judul, JOptionPane.ERROR_MESSAGE);
    }

    
}
