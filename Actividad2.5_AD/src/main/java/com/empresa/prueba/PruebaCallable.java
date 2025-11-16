package com.empresa.prueba;

import com.empresa.util.ConexionPool;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Types;

public class PruebaCallable {

    public static void main(String[] args) {

        try (Connection conn = ConexionPool.getConnection()) {

            // --------------------
            // Llamar al procedimiento incrementar_salario
            // --------------------
            String sql = "{ CALL incrementar_salario(?, ?, ?) }";
            try (CallableStatement cs = conn.prepareCall(sql)) {

                // Parámetros de entrada
                cs.setInt(1, 2);            // id del empleado
                cs.setDouble(2, 500.00);    // incremento salarial

                // Parámetro de salida
                cs.registerOutParameter(3, Types.DECIMAL);

                // Ejecutamos el procedimiento
                cs.execute();

                // Obtenemos el nuevo salario
                double nuevoSalario = cs.getDouble(3);
                System.out.println("Nuevo salario del empleado: " + nuevoSalario);
            }

        } catch (Exception e) {
            System.out.println("Error al llamar al procedimiento: " + e.getMessage());
        }
    }
}
