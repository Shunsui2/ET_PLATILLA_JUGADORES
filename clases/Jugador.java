package clases;

public abstract class Jugador {

    private int id;
    private String nombre;
    private int edad;
    private int velocidad;
    private int pase;
    private int definicion;
    private int camiseta;
    private boolean capitan;

    public Jugador(int id, String nombre, int edad, int velocidad, int pase, int definicion, int camiseta, boolean capitan){
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.velocidad = velocidad;
        this.pase = pase;
        this.definicion = definicion;
        this.camiseta = camiseta;
        this.capitan = capitan;
    }

    public int getid() {
        return id;}

    public String getNombre() {
        return nombre;}

    public int getEdad() {
        return edad;}
    
    public int getVelocidad() {
        return velocidad; } 

    public int getPase() {
        return pase; }

    public int getDefinicion() {
        return definicion; }

    public int getCamiseta() {
        return camiseta; }

    public boolean isCapitan() {
        return capitan; }
    
    public abstract String posicion();
    }
