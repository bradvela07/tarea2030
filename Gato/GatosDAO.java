package org.example.Gato;

import org.example.DB.ConnectionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GatosDAO {
    public void guardarGatos(Gatos gatos){
        String consulta = "insert into gatos( nombre,edad,peso)"+" values(?,?,?);";
        try (Connection conectar= ConnectionDB.obtenerConexion();
             PreparedStatement statement = conectar.prepareStatement(consulta)
        ){
            statement.setString(1,gatos.getNombre());
            statement.setInt(2,gatos.getEdad());
            statement.setDouble(3,gatos.getPeso());
            int filas = statement.executeUpdate();
            if (filas>0){
                System.out.println("Producto creado correctamente");
            }


        } catch (SQLException e) {
            System.out.println("error encontrado en: "+e.getMessage());
        }
    }
    // listando los gatos
    public List<Gatos> listarGato(){

        List<Gatos> misGatosDeLaTabla = new ArrayList<>();
        String consulta = "select * from gatos";

        try (Connection conectar = ConnectionDB.obtenerConexion();
             PreparedStatement statement = conectar.prepareStatement(consulta);
             ResultSet resultado = statement.executeQuery()
        ){
            // recorriendo el resultado de la tabla obtenida
            while (resultado.next()){
                Gatos gato = new Gatos(
                        resultado.getInt("id"),
                        resultado.getString("nombre"),
                        resultado.getInt("edad"),
                        resultado.getDouble("peso")
                );
                misGatosDeLaTabla.add(gato);
            }
        } catch (SQLException e) {
            System.out.println("Error encontrado en: "+e.getMessage());
        }
        return misGatosDeLaTabla;
    }
    // eliminar productos
    public void eliminarGatos(int id){

        String consulta = "delete from gatos where id = ?";

        try (Connection conectar = ConnectionDB.obtenerConexion();
             PreparedStatement statement = conectar.prepareStatement(consulta)
        ){
            statement.setInt(1, id);

            int filas = statement.executeUpdate();
            if (filas >0){
                System.out.println("Producto eliminado exitosamente");
            }else {
                System.out.println("No se ha encontrado el producto");
            }

        } catch (SQLException e) {
            System.out.println("Error encontrado en: "+e.getMessage());
        }
    }
    // Actualizar producto
    public void actualizarGatos(Gatos gatos) {

        String consulta = "update gatos set nombre=?, edad = ?, peso = ?" + " where id = ?";

        try (Connection conectar = ConnectionDB.obtenerConexion();
             PreparedStatement statement = conectar.prepareStatement(consulta)
        ) {
            statement.setString(1, gatos.getNombre());
            statement.setInt(2, gatos.getEdad());
            statement.setDouble(3, gatos.getPeso());
            statement.setInt(4, gatos.getId());

            int filas = statement.executeUpdate();
            if (filas > 0) {
                System.out.println("Gato actualizado correctamente");
            } else {
                System.out.println("No existe el gato en la DB");
            }

        } catch (SQLException e) {
            System.out.println("Error encontrado en: " + e.getMessage());
        }
    }
}

