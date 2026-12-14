package com.plantillajugadores.View;

import com.plantillajugadores.Controller.JugadorController;
import com.plantillajugadores.Model.Defensor;
import com.plantillajugadores.Model.Delantero;
import com.plantillajugadores.Model.Jugador;
import com.plantillajugadores.Model.Mediocampo;
import com.plantillajugadores.Model.Portero;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.control.ScrollPane;


@SuppressWarnings("unchecked")
public class JugadorView {
    
    JugadorController controller ;

    public JugadorView(){
        controller = new JugadorController();
    }


    private int obtenerValor(TextField campo){
        if (campo.getText() == null || campo.getText().isBlank()){
            return 0;
        }
        return Integer.parseInt(campo.getText());
    }

    private TableView<Jugador> tabla_jugadores ;
    private ComboBox<String> filtrarPorPosicon ;

    private ComboBox<String> cmdPosicion;
    private TextField txtNombre ;
    private TextField txtEdad ;
    private TextField txtVelocidad ;
    private TextField txtPase ;
    private TextField txtDefinicion ;
    private TextField txtResistencia ;
    private TextField txtNumeroCamiseta;
    private CheckBox chkEsCapitan ; 
    private TextField txtClub;
    private ComboBox<String> cmdEstado;

    private TextField txtPosicionamiento ;
    private TextField txtPotenciaDeTiro;

    private TextField txtVisionDeCampo ;
    private TextField txtControlDeBalon;

    private TextField txtDefensa ;
    private TextField txtMarcaje;


    private TextField txtReflejos ;
    private TextField txtAtajadas ;
 

    private Label lblEstado;
    private int idSeleccionado = -1 ;

    private VBox campoDelantero ;
    private  VBox campoMedioCampo;
    private  VBox campoDefensor;
    private  VBox campoPortero;


    public  Scene escena(){
        VBox panelEstadistico = crearPanelEstadistico();
        panelEstadistico.setPrefWidth(350);
        panelEstadistico.getStyleClass().add("panel");
        VBox panelTabla = crearPanelTabla() ;

        HBox.setHgrow(panelTabla, Priority.ALWAYS);
        panelTabla.setMaxWidth(Double.MAX_VALUE);
        panelTabla.getStyleClass().add("panel");

        HBox raiz = new HBox(20 , panelEstadistico , panelTabla);
        raiz.setPadding(new Insets(20));
        HBox.setHgrow(raiz, Priority.ALWAYS);
        cargarDatosEnTabla();

        Scene escena = new Scene(raiz, 1080, 720);
        escena.getStylesheets().add(getClass().getResource("/styles/jugador.css").toExternalForm());

        return escena;

    }

