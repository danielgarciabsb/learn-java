package org.aprenderjava.padroes.comportamentais.interpreter;

import java.util.Map;

/** Representa uma gramática pequena como árvore de expressões. */
public final class Interpreter {

    private Interpreter() {
    }

    /**
     * Avalia uma soma com literal e variável.
     *
     * @return resultado da soma
     */
    public static int interpretarSoma() {
        Expressao soma = new Soma(new Literal(2), new Variavel("x"));
        return soma.avaliar(Map.of("x", 3));
    }

    /**
     * Avalia um produto cujo primeiro fator é uma soma.
     *
     * @return resultado do produto
     */
    public static int interpretarProduto() {
        Expressao soma = new Soma(new Literal(2), new Variavel("x"));
        return new Produto(soma, new Literal(4)).avaliar(Map.of("x", 3));
    }

    /** Regra da gramática que pode avaliar um contexto. */
    private interface Expressao {
        int avaliar(Map<String, Integer> variaveis);
    }

    /** Terminal com valor constante. */
    private record Literal(int valor) implements Expressao {
        public int avaliar(Map<String, Integer> variaveis) {
            return valor;
        }
    }

    /** Terminal que consulta um nome no contexto. */
    private record Variavel(String nome) implements Expressao {
        public int avaliar(Map<String, Integer> variaveis) {
            Integer valor = variaveis.get(nome);
            if (valor == null) {
                throw new IllegalArgumentException("Variável ausente: " + nome);
            }
            return valor;
        }
    }

    /** Regra que soma duas expressões. */
    private record Soma(Expressao a, Expressao b) implements Expressao {
        public int avaliar(Map<String, Integer> variaveis) {
            return a.avaliar(variaveis) + b.avaliar(variaveis);
        }
    }

    /** Regra que multiplica duas expressões. */
    private record Produto(Expressao a, Expressao b) implements Expressao {
        public int avaliar(Map<String, Integer> variaveis) {
            return a.avaliar(variaveis) * b.avaliar(variaveis);
        }
    }
}
