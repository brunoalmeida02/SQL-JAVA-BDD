package br.com.sistema;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    public static void main(String[] args) {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sistema",
                "root",
                "Bruno123!"
            );

            System.out.println("Conectado com sucesso!");
            conn.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
