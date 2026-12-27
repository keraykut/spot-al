package org.example.demo3;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static Connection baglanti;

    public static Connection getBaglanti() {
        try {
            // EĞER bağlantı hiç yoksa VEYA önceden oluşturulmuş ama KAPATILMIŞSA
            if (baglanti == null || baglanti.isClosed()) {
                Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                String kullanici = System.getenv("SPOTAL_DB_KULLANICI");
                String sifre = System.getenv("SPOTAL_DB_SIFRE");
                if (kullanici == null || sifre == null) {
                    throw new IllegalStateException("SPOTAL_DB_KULLANICI ve SPOTAL_DB_SIFRE ortam değişkenleri tanımlı değil.");
                }
                String url = "jdbc:sqlserver://localhost:1433;databaseName=SpotALDB;encrypt=false;trustServerCertificate=true";
                baglanti = DriverManager.getConnection(url, kullanici, sifre);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return baglanti;
    }
}