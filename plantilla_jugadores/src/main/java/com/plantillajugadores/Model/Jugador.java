package com.plantillajugadores.Model;

public abstract class Jugador {
    
    private int id_jugador;
    private String nombre;
    private int edad;
    private int velocidad;
    private int pase;
    private int definicion;
    private int resistencia; 
    private int numero_camiseta;
    private boolean es_capitan;
    private int id_club;
    private String estado;

 

    // Constructor con Id
    public Jugador(int id_jugador, String nombre, int edad, int velocidad, int pase, int definicion,int resistencia , int numero_camiseta, boolean es_capitan, int id_club , String estado){
        this.id_jugador = id_jugador;
        this.nombre = nombre;
        this.edad = edad;
        this.velocidad = velocidad;
        this.pase = pase;
        this.definicion = definicion;
        this.resistencia = resistencia;
        this.numero_camiseta = numero_camiseta;
        this.es_capitan = es_capitan;
        this.id_club = id_club;
        this.estado = estado;
    }

    // Constructor Sin Id
    public Jugador(String nombre, int edad, int velocidad, int pase, int definicion, int resistencia, int numero_camiseta, boolean es_capitan, int id_club , String estado){
        this.nombre = nombre;
        this.edad = edad;
        this.velocidad = velocidad;
        this.pase = pase;
        this.definicion = definicion;
        this.resistencia = resistencia;
        this.numero_camiseta = numero_camiseta;
        this.es_capitan = es_capitan;
        this.id_club = id_club;
        this.estado = estado;
    }


    // Getters
    public int getId() {
        return id_jugador;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
    
    public int getVelocidad() {
        return velocidad; 
    } 

    public int getPase() {
        return pase; 
    }

    public int getDefinicion() {
        return definicion; 
    }

    public  int getResistencia(){
        return  this.resistencia;
    }

    public int getNumeroCamiseta() {
        return numero_camiseta; 
    }

    public boolean isCapitan() {
        return es_capitan; 
    }

    public int getClub() {
        return id_club;
    }

    public String getEstado(){
        return  estado;
    }
    



    // Setter
    public void setId(int id_jugador){
        this.id_jugador = id_jugador;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setEdad(int edad){
        this.edad = edad;
    }

    public void setVelocidad(int velocidad){
        this.velocidad = velocidad;
    }

    public void setPase(int pase){
        this.pase = pase;
    }

    public void setDefinicion(int definicion){
        this.definicion = definicion;
    }

    public void setResistencia(int resistencia){
        this.resistencia = resistencia;
    }

    public void setNumeroCamiseta(int numero_camiseta){
        this.numero_camiseta = numero_camiseta;
    }

    public void setCapitan(boolean es_capitan){
        this.es_capitan = es_capitan;
    }

    public void  setClub(int id_club){
        this.id_club = id_club;
    }

    public void setEstado(String estado){
        this.estado = estado;
    }

    
    // Metodos Abstractos 
    public abstract String getPosicion();
    public  abstract int CalcularCostoJugador();
    public  abstract String getDetalleJugador();

    public int getPrecio(){
        return CalcularCostoJugador();
    }

    // Metodos Generales Que nos Ayudaran A calcular CalcularCostoJugador()
    public double CalcularPromedioGeneral(){
        return (getVelocidad() + getPase() + getDefinicion() + getResistencia()) / 4.0;
    }

    public double CalcularMultiplicadorEdad(){
        if (getEdad() <= 21){
		    return 1.10;
        }
	    else if (getEdad() <= 29){
		    return 1.20;
        }
	    else if (getEdad() <= 32){
		    return 1.00;
        }
	    else if (getEdad() <= 39){
		    return 0.80;
        }
	    else {
		    return 0.60;
        }
    }

}
