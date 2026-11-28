package org.aprenderjava.dados.grafos;

import java.util.ArrayDeque;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Percorre um grafo com lista de adjacências por largura e por profundidade. */
public final class PercursosEmGrafos {

    private PercursosEmGrafos() {
    }

    /**
     * Enumera vértices usando uma fila.
     *
     * @return vértices na ordem de visita por largura
     */
    public static List<String> emLargura() {
        var fila = new ArrayDeque<String>();
        Set<String> vistos = new LinkedHashSet<>();
        fila.add("A");
        vistos.add("A");
        while (!fila.isEmpty()) {
            String atual = fila.removeFirst();
            for (String vizinho : GRAFO.get(atual)) {
                if (vistos.add(vizinho)) {
                    fila.addLast(vizinho);
                }
            }
        }
        return List.copyOf(vistos);
    }

    /**
     * Enumera vértices usando chamadas recursivas.
     *
     * @return vértices na ordem de visita em profundidade
     */
    public static List<String> emProfundidade() {
        Set<String> vistos = new LinkedHashSet<>();
        visitar("A", vistos);
        return List.copyOf(vistos);
    }

    private static final Map<String, List<String>> GRAFO = Map.of(
            "A", List.of("B", "C"), "B", List.of("D"),
            "C", List.of("B"), "D", List.of("A"));

    /** Processa a primeira visita antes de seguir pelas arestas de saída. */
    private static void visitar(String atual, Set<String> vistos) {
        if (vistos.add(atual)) {
            for (String vizinho : GRAFO.get(atual)) {
                visitar(vizinho, vistos);
            }
        }
    }
}
