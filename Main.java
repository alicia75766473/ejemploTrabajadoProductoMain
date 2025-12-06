package crudmysql;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //
        System.out.println("Estoy intentando conectar a la DB");
        try {
            Connection conectar = conectarDB.obtenerConexion();
            System.out.println("La conexion a la DB es correcta");
        } catch (SQLException e) {
            System.out.println("Error encontrado en: " + e.getMessage());
        }
        //system.out.print
        ProductoDAD dao = new ProductoDAD();
        Producto producto1 = new Producto(1,"limonada",8,2);
        // dao.guardaProducto
        List<Producto>listandoProducto = dao.ListarProducto();

        for (Producto miProducto: listandoProducto){
            System.out.println(miProducto);
        }
        ///
        System.out.println("usando forEach moderno");
        listandoProducto.forEach(System.out::println);
    }
}







