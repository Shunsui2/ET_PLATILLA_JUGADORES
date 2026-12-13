package com.plantillajugadores.Model;

public class Club {
    private int id;
    private String nombre;
    private int presupuesto;


    public Club(int id , String nombre , int presupuesto){
        this.id = id;
        this.nombre = nombre;
        this.presupuesto = presupuesto;
    }

    public Club(String nombre , int presupuesto){
        this.nombre = nombre;
        this.presupuesto = presupuesto;
    }


    
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPresupuesto() {
        return presupuesto;
    }
    


    public void setId(int id){
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPresupuesto(int presupuesto){
        this.presupuesto = presupuesto;
    }


}
