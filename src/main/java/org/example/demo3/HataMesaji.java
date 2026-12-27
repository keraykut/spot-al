package org.example.demo3;

import javafx.scene.control.Alert;

public class HataMesaji {

    public void hataVer(String mesaj){
    Alert hataMesaji = new Alert(Alert.AlertType.ERROR);

    hataMesaji.setTitle("Hata");
    hataMesaji.setHeaderText(null);
    hataMesaji.setContentText(mesaj);
    hataMesaji.showAndWait();
    }
}
