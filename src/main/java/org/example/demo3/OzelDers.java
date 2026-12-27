package org.example.demo3;

public class OzelDers extends Ilan {

    private OzeldersEnum dersTuru;       // Matematik, Fizik vb.
    private OzeldersEnum egitimSeviyesi; // İlkokul, Lise vb.

    // --- 1. BOŞ CONSTRUCTOR ---
    public OzelDers() {
        super();
    }

    // --- 2. DOLU CONSTRUCTOR ---
    public OzelDers( double fiyat, String resimYolu, String aciklama, String kategori, int kullaniciId,
                    OzeldersEnum dersTuru, OzeldersEnum egitimSeviyesi) {

        // Ilan sınıfına verileri gönderiyoruz
        super( fiyat, resimYolu, kategori, aciklama, kullaniciId);

        this.dersTuru = dersTuru;
        this.egitimSeviyesi = egitimSeviyesi;
    }

    // --- GETTER VE SETTER METOTLARI ---

    public OzeldersEnum getDersTuru() {
        return dersTuru;
    }

    public void setDersTuru(OzeldersEnum dersTuru) {
        this.dersTuru = dersTuru;
    }

    public OzeldersEnum getEgitimSeviyesi() {
        return egitimSeviyesi;
    }

    public void setEgitimSeviyesi(OzeldersEnum egitimSeviyesi) {
        this.egitimSeviyesi = egitimSeviyesi;
    }
}