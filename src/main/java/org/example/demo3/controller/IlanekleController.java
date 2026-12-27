package org.example.demo3.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;
import java.io.File;
import java.io.IOException;

public class IlanekleController {

    // --- 1. ORTAK FXML ALANLARI ---
    @FXML private ComboBox<String> kategoriSecici;
    @FXML private TextField baslikTextField;
    @FXML private TextField fiyatTextField;
    @FXML private TextField resimyoluTextField;

    // --- 2. DİNAMİK FORM KONTEYNERLERİ ---
    @FXML private VBox otomobilFormVBox;
    @FXML private VBox teknoFormVBox;
    @FXML private VBox giyimFormVBox;
    @FXML private VBox konutFormVBox;
    @FXML private VBox dersFormVBox;



    // --- 3. OTOMOBİL ÖZEL ALANLARI ---
    @FXML private TextField yakittipiTextField;
    @FXML private TextField kilometreTextField;
    @FXML private ComboBox<String> tasitTuruCombo;
    @FXML private TextField omarkaTextField;
    @FXML private TextField oModelTextField;
    @FXML private TextField omodelyiliTextField;
    @FXML private TextField vitesTextField;
    @FXML private TextArea oaciklamaTextArea;

    // --- 4. TEKNOLOJİ ÖZEL ALANLARI ---
    @FXML private ComboBox<String> teknolojiTuruCombo;
    @FXML private TextField tmarkaTextField;
    @FXML private TextField tmodelTextField;
    @FXML private TextArea taciklamaTextArea;

    // --- 5. GİYİM ÖZEL ALANLARI ---
    @FXML private ComboBox<String> giyimTuruCombo;
    @FXML private TextField gmarkaTextField;
    @FXML private TextField gbedenTextField;
    @FXML private TextField asinmamiktarTextField;
    @FXML private ComboBox<String> cinsiyetComboBox;
    @FXML private TextArea gaciklamaTextArea;

    // --- 6. KONUT ÖZEL ALANLARI ---
    @FXML private ComboBox<String> konutTuruCombo;
    @FXML private TextField konutyapimyiliTextField;
    @FXML private TextField odasayisiTextField;
    @FXML private TextField sehirTextField;
    @FXML private TextField ilceTextField;
    @FXML private TextField mahalleTextField;
    @FXML private TextField sokakTextField;
    @FXML private TextArea kaciklamaTextArea;

    // --- 7. DERS ÖZEL ALANLARI ---
    @FXML private ComboBox<String> dersTuruCombo;
    @FXML private ComboBox<OzeldersEnum> egitimSeviyesiComboBox;
    @FXML private TextArea dersTextArea;


    @FXML
    public void initialize() {
        // Ana Kategori Seçici
        kategoriSecici.setItems(FXCollections.observableArrayList("Otomobil", "Teknoloji", "Giyim", "Konut", "Ders"));

        // Cinsiyet
        cinsiyetComboBox.setItems(FXCollections.observableArrayList("Erkek", "Kadın", "Unisex"));

        // Taşıt Türleri (Filtreleme butonlarıyla tam uyumlu olması için Enum isimlerini kullanıyoruz)
        tasitTuruCombo.setItems(FXCollections.observableArrayList("OTOMOBIL", "MOTOR", "KAMYONET", "DIGER"));

        // Konut Tipleri
        konutTuruCombo.setItems(FXCollections.observableArrayList("DAIRE", "MUSTAKIL", "ARSA", "IS_YERI"));

        // Teknoloji Türleri
        teknolojiTuruCombo.setItems(FXCollections.observableArrayList("TELEFON", "BILGISAYAR", "BEYAZ_ESYA", "EKIPMAN"));

        // Giyim Türleri
        giyimTuruCombo.setItems(FXCollections.observableArrayList("UST_GIYIM", "ALT_GIYIM", "AYAKKABI", "AKSESUAR"));

        // Ders Türleri
        dersTuruCombo.setItems(FXCollections.observableArrayList("MATEMATIK", "FIZIK", "INGILIZCE", "YAZILIM"));

        // Özel Ders Seviyesi
        if (egitimSeviyesiComboBox != null) {
            egitimSeviyesiComboBox.setItems(FXCollections.observableArrayList(OzeldersEnum.values()));
        }

        kategoriSecici.setOnAction(this::kategoriDegisti);
        gizleTumDinamikFormlar();
    }

    private void gizleTumDinamikFormlar() {
        VBox[] formlar = {otomobilFormVBox, teknoFormVBox, giyimFormVBox, konutFormVBox, dersFormVBox};
        for (VBox form : formlar) {
            if (form != null) {
                form.setVisible(false);
                form.setManaged(false);
            }
        }
    }

    private void kategoriDegisti(ActionEvent event) {
        String secilenKategori = kategoriSecici.getSelectionModel().getSelectedItem();
        gizleTumDinamikFormlar();
        if (secilenKategori == null) return;

        switch (secilenKategori) {
            case "Otomobil": otomobilFormVBox.setVisible(true); otomobilFormVBox.setManaged(true); break;
            case "Konut": konutFormVBox.setVisible(true); konutFormVBox.setManaged(true); break;
            case "Teknoloji": teknoFormVBox.setVisible(true); teknoFormVBox.setManaged(true); break;
            case "Giyim": giyimFormVBox.setVisible(true); giyimFormVBox.setManaged(true); break;
            case "Ders": dersFormVBox.setVisible(true); dersFormVBox.setManaged(true); break;
        }
    }

