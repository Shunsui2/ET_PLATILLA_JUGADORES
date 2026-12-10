import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import clases.Defensor;
import clases.Delantero;
import clases.Jugador;
import clases.Mediocampo;
import clases.Portero;

public class JugadorDAO {

    private Jugador crearJugador(ResultSet rs ) throws SQLException{
        int id = rs.getInt("ID_JUGADOR");
        String nombre = rs.getString("NOMBRE");
        int edad = rs.getInt("EDAD");
        int velocidad = rs.getInt("VELOCIDAD");
        int pase = rs.getInt("PASE");
        int definicion = rs.getInt("DEFINICION");
        int resistencia = rs.getInt("RESISTENCIA");
        int numeroCamiseta = rs.getInt("NUMERO_CAMISETA");
        boolean capitan = "S".equals(rs.getString("CAPITAN"));
        String posicion = rs.getString("POSICION");

        switch (posicion) {
            case "DELANTERO":
                return new Delantero(id, nombre, edad, velocidad, pase, definicion, resistencia, resistencia, capitan, numeroCamiseta, rs.getInt("POSICIONAMINETO"));
                
            case "MEDIOCAMPO":
                return  new Mediocampo(id,nombre, edad, velocidad, pase, definicion, numeroCamiseta, capitan, numeroCamiseta, rs.getInt("VISION_DE_CAMPO"));
            
            case "DEFENSOR":
                return  new Defensor(id, nombre, edad, velocidad, pase, definicion, numeroCamiseta, capitan, numeroCamiseta, rs.getInt("DEFENSA"));
            
            case "PORTERO":
                return new Portero(id, nombre, edad, velocidad, pase, definicion, numeroCamiseta, capitan, resistencia, numeroCamiseta, rs.getInt("ATAJADA")); 
        
            default:
                throw new SQLException("Posicion desconocida");
        }
    }

    public ArrayList<Jugador> listarJugadores(){
        ArrayList<Jugador> lista = new ArrayList<>();

        String sql = "SELECT * FROM JUGADORES";

        try (Connection conexion = Conexion.Conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while (rs.next()) {
                    lista.add(crearJugador(rs));
                }
            
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return lista;

    }

    public ArrayList<Jugador> listarPorPosicion(String posicion){
        ArrayList<Jugador> lista = new ArrayList<>();

        String sql = "SELECT * FROM  JUGADORES WHERE POSICION = ?";

        try (Connection conexion = Conexion.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, estado);
            try (ResultSet rs = ps.executeQuery()){

                while (rs.next()) {
                    lista.add(crearJugador(rs));
                }
                
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            return lista;
    }
}
}