    private VBox crearPanelEstadistico(){
        Label lblTitulo = new Label("Registro de Jugadores :  ");
        lblTitulo.getStyleClass().add("titulo-panel");
        // CAMPOS GENERALES
        cmdPosicion = new ComboBox<>();
        cmdPosicion.getItems().addAll("DELANTERO" , "MEDIOCAMPO" , "DEFENSOR" , "PORTERO");
        cmdPosicion.setValue("DELANTERO");
        cmdPosicion.setMaxWidth(Double.MAX_VALUE);

        txtNombre = new TextField();
        txtEdad = new TextField();
        txtVelocidad = new TextField();
        txtPase = new TextField();
        txtDefinicion = new TextField();
        txtResistencia = new TextField();
        txtNumeroCamiseta = new TextField();
        chkEsCapitan = new CheckBox("Su Jugador es Capitan ? ");
        txtClub = new TextField();

        cmdEstado = new ComboBox<>();
        cmdEstado.getItems().addAll("DISPONIBLE" , "OCUPADO" , "AGENTE LIBRE");
        cmdEstado.setValue("DISPONIBLE");
        cmdEstado.setMaxWidth(Double.MAX_VALUE);
        
        
        // CAMPO DELANTERO
        txtPosicionamiento = new TextField();
        txtPotenciaDeTiro = new TextField();
        // CAMPO MEDIOCAMPO
        txtVisionDeCampo = new TextField();
        txtControlDeBalon = new TextField();
        // CAMPO DEFENSOR
        txtDefensa = new TextField();
        txtMarcaje = new TextField();
        // CAMPO PORTERO
        txtReflejos = new TextField();
        txtAtajadas = new TextField();

        

        // VBOX CAMPOS HIJAS
        campoDelantero = new VBox(6 , new Label("Posicionamiento Del Jugador") , txtPosicionamiento ,new Label("Potencia de Tiro Del Jugador : ") , txtPotenciaDeTiro );
        campoMedioCampo = new VBox(6 , new Label("Vision de Campo Del Jugador") , txtVisionDeCampo , new Label("Control de Balon Del Jugador") , txtControlDeBalon);
        campoDefensor = new VBox(6 , new Label("Defensa Del Jugador") , txtDefensa , new Label("Marcaje Del Jugador") , txtMarcaje ) ;
        campoPortero = new VBox(6 , new Label("Reflejos Del Jugador") , txtReflejos , new Label("Atajada Del Jugador") , txtAtajadas);
        actualizarVisibilidadPosicion();
        cmdPosicion.setOnAction(e -> actualizarVisibilidadPosicion());


        Button btnCrear = new Button("CREAR");
        btnCrear.getStyleClass().add("boton-1");
        Button btnActualizar = new Button("ACTUALIZAR");
        btnActualizar.getStyleClass().add("boton-2");
        Button btnEliminar = new Button("ELIMINAR");
        btnEliminar.getStyleClass().add("boton-3");
        Button btnLimpiar = new Button("LIMPIAR");
        btnLimpiar.getStyleClass().add("boton-2");

        btnCrear.setOnAction(e -> accionCrear());
        btnActualizar.setOnAction(e -> accionActualizar());
        btnEliminar.setOnAction(e -> accionEliminar());
        btnLimpiar.setOnAction(e -> limpiarFormularioEstadistico());

        HBox filaBotones = new HBox(8 , btnCrear , btnActualizar , btnEliminar , btnLimpiar );
        
        lblEstado = new Label("LISTO");
        lblEstado.setWrapText(true);

        VBox panelPrincipal =   new VBox(8 , lblTitulo , new Label("Posicion Del Jugador") , cmdPosicion,
                                new Label("Nombre Del Jugador") , txtNombre ,
                                new Label("Edad Del Jugador") , txtEdad ,
                                new Label("Velocidad Del Jugador") , txtVelocidad , 
                                new Label("Pase Del Jugador") , txtPase ,
                                new Label("Definicion Del Jugador") , txtDefinicion ,
                                new Label("Resistencia Del Jugador") , txtResistencia , 
                                new Label("Numero de la Camiseta Del Jugador") , txtNumeroCamiseta,
                                new Label("Club del Jugador") , txtClub, new Label("Estado del Jugador ") ,cmdEstado ,
                                chkEsCapitan ,campoDelantero , campoMedioCampo , campoDefensor , campoPortero,
                                filaBotones , lblEstado);

        panelPrincipal.getStyleClass().add("contenido-panel");
        panelPrincipal.setPadding(new Insets(10));
        ScrollPane scroll = new ScrollPane(panelPrincipal);
        scroll.getStyleClass().add("scroll-formulario");
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        return  new VBox(scroll);

    }


