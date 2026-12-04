package clases;

public class Portero extends Jugador {

    public Portero(int id, String nombre, int edad, int velocidad, int pase, int definicion, int camiseta, boolean capitan) {
        super(id, nombre, edad, velocidad, pase, definicion, camiseta, capitan);
    }

    @Override
    public String posicion() {
        return "Portero";
    }
    
}
