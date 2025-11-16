package com.empresa.prueba;

import com.empresa.util.ConexionPool;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

// Clase para practicar ResultSet, ResultSetMetaData y DatabaseMetaData
public class EmpleadosMetaData {

    public static void main(String[] args) {

        // Obtenemos la conexión del pool
        try (Connection conn = ConexionPool.getConnection()) {

            // --------------------
            // Ejecutar SELECT * FROM empleados
            // --------------------
            String sql = "SELECT * FROM empleados";
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {

                // --------------------
                // Mostrar datos de todos los empleados
                // --------------------
                System.out.println("---- DATOS DE EMPLEADOS ----");
                while (rs.next()) {
                    System.out.println(
                            rs.getInt("id") + " - " +
                                    rs.getString("nombre") + " - " +
                                    rs.getDouble("salario")
                    );
                }

                // --------------------
                // Usar ResultSetMetaData
                // --------------------
                ResultSetMetaData rsmd = rs.getMetaData();
                int numColumnas = rsmd.getColumnCount();
                System.out.println("\nNúmero de columnas: " + numColumnas);

                for (int i = 1; i <= numColumnas; i++) {
                    System.out.println("Columna " + i + ": " + rsmd.getColumnName(i) +
                            " | Tipo: " + rsmd.getColumnTypeName(i));
                }
            }

            // --------------------
            // Usar DatabaseMetaData
            // --------------------
            DatabaseMetaData dbmd = conn.getMetaData();
            System.out.println("\n--- INFORMACIÓN DE LA BASE DE DATOS ---");
            System.out.println("Producto: " + dbmd.getDatabaseProductName());
            System.out.println("Versión: " + dbmd.getDatabaseProductVersion());
            System.out.println("Driver JDBC: " + dbmd.getDriverName());

        } catch (Exception e) {
            System.out.println("Ha habido un error al obtener metadata: " + e.getMessage());
        }
    }
}

