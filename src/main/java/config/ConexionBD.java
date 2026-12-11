package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//Aqui vamos a gestionar la conexion JDBC hacia la BD : La_Cosecha_Sana en Mysql

public class ConexionBD {
    //Aqui es la URLde conexion local hacia Mysql en el puerto 3306
    private static final String URL = "jdbc:mysql://localhost:3306/La_Cosecha_Sana?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String CONTRASEÑA = "LunaPaloma90";

    // Esto abre y devuelve una nueva conexion activa con la base de datos.
    // Quien llame este metodo maneja o propaga la SQLExpecion

    public static Connection obtenerConexion() throws SQLException{
        return DriverManager.getConnection(URL, USUARIO, CONTRASEÑA);
    }
}
