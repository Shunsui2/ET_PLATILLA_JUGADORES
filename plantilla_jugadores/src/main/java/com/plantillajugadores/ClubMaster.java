package com.plantillajugadores;

import com.plantillajugadores.View.JugadorView;

import javafx.application.Application;
import javafx.stage.Stage;

public class ClubMaster extends Application {
    @Override
    public void start(Stage escena) throws Exception {

        JugadorView vista = new JugadorView();

        System.out.println("funcionando correctamente!");
        escena.setTitle("ClubMaster 0.1");
        escena.setScene(vista.escena());
        escena.show();
    }








    public static void main(String[] args) {
        launch(args);
        
    }
    
}
