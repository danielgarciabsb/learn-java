package org.aprenderjava.apis.jdbc;

import org.junit.jupiter.api.Test;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.apis.jdbc.ConsultasJdbc.*;

/** Verifica os resultados do capítulo de JDBC, parâmetros e transações. */
class ConsultasJdbcTest {

    /** Fecha a base isolada quando o teste encerra a conexão. */
    private static Connection novaBase() throws SQLException {
        Connection conexao = DriverManager.getConnection("jdbc:h2:mem:");
        try (var stmt = conexao.createStatement()) {
            stmt.executeUpdate("CREATE TABLE tema(id INT PRIMARY KEY, nome VARCHAR(50) NOT NULL)");
            return conexao;
        } catch (SQLException erro) {
            try {
                conexao.close();
            } catch (SQLException falhaFechamento) {
                erro.addSuppressed(falhaFechamento);
            }
            throw erro;
        }
    }

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws SQLException {
        try (var conexao = novaBase()) {
            inserir(conexao, 1, "Java");
            assertEquals(Optional.of("Java"), buscar(conexao, 1));
            assertEquals(Optional.empty(), buscar(conexao, 2));
        }
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws SQLException {
        try (var conexao = novaBase()) {
            assertThrows(SQLException.class, () -> inserirDois(conexao, 1, 1));
            assertTrue(conexao.getAutoCommit());
            assertEquals(Optional.empty(), buscar(conexao, 1));
            inserirDois(conexao, 1, 2);
            assertEquals(Optional.of("Java"), buscar(conexao, 1));
            assertEquals(Optional.of("JDBC"), buscar(conexao, 2));
        }
    }
}
