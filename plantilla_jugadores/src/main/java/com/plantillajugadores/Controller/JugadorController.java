package com.plantillajugadores.Controller;

import java.util.ArrayList;
import java.util.List;

import com.plantillajugadores.DAO.JugadorDAO;
import com.plantillajugadores.Model.Defensor;
import com.plantillajugadores.Model.Delantero;
import com.plantillajugadores.Model.Jugador;
import com.plantillajugadores.Model.Mediocampo;
import com.plantillajugadores.Model.Portero;

public class JugadorController {
     
    private JugadorDAO dao ;

    public JugadorController(){
        dao = new JugadorDAO();
    }

    public boolean validarAgregarJugador(String nombre , String posicion , int edad , int velocidad , int pase , int definicion , int resistencia , int  numero_camiseta , boolean es_capitan ,int id_club ,String estado ,  int posicionamiento , int potenciaDeTiro, int vision_de_campo , int controlDeBalon ,int defensa , int marcaje , int reflejos , int  atajada){
        if (nombre == null || nombre.isBlank() || posicion == null || posicion.isBlank() || edad < 18 || edad > 45 || velocidad < 1 || velocidad > 99 || pase < 1 || pase > 99 || definicion < 1 || definicion > 99 ||
            resistencia < 1 || resistencia > 99 || numero_camiseta < 1 || numero_camiseta > 99 || id_club < 1 || estado == null || estado.isBlank()) {
            return  false;
        }
        Jugador jd = null;
        try{
            if ("DELANTERO".equalsIgnoreCase(posicion)) {
                if (posicionamiento < 1 || posicionamiento > 99 || potenciaDeTiro < 1 || potenciaDeTiro > 99) {
                    return  false;
                }

                jd = new Delantero(nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, posicionamiento, potenciaDeTiro);
            
            }else if ("MEDIOCAMPO".equalsIgnoreCase(posicion)) {
                if (vision_de_campo < 1 || vision_de_campo > 99 || controlDeBalon < 1 || controlDeBalon > 99) {
                    return  false;
                }
                jd = new Mediocampo(nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, vision_de_campo, controlDeBalon);

            }else if ("DEFENSOR".equalsIgnoreCase(posicion)) {
                if (defensa < 1 || defensa > 99 || marcaje < 1 || marcaje > 99) {
                    return  false;
                }

                jd = new Defensor(nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, defensa, marcaje);

            }else if ("PORTERO".equalsIgnoreCase(posicion)) {
                if (reflejos < 1 || reflejos > 99 || atajada < 1 || atajada > 99) {
                    return  false;
                }
                jd = new Portero(nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, reflejos, atajada);

            }

            if (jd == null){
                return false;
            }

            return  dao.agregarJugador(jd);

        } catch (Exception e) {
            System.out.println("Error al intentar validar Las estadisticas del Jugador : " + e.getMessage());
            return  false;
        }
    }



    public  boolean validarActualizar(int id_jugador , String nombre , String posicion , int edad , int velocidad , int pase , int definicion , int resistencia , int  numero_camiseta , boolean es_capitan , int id_club ,String estado , int posicionamiento , int potenciaDeTiro, int vision_de_campo , int controlDeBalon ,int defensa , int marcaje , int reflejos , int  atajada){
        if (id_jugador < 1 || nombre == null || nombre.isBlank() || posicion == null || posicion.isBlank() || edad < 18 || edad > 45 || velocidad < 1 || velocidad > 99 || pase < 1 || pase > 99 || definicion < 1 || definicion > 99 ||
            resistencia < 1 || resistencia > 99 || numero_camiseta < 1 || numero_camiseta > 99 || id_club < 1 || estado == null || estado.isBlank()) {
            return  false;
        }
        
        Jugador jd = null;

        try{
            if ("DELANTERO".equalsIgnoreCase(posicion)) {
                if (posicionamiento < 1 || posicionamiento > 99 || potenciaDeTiro < 1 || potenciaDeTiro > 99) {
                    return  false;
                }

                jd = new Delantero(id_jugador, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, posicionamiento, potenciaDeTiro);
            
            }else if ("MEDIOCAMPO".equalsIgnoreCase(posicion)) {
                if (vision_de_campo < 1 || vision_de_campo > 99 || controlDeBalon < 1 || controlDeBalon > 99) {
                    return  false;
                }
                jd = new Mediocampo(id_jugador, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, vision_de_campo, controlDeBalon);

            }else if ("DEFENSOR".equalsIgnoreCase(posicion)) {
                if (defensa < 1 || defensa > 99 || marcaje < 1 || marcaje > 99) {
                    return  false;
                }

                jd = new Defensor(id_jugador, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, defensa, marcaje);

            }else if ("PORTERO".equalsIgnoreCase(posicion)) {
                if (reflejos < 1 || reflejos > 99 || atajada < 1 || atajada > 99) {
                    return  false;
                }
                jd = new Portero(id_jugador, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, reflejos, atajada);

            }


            if (jd == null){
                return false;
            }

            return  dao.actualizar(jd);

        } catch (Exception e) {
            System.out.println("Error al intentar Actualizar las estadisticas del Jugador : " + e.getMessage());
            return  false;
        }
    }



    public  boolean posicionValidada(String posicion){
        if (posicion == null || posicion.isBlank()) {
            return  false;
        }

        return  posicion.equalsIgnoreCase("DELANTERO") || posicion.equalsIgnoreCase("DEFENSOR") 
        || posicion.equalsIgnoreCase("MEDIOCAMPO") || posicion.equalsIgnoreCase("PORTERO");
    }


    public List<Jugador> filtrarPorPosicion(String posicion){

        if (!posicionValidada(posicion)) {
            return new ArrayList<>();
        }

        return  dao.listarPorPosicion(posicion);
        
    }



    public List<Jugador> obtenerDatosJugadores(){
        return dao.obtenerJugadores();
    }


    
    public boolean eliminarJugador(int id){
        if (id < 1) {
            return  false;
        }
        return dao.eliminarJugador(id);
    }
    
}