    private VBox crearPanelTabla(){
        Label lblSubtitulo = new Label("Informacion De Los Jugadores : ");

        tabla_jugadores = new TableView<>();

        TableColumn<Jugador , Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colId.setPrefWidth(45);

        TableColumn<Jugador , String> colPosicion = new TableColumn<>("POSICION");
        colPosicion.setCellValueFactory(new PropertyValueFactory<>("posicion"));
        colPosicion.setPrefWidth(100);

        TableColumn<Jugador , String> colNombre = new TableColumn<>("NOMBRE");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colNombre.setPrefWidth(80);

        TableColumn<Jugador , Integer> colEdad = new TableColumn<>("EDAD");
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colEdad.setPrefWidth(45);

        TableColumn<Jugador , Integer> colVelocidad = new TableColumn<>("VEL");
        colVelocidad.setCellValueFactory(new PropertyValueFactory<>("velocidad"));
        colVelocidad.setPrefWidth(45);

        TableColumn<Jugador , Integer> colPase = new TableColumn<>("PASE");
        colPase.setCellValueFactory(new PropertyValueFactory<>("pase"));
        colPase.setPrefWidth(45);

        TableColumn<Jugador , Integer> colDefinicion = new TableColumn<>("DEF");
        colDefinicion.setCellValueFactory(new PropertyValueFactory<>("definicion"));
        colDefinicion.setPrefWidth(45);

        TableColumn<Jugador , Integer> colResistencia = new TableColumn<>("RES");
        colResistencia.setCellValueFactory(new PropertyValueFactory<>("resistencia"));
        colResistencia.setPrefWidth(45);

        TableColumn<Jugador , Integer> colNumeroCamiseta = new TableColumn<>("CAMISETA");
        colNumeroCamiseta.setCellValueFactory(new PropertyValueFactory<>("numeroCamiseta"));
        colNumeroCamiseta.setPrefWidth(70);

        TableColumn<Jugador , String> colEsCapitan = new TableColumn<>("CAPITAN");
        colEsCapitan.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().isCapitan() ? "SI" : "NO"));
        colEsCapitan.setPrefWidth(60);

        TableColumn<Jugador , Integer> colClub = new TableColumn<>("ID_CLUB");
        colClub.setCellValueFactory(new PropertyValueFactory<>("club"));
        colClub.setPrefWidth(60);

        TableColumn<Jugador, Integer> colPrecio = new TableColumn<>("PRECIO");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colPrecio.setPrefWidth(60);

        TableColumn<Jugador , String> colDetalle = new TableColumn<>("DETALLES");
        colDetalle.setCellValueFactory(new PropertyValueFactory<>("DetalleJugador"));
        colDetalle.setPrefWidth(270);

        TableColumn<Jugador , String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colEstado.setPrefWidth(70);

        tabla_jugadores.getColumns().addAll(colId , colPosicion, colNombre , colEdad , colVelocidad , colPase , colDefinicion , colResistencia , colNumeroCamiseta , colEsCapitan , colClub, colPrecio , colDetalle , colEstado);

        filtrarPorPosicon = new ComboBox<>();

        filtrarPorPosicon.getItems().addAll("TODOS" , "DELANTERO" , "MEDIOCAMPO" , "DEFENSOR" , "PORTERO" );
        filtrarPorPosicon.setValue("TODOS");

        Button btnFiltrar = new Button("FILTRAR");
        Button btnMostrarTodos = new Button("MOSTRAR TODOS");
        btnFiltrar.setOnAction(e -> accionFiltrar());
        btnMostrarTodos.setOnAction(e -> cargarDatosEnTabla());

        HBox panelFiltro = new HBox(10 , new Label("Filtrar por Posicion : ") , filtrarPorPosicon , btnFiltrar , btnMostrarTodos);

        tabla_jugadores.getSelectionModel().selectedItemProperty().addListener((obs , anterior , seleccionado) -> {
            if (seleccionado != null) {
                idSeleccionado = seleccionado.getId();
                cmdPosicion.setValue(seleccionado.getPosicion());
                actualizarVisibilidadPosicion();
                cmdEstado.setValue(seleccionado.getEstado());

                txtNombre.setText(seleccionado.getNombre());
                txtEdad.setText(String.valueOf(seleccionado.getEdad()));
                txtVelocidad.setText(String.valueOf(seleccionado.getVelocidad()));
                txtPase.setText(String.valueOf(seleccionado.getPase()));
                txtDefinicion.setText(String.valueOf(seleccionado.getDefinicion()));
                txtResistencia.setText(String.valueOf(seleccionado.getResistencia()));
                txtNumeroCamiseta.setText(String.valueOf(seleccionado.getNumeroCamiseta()));
                chkEsCapitan.setSelected(seleccionado.isCapitan());
                txtClub.setText(String.valueOf(seleccionado.getClub()));

                if (seleccionado instanceof Delantero del) {
                    txtPosicionamiento.setText(String.valueOf(del.getPosicionamiento()));
                    txtPotenciaDeTiro.setText(String.valueOf(del.getPotenciaDeTiro()));
                    txtVisionDeCampo.clear();
                    txtControlDeBalon.clear();
                    txtDefensa.clear();
                    txtMarcaje.clear();
                    txtReflejos.clear();
                    txtAtajadas.clear();
                }else if (seleccionado instanceof Mediocampo md) {
                    txtPosicionamiento.clear();
                    txtPotenciaDeTiro.clear();
                    txtVisionDeCampo.setText(String.valueOf(md.getVisionDeCampo()));
                    txtControlDeBalon.setText(String.valueOf(md.getControlDeBalon()));
                    txtDefensa.clear();
                    txtMarcaje.clear();
                    txtReflejos.clear();
                    txtAtajadas.clear();
                
                }else if (seleccionado instanceof Defensor df) {
                    txtPosicionamiento.clear();
                    txtPotenciaDeTiro.clear();
                    txtVisionDeCampo.clear();
                    txtControlDeBalon.clear();
                    txtDefensa.setText(String.valueOf(df.getDefensa()));
                    txtMarcaje.setText(String.valueOf(df.getMarcaje()));
                    txtReflejos.clear();
                    txtAtajadas.clear();
                }else if (seleccionado instanceof Portero pt) {
                    txtPosicionamiento.clear();
                    txtPotenciaDeTiro.clear();
                    txtVisionDeCampo.clear();
                    txtControlDeBalon.clear();
                    txtDefensa.clear();
                    txtMarcaje.clear();
                    txtReflejos.setText(String.valueOf(pt.getReflejos()));
                    txtAtajadas.setText(String.valueOf(pt.getAtajada()));
                }

                lblEstado.setText("EDITANDO JUGADOR ID #" + idSeleccionado);
            }
         });
            
        VBox.setVgrow(tabla_jugadores, Priority.ALWAYS);
        return new  VBox(10 , lblSubtitulo , panelFiltro , tabla_jugadores);  
    }


    private void accionFiltrar(){
        String posicion = filtrarPorPosicon.getValue();

        if (posicion == null || posicion.equals("TODOS")){
            cargarDatosEnTabla();
            return;
        }

        ObservableList<Jugador> datos = FXCollections.observableArrayList(controller.filtrarPorPosicion(posicion));

        tabla_jugadores.setItems(datos);
        lblEstado.setText("MOSTRADO JUGADPRES CON LA POSICION : " + posicion);
    }


    private void accionCrear(){

        try {
            boolean creado = controller.validarAgregarJugador(txtNombre.getText(),cmdPosicion.getValue(),Integer.parseInt(txtEdad.getText()),
            Integer.parseInt(txtVelocidad.getText()), Integer.parseInt(txtPase.getText()),Integer.parseInt(txtDefinicion.getText()),Integer.parseInt(txtResistencia.getText()),Integer.parseInt(txtNumeroCamiseta.getText()), chkEsCapitan.isSelected(),
            Integer.parseInt(txtClub.getText()) , cmdEstado.getValue() , obtenerValor(txtPosicionamiento),obtenerValor(txtPotenciaDeTiro), obtenerValor(txtVisionDeCampo), obtenerValor(txtControlDeBalon),obtenerValor(txtDefensa),obtenerValor(txtMarcaje) , obtenerValor(txtReflejos), obtenerValor(txtAtajadas));


            if (creado) {
                cargarDatosEnTabla();
                limpiarFormularioEstadistico();
                lblEstado.setText("Jugador Creado Con Exito");
            }else {
                lblEstado.setText("Error al Intentar Crear El jugador");
            }
            
        } catch (NumberFormatException e) {
            lblEstado.setText("Complete correctamente los campos numéricos");

        }
    } 


    private void accionActualizar(){

        try {
            if (idSeleccionado == -1) {
            lblEstado.setText("Seleccione Primero un jugador en la Tabla");
            return ;
            }
        
            boolean actualizado = controller.validarActualizar(idSeleccionado , txtNombre.getText(),cmdPosicion.getValue(),Integer.parseInt(txtEdad.getText()),
                Integer.parseInt(txtVelocidad.getText()), Integer.parseInt(txtPase.getText()),Integer.parseInt(txtDefinicion.getText()),Integer.parseInt(txtResistencia.getText()),Integer.parseInt(txtNumeroCamiseta.getText()), chkEsCapitan.isSelected(),
                Integer.parseInt(txtClub.getText()) , cmdEstado.getValue() ,obtenerValor(txtPosicionamiento),obtenerValor(txtPotenciaDeTiro), obtenerValor(txtVisionDeCampo), obtenerValor(txtControlDeBalon),obtenerValor(txtDefensa),obtenerValor(txtMarcaje) , obtenerValor(txtReflejos), obtenerValor(txtAtajadas));
        
            if (actualizado) {
                cargarDatosEnTabla();
                limpiarFormularioEstadistico();
                lblEstado.setText("Jugador Actualizado Con Exito");
            }else {
                lblEstado.setText("Error al Intentar Actualizar El jugador");
            }
        } catch (Exception e) {
            lblEstado.setText("Error al Actualizar el Jugador");
        }
        
    }



    private  void accionEliminar(){
        if (idSeleccionado == -1) {
            lblEstado.setText("Seleccione Primero un jugador en la Tabla");
            return ;
        }

        int idEliminar = idSeleccionado;
        boolean eliminar = controller.eliminarJugador(idEliminar);

        if (eliminar) {
            cargarDatosEnTabla();
            limpiarFormularioEstadistico();
            lblEstado.setText("ID #" + idEliminar + "Eliminado De la Tabla");
        }else{
            lblEstado.setText("Error an intentar eliminar el ID : #" + idEliminar);
        }
    }


    private  void actualizarVisibilidadPosicion(){
        String posicion = cmdPosicion.getValue();

        boolean esDelantero = "DELANTERO".equals(posicion);
        boolean esMedio = "MEDIOCAMPO".equals(posicion);
        boolean esDefensor = "DEFENSOR".equals(posicion);
        boolean esPortero = "PORTERO".equals(posicion);

        campoDelantero.setVisible(esDelantero);
        campoDelantero.setManaged(esDelantero);
        campoMedioCampo.setVisible(esMedio);
        campoMedioCampo.setManaged(esMedio);
        campoDefensor.setVisible(esDefensor);
        campoDefensor.setManaged(esDefensor);
        campoPortero.setVisible(esPortero);
        campoPortero.setManaged(esPortero);

    }


    private void cargarDatosEnTabla(){
        ObservableList<Jugador> datos = FXCollections.observableArrayList(controller.obtenerDatosJugadores());
        tabla_jugadores.setItems(datos);

    }


    private void limpiarFormularioEstadistico(){
        idSeleccionado = -1 ;
        cmdPosicion.setValue("DELANTERO");
        actualizarVisibilidadPosicion();
        txtNombre.clear();
        txtEdad.clear();
        txtVelocidad.clear();
        txtPase.clear();
        txtDefinicion.clear();
        txtResistencia.clear();
        txtNumeroCamiseta.clear();
        chkEsCapitan.setSelected(false);
        txtClub.clear();
        cmdEstado.setValue("DISPONIBLE");
        txtPosicionamiento.clear();
        txtPotenciaDeTiro.clear();
        txtVisionDeCampo.clear();
        txtControlDeBalon.clear();
        txtDefensa.clear();
        txtMarcaje.clear();
        txtReflejos.clear();
        txtAtajadas.clear();
        tabla_jugadores.getSelectionModel().clearSelection();
        lblEstado.setText("Formulario Limpio");
    }

}
