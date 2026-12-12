package com.plantillajugadores.View;

import java.util.ArrayList;

import com.plantillajugadores.Controller.JugadorController;
import com.plantillajugadores.Model.Jugador;

import javafx.application.Application;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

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




// imagen 2 por lo que entendi segun un tutorial
public class JugadorView  extends Application{

    private final String NEGRO = "#0000";
    private final String PANEL = "#14212D";
    private final String OSCURO = "#111923";
    private final String BORDE = "#293D4b";
    private final String VERDE = "#50D8A4";
    private final String BLANCO = "#EDF2F7";
    private final String GRIS = "#A8B8C8";

    private final ArrayList<Jugador> jugadores = new Arraylist<>();
    
    private final Hbox pestanas = new HBox(10);

    private TextField txtBuscar = new TextField();
    private ComboBox<String> cbPosicion = new ComboBox<>();
    private ComboBox<String> cbEstado = new ComboBox<>();

    private final Label lblCantidad = new Label();
    private final Label lblRegistros = new Label();
    private final Label lblCupo = new Label();

    private final Button btnAnterior = new Button ("Anterior");
    private final Button btnSiguiente = new Button ("Siguiente");

    private String filtroEstado = "TODOS";

    private int pagina = 0;
    private final int LIMITE = 12;

    @Override
    public void Strart(Stage stage);

    cargarJugadores();

    BorderPane root = new BorderPane();
    root.setBackground(fondo(NEGRO));
    root.setLeft(crearMenu());
    root.setTop(crearEncabezado());
    root.setCenter(crearContenido());

    actualizarTabla();

    Scene scene = new Scene(root,1400,850);
    
    stage.setTitle("Footbalmanager");
    stage.setScene(scene);
    stage.show();
}




}
