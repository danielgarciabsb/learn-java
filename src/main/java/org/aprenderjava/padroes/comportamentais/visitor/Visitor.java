package org.aprenderjava.padroes.comportamentais.visitor;

import java.util.List;

/** Acrescenta operações a tipos diferentes usando duplo despacho. */
public final class Visitor {

    private Visitor() {
    }

    /**
     * Combina a duração calculada pelo visitante para cada elemento.
     *
     * @return duração total do roteiro em minutos
     */
    public static int somarDuracao() {
        return roteiro().stream().mapToInt(item -> item.aceitar(new Duracao())).sum();
    }

    /**
     * Aplica outro visitante aos mesmos elementos.
     *
     * @return descrições do roteiro na ordem de seus itens
     */
    public static List<String> listarDescricoes() {
        return roteiro().stream().map(item -> item.aceitar(new Descricao())).toList();
    }

    /** Elemento capaz de receber qualquer operação definida pelo visitante. */
    private interface Item {
        <T> T aceitar(Visitante<T> visitante);
    }

    /** Elemento aula que encaminha ao método específico para Aula. */
    private record Aula(String tema, int minutos) implements Item {
        public <T> T aceitar(Visitante<T> visitante) {
            return visitante.visitar(this);
        }
    }

    /** Elemento questionário que encaminha ao método específico para Questionario. */
    private record Questionario(int perguntas) implements Item {
        public <T> T aceitar(Visitante<T> visitante) {
            return visitante.visitar(this);
        }
    }

    /** Contrato de uma operação com uma sobrecarga por tipo de elemento. */
    private interface Visitante<T> {
        T visitar(Aula aula);
        T visitar(Questionario questionario);
    }

    /** Operação que calcula duração estimada por tipo de item. */
    private static final class Duracao implements Visitante<Integer> {
        public Integer visitar(Aula aula) {
            return aula.minutos();
        }

        public Integer visitar(Questionario questionario) {
            return questionario.perguntas() * 2;
        }
    }

    /** Operação que produz uma descrição didática por tipo. */
    private static final class Descricao implements Visitante<String> {
        public String visitar(Aula aula) {
            return "Aula: " + aula.tema();
        }

        public String visitar(Questionario questionario) {
            return "Perguntas: " + questionario.perguntas();
        }
    }

    /** Fornece a mesma sequência para os dois visitantes. */
    private static List<Item> roteiro() {
        return List.of(new Aula("Java", 10), new Questionario(3));
    }
}
