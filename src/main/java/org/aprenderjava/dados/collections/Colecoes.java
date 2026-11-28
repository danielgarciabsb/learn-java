package org.aprenderjava.dados.collections;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/** Compara estruturas que representam ordenação, unicidade, associação e prioridade. */
public final class Colecoes {

    private Colecoes() {
    }

    /**
     * Mostra os elementos observáveis em cada estrutura.
     *
     * @return lista original, conjunto, cabeça da fila, topo da pilha e cabeça do heap
     */
    public static List<String> compararEstruturas() {
        List<String> lista = new ArrayList<>(List.of("a", "b", "a"));
        Set<String> unicos = new LinkedHashSet<>(lista);
        Deque<String> fila = new ArrayDeque<>(lista.subList(0, 2));
        Deque<String> pilha = new ArrayDeque<>();
        pilha.push("a");
        pilha.push("b");
        Queue<Integer> prioridades = new PriorityQueue<>(List.of(3, 1, 2));
        return List.of(String.join("", lista), String.join("", unicos),
                fila.removeFirst(), pilha.pop(), prioridades.remove().toString());
    }

    /**
     * Conta palavras em ordem da primeira ocorrência.
     *
     * @param palavras ocorrências a contar
     * @return frequências em ordem de inserção
     */
    public static Map<String, Integer> frequencias(List<String> palavras) {
        Map<String, Integer> contagem = new LinkedHashMap<>();
        for (String palavra : palavras) {
            contagem.merge(palavra, 1, Integer::sum);
        }
        return contagem;
    }
}
