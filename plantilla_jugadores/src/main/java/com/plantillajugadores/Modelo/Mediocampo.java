package com.plantillajugadores.Modelo;

public class Mediocampo extends  Jugador{
    private int vision_de_campo ;

    
    // Constructor Con Id
    public Mediocampo(int id_jugador , String nombre, int edad, int velocidad, int pase, int definicion, int camiseta, boolean es_capitan , int vision_de_campo) {
        super(id_jugador, nombre, edad, velocidad, pase, definicion, definicion, camiseta, es_capitan);
        this.vision_de_campo = vision_de_campo;
    }
 
    // Constructor Sin Id
    public Mediocampo(String nombre, int edad, int velocidad, int pase, int definicion, int camiseta, boolean es_capitan , int vision_de_campo) {
        super(nombre, edad, velocidad, pase, definicion, definicion, camiseta, es_capitan);
        this.vision_de_campo = vision_de_campo;
    }

    //Getter y Setter

    public int getVisionDeCampo(){
        return vision_de_campo;
    }

    public void setVisionDeCampo(int vision_de_campo){
        this.vision_de_campo = vision_de_campo;
    }


    @Override
    public String posicion() {
        return "Mediocampo";
    }
    
    @Override
    public int CalcularCostoJugador() {
        double promedio = CalcularPromedioGeneral();

        double puntaje = (promedio * 0.60) + (getVisionDeCampo() * 0.40);

        double multiplicador = 0.5 + (puntaje / 100 );

        double costo = 20000000  * multiplicador * CalcularMultiplicadorEdad();
        
        return (int) costo;
    }


    @Override
    public String getDetalleJugador() {
        return " | Vision De Campo :   " + getVisionDeCampo();
    }
}
