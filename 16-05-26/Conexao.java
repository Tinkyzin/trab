package cadastro.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utilitário de conexão com o banco de dados MySQL.
 * Altere URL, USER e PASSWORD conforme seu ambiente.
 */
public class Conexao {

    private static final String URL      = "jdbc:mysql://localhost:3306/cadastro_clientes?useSSL=false&serverTimezone=America/Sao_Paulo";
    private static final String USER     = "root";
    private static final String PASSWORD = "sua_senha";

    public static Connection getConexao() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL não encontrado. Adicione o JAR ao classpath.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
