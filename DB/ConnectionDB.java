package org.example.DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
        private  static final String URL ="jdbc:mysql://localhost:3306/brucevela03";
        private static final  String USERMANE= "root";
        private static final String PASSWORD="";
        // creamos el metodo para conectar ala DB
        public static Connection obtenerConexion() throws SQLException {
            return DriverManager.getConnection(URL, USERMANE, PASSWORD);
        }
}
