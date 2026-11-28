package org.aprenderjava.padroes.estruturais.flyweight;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Compartilha o estado intrínseco de vários objetos leves. */
public final class Flyweight {

    private Flyweight() {
    }

    /**
     * Confirma que ocorrências diferentes usam o mesmo glifo.
     *
     * @return true se as duas ocorrências usarem a mesma instância de glifo
     */
    public static boolean compartilharGlifo() {
        FabricaGlifos fabrica = new FabricaGlifos();
        var primeira = new Ocorrencia(fabrica.obter('J'), 0);
        var segunda = new Ocorrencia(fabrica.obter('J'), 3);
        return primeira.glifo() == segunda.glifo();
    }

    /**
     * Renderiza o mesmo glifo com estados externos distintos.
     *
     * @return rótulos das duas posições
     */
    public static List<String> posicionarGlifo() {
        FabricaGlifos fabrica = new FabricaGlifos();
        Glifo glifo = fabrica.obter('J');
        return List.of(new Ocorrencia(glifo, 0).renderizar(), new Ocorrencia(glifo, 3).renderizar());
    }

    /** Estado intrínseco compartilhável. */
    private record Glifo(char letra) {
    }

    /** Contexto que mantém a posição fora do glifo. */
    private record Ocorrencia(Glifo glifo, int posicao) {
        String renderizar() {
            return glifo.letra() + "@" + posicao;
        }
    }

    /** Reutiliza um glifo por caractere durante o exemplo. */
    private static final class FabricaGlifos {
        private final Map<Character, Glifo> cache = new HashMap<>();

        Glifo obter(char letra) {
            return cache.computeIfAbsent(letra, Glifo::new);
        }
    }
}
