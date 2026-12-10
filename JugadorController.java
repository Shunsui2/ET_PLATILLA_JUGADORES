import java.util.ArrayList;
/// importar jugadorDAO

public class JugadorController {

    private JugadorDAO jugadorDAO;

    public JugadorController(){
        this.jugadorDAO = new JugadorDAO();
    }

    public boolean registrarJugador(InsertarDATOS){
        return true;
    }
    /// aca falta el metodo q devuelve a los peruanos estos
    public ArrayList<JugadorDAO> obtenerJugadores(){
        return JugadorDAO.listarJugadores();
    }


    public boolean actualizarJugador(){
        return true;
    }


    public boolean eliminarJugador(int id, demasdatosdeljugador){
        if (id < 0){
            return false;
        }
        return jugadorDAO.eliminarJugador(id);
    }

}

