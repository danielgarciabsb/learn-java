package org.aprenderjava.padroes.criacionais.builder;

/** Constrói uma configuração em etapas e valida a montagem no fim. */
public final class Builder {

    private Builder() {
    }

    /**
     * Constrói uma consulta com o limite padrão.
     *
     * @return consulta com o limite padrão
     */
    public static Consulta consultaPadrao() {
        return new Montador("cursos").construir();
    }

    /**
     * Constrói uma consulta de 25 itens.
     *
     * @return consulta com o limite de 25 itens
     */
    public static Consulta consultaPersonalizada() {
        return new Montador("cursos").limite(25).construir();
    }

    /**
     * Produto imutável do Builder.
     *
     * @param nome nome da consulta
     * @param limite número máximo de resultados
     */
    public record Consulta(String nome, int limite) {
        /** Valida o nome e o limite de qualquer consulta. */
        public Consulta {
            if (nome == null || nome.isBlank() || limite <= 0) {
                throw new IllegalArgumentException("Informe nome e limite positivo");
            }
        }
    }

    /** Acumula opções de construção de uma consulta. */
    static final class Montador {
        private final String nome;
        private int limite = 10;

        Montador(String nome) {
            this.nome = nome;
        }

        /** Ajusta o limite mantendo o mesmo montador para a próxima etapa. */
        Montador limite(int novoLimite) {
            limite = novoLimite;
            return this;
        }

        /** Entrega um instantâneo validado das opções. */
        Consulta construir() {
            return new Consulta(nome, limite);
        }
    }
}
