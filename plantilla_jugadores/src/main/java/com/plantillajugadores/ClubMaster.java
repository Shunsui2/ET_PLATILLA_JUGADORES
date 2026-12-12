package com.plantillajugadores;

import com.plantillajugadores.View.JugadorView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ClubMaster extends Application {
    @Override
    public void start(Stage escena) throws Exception {

        JugadorView vista = new JugadorView();

        System.out.println("funcionando correctamente!");
        Label keke = new Label();
        keke.setText("Quiero keke");

        VBox cajita = new VBox(10, keke);
        

        Scene scene = new Scene(cajita, 800, 600);
        escena.setTitle("ClubMaster 0.1");
        escena.setScene(vista.escena());
        escena.show();
    }








    public static void main(String[] args) {
        launch(args);
        
    }
    
}
