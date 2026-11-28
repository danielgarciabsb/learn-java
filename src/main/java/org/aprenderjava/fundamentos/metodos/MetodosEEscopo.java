package org.aprenderjava.fundamentos.metodos;

import java.util.List;

/** Demonstra sobrecarga, parâmetros, escopo local e membros de instância e estáticos. */
public final class MetodosEEscopo {

    private MetodosEEscopo() {
    }

    private static final String PREFIXO = "Java ";

    /**
     * Formata uma versão inteira.
     *
     * @param versao número da versão
     * @return rótulo da versão
     */
    public static String descrever(int versao) {
        return PREFIXO + versao;
    }

    /**
     * Formata uma versão textual.
     *
     * @param versao identificador da versão
     * @return rótulo da versão
     */
    public static String descrever(String versao) {
        return PREFIXO + versao;
    }

    /**
     * Mostra o argumento original e o valor local modificado.
     *
     * @return argumento original seguido do valor retornado
     */
    public static List<Integer> mostrarEscopo() {
        final int contador = 7;
        return List.of(contador, new Incrementador(2).somar(contador));
    }

    /**
     * Percorre os argumentos variáveis como um array.
     *
     * @param valores inteiros a somar
     * @return soma dos argumentos
     */
    public static long somar(int... valores) {
        long total = 0;
        for (int valor : valores) {
            total += valor;
        }
        return total;
    }

    /** Mantém o incremento no estado da instância. */
    private record Incrementador(int passo) {
        /** Ajusta a cópia local do argumento. */
        int somar(int valor) {
            valor += passo;
            return valor;
        }
    }
}
