package org.aprenderjava.apis.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

/** Executa SQL parametrizado e agrupa alterações em uma transação JDBC. */
public final class ConsultasJdbc {

    private ConsultasJdbc() {
    }

    /**
     * Insere um tema com valores parametrizados.
     *
     * @param conexao conexão aberta
     * @param id identificador único
     * @param nome nome do tema
     * @throws SQLException se a inserção falhar
     */
    public static void inserir(Connection conexao, int id, String nome) throws SQLException {
        try (PreparedStatement stmt = conexao.prepareStatement("INSERT INTO tema(id, nome) VALUES (?, ?)")) {
            stmt.setInt(1, id);
            stmt.setString(2, nome);
            stmt.executeUpdate();
        }
    }

    /**
     * Consulta o nome de um tema pelo identificador.
     *
     * @param conexao conexão aberta
     * @param id identificador a consultar
     * @return nome, se encontrado
     * @throws SQLException se a consulta falhar
     */
    public static Optional<String> buscar(Connection conexao, int id) throws SQLException {
        try (PreparedStatement stmt = conexao.prepareStatement("SELECT nome FROM tema WHERE id = ?")) {
            stmt.setInt(1, id);
            try (ResultSet linhas = stmt.executeQuery()) {
                return linhas.next() ? Optional.of(linhas.getString("nome")) : Optional.empty();
            }
        }
    }

    /**
     * Insere dois temas em uma única transação de uma conexão com autocommit.
     *
     * @param conexao conexão com autocommit ativo
     * @param primeiro identificador do tema Java
     * @param segundo identificador do tema JDBC
     * @throws IllegalStateException se a conexão não estiver em autocommit
     * @throws SQLException se alguma operação JDBC falhar
     */
    public static void inserirDois(Connection conexao, int primeiro, int segundo) throws SQLException {
        if (!conexao.getAutoCommit()) {
            throw new IllegalStateException("O exemplo exige uma conexão em autocommit");
        }
        conexao.setAutoCommit(false);
        try {
            inserir(conexao, primeiro, "Java");
            inserir(conexao, segundo, "JDBC");
            conexao.commit();
        } catch (SQLException erro) {
            try {
                conexao.rollback();
            } catch (SQLException falhaRollback) {
                erro.addSuppressed(falhaRollback);
                // Restaurar autocommit neste estado poderia confirmar escritas parciais.
                throw erro;
            }
            try {
                conexao.setAutoCommit(true);
            } catch (SQLException falhaRestauracao) {
                erro.addSuppressed(falhaRestauracao);
            }
            throw erro;
        }
        conexao.setAutoCommit(true);
    }
}
