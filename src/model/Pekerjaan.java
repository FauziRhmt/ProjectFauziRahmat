package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import view.PesanDialog;

public class Pekerjaan {
    private String kodePekerjaan, namaPekerjaan;
    private int jumlahTugas;
    private String pesan;
    private Object[][] list;

    private final Koneksi koneksi = new Koneksi();
    private final PesanDialog pesanDialog = new PesanDialog();

    public String getKodePekerjaan() { return kodePekerjaan; }
    public void setKodePekerjaan(String kodePekerjaan) { this.kodePekerjaan = kodePekerjaan; }

    public String getNamaPekerjaan() { return namaPekerjaan; }
    public void setNamaPekerjaan(String namaPekerjaan) { this.namaPekerjaan = namaPekerjaan; }

    public int getJumlahTugas() { return jumlahTugas; }
    public void setJumlahTugas(int jumlahTugas) { this.jumlahTugas = jumlahTugas; }

    public String getPesan() { return pesan; }
    public Object[][] getList() { return list; }

    // ===================== SIMPAN =====================
    public boolean simpan() {
        boolean adaKesalahan = false;
        Connection connection = koneksi.getConnection();

        if (connection != null) {
            try {
                String sqlCheck = "SELECT * FROM tbpekerjaan WHERE kodepekerjaan=?";
                PreparedStatement psCheck = connection.prepareStatement(sqlCheck);
                psCheck.setString(1, kodePekerjaan);
                ResultSet rs = psCheck.executeQuery();

                boolean dataAda = rs.next();
                rs.close();
                psCheck.close();

                int hasil = 0;
                if (dataAda) {
                    if (pesanDialog.tampilkanPilihan("Kode pekerjaan sudah ada\nPerbarui data?",
                            "Konfirmasi", new Object[]{"Ya","Tidak"}) == 0) {

                        String sqlUpdate = "UPDATE tbpekerjaan SET namapekerjaan=?, jumlahtugas=? WHERE kodepekerjaan=?";
                        PreparedStatement ps = connection.prepareStatement(sqlUpdate);
                        ps.setString(1, namaPekerjaan);
                        ps.setInt(2, jumlahTugas);
                        ps.setString(3, kodePekerjaan);
                        hasil = ps.executeUpdate();
                        ps.close();
                    }
                } else {
                    String sqlInsert = "INSERT INTO tbpekerjaan(kodepekerjaan, namapekerjaan, jumlahtugas) VALUES(?,?,?)";
                    PreparedStatement ps = connection.prepareStatement(sqlInsert);
                    ps.setString(1, kodePekerjaan);
                    ps.setString(2, namaPekerjaan);
                    ps.setInt(3, jumlahTugas);
                    hasil = ps.executeUpdate();
                    ps.close();
                }

                if (hasil < 1) {
                    adaKesalahan = true;
                    pesan = "Gagal menyimpan data pekerjaan";
                }

                connection.close();

            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Kesalahan SQL: " + ex.getMessage();
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat konek ke server\n" + koneksi.getPesanKesalahan();
        }

        return !adaKesalahan;
    }

    // ===================== BACA =====================
    public boolean baca(String kodePekerjaan) {
        boolean adaKesalahan = false;
        Connection connection = koneksi.getConnection();

        if (connection != null) {
            try {
                String sql = "SELECT * FROM tbpekerjaan WHERE kodepekerjaan=?";
                PreparedStatement ps = connection.prepareStatement(
                        sql,
                        ResultSet.TYPE_SCROLL_INSENSITIVE,
                        ResultSet.CONCUR_READ_ONLY);
                ps.setString(1, kodePekerjaan);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    this.kodePekerjaan = rs.getString("kodepekerjaan");
                    this.namaPekerjaan = rs.getString("namapekerjaan");
                    this.jumlahTugas = rs.getInt("jumlahtugas");
                } else {
                    adaKesalahan = true;
                    pesan = "Kode pekerjaan \"" + kodePekerjaan + "\" tidak ditemukan";
                }

                rs.close();
                ps.close();
                connection.close();

            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Gagal membaca data pekerjaan\n" + ex.getMessage();
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat konek ke server\n" + koneksi.getPesanKesalahan();
        }

        return !adaKesalahan;
    }

    // ===================== BACA DATA (LIST) =====================
    public boolean bacaData() {
        boolean adaKesalahan = false;
        Connection connection = koneksi.getConnection();
        list = new Object[0][0];

        if (connection != null) {
            try {
                String sql = "SELECT kodepekerjaan, namapekerjaan FROM tbpekerjaan";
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
                    list[i][0] = rs.getString("kodepekerjaan");
                    list[i][1] = rs.getString("namapekerjaan");
                    i++;
                }

                rs.close();
                ps.close();
                connection.close();

            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Tidak dapat membaca data pekerjaan\n" + ex.getMessage();
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat konek ke server\n" + koneksi.getPesanKesalahan();
        }

        return !adaKesalahan;
    }

    public boolean hapus(String kodePekerjaan) {
        boolean adaKesalahan = false;
        Connection connection = koneksi.getConnection();

        if (connection != null) {
            try {
                String sql = "DELETE FROM tbpekerjaan WHERE kodepekerjaan = ?";
                PreparedStatement ps = connection.prepareStatement(sql);
                ps.setString(1, kodePekerjaan);
                int hasil = ps.executeUpdate();

                if (hasil < 1) {
                    adaKesalahan = true;
                    pesan = "Data pekerjaan dengan kode " + kodePekerjaan + " tidak ditemukan";
                }

                ps.close();
                connection.close();
            } catch (SQLException ex) {
                adaKesalahan = true;
                pesan = "Gagal menghapus data pekerjaan\n" + ex.getMessage();
            }
        } else {
            adaKesalahan = true;
            pesan = "Tidak dapat konek ke server\n" + koneksi.getPesanKesalahan();
        }

        return !adaKesalahan;
    }
    
}