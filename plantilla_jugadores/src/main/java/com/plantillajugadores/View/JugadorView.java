package com.plantillajugadores.View;

import com.plantillajugadores.Controller.JugadorController;
import com.plantillajugadores.Modelo.Jugador;

import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class JugadorView {
    
    JugadorController controller ;

    public JugadorView(){
        controller = new JugadorController();
    }

    TableView<Jugador> tabla_jugadores ;

    ComboBox<String> cmdPosicion;
    TextField txtNombre ;
    TextField txtEdad ;
    TextField txtVelocidad ;
    TextField txtPase ;
    TextField txtDefinicion ;
    TextField txtResistencia ;
    TextField txtNumeroCamiseta;
    CheckBox chkEsCapitan ;

    TextField txtPosicionamiento ;

    TextField txtVisionDeCampo ;

    TextField txtDefensa ;

    TextField txtReflejos ;
    TextField txtAtajadas ;


    Label lblEstado;
    int idSeleccionado = -1 ;








}
