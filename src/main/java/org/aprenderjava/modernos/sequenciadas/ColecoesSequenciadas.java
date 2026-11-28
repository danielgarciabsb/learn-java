package org.aprenderjava.modernos.sequenciadas;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SequencedCollection;
import java.util.SequencedMap;
import java.util.SequencedSet;

/** Usa a mesma API para obter extremos e inverter a ordem de encontro. */
public final class ColecoesSequenciadas {

    private ColecoesSequenciadas() {
    }

    /**
     * Combina extremos de lista, conjunto e mapa sequenciados.
     *
     * @return primeiro item da lista, último do conjunto e valor da última entrada do mapa
     */
    public static List<String> lerExtremos() {
        SequencedCollection<String> lista = List.of("Java", "JVM");
        SequencedSet<String> conjunto = new LinkedHashSet<>(lista);
        SequencedMap<Integer, String> versoes = new LinkedHashMap<>();
        versoes.putLast(8, "lambdas");
        versoes.putLast(21, "virtuais");
        return List.of(lista.getFirst(), conjunto.getLast(), versoes.lastEntry().getValue());
    }

    /**
     * Altera a origem depois de criar a vista invertida.
     *
     * @return instantâneo da vista reversa após a alteração
     */
    public static List<String> observarVistaReversa() {
        var temas = new ArrayList<>(List.of("Java"));
        List<String> invertida = temas.reversed();
        temas.addLast("JVM");
        return List.copyOf(invertida);
    }
}
