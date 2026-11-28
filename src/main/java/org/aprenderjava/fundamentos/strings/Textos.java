package org.aprenderjava.fundamentos.strings;

import java.util.List;

/** Manipula texto e distingue unidades UTF-16 de pontos de código. */
public final class Textos {

    private Textos() {
    }

    /**
     * Conta unidades UTF-16 e pontos de código do mesmo texto.
     *
     * @return contagem em unidades UTF-16 seguida da contagem em pontos de código
     */
    public static List<Integer> medirTexto() {
        String texto = "A😀";
        return List.of(texto.length(), texto.codePointCount(0, texto.length()));
    }

    /**
     * Acumula trechos em StringBuilder.
     *
     * @return texto acumulado
     */
    public static String montarTexto() {
        return new StringBuilder("Java").append(' ').append(21).toString();
    }

    /**
     * Extrai o primeiro ponto de código respeitando pares substitutos.
     *
     * @param texto texto a examinar
     * @return primeiro ponto de código ou a string vazia
     */
    public static String primeiroPontoDeCodigo(String texto) {
        if (texto.isEmpty()) {
            return texto;
        }
        return texto.substring(0, texto.offsetByCodePoints(0, 1));
    }
}