    @FXML
    protected void gozatButton(ActionEvent event)  {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Lütfen kapak resmi seçiniz");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Resim Dosyaları", "*.jpeg", "*.png", "*.jpg"));
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            resimyoluTextField.setText(file.getAbsolutePath());
        }
    }

    @FXML
    protected void ilanPaylas(ActionEvent event) {
        String secilenKategori = kategoriSecici.getValue();
        if (secilenKategori == null) {
            uyariVer(Alert.AlertType.WARNING, "Eksik Bilgi", "Lütfen bir kategori seçin.");
            return;
        }

        try {
            String baslik = baslikTextField.getText();
            double fiyat = Double.parseDouble(fiyatTextField.getText().replace(",", "."));
            String resimYolu = resimyoluTextField.getText().isEmpty() ? "default.png" : resimyoluTextField.getText();
            int aktifKullaniciId = AktifKullanici.getId();
            VeriTabaniYoneticisi db = VeriTabaniYoneticisi.getInstance();

            switch (secilenKategori) {
                case "Otomobil":
                    String tTurStr = tasitTuruCombo.getValue();
                    Tasitturu tTur = (tTurStr != null) ? Tasitturu.valueOf(tTurStr) : Tasitturu.DIGER;

                    Tasit yeniTasit = new Tasit(
                            fiyat,                                      // double
                            resimYolu,                                  // String
                            "Otomobil",                                 // String
                            oaciklamaTextArea.getText(),                // String
                            aktifKullaniciId,                           // int
                            tTur,                                       // Tasitturu (Enum)
                            yakittipiTextField.getText(),               // String
                            Integer.parseInt(kilometreTextField.getText()), // int (Sıra Önemli!)
                            omarkaTextField.getText(),                  // String
                            Integer.parseInt(omodelyiliTextField.getText()), // int (Sıra Önemli!)
                            vitesTextField.getText(),                   // String
                            oModelTextField.getText()                   // String (Yeni eklenen Model)
                    );
                    db.tasitEkle(yeniTasit);
                    break;

                case "Konut":
                    String kTurStr = konutTuruCombo.getValue();
                    KonutturuEnum kTur = (kTurStr != null) ? KonutturuEnum.valueOf(kTurStr) : KonutturuEnum.DAIRE;

                    Konut yeniKonut = new Konut(
                             fiyat, resimYolu, "Konut", kaciklamaTextArea.getText(), aktifKullaniciId,
                            odasayisiTextField.getText(), sehirTextField.getText(), ilceTextField.getText(),
                            mahalleTextField.getText(), sokakTextField.getText(), kTur,
                            Integer.parseInt(konutyapimyiliTextField.getText()), "Satılık"
                    );
                    db.konutEkle(yeniKonut);
                    break;

                case "Teknoloji":
                    String tekTurStr = teknolojiTuruCombo.getValue();
                    TeknolojituruEnum tekTur = (tekTurStr != null) ? TeknolojituruEnum.valueOf(tekTurStr) : TeknolojituruEnum.BILGISAYAR;

                    Teknoloji yeniTekno = new Teknoloji(
                             fiyat, resimYolu, "Teknoloji", taciklamaTextArea.getText(), aktifKullaniciId,
                            tmarkaTextField.getText(), tmodelTextField.getText(), tekTur
                    );
                    db.teknolojiEkle(yeniTekno);
                    break;

                case "Giyim":
                    String gTurStr = giyimTuruCombo.getValue();
                    GiyimEnum gTur = (gTurStr != null) ? GiyimEnum.valueOf(gTurStr) : GiyimEnum.UST_GIYIM;

                    Giyim yeniGiyim = new Giyim(
                             fiyat, resimYolu, "Giyim", gaciklamaTextArea.getText(), aktifKullaniciId,
                            gmarkaTextField.getText(), asinmamiktarTextField.getText(), gbedenTextField.getText(),
                            cinsiyetComboBox.getValue(), gTur
                    );
                    db.giyimEkle(yeniGiyim);
                    break;

                case "Ders":
                    String dTurStr = dersTuruCombo.getValue();
                    OzeldersEnum dTur = (dTurStr != null) ? OzeldersEnum.valueOf(dTurStr) : OzeldersEnum.ARA_SINIF;

                    OzelDers yeniDers = new OzelDers(
                             fiyat, resimYolu, dersTextArea.getText(), "Ders", aktifKullaniciId,
                            dTur, egitimSeviyesiComboBox.getValue()
                    );
                    db.ozelDersEkle(yeniDers);
                    break;
            }

            uyariVer(Alert.AlertType.INFORMATION, "Başarılı", "İlan başarıyla sisteme kaydedildi!");
            geridonButtonclick(event);

        } catch (NumberFormatException e) {
            uyariVer(Alert.AlertType.ERROR, "Hata", "Fiyat, KM veya Yıl alanlarına sadece sayı giriniz!");
        } catch (Exception e) {
            e.printStackTrace();
            uyariVer(Alert.AlertType.ERROR, "Hata", "Beklenmedik bir hata oluştu: " + e.getMessage());
        }
    }

    private void uyariVer(Alert.AlertType tip, String baslik, String mesaj) {
        Alert alert = new Alert(tip);
        alert.setTitle(baslik);
        alert.setHeaderText(null);
        alert.setContentText(mesaj);
        alert.showAndWait();
    }

    @FXML
    private void geridonButtonclick(ActionEvent event) {
        try {
            URL url = getClass().getResource("/spotal.fxml");
            if (url == null) url = getClass().getResource("spotal.fxml");

            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}