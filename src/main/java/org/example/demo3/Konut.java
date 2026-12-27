    package org.example.demo3;

    public class Konut extends Ilan {

        private String odaSayisi;
        private int yapimYili;
        private KonutturuEnum konuttipi; // Arkadaşının Enum'ı
        private String sehir;
        private String ilce;
        private String mahalle;
        private String sokak;
        private String satisTuru; // Satılık mı Kiralık mı?

        public Konut() {
            super(); // Ilan sınıfının boş halini çağırır
        }

        public Konut( double fiyat, String resimYolu, String kategori, String aciklama, int kullaniciId,
                     String odaSayisi, String sehir, String ilce, String mahalle, String sokak,
                     KonutturuEnum konuttipi, int yapimYili, String satisTuru) {


            super(fiyat, resimYolu, kategori, aciklama, kullaniciId);


            this.odaSayisi = odaSayisi;
            this.sehir = sehir;
            this.ilce = ilce;
            this.mahalle = mahalle;
            this.sokak = sokak;
            this.konuttipi = konuttipi;
            this.yapimYili = yapimYili;
            this.satisTuru = satisTuru;
        }

        // --- GETTER VE SETTER METOTLARI ---

        public String getOdaSayisi() {
            return odaSayisi;
        }

        public void setOdaSayisi(String odaSayisi) {
            this.odaSayisi = odaSayisi;
        }

        public int getYapimYili() {
            return yapimYili;
        }

        public void setYapimYili(int yapimYili) {
            this.yapimYili = yapimYili;
        }

        public KonutturuEnum getKonuttipi() {
            return konuttipi;
        }

        public void setKonuttipi(KonutturuEnum konuttipi) {
            this.konuttipi = konuttipi;
        }

        public String getSehir() {
            return sehir;
        }

        public void setSehir(String sehir) {
            this.sehir = sehir;
        }

        public String getIlce() {
            return ilce;
        }

        public void setIlce(String ilce) {
            this.ilce = ilce;
        }

        public String getMahalle() {
            return mahalle;
        }

        public void setMahalle(String mahalle) {
            this.mahalle = mahalle;
        }

        public String getSokak() {
            return sokak;
        }

        public void setSokak(String sokak) {
            this.sokak = sokak;
        }

        public String getSatisTuru() {
            return satisTuru;
        }

        public void setSatisTuru(String satisTuru) {
            this.satisTuru = satisTuru;
        }
    }