package crudmysql;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAD {
    public void guardarProducto(Producto producto) {
        String consulta = "INSERT INTO Producto(nombre, precio, cantidad)" + " VALUES(?.?.?)";

        try (Connection conectar = conectarDB.obtenerConexion();
             PreparedStatement statement = conectar.prepareStatement(consulta)
        ) {
            statement.setString(1, producto.getNombre());
            statement.setDouble(2, producto.getPrecio());
            statement.setInt(3, producto.getCantidad());
            int filas = statement.executeUpdate();
            if (filas > 0) {
                System.out.println("Producto creado correctamente");
                }
            } catch(SQLException e){
                System.out.println("Error encontrado en: " + e.getMessage());
            }
        }
        //Listando producto
        public List<Producto> ListarProducto(){
        List<Producto>  misProductosDeLaTabla = new ArrayList<>();

            String Consulta = "select * from producto";


            try (Connection conectar = conectarDB.obtenerConexion();
                 PreparedStatement statement = conectar.prepareStatement(Consulta);
                 ResultSet resultado = statement.executeQuery()
            ){
                while (resultado.next()) {
                    Producto producto = new Producto(
                            resultado.getInt("ID"),
                            resultado.getString("nombre"),
                            resultado.getDouble("precio"),
                            resultado.getInt("cantidad")

                    );
                    misProductosDeLaTabla.add(producto);

                }
            } catch (SQLException e) {
                System.out.println("Error encontrado en: " + e.getMessage());
            }
            return misProductosDeLaTabla;
        }
    }


