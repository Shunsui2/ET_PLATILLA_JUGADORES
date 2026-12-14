package com.plantillajugadores.Model;

public class Defensor extends Jugador{
    private  int defensa;
    private int marcaje;


    // Constructor Con Id
    public Defensor(int id_jugador, String nombre, int edad, int velocidad, int pase, int definicion, int resistencia,int camiseta, boolean es_capitan ,int id_club, String estado, int defensa, int marcaje) {
        super(id_jugador, nombre, edad, velocidad, pase, definicion, resistencia, camiseta, es_capitan, id_club, estado);
        this.defensa = defensa;
        this.marcaje = marcaje;
    }
    

    // Constructor Sin Id
    public Defensor(String nombre, int edad, int velocidad, int pase, int definicion, int resistencia,int camiseta, boolean es_capitan ,  int id_club ,String estado ,int defensa, int marcaje) {
        super(nombre, edad, velocidad, pase, definicion, resistencia, camiseta, es_capitan, id_club, estado);
        this.defensa = defensa;
        this.marcaje = marcaje;
    }





    // Getter y Setters
    public  int getDefensa(){
        return  defensa;
    }

    public  void setDefensa(int defensa){
        this.defensa = defensa ;
    }

    public int getMarcaje(){
        return marcaje;
    }

    public void setMarcaje(int marcaje){
        this.marcaje = marcaje;
    }




    @Override
    public String getPosicion() {
        return "DEFENSOR";
    }

    @Override
    public int CalcularCostoJugador() {
        double promedio = CalcularPromedioGeneral();

        double puntaje = (promedio * 0.60) + ((getDefensa() + getMarcaje()) * 0.40);

        double multiplicador = 0.5 + (puntaje / 100 );

        double costo = 20000000  * multiplicador * CalcularMultiplicadorEdad();

        return (int)costo;
    }


    @Override
    public String getDetalleJugador() {
        return "| Defensa : " +  getDefensa() + " | Marcaje : " + getMarcaje();
    }

}
