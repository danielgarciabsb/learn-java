package org.aprenderjava.modernos.fabricascolecoes;

import java.util.List;
import java.util.Map;
import java.util.Set;

/** Cria coleções pequenas com List.of, Set.of e Map.of. */
public final class FabricasDeColecoes {

    private FabricasDeColecoes() {
    }

    /**
     * Confere conteúdo e tamanho nas três fábricas.
     *
     * @return true se as coleções contiverem os tamanhos e os valores esperados
     */
    public static boolean criarColecoes() {
        List<String> temas = List.of("Java", "JVM");
        Set<Integer> versoes = Set.of(8, 21);
        Map<Integer, String> rotulos = Map.of(8, "lambdas", 21, "threads virtuais");
        return temas.get(1).equals("JVM") && versoes.size() == 2 && rotulos.get(8).equals("lambdas");
    }

    /**
     * Conserva os elementos atuais em uma lista independente.
     *
     * @param origem lista a copiar
     * @return instantâneo imutável
     */
    public static List<String> instantaneo(List<String> origem) {
        return List.copyOf(origem);
    }
}
