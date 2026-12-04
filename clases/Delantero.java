package clases;

public class Delantero extends Jugador {

    public Delantero(int id, String nombre, int edad, int velocidad, int pase, int definicion, int camiseta, boolean capitan) {
        super(id, nombre, edad, velocidad, pase, definicion, camiseta, capitan);
    }

    @Override
    public String posicion() {
        return "Delantero";
    }

    
}
