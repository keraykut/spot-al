package org.example.demo3;

public class Teknoloji extends Ilan {

    private String marka;
    private String model;
    private TeknolojituruEnum teknolojituru;

    // Boş constructor, veritabanı işlemleri için gerekli
    public Teknoloji() {
        super();
    }

    // Tüm alanları alan constructor
    public Teknoloji(double fiyat, String resimYolu, String kategori, String aciklama, int kullaniciId,
                     String marka, String model, TeknolojituruEnum teknolojituru) {
        super(fiyat, resimYolu, kategori, aciklama, kullaniciId);
        this.marka = marka;
        this.model = model;
        this.teknolojituru = teknolojituru;
    }

    // Getter ve Setter metotları
    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public TeknolojituruEnum getTeknolojituru() {
        return teknolojituru;
    }

    public void setTeknolojituru(TeknolojituruEnum teknolojituru) {
        this.teknolojituru = teknolojituru;
    }
}
