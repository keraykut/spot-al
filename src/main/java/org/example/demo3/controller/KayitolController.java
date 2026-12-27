package org.example.demo3.controller;

import javafx.event.ActionEvent; // DİKKAT: java.awt DEĞİL, javafx OLMALI
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class KayitolController {

    // --- FXML DOSYASINDAKİ fx:id'LER İLE BİREBİR AYNI OLMALI ---
    @FXML private TextField isimTextID;
    @FXML private TextField soyisimTextID;
    @FXML private TextField kullaniciadTextID;
    @FXML private TextField sifreTextID;
    @FXML private TextField sifretkrTextID;
    @FXML private TextField emailTextID;
    @FXML private TextField telefonnoTextID;

    // --- TEXTFIELD AKSİYONLARI (FXML'de tanımlı olduğu için boş da olsa durmalı) ---
    @FXML protected void isimText(ActionEvent event){}
    @FXML protected void soyisimText(ActionEvent event){}
    @FXML protected void kullaniciadiText(ActionEvent event){}
    @FXML protected void sifreText(ActionEvent event){}
    @FXML protected void sifretkrText(ActionEvent event){}
    @FXML protected void emailText(ActionEvent event){}
    @FXML protected void telefonnoText(ActionEvent event){}

    // --- KAYIT OL BUTONU ---
    @FXML
    void kayitolButtonclick(ActionEvent event) {
        // 1. Verileri Kutucuklardan Al (FXML ID'lerini kullanıyoruz)
        String isim = isimTextID.getText();
        String soyisim = soyisimTextID.getText();
        String kadi = kullaniciadTextID.getText();
        String sifre = sifreTextID.getText();
        String sifreTekrar = sifretkrTextID.getText();
        String mail = emailTextID.getText();
        String tel = telefonnoTextID.getText();

        // 2. Boş Alan Kontrolü
        if (kadi.isEmpty() || sifre.isEmpty() || mail.isEmpty() || isim.isEmpty()) {
            uyariVer(Alert.AlertType.WARNING, "Eksik Bilgi", "Lütfen zorunlu alanları doldurunuz!");
            return;
        }

        // 3. Şifre Uyuşmazlığı Kontrolü
        if (!sifre.equals(sifreTekrar)) {
            uyariVer(Alert.AlertType.ERROR, "Hata", "Girdiğiniz şifreler uyuşmuyor!");
            return;
        }

        // 4. Veritabanına Kaydet
        VeriTabaniYoneticisi db = VeriTabaniYoneticisi.getInstance();

        // Tablodaki sütun sırasına göre: kadi, isim, soyisim, sifre, mail, tel
        boolean basarili = db.kullaniciKayit(kadi, isim, soyisim, sifre, mail, tel);

        if (basarili) {
            uyariVer(Alert.AlertType.INFORMATION, "Başarılı", "Kayıt Başarılı! Giriş ekranına yönlendiriliyorsunuz.");
            anaSayfayaDon(event);
        } else {
            uyariVer(Alert.AlertType.ERROR, "Hata", "Kayıt oluşturulamadı! Kullanıcı adı veya mail daha önce alınmış olabilir.");
        }
    }

    // --- YARDIMCI METOTLAR ---

    private void anaSayfayaDon(ActionEvent event) {
        try {
            System.out.println("DEBUG: Ana sayfaya dönülüyor...");

            // 1. Dosya Yolunu Bul
            // Önce kaynakların kökünü dene (/spotal.fxml)
            URL url = getClass().getResource("/spotal.fxml");

            // Bulamazsa aynı paketi dene
            if (url == null) {
                url = getClass().getResource("spotal.fxml");
            }

            if (url == null) {
                // Dosya gerçekten yoksa patlamadan önce haber ver
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Hata");
                alert.setContentText("spotal.fxml dosyası bulunamadı! Dosya ismini kontrol edin.");
                alert.show();
                return;
            }

            System.out.println("DEBUG: FXML Bulundu: " + url);

            // 2. Yüklemeyi Başlat
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load(); // Hata genellikle BURADA olur

            // 3. Sahneyi Değiştir
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("SpotAl");
            stage.show();

        } catch (IOException e) {
            // Hata detayını konsola basar
            System.err.println("FXML YÜKLEME HATASI:");
            e.printStackTrace();

            // Hatanın sebebini ekrana da bas
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Kritik Hata");
            alert.setHeaderText("Sayfa açılamadı");
            alert.setContentText("Hata Detayı: " + e.getMessage() + "\nSebebi: " + (e.getCause() != null ? e.getCause().toString() : "Bilinmiyor"));
            alert.show();
        }
    }

    private void uyariVer(Alert.AlertType tur, String baslik, String mesaj) {
        Alert alert = new Alert(tur);
        alert.setTitle(baslik);
        alert.setHeaderText(null);
        alert.setContentText(mesaj);
        alert.show();
    }
}