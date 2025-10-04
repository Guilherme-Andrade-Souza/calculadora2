package com.calculadora;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Start extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("calculadoraView.fxml"));
            Scene scene = new Scene(parent);
            stage.setScene(scene);
            stage.show();
            stage.setTitle("Calculadora");


        } catch (IOException e ) {
            e.printStackTrace();
        }
    }
}