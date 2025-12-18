package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static final String driver = "com.mysql.cj.jdbc.Driver";
    private static final String database = "jdbc:mysql://localhost:3306/dbaplikasigajikaryawan";
    private static final String user = "root";
    private static final String password = "";
    
    private static Connection connection;
    private static String pesanKesalahan;
    
    public static String getPesanKesalahan() {
        return pesanKesalahan;
    }
    
    public static Connection getConnection() {
        connection = null;
        pesanKesalahan = "";
        
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException ex) {
            pesanKesalahan = "JDBC Driver tidak ditemukan atau rusak\n" + ex;
        }
        
        if (pesanKesalahan.equals("")) {
            try {
                connection = DriverManager.getConnection(database+"?user="+ user+"&password="+ password+"");
            } catch (SQLException ex) {
                pesanKesalahan = "Koneksi ke " + database + " gagal\n" + ex;
            }
        }
        return connection;
    }
}