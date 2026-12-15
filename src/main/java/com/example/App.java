/*
* File: App.java
* Author: Márton Róbert Hetény
* Copyright: 2026, Márton Róbert Hetény
* Group: II-E
* Date: 2026-12-15
* Github: https://github.com/MRHETENY/toruszterf
* Licenc: MIT
*/

package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Scene scene;

    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("mainScene"), 480, 360);
        stage.setTitle("Tórusz térfogatszámítás");
        stage.setScene(scene);
        stage.show();
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }

}