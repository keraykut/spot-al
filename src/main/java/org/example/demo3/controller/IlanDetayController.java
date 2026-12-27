package org.example.demo3.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;

public class IlanDetayController {

    // --- 1. ORTAK ALANLAR ---
    @FXML private Label igBaslik;
    @FXML private Label igFiyat;
    @FXML private TextArea igAciklama;
    @FXML private HBox igResimEkle;

    // --- 2. KUTULAR (VBOX) ---
    @FXML private VBox igVBoxTasit;
    @FXML private VBox igVBoxKonut;
    @FXML private VBox igVBoxTeknoloji;
    @FXML private VBox igVBoxGiyim;
    @FXML private VBox igVBoxOzelders;

    // --- 3. TAŞIT LABEL'LARI ---
    @FXML private Label igTasitTur;
    @FXML private Label igOMarka;
    @FXML private Label igKilometre;
    @FXML private Label igOModelyili;
    @FXML private Label igYakitTipi;
    @FXML private Label igVitesTipi;

    // --- 4. KONUT LABEL'LARI ---
    @FXML private Label igKonutTipi;
    @FXML private Label igYapimYili;
    @FXML private Label igOdaSayisi;
    @FXML private Label igSehir;
    @FXML private Label igIlce;
    @FXML private Label igMahalle;
    @FXML private Label igSokak;

    // --- 5. TEKNOLOJİ LABEL'LARI ---
    @FXML private Label igTeknoTipi;
    @FXML private Label igTeknoMarka;
    @FXML private Label igTeknoModel;

    // --- 6. GİYİM LABEL'LARI ---
    @FXML private Label igGiysiTipi;
    @FXML private Label igGiysiMarka;
    @FXML private Label igGiysiBeden;
    @FXML private Label igAsinmaMiktari;
    @FXML private Label igCinsiyet;

    // --- 7. ÖZEL DERS LABEL'LARI ---
    @FXML private Label igDersTipi;
    @FXML private Label igEgitimSeviyesi;

    /**
     * Düzeltme: Ilan nesnesini parametre olarak alıp, ID ve Kategori üzerinden
     * Veritabanından tüm detayları çeker.
     */
    public void veriAl(Ilan ilan) {
        if (ilan == null) return;

        kutulariGizle();

        // Veritabanından tam nesneyi (fiyat ve açıklamasıyla birlikte) çekiyoruz
        Ilan detayliIlan = VeriTabaniYoneticisi.getInstance().ilanDetayGetir(ilan.getId(), ilan.getKategori());

        if (detayliIlan == null) return;

        // --- ORTAK ALANLARI DOLDUR ---
        // IlanBaslik kaldırıldığı için başlık yerine açıklamayı gösteriyoruz
        igBaslik.setText(detayliIlan.getAciklama() != null ? detayliIlan.getAciklama() : "Başlıksız İlan");
        igFiyat.setText(detayliIlan.getFiyat() + " TL");
        igAciklama.setText(detayliIlan.getAciklama());
        resimleriYukle(detayliIlan.getResimYolu());

        // --- KATEGORİYE ÖZEL ALANLARI DOLDUR ---
        if (detayliIlan instanceof Tasit) {
            Tasit t = (Tasit) detayliIlan;
            igVBoxTasit.setVisible(true);
            igVBoxTasit.setManaged(true);

            igTasitTur.setText(t.getTasitturu() != null ? t.getTasitturu().toString() : "-");
            igOMarka.setText(t.getMarka() != null ? t.getMarka() : "-");
            igKilometre.setText(String.valueOf(t.getKilometre()));
            igYakitTipi.setText(t.getYakitTipi());
            igVitesTipi.setText(t.getVitesTuru());
        }
        else if (detayliIlan instanceof Konut) {
            Konut k = (Konut) detayliIlan;
            igVBoxKonut.setVisible(true);
            igVBoxKonut.setManaged(true);

            igKonutTipi.setText(k.getKonuttipi() != null ? k.getKonuttipi().toString() : "-");
            igOdaSayisi.setText(k.getOdaSayisi());
            igYapimYili.setText(String.valueOf(k.getYapimYili()));
            igSehir.setText(k.getSehir());
            igIlce.setText(k.getIlce());
            igMahalle.setText(k.getMahalle());
            igSokak.setText(k.getSokak());
        }
        else if (detayliIlan instanceof Teknoloji) {
            Teknoloji tek = (Teknoloji) detayliIlan;
            igVBoxTeknoloji.setVisible(true);
            igVBoxTeknoloji.setManaged(true);

            igTeknoTipi.setText(tek.getTeknolojituru() != null ? tek.getTeknolojituru().toString() : "-");
            igTeknoMarka.setText(tek.getMarka());
            igTeknoModel.setText(tek.getModel());
        }
        else if (detayliIlan instanceof Giyim) {
            Giyim g = (Giyim) detayliIlan;
            igVBoxGiyim.setVisible(true);
            igVBoxGiyim.setManaged(true);

            igGiysiTipi.setText(g.getGiyimturu() != null ? g.getGiyimturu().toString() : "-");
            igGiysiMarka.setText(g.getMarka());
            igGiysiBeden.setText(g.getBeden());
            igAsinmaMiktari.setText(g.getAsinmaMiktari());
            igCinsiyet.setText(g.getCinsiyet());
        }
        else if (detayliIlan instanceof OzelDers) {
            OzelDers o = (OzelDers) detayliIlan;
            igVBoxOzelders.setVisible(true);
            igVBoxOzelders.setManaged(true);

            igDersTipi.setText(o.getDersTuru() != null ? o.getDersTuru().toString() : "-");
            igEgitimSeviyesi.setText(o.getEgitimSeviyesi() != null ? o.getEgitimSeviyesi().toString() : "-");
        }
    }

    private void resimleriYukle(String resimYollari) {
        igResimEkle.getChildren().clear();
        if (resimYollari == null || resimYollari.isEmpty()) return;

        String[] yollar = resimYollari.split(" \\| ");
        for (String yol : yollar) {
            try {
                File dosya = new File(yol);
                if (dosya.exists()) {
                    Image img = new Image(dosya.toURI().toString());
                    ImageView imgView = new ImageView(img);
                    imgView.setFitHeight(200);
                    imgView.setPreserveRatio(true);
                    igResimEkle.getChildren().add(imgView);
                }
            } catch (Exception e) {
                System.out.println("Resim yüklenemedi: " + yol);
            }
        }
    }

    private void kutulariGizle() {
        VBox[] kutular = {igVBoxTasit, igVBoxKonut, igVBoxTeknoloji, igVBoxGiyim, igVBoxOzelders};
        for (VBox v : kutular) {
            if (v != null) {
                v.setVisible(false);
                v.setManaged(false);
            }
        }
    }

    @FXML
    public void igGeriDon(ActionEvent event) {
        try {
            URL url = getClass().getResource("/spotal.fxml");
            if (url == null) url = getClass().getResource("spotal.fxml");

            if (url != null) {
                FXMLLoader loader = new FXMLLoader(url);
                Parent root = loader.load();
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}