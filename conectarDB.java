package crudmysql;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.SQLException;

public class conectarDB {
    private static final String URL ="jdbc:mysql://localhost:3306/ventas";
    private static final String USERNAME ="root";
    private static final String PASSWORD ="";

//Creamos el metodo para conectar a la DB
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);

    }
}

