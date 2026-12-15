/*
* File: MainController.java
* Author: Márton Róbert Hetény
* Copyright: 2026, Márton Róbert Hetény
* Group: II-E
* Date: 2026-12-15
* Github: https://github.com/MRHETENY/toruszterf
* Licenc: MIT
*/

package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField rField;

    @FXML
    private TextField bigRField;

    @FXML
    private TextField volumeField;

    @FXML
    void onClickCalcButton(ActionEvent event) {
        try {
            String rStr = rField.getText().replace(",", ".");
            String bigRStr = bigRField.getText().replace(",", ".");

            double r = Double.parseDouble(rStr);
            double bigR = Double.parseDouble(bigRStr);

            if (r <= 0 || bigR <= 0) {
                showError("A sugaraknak pozitív számnak kell lenniük!");
                return;
            }

            double volume = 2 * Math.pow(Math.PI, 2) * bigR * Math.pow(r, 2);
            volumeField.setText(String.format("%.2f", volume));

        } catch (NumberFormatException e) {
            showError("Kérlek, érvényes számokat adj meg mindkét mezőben!");
        }
    }

    @FXML
    void onClickAboutButton(ActionEvent event) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Tórusz térfogatszámító program");
        alert.setContentText(
            "Név: Márton Róbert Hetény\n" +
            "Csoport: II-E\n" +
            "Készítés dátuma: 2026-12-15"
        );
        alert.showAndWait();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

    private void showError(String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Hiba");
        alert.setHeaderText("Hibás adatbevitel");
        alert.setContentText(message);
        alert.showAndWait();
    }

}