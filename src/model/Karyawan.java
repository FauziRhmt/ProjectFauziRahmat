package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import view.PesanDialog;

public class Karyawan {
    private String ktp, nama, password;
    private int ruang;
    private String pesan;
    private Object[][] list;
    private final Koneksi koneksi = new Koneksi();
    private final PesanDialog pesanDialog = new PesanDialog();

     public String getKtp() {
        return ktp;
    }
    
    public void setKtp(String ktp) {
        this.ktp = ktp;
    }
    
    public String getNama() {
        return nama;
    }
    
    public void setNama(String nama) {
        this.nama = nama;
    }
    
    public int getRuang() {
        return ruang;
    }
    
    public void setRuang(int ruang) {
        this.ruang = ruang;
    }
    
    public String getPesan() {
        return pesan;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public Object[][] getList() {
        return list;
    }
    
    public void setList(Object[][] list) {
        this.list = list;
    }
    
   public boolean simpan() {
        boolean adaKesalahan = false;
        Connection connection = koneksi.getConnection();

        if (connection != null) {
            try {
                Enkripsi enkripsi = new Enkripsi();
                String hashedPassword = enkripsi.hashMD5(password);

                String sqlSelect = "SELECT * FROM tbkaryawan WHERE ktp=?";
                PreparedStatement psSelect = connection.prepareStatement(sqlSelect);
                psSelect.setString(1, ktp);
                ResultSet rs = psSelect.executeQuery();

                boolean dataAda = rs.next();
                rs.close();
                psSelect.close();

                int hasil = 0;
                if (dataAda) {
                    if (pesanDialog.tampilkanPilihan(
                        "KTP sudah ada\nApakah data diperbaharui?",
                        "Konfirmasi", new Object[]{"Ya","Tidak"}) == 0) {

                        String sqlUpdate = "UPDATE tbkaryawan SET nama=?, ruang=?, password=? WHERE ktp=?";
                        PreparedStatement psUpdate = connection.prepareStatement(sqlUpdate);
                        psUpdate.setString(1, nama);
                        psUpdate.setInt(2, ruang);
                        psUpdate.setString(3, hashedPassword);
                        psUpdate.setString(4, ktp);
                        hasil = psUpdate.executeUpdate();
                        psUpdate.close();
                    }
                } else {
                    String sqlInsert = "INSERT INTO tbkaryawan(ktp, nama, ruang, password) VALUES(?,?,?,?)";
                    PreparedStatement psInsert = connection.prepareStatement(sqlInsert);
                    psInsert.setString(1, ktp);
                    psInsert.setString(2, nama);
                    psInsert.setInt(3, ruang);
                    psInsert.setString(4, hashedPassword);
                    hasil = psInsert.executeUpdate();
                    psInsert.close();
                }

                if (hasil < 1) {
                    adaKesalahan = true;
                    pesan = "Gagal menyimpan data karyawan";
                }

                connection.close();

            } catch (Exception ex) {
                adaKesalahan = true;
                pesan = "Kesalahan saat menyimpan data: " + ex.getMessage();
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat melakukan koneksi ke server\n" + koneksi.getPesanKesalahan();
        }
        return !adaKesalahan;
    }

    // ===================== BACA =====================
    public boolean baca(String ktp) {
        boolean adaKesalahan = false;
        Connection connection = koneksi.getConnection();

        this.ktp = ""; this.nama = ""; this.password = ""; this.ruang = 0;

        if (connection != null) {
            try {
                String sql = "SELECT * FROM tbkaryawan WHERE ktp=?";
                PreparedStatement ps = connection.prepareStatement(
                        sql,
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_READ_ONLY);
                ps.setString(1, ktp);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    this.ktp = rs.getString("ktp");
                    this.nama = rs.getString("nama");
                    this.ruang = rs.getInt("ruang");
                    this.password = rs.getString("password");
                } else {
                    adaKesalahan = true;
                    pesan = "KTP \"" + ktp + "\" tidak ditemukan";
                }

                rs.close();
                ps.close();
                connection.close();

            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Tidak dapat membaca data karyawan\n" + ex.getMessage();
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat konek ke server\n" + koneksi.getPesanKesalahan();
        }
        return !adaKesalahan;
    }

    // ===================== BACA DATA (List) =====================
    public boolean bacaData() {
        boolean adaKesalahan = false;
        Connection connection = koneksi.getConnection();
        list = new Object[0][0];

        if (connection != null) {
            try {
                String sql = "SELECT ktp, nama FROM tbkaryawan";
                PreparedStatement ps = connection.prepareStatement(
                        sql,
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_READ_ONLY);
                ResultSet rs = ps.executeQuery();

                rs.last();
                int jumlah = rs.getRow();
                list = new Object[jumlah][2];
                rs.beforeFirst();

                int i = 0;
                while (rs.next()) {
                    list[i][0] = rs.getString("ktp");
                    list[i][1] = rs.getString("nama");
                    i++;
                }

                rs.close();
                ps.close();
                connection.close();

            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Tidak dapat membaca data karyawan\n" + ex.getMessage();
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat konek ke server\n" + koneksi.getPesanKesalahan();
        }

        return !adaKesalahan;
    }

    // ===================== HAPUS =====================
    public boolean hapus(String ktp) {
        boolean adaKesalahan = false;
        Connection connection = koneksi.getConnection();

        if (connection != null) {
            try {
                String sql = "DELETE FROM tbkaryawan WHERE ktp=?";
                PreparedStatement ps = connection.prepareStatement(sql);
                ps.setString(1, ktp);
                int hasil = ps.executeUpdate();

                if (hasil < 1) {
                    pesan = "Data karyawan dengan KTP " + ktp + " tidak ditemukan";
                    adaKesalahan = true;
                }

                ps.close();
                connection.close();

            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Tidak dapat menghapus data\n" + ex.getMessage();
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat konek ke server\n" + koneksi.getPesanKesalahan();
        }

        return !adaKesalahan;
    }
}