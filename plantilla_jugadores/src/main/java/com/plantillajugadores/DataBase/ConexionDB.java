package com.plantillajugadores.DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String url = "jdbc:oracle:thin:@//localhost:1521/FREEPDB1";

    private static final String user = "usuario_desarrollador";
    private static final String password = "mejiropalmer4ever";

    public static Connection getConexion() throws SQLException{
        return DriverManager.getConnection(url , user , password); 
    }

    public static void main(String[] args) {
        try (Connection conn = getConexion()){
            System.out.println("CONEXION ESTABLECIDA CON EXITO ");
        } catch (SQLException e) {
            System.out.println("Error al Intentar Conectar :   " + e.getMessage());
        }
    }
}
