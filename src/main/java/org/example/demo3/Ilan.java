package org.example.demo3;

public class Ilan {


    // --- ALANLAR ---

    private int id;
    private int kullaniciId;

    private String baslik;
    private String aciklama;
    private String kategori;
    private String altKategori;

    private double fiyat;
    private String resimYolu;

    private boolean favoriMi;



    // --- CONSTRUCTOR'LAR ---


    public Ilan() {
        this.favoriMi = false;
    }

    public Ilan(double fiyat, String resimYolu, String kategori, String aciklama, int kullaniciId) {
        this.fiyat = fiyat;
        this.resimYolu = resimYolu;
        this.kategori = kategori;
        this.aciklama = aciklama;
        this.kullaniciId = kullaniciId;
        this.favoriMi = false;
    }



    // --- GETTER / SETTER ---


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public int getKullaniciId() {
        return kullaniciId;
    }

    public void setKullaniciId(int kullaniciId) {
        this.kullaniciId = kullaniciId;
    }


    public String getBaslik() {
        return baslik;
    }

    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }


    public String getAciklama() {
        return aciklama;
    }

    public void setAciklama(String aciklama) {
        this.aciklama = aciklama;
    }


    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }


    public String getAltKategori() {
        return altKategori;
    }

    public void setAltKategori(String altKategori) {
        this.altKategori = altKategori;
    }


    public double getFiyat() {
        return fiyat;
    }

    public void setFiyat(double fiyat) {
        this.fiyat = fiyat;
    }


    public String getResimYolu() {
        return resimYolu;
    }

    public void setResimYolu(String resimYolu) {
        this.resimYolu = resimYolu;
    }



    // --- FAVORİ İŞLEMLERİ ---


    public boolean isFavoriMi() {
        return favoriMi;
    }

    public void setFavoriMi(boolean favoriMi) {
        this.favoriMi = favoriMi;
    }

    // ⭐ KALP TOGGLE (IlanCell içinde ÇOK işimize yarayacak)
    public void favoriDurumunuDegistir() {
        this.favoriMi = !this.favoriMi;
    }



}
