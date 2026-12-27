package org.example.demo3.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class SpotalController implements Initializable {

    // --- 1. LİSTELEME BİLEŞENİ ---
    @FXML
    private ListView<Ilan> ilanListView;
    private ObservableList<Ilan> tumIlanlarListesi;

    // --- 2. GİRİŞ YAP KUTUCUKLARI ---
    @FXML private TextField kadiTextField;
    @FXML private TextField sifreTextField;

    // --- 3. BUTONLAR ---
    @FXML private Button girisButton;
    @FXML private ToggleButton favButton; // Favorileri Göster butonu
    @FXML private Button ilanekButton;

    // --- 4. KATEGORİ MENÜLERİ (VBox) ---
    @FXML private VBox tasitAltVBox;
    @FXML private VBox konutAltVBox;
    @FXML private VBox teknoAltVBox;
    @FXML private VBox ozeldersAltVBox;
    @FXML private VBox giyimAltVBox;


    // =============================================================
    // --- BAŞLANGIÇ AYARLARI (PROGRAM AÇILINCA ÇALIŞIR) ---
    // =============================================================
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        tumIlanlarListesi = FXCollections.observableArrayList();
        ilanListView.setItems(tumIlanlarListesi);

        // DÜZELTME: Hücre fabrikasına 'this' gönderildiğinden emin olun
        ilanListView.setCellFactory(param -> new IlanCell(this));

        // Uygulama açılışında sadece genel ilanları yükle
        tumIlanlariYukle();

        // 4. Menüleri Başlangıçta Gizle
        if(tasitAltVBox != null) { tasitAltVBox.setVisible(false); tasitAltVBox.setManaged(false); }
        if(konutAltVBox != null) { konutAltVBox.setVisible(false); konutAltVBox.setManaged(false); }
        if(teknoAltVBox != null) { teknoAltVBox.setVisible(false); teknoAltVBox.setManaged(false); }
        if(ozeldersAltVBox != null) { ozeldersAltVBox.setVisible(false); ozeldersAltVBox.setManaged(false); }
        if(giyimAltVBox != null) { giyimAltVBox.setVisible(false); giyimAltVBox.setManaged(false); }
    }

    /**
     * Veritabanındaki tüm ilanları çeker ve ListView'a basar.
     */
    public void tumIlanlariYukle() {
        List<Ilan> tumIlanlar = VeriTabaniYoneticisi.getInstance().tumIlanlariGetir();

        // Giriş yapılmışsa favori olanları işaretle
        if (AktifKullanici.getId() > 0) {
            List<Ilan> favoriler =
                    VeriTabaniYoneticisi.getInstance().favoriIlanlariGetir(AktifKullanici.getId());

            for (Ilan ilan : tumIlanlar) {
                for (Ilan fav : favoriler) {
                    if (ilan.getId() == fav.getId()) {
                        ilan.setFavoriMi(true);
                        break;
                    }
                }
            }
        }

        tumIlanlarListesi.clear();
        tumIlanlarListesi.addAll(tumIlanlar);
        ilanListView.setItems(tumIlanlarListesi);
    }


    /**
     * Alternatif isimlendirme için yardımcı metot.
     */
    private void listeyiGuncelle() {
        tumIlanlariYukle();
    }

    // =============================================================
    // --- GİRİŞ YAP BUTONU ---
    // =============================================================
    @FXML
    void girisButtonclick(ActionEvent event) {

        String kadi = kadiTextField.getText();
        String sifre = sifreTextField.getText();

        // 1️⃣ BOŞ KONTROLÜ ÖNCE
        if (kadi.isEmpty() || sifre.isEmpty()) {
            uyariVer(Alert.AlertType.WARNING,
                    "Eksik Bilgi",
                    "Lütfen kullanıcı adı ve şifre giriniz.");
            return;
        }

        // 2️⃣ GİRİŞ DENEMESİ (SADECE 1 KEZ)
        int id = VeriTabaniYoneticisi
                .getInstance()
                .girisYap(kadi, sifre);

        // 3️⃣ SONUÇ
        if (id != -1) {
            AktifKullanici.setId(id);   // 🔥 FAVORİLERİN ANAHTARI
            uyariVer(Alert.AlertType.INFORMATION,
                    "Başarılı",
                    "Hoşgeldin " + kadi + "!");
            kadiTextField.clear();
            sifreTextField.clear();
            listeyiYenile();           // ❤️ Kalpler güncellenir
        } else {
            uyariVer(Alert.AlertType.ERROR,
                    "Hata",
                    "Kullanıcı adı veya şifre hatalı!");
        }
    }


    // =============================================================
    // --- FAVORİLERİ GÖSTER / GİZLE BUTONU ---
    // =============================================================
    @FXML
    private void favoriFiltrele(ActionEvent event) {
        listeyiYenile();
    }

    /**
     * Hem Toggle tıklandığında hem de IlanCell içindeki favori butonu tıklandığında
     * listeyi güncelleyen merkezi metot.
     */
    public void listeyiYenile() {
        int id = AktifKullanici.getId();
        if (favButton.isSelected()) {
            List<Ilan> favoriler = VeriTabaniYoneticisi.getInstance().favoriIlanlariGetir(id);

            // Önce ListView'u görsel olarak sıfırla, sonra yeni listeyi bas
            ilanListView.setItems(null);
            tumIlanlarListesi.setAll(favoriler);
            ilanListView.setItems(tumIlanlarListesi);

            System.out.println("Görüntülenen Favori Sayısı: " + favoriler.size());
        } else {
            tumIlanlariYukle();
        }
    }

    // =============================================================
    // --- KAYIT OL BUTONU ---
    // =============================================================
    @FXML
    protected void kayitButtonclick(ActionEvent event) {
        ekranDegistir(event, "/kayitol.fxml", "Kayıt Ol");
    }

    // =============================================================
    // --- İLAN EKLE BUTONU ---
    // =============================================================
    @FXML
    protected void ilanekButtonclick(ActionEvent event) {
        if (AktifKullanici.getId() == 0) {
            uyariVer(Alert.AlertType.WARNING, "Uyarı", "İlan eklemek için giriş yapmalısınız!");
            return;
        }
        ekranDegistir(event, "/ilanekle.fxml", "İlan Ekle");
    }

    // --- YARDIMCI METOTLAR ---
    private void uyariVer(Alert.AlertType tur, String baslik, String mesaj) {
        Alert alert = new Alert(tur);
        alert.setTitle(baslik);
        alert.setHeaderText(null);
        alert.setContentText(mesaj);
        alert.show();
    }

    private void ekranDegistir(ActionEvent event, String fxmlYolu, String baslik) {
        try {
            URL url = getClass().getResource(fxmlYolu);
            if (url == null) url = getClass().getResource("/org/example/demo3" + fxmlYolu);

            if (url != null) {
                FXMLLoader loader = new FXMLLoader(url);
                Parent root = loader.load();
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.setTitle(baslik);
                stage.show();
            } else {
                System.err.println("Dosya bulunamadı: " + fxmlYolu);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- KATEGORİ FİLTRELEME BUTONLARI ---
    @FXML
    protected void tasitButtonclick(ActionEvent event) {
        menuyuAcKapat(tasitAltVBox);
        filtrele("Tasit", null, null);
    }
    @FXML protected void otomobilButtonclick() { filtrele("Tasit", "TasitTuru", "OTOMOBIL"); }
    @FXML protected void motorButtonclick() { filtrele("Tasit", "TasitTuru", "MOTOSIKLET"); }
    @FXML protected void kamyonetButtonclick() { filtrele("Tasit", "TasitTuru", "KAMYONET"); }
    @FXML protected void digerButtonclick() { filtrele("Tasit", "TasitTuru", "DIGER"); }

    @FXML protected void konutButtonclick(ActionEvent event) {
        menuyuAcKapat(konutAltVBox);
        filtrele("Konut", null, null);
    }
    @FXML protected void daireButtonclick() { filtrele("Konut", "KonutTuru", "DAIRE"); }
    @FXML protected void arsaButtonclick() { filtrele("Konut", "KonutTuru", "ARSA"); }
    @FXML protected void mustakilButtonclick() { filtrele("Konut", "KonutTuru", "MUSTAKIL"); }

    @FXML protected void teknoButtonclick(ActionEvent event) { menuyuAcKapat(teknoAltVBox); filtrele("Elektronik", null, null); }
    @FXML protected void ceptelefonuButtonclick() { filtrele("Elektronik", "ElektronikTuru", "TELEFON"); }
    @FXML protected void bilgisayaraButtonclick() { filtrele("Elektronik", "ElektronikTuru", "BILGISAYAR"); }
    @FXML protected void beyazesyaButtonclick() { filtrele("Elektronik", "ElektronikTuru", "BEYAZ_ESYA"); }
    @FXML protected void cpequiptButtonclick() { filtrele("Elektronik", "ElektronikTuru", "EKIPMAN"); }

    @FXML protected void giyimButtonclick(ActionEvent event) { menuyuAcKapat(giyimAltVBox); filtrele("Giyim", null, null); }
    @FXML protected void ustgiyimButtonclick() { filtrele("Giyim", "GiyimTuru", "UST_GIYIM"); }
    @FXML protected void altgiyimButtonclick() { filtrele("Giyim", "GiyimTuru", "ALT_GIYIM"); }

    @FXML protected void ozeldersButtonclick(ActionEvent event) { menuyuAcKapat(ozeldersAltVBox); filtrele("OzelDers", null, null); }
    @FXML protected void tytButtonclick() { filtrele("OzelDers", "OzelDersSinif", "SINAV"); }
    @FXML protected void arasinifButtonclick() { filtrele("OzelDers", "OzelDersSinif", "ARA_SINIF"); }

    // --- BUTON YARDIMCILARI ---
    private void filtrele(String tablo, String sutun, String deger) {
        List<Ilan> sonuc = VeriTabaniYoneticisi.getInstance().kategoriyeGoreGetir(tablo, sutun, deger);
        ilanListView.setItems(FXCollections.observableArrayList(sonuc));
    }

    private void menuyuAcKapat(VBox vbox) {
        if(vbox != null) {
            boolean acik = vbox.isVisible();
            vbox.setVisible(!acik);
            vbox.setManaged(!acik);
        }
    }

    @FXML protected void filtreButtonclick() {}
    @FXML protected void siralaButtonclick() {}

    public ToggleButton getFavButton() {
        return favButton;
    }

    public void setFavButton(ToggleButton favButton) {
        this.favButton = favButton;
    }
}