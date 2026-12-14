package com.plantillajugadores.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import com.plantillajugadores.DataBase.ConexionDB;
import com.plantillajugadores.Model.Defensor;
import com.plantillajugadores.Model.Delantero;
import com.plantillajugadores.Model.Jugador;
import com.plantillajugadores.Model.Mediocampo;
import com.plantillajugadores.Model.Portero;

public class JugadorDAO {
     
    public List<Jugador>  obtenerJugadores(){
        List<Jugador> lista_jugadores = new ArrayList<>();
        String sql = "SELECT * FROM jugadores" ;

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            
                while (rs.next()) {
                    Jugador jd = crearJugador(rs);
                
                    if (jd != null) {
                        lista_jugadores.add(jd);
                    }
                }
        } catch (SQLException e) {
            System.out.println("Error al intentar Obtener Los datos :  " + e.getMessage());
            e.printStackTrace();
        }

        return lista_jugadores;
    }    

  
    public boolean agregarJugador(Jugador jd){
        String sql = "INSERT INTO jugadores (posicion , nombre , edad , velocidad , pase , definicion , resistencia , numero_camiseta , capitan , id_club, estado, " + "posicionamiento, potencia_tiro, vision_de_campo, control_balon, defensa, marcaje, reflejos, atajada) "
        + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? , ?)";  
        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){
            
                ps.setString(1, jd.getPosicion());
                ps.setString(2, jd.getNombre());
                ps.setInt(3, jd.getEdad());
                ps.setInt(4, jd.getVelocidad());
                ps.setInt(5, jd.getPase());
                ps.setInt(6, jd.getDefinicion());
                ps.setInt(7, jd.getResistencia());
                ps.setInt(8, jd.getNumeroCamiseta());
                ps.setString(9, jd.isCapitan() ? "S" : "N");
                ps.setInt(10, jd.getClub());
                ps.setString(11, jd.getEstado());


                if (jd instanceof Delantero del) {
                    ps.setInt(12, del.getPosicionamiento());
                    ps.setInt(13, del.getPotenciaDeTiro());
                    ps.setNull(14, Types.INTEGER);
                    ps.setNull(15, Types.INTEGER);
                    ps.setNull(16, Types.INTEGER);
                    ps.setNull(17, Types.INTEGER);
                    ps.setNull(18, Types.INTEGER);
                    ps.setNull(19, Types.INTEGER);
                
                }else if (jd instanceof Mediocampo md) {
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13,Types.INTEGER);
                    ps.setInt(14, md.getVisionDeCampo());
                    ps.setInt(15, md.getControlDeBalon());
                    ps.setNull(16, Types.INTEGER);
                    ps.setNull(17, Types.INTEGER);
                    ps.setNull(18, Types.INTEGER);
                    ps.setNull(19, Types.INTEGER);


                }else if (jd instanceof Defensor df) {
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13,Types.INTEGER);
                    ps.setNull(14, Types.INTEGER);
                    ps.setNull(15, Types.INTEGER);
                    ps.setInt(16, df.getDefensa());
                    ps.setInt(17, df.getMarcaje());
                    ps.setNull(18, Types.INTEGER);
                    ps.setNull(19, Types.INTEGER);;

                }else if (jd instanceof Portero por) {
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13,Types.INTEGER);
                    ps.setNull(14, Types.INTEGER);
                    ps.setNull(15, Types.INTEGER);
                    ps.setNull(16, Types.INTEGER);
                    ps.setNull(17, Types.INTEGER);
                    ps.setInt(18, por.getReflejos());
                    ps.setInt(19, por.getAtajada());
                }

                return  ps.executeUpdate() > 0 ;
        } catch (SQLException e) {
            System.out.println("Error al intentar Agregar Al Jugador" + e.getMessage());
            return  false;
        }
    }


    public boolean actualizar(Jugador jd){
        String sql = "UPDATE jugadores SET posicion = ? , nombre = ? , edad = ? , velocidad = ? , pase = ? , definicion = ? , resistencia = ?  , numero_camiseta = ? , capitan = ? , id_club = ?, estado = ? ," 
        + "posicionamiento = ?, potencia_tiro = ? ,  vision_de_campo = ? , control_balon = ? , defensa = ? , marcaje = ?, reflejos = ? , atajada = ? " + "WHERE id_jugador = ? ";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){
            
                ps.setString(1, jd.getPosicion());
                ps.setString(2, jd.getNombre());
                ps.setInt(3, jd.getEdad());
                ps.setInt(4, jd.getVelocidad());
                ps.setInt(5, jd.getPase());
                ps.setInt(6, jd.getDefinicion());
                ps.setInt(7, jd.getResistencia());
                ps.setInt(8, jd.getNumeroCamiseta());
                ps.setString(9, jd.isCapitan() ? "S" : "N");
                ps.setInt(10, jd.getClub());
                ps.setString(11, jd.getEstado());


                if (jd instanceof Delantero del) {
                    ps.setInt(12, del.getPosicionamiento());
                    ps.setInt(13, del.getPotenciaDeTiro());
                    ps.setNull(14, Types.INTEGER);
                    ps.setNull(15, Types.INTEGER);
                    ps.setNull(16, Types.INTEGER);
                    ps.setNull(17, Types.INTEGER);
                    ps.setNull(18, Types.INTEGER);
                    ps.setNull(19, Types.INTEGER);
                
                }else if (jd instanceof Mediocampo md) {
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13,Types.INTEGER);
                    ps.setInt(14, md.getVisionDeCampo());
                    ps.setInt(15, md.getControlDeBalon());
                    ps.setNull(16, Types.INTEGER);
                    ps.setNull(17, Types.INTEGER);
                    ps.setNull(18, Types.INTEGER);
                    ps.setNull(19, Types.INTEGER);


                }else if (jd instanceof Defensor df) {
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13,Types.INTEGER);
                    ps.setNull(14, Types.INTEGER);
                    ps.setNull(15, Types.INTEGER);
                    ps.setInt(16, df.getDefensa());
                    ps.setInt(17, df.getMarcaje());
                    ps.setNull(18, Types.INTEGER);
                    ps.setNull(19, Types.INTEGER);;

                }else if (jd instanceof Portero por) {
                    ps.setNull(12, Types.INTEGER);
                    ps.setNull(13,Types.INTEGER);
                    ps.setNull(14, Types.INTEGER);
                    ps.setNull(15, Types.INTEGER);
                    ps.setNull(16, Types.INTEGER);
                    ps.setNull(17, Types.INTEGER);
                    ps.setInt(18, por.getReflejos());
                    ps.setInt(19, por.getAtajada());
                }
     
                
                ps.setInt(20, jd.getId());

                
                return  ps.executeUpdate() > 0 ;

            } catch (SQLException e){
                System.out.println("Error al intentar Actualizar Al Jugador" + e.getMessage());
                return  false;
            }
    }


    public boolean eliminarJugador(int id){
        String sql = "DELETE FROM jugadores WHERE id_jugador = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)){

                ps.setInt(1, id);
                return  ps.executeUpdate() > 0 ;
            
        } catch (SQLException e) {
            System.out.println("Error al intentar eliminar el Jugador :   " + e.getMessage());
            return  false;
        }
    }


    
    public ArrayList<Jugador> listarPorPosicion(String posicion) {

        ArrayList<Jugador> lista = new ArrayList<>();

        String sql = "SELECT * FROM JUGADORES WHERE POSICION = ?";

        try (Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, posicion);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Jugador jd = crearJugador(rs);

                    if (jd != null) {
                        lista.add(jd);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return lista;
    }


    private Jugador crearJugador(ResultSet rs) throws SQLException{

        int id = rs.getInt("id_jugador");
        String pocision = rs.getString("posicion");
        String nombre = rs.getString("nombre");
        int edad = rs.getInt("edad");
        int velocidad = rs.getInt("velocidad");
        int pase = rs.getInt("pase");
        int definicion = rs.getInt("definicion");
        int resistencia = rs.getInt("resistencia");
        int numero_camiseta = rs.getInt("numero_camiseta");
        boolean es_capitan = "S".equalsIgnoreCase(rs.getString("capitan"));
        int id_club = rs.getInt("id_club");
        String estado = rs.getString("estado");

        if ("DELANTERO".equalsIgnoreCase(pocision)) {
            int posicionamiento = rs.getInt("posicionamiento");
            int potencia_tiro = rs.getInt("potencia_tiro");
            
            return  new Delantero(id, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, posicionamiento, potencia_tiro);

        }else if ("MEDIOCAMPO".equalsIgnoreCase(pocision)) {
            int vision_de_campo = rs.getInt("vision_de_campo");
            int control_balon = rs.getInt("control_balon");

            return new Mediocampo(id, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, vision_de_campo, control_balon);

        }else if ("DEFENSOR".equalsIgnoreCase(pocision)) {
            int defensa = rs.getInt("defensa");
            int marcaje = rs.getInt("marcaje");

            return new Defensor(id, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, defensa, marcaje);

        }else if ("PORTERO".equalsIgnoreCase(pocision)) {
            int reflejos = rs.getInt("reflejos");
            int atajada = rs.getInt("atajada");

            return new Portero(id, nombre, edad, velocidad, pase, definicion, resistencia, numero_camiseta, es_capitan, id_club, estado, reflejos, atajada);
        }

        return  null ;
    }


}