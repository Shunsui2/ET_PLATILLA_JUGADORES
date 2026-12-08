package clases;
public class Testeos {
    public static void main(String[] args) {
        Jugador messi = new Delantero(1, "Messi", 39, 70, 89, 87, 74, 10, true, 99);
        System.out.println("El jugador " + messi.getNombre() + " tiene " + messi.getEdad() + " años  y su número de camiseta es el " + messi.getNumeroCamiseta());

        
    }

    
}
