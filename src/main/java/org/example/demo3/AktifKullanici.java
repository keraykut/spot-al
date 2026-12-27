package org.example.demo3;

public class AktifKullanici {

    private static int id = 0;

    public static int getId() {
        return id;
    }

    public static void setId(int kullaniciId) {
        id = kullaniciId;
    }

    public static boolean girisYapiliMi() {
        return id > 0;
    }

    public static void cikisYap() {
        id = 0;
    }
}
