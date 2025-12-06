package org.example;

import org.example.Gato.Gatos;
import org.example.Gato.GatosDAO;
import java.util.List;

import java.awt.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GatosDAO dao= new GatosDAO();
        Gatos gato1 = new Gatos("paul",25,17.5);

        //dao.guardarGatos(gato1);


        // Mostrando los gatos
        List<Gatos> listandoGato = dao.listarGato();

        for (Gatos miProducto: listandoGato){
            System.out.println(miProducto);
        }
        List<Gatos> misGatos = dao.listarGato();

        System.out.println("usando forEach moderno");
        listandoGato.forEach(System.out::println);

        // eliminando productos
       // dao.eliminarGatos(2);



        // actualizando productos
        Gatos gatoActualizar1 = new Gatos(1,"mauricio",20,50.5);
        dao.actualizarGatos(gatoActualizar1);


    }

}