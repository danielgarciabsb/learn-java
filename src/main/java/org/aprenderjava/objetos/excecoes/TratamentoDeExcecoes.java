package org.aprenderjava.objetos.excecoes;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.List;

/** Usa exceções para distinguir conteúdo inválido de falhas de I/O. */
public final class TratamentoDeExcecoes {

    private TratamentoDeExcecoes() {
    }

    /**
     * Lê e interpreta a primeira linha, assumindo a responsabilidade pelo Reader.
     *
     * @param origem recurso de leitura a fechar
     * @return inteiro lido
     * @throws IOException se a leitura ou o fechamento falhar
     * @throws DadoInvalido se o conteúdo não representar um inteiro
     */
    public static int lerInteiro(Reader origem) throws IOException, DadoInvalido {
        try (var leitor = new BufferedReader(origem)) {
            String linha = leitor.readLine();
            try {
                return Integer.parseInt(linha);
            } catch (NumberFormatException erro) {
                throw new DadoInvalido(erro);
            }
        }
    }

    /**
     * Reúne a mensagem principal e a do fechamento.
     *
     * @return mensagem principal seguida da mensagem suprimida
     */
    public static List<String> mostrarErrosSuprimidos() {
        try (AutoCloseable recurso = () -> { throw new IOException("fechamento"); }) {
            throw new IOException("leitura");
        } catch (Exception erro) {
            return List.of(erro.getMessage(), erro.getSuppressed()[0].getMessage());
        }
    }

    /** Exceção checked que sinaliza um inteiro inválido na fonte. */
    public static final class DadoInvalido extends Exception {
        private DadoInvalido(Throwable causa) {
            super("O conteúdo não representa um inteiro", causa);
        }
    }
}
