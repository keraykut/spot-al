package org.example.demo3;

public class Tasit extends Ilan {

    private Tasitturu tasitturu;
    private int modelYili;
    private String yakitTipi;
    private int kilometre;
    private String vitesTuru;
    private String marka;
    private String TasitModel;

    // --- 1. BOŞ CONSTRUCTOR (Veritabanı için şart) ---
    public Tasit() {
        super();
    }

    // --- 2. DOLU CONSTRUCTOR ---
    // Değişiklik: 'int kullaniciId' parametresi eklendi ve super() içine gönderildi.
    public Tasit(double fiyat, String resimYolu, String kategori, String aciklama, int kullaniciId,
                 Tasitturu tasitTuru, String yakitTipi, int kilometre, String marka,
                 int modelYili, String vitesTuru, String tasitModel) {

        super(fiyat, resimYolu, kategori, aciklama, kullaniciId);

        this.tasitturu = tasitTuru;
        this.yakitTipi = yakitTipi;
        this.kilometre = kilometre;
        this.marka = marka;
        this.modelYili = modelYili;
        this.vitesTuru = vitesTuru;
        this.TasitModel = tasitModel;
    }


    // --- GETTER VE SETTER METOTLARI ---

    public int getModelYili() {
        return modelYili;
    }

    public void setModelYili(int modelYili) {
        this.modelYili = modelYili;
    }

    public String getYakitTipi() {
        return yakitTipi;
    }

    public void setYakitTipi(String yakitTipi) {
        this.yakitTipi = yakitTipi;
    }

    public int getKilometre() {
        return kilometre;
    }

    public void setKilometre(int kilometre) {
        this.kilometre = kilometre;
    }

    public String getVitesTuru() {
        return vitesTuru;
    }

    public void setVitesTuru(String vitesTuru) {
        this.vitesTuru = vitesTuru;
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        this.marka = marka;
    }

    public Tasitturu getTasitturu() {
        return tasitturu;
    }

    public void setTasitturu(Tasitturu tasitturu) {
        this.tasitturu = tasitturu;
    }

    public String getTasitModel() { return TasitModel; }

    public void setTasitModel(String tasitModel) {
        TasitModel = tasitModel;
    }
}
