package org.aprenderjava.funcional.lambdas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/** Modela funções como valores com interfaces funcionais do Java 8. */
public final class Lambdas {

    private Lambdas() {
    }

    /**
     * Aplica um predicado e uma função via referência a método.
     *
     * @return descrições das palavras que começam por j
     */
    public static List<String> filtrar() {
        Predicate<String> comJ = palavra -> palavra.startsWith("j");
        Function<String, Integer> medir = String::length;
        return Arrays.asList("java", "io", "jdk").stream()
                .filter(comJ)
                .map(palavra -> palavra + " tem " + medir.apply(palavra))
                .collect(Collectors.toList());
    }

    /**
     * Ordena uma cópia por comprimento mantendo a ordem nos empates.
     *
     * @param palavras textos originais
     * @return cópia ordenada
     */
    public static List<String> porComprimento(List<String> palavras) {
        List<String> copia = new ArrayList<>(palavras);
        copia.sort(Comparator.comparingInt(String::length));
        return copia;
    }
}
