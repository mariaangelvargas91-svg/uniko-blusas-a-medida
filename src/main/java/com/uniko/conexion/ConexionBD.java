package com.uniko.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Gestiona la conexión JDBC con la base de datos MySQL de Uniko.
 */
public class ConexionBD {

    private static final String URL_BD =
            "jdbc:mysql://localhost:3306/uniko_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    // CAMBIAR por la contraseña de tu MySQL
    private static final String CLAVE = "tu_contraseña";

    private ConexionBD() { }

    /**
     * Abre una nueva conexión a la base de datos.
     *
     * @return conexión activa
     * @throws SQLException si no se puede conectar
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL_BD, USUARIO, CLAVE);
    }
}
