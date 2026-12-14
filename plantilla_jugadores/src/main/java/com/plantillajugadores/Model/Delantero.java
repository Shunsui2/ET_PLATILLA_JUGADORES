package com.plantillajugadores.Model;

public class Delantero  extends  Jugador{
    private  int posicionamiento;
    private  int potenciaDeTiro;

    // Contructor Con Id
    public Delantero(int id_jugador , String nombre, int edad, int velocidad, int pase, int definicion, int resistencia, int numero_camiseta, boolean capitan ,  int id_club ,String estado ,int posicionamiento, int potenciaDeTiro){
        super(id_jugador, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, capitan, id_club, estado);
        this.posicionamiento = posicionamiento ;
        this.potenciaDeTiro = potenciaDeTiro;
    }
 
    // Contructor Sin Id 
    public Delantero( String nombre, int edad, int velocidad, int pase, int definicion, int resistencia, int numero_camiseta, boolean capitan ,  int  id_club,String estado ,int posicionamiento , int potenciaDeTiro) {
        super(nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, capitan, id_club, estado);
        this.posicionamiento = posicionamiento ;
        this.potenciaDeTiro = potenciaDeTiro;
    }

    // Getter y Setter

    public int getPosicionamiento(){
        return  posicionamiento ;
    }

    public void setPosicionamiento(int posicionamiento){
        this.posicionamiento = posicionamiento;
    }

    public int getPotenciaDeTiro(){
        return potenciaDeTiro;
    }

    public void setPotenciaDeTiro(int potenciaDeTiro){
        this.potenciaDeTiro = potenciaDeTiro;
    }


    @Override
    public String getPosicion() {
        return "DELANTERO";
    }


    @Override
    public int CalcularCostoJugador() {
        double promedio = CalcularPromedioGeneral();

        double puntaje = (promedio * 0.60) + ((getPosicionamiento() + getPotenciaDeTiro()) * 0.40);

        double multiplicador = 0.5 + (puntaje / 100 );

        double costo = 30000000  * multiplicador * CalcularMultiplicadorEdad();

        return (int)costo ;

    }

    @Override
    public String getDetalleJugador() {
        return " | Posicionamiento :  " + getPosicionamiento() + "| Potencia De Tiro : " + getPotenciaDeTiro();
    }



}
