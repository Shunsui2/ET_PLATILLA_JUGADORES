package com.plantillajugadores.Controller;

import java.util.List;

import com.plantillajugadores.DAO.JugadorDAO;
import com.plantillajugadores.Modelo.Jugador;

public class JugadorController {
     
    private JugadorDAO dao ;

    public JugadorController(){
        dao = new JugadorDAO();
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
