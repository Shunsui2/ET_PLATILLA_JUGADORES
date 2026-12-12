import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClubesDao {
    public ArrayList<Club> listarClubes() {
        ArrayList<Club> lista = new ArrayList<>();
        
        String sql = "SELETC * FROM  CLUBES";

        try (Connection conexion = ConexionDB.obtenerConexion();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while (rs.next()) {
                int id = rs.getInt("ID_CLUBES");
                String nombre = rs.getString("NOMBRE");
                double presupuesto = rs.getDouble("PRESUPUESTO");
                
                Club club = new Club(id,nombre,presupuesto);
            
                lista.add(club);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al listar:"+ e.getMessage());
        }

        return lista;

    }
 
}
