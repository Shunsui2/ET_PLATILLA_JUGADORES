package com.plantillajugadores.Model;

public class Portero extends Jugador {
    private int reflejos; 
    private  int atajada;

    // Constructor Con Id
    public Portero(int id_jugador, String nombre, int edad, int velocidad, int pase, int definicion, int resistencia,int camiseta, boolean es_capitan ,int id_club,String estado, int reflejos , int atajada) {
        super(id_jugador, nombre, edad, velocidad, pase, definicion, resistencia, camiseta, es_capitan, id_club, estado);
        this.reflejos = reflejos;
        this.atajada = atajada;
    }
 

    // Constructor Sin Id
    public Portero(String nombre, int edad, int velocidad, int pase, int definicion, int resistencia,int camiseta, boolean es_capitan ,int id_club,String estado, int reflejos , int atajada) {
        super(nombre, edad, velocidad, pase, definicion, resistencia, camiseta, es_capitan, id_club, estado);
        this.reflejos = reflejos;
        this.atajada = atajada;
    }


    // Getters y Setters
    public int getReflejos(){
        return  reflejos;
    }

    public int getAtajada(){
        return  atajada;
    }

    public void setReflejos(int reflejos){
        this.reflejos = reflejos;
    }

    public void setAtajada(int atajada){
        this.atajada = atajada;
    }

    @Override
    public String getPosicion() {
        return "PORTERO";
    }
    

    @Override
    public int CalcularCostoJugador() {
        double promedio = CalcularPromedioGeneral();

        double puntaje = (promedio * 0.60) + ((getReflejos() + getAtajada()) * 0.40);

        double multiplicador = 0.5 + (puntaje / 100 );

        double costo = 18000000  * multiplicador * CalcularMultiplicadorEdad();

        return  (int) costo;
    }



    @Override
    public String getDetalleJugador() {
        return " | Reflejos : " + getReflejos() + " | Atajada :  " + getAtajada();
    }
}
