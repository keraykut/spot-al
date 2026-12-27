package org.example.demo3.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.File;
import java.io.IOException;
import java.net.URL;

/**
 * ListView elemanlarını özelleştirilmiş FXML tasarımıyla ekrana basan hücre sınıfı.
 */
public class IlanCell extends ListCell<Ilan> {

    @FXML private AnchorPane ihAnchorPane;
    @FXML private ImageView ihImageView;
    @FXML private Label ihFiyatLabel;
    @FXML private Label ihBaslikLabel;
    @FXML private Button ihIlaniInceleButton;
    @FXML private ToggleButton favEkleToggleButton;

    private SpotalController anaController;

    public IlanCell(SpotalController controller) {
        this.anaController = controller;
    }

    @Override
    protected void updateItem(Ilan ilan, boolean empty) {
        super.updateItem(ilan, empty);

        if (empty || ilan == null) {
            setText(null);
            setGraphic(null);
        } else {
            // Her hücre için ilgili FXML dosyasını yükle
            FXMLLoader mlLoader = new FXMLLoader(getClass().getResource("/Ilan_hucre.fxml"));
            mlLoader.setController(this);

            try {
                AnchorPane rootPane = mlLoader.load();

                // İlan metin bilgilerini yerleştir
                ihBaslikLabel.setText(ilan.getBaslik());
                ihFiyatLabel.setText(ilan.getFiyat() + " TL");

                // Görsel dosyasını oku ve ImageView'a ata
                ihImageView.setImage(null);
                if (ilan.getResimYolu() != null && !ilan.getResimYolu().isEmpty()) {
                    try {
                        String[] yollar = ilan.getResimYolu().split(" \\| ");
                        File dosya = new File(yollar[0]);
                        if (dosya.exists()) {
                            ihImageView.setImage(new Image(dosya.toURI().toString()));
                        }
                    } catch (Exception ignored) {}
                }

                // Favori butonu durumunu güncelle ve tıklama olayını tanımla
                favEkleToggleButton.setOnAction(null);
                favEkleToggleButton.setSelected(ilan.isFavoriMi());
                favEkleToggleButton.setOnAction(e -> {
                    int kullaniciId = AktifKullanici.getId();
                    boolean yeniDurum = VeriTabaniYoneticisi.getInstance().favoriToggle(ilan.getId(), kullaniciId);

                    ilan.setFavoriMi(yeniDurum);
                    favEkleToggleButton.setSelected(yeniDurum);

                    // Favorilerim listesindeysek listeyi anlık güncelle
                    if (anaController != null && anaController.getFavButton() != null && anaController.getFavButton().isSelected()) {
                        anaController.listeyiYenile();
                    }
                    getListView().refresh();
                });

                // İncele butonu ile detay sayfasına geçiş yap
                ihIlaniInceleButton.setOnAction(event -> {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ilanigoruntule.fxml"));
                        Parent root = loader.load();

                        IlanDetayController controller = loader.getController();
                        controller.veriAl(ilan);

                        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                        stage.setScene(new Scene(root));
                        stage.show();
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });

                setGraphic(rootPane);

            } catch (IOException e) {
                e.printStackTrace();
                setText("Yükleme Hatası!");
            }
        }
    }
}