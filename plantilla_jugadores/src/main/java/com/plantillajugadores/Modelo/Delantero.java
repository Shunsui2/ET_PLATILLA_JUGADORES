package com.plantillajugadores.Modelo;

public class Delantero  extends  Jugador{
    private  int posicionamiento;

    // Contructor Con Id
    public Delantero(int id_jugador , String nombre, int edad, int velocidad, int pase, int definicion, int resistencia, int numero_camiseta, boolean capitan , int posicionamiento) {
        super(id_jugador , nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, capitan);
        this.posicionamiento = posicionamiento ;
    }
 
    // Contructor Sin Id 
    public Delantero( String nombre, int edad, int velocidad, int pase, int definicion, int resistencia, int numero_camiseta, boolean capitan , int posicionamiento) {
        super( nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, capitan);
        this.posicionamiento = posicionamiento ;
    }

    // Getter y Setter

    public int getPosicionamiento(){
        return  posicionamiento ;
    }

    public void setPosicionamiento(int posicionamiento){
        this.posicionamiento = posicionamiento;
    }



    @Override
    public String posicion() {
        return "Delantero";
    }


    @Override
    public int CalcularCostoJugador() {
        double promedio = CalcularPromedioGeneral();

        double puntaje = (promedio * 0.60) + (getPosicionamiento() * 0.40);

        double multiplicador = 0.5 + (puntaje / 100 );

        double costo = 20000000  * multiplicador * CalcularMultiplicadorEdad();

        return (int)costo ;

    }

    @Override
    public String getDetalleJugador() {
        return " | Posicionamiento :  " + getPosicionamiento();
    }



}
