package org.aprenderjava.modernos.patternmatching;

import java.util.Objects;

/** Decompõe records em um switch com padrões aninhados. */
public final class PadroesEstruturais {

    private PadroesEstruturais() {
    }

    /**
     * Combina padrões de records, guarda e tratamento de ausência.
     *
     * @param item valor da hierarquia, possivelmente ausente
     * @return descrição legível do item
     */
    public static String descrever(Item item) {
        return switch (item) {
            case Aula(String tema, int minutos) -> tema + " (" + minutos + " min)";
            case Grupo(Aula(String tema, int minutos)) when minutos > 0 ->
                    "grupo: " + tema + " (" + minutos + " min)";
            case Grupo(Aula aula) -> "grupo vazio";
            case null -> "sem item";
        };
    }

    /** Conjunto fechado de itens aceitos pelo switch. */
    public sealed interface Item permits Aula, Grupo {
    }

    /**
     * Item de duração fixa.
     *
     * @param tema nome da aula
     * @param minutos duração da aula
     */
    public record Aula(String tema, int minutos) implements Item {
    }

    /**
     * Item que agrega uma aula inicial.
     *
     * @param primeira primeira aula do grupo
     */
    public record Grupo(Aula primeira) implements Item {
        /** Garante que o padrão aninhado sempre tenha uma aula para decompor. */
        public Grupo {
            Objects.requireNonNull(primeira, "primeira");
        }
    }
}
