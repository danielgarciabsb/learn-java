package org.aprenderjava.padroes.estruturais.composite;

import java.util.List;

/** Trata aulas e grupos de aulas através da mesma interface. */
public final class Composite {

    private Composite() {
    }

    /**
     * Soma a duração de duas folhas.
     *
     * @return soma da duração das duas aulas
     */
    public static int somarAulas() {
        return new Grupo(List.of(new Aula(10), new Aula(20))).minutos();
    }

    /**
     * Calcula a duração de uma composição aninhada.
     *
     * @return duração do grupo, incluindo seus descendentes
     */
    public static int somarGrupos() {
        Grupo interno = new Grupo(List.of(new Aula(10), new Aula(20)));
        return new Grupo(List.of(new Aula(5), interno)).minutos();
    }

    /** Operação uniforme para folhas e grupos. */
    private interface Item {
        int minutos();
    }

    /** Folha com sua própria duração. */
    private record Aula(int minutos) implements Item {
    }

    /** Composite que delega a operação aos seus filhos. */
    private record Grupo(List<Item> filhos) implements Item {
        @Override
        public int minutos() {
            return filhos.stream().mapToInt(Item::minutos).sum();
        }
    }
}
