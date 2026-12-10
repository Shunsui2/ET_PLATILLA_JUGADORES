import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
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

    public void agregarJugadores(Jugador jugador){
        String sql = "INSERT INTO JUGADORES "+ "(NOMBRE, EDAD, VELOCIDAD, PASE, DEFINICION, "+ "RESISTENCIA, NUMERO_CAMISETA, CAPITAN, POSICION, " + "POSICIONAMIENTO, VISION_DE_CAMPO, DEFENSA, "+ "REFLEJOS, ATAJADA) "+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try(Connection conexion = Conexion.Conectar();
            PreparedStatement ps = conexion.prepareStatement(sql)){
            
            cargarDatos(ps, jugador);

            ps.setInt(15, jugador.getid());

            ps.executeUpdate();
        } catch (SQLException e ) {
            System.out.println("error al actualizar:" + e.getMessage());
        }
    }

    public void eliminarJugador(int id){
        String sql = "DELETE FROM JUGADORES WHERE ID_JUGADOR = ?";


        try (Connection conexion = Conexion.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql)){

                ps.setInt(1, id);

                ps.executeUpdate();
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
        }
    }

    public void cargarDatos(PreparedStatement ps, Jugador jugador) throws SQLException{
        ps.setString(1, jugador.getNombre());
        ps.setInt(2, jugador.getEdad());
        ps.setInt(3, jugador.getVelocidad());
        ps.setInt(4, jugador.getPase());
        ps.setInt(5, jugador.getDefinicion());
        ps.setInt(6, jugador.getResistencia());
        ps.setInt(7, jugador.getNumeroCamiseta());
        ps.setString(8, jugador.isCapitan() ? "S" : "N");
        ps.setString(9, jugador.posicion());

        ps.setNull(10, Types.NUMERIC);
        ps.setNull(11, Types.NUMERIC);
        ps.setNull(12, Types.NUMERIC);
        ps.setNull(13, Types.NUMERIC);
        ps.setNull(14, Types.NUMERIC);

        if(jugador instanceof Delantero d ){
            ps.setInt(10, d.getPosicionamiento());
        } else if (jugador instanceof Mediocampo m) {
            ps.setInt(11, m.getVisionDeCampo());
        } else if (jugador instanceof Defensor de) {
            ps.setInt(12, de.getDefensa());
        } else if (jugador instanceof Portero p) {
            ps.setInt(13, p.getReflejos());
            ps.setInt(14, p.getAtajada());

        }

    }
}