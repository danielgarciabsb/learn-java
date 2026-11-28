package org.aprenderjava.funcional.streams;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.LongStream;

/** Combina transformações preguiçosas, agrupamento e reduções. */
public final class Pipelines {

    private Pipelines() {
    }

    /**
     * Conta palavras por comprimento usando um collector.
     *
     * @param palavras dados a agrupar
     * @return comprimento associado à sua contagem
     */
    public static Map<Integer, Long> agruparPorTamanho(List<String> palavras) {
        return palavras.stream().collect(Collectors.groupingBy(String::length, Collectors.counting()));
    }

    /**
     * Reduz os quadrados de uma sequência em paralelo.
     *
     * @return soma dos quadrados de 1 a 4
     */
    public static long somarQuadrados() {
        return LongStream.rangeClosed(1, 4).parallel().map(n -> n * n).sum();
    }

    /**
     * Normaliza, remove vazios e mantém somente a primeira ocorrência.
     *
     * @param palavras entradas a limpar
     * @return palavras distintas em ordem de encontro
     */
    public static List<String> normalizar(List<String> palavras) {
        return palavras.stream()
                .map(String::trim)
                .filter(palavra -> !palavra.isEmpty())
                .map(palavra -> palavra.toLowerCase(Locale.ROOT))
                .distinct()
                .collect(Collectors.toList());
    }
}
