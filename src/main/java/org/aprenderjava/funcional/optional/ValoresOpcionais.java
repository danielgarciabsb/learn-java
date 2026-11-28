package org.aprenderjava.funcional.optional;

import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;

/** Representa a ausência de um resultado de forma explícita. */
public final class ValoresOpcionais {

    private ValoresOpcionais() {
    }

    /**
     * Normaliza um texto não vazio e preserva a ausência.
     *
     * @param entrada texto possivelmente nulo
     * @return rótulo normalizado ou vazio
     */
    public static Optional<String> rotulo(String entrada) {
        return Optional.ofNullable(entrada)
                .map(String::trim)
                .filter(texto -> !texto.isEmpty())
                .map(texto -> texto.toUpperCase(Locale.ROOT));
    }

    /**
     * Usa o fornecedor apenas quando o rótulo estiver ausente.
     *
     * @param entrada texto a normalizar
     * @param padrao fornecedor do rótulo padrão
     * @return rótulo escolhido
     */
    public static String rotuloOuPadrao(String entrada, Supplier<String> padrao) {
        return rotulo(entrada).orElseGet(padrao);
    }
}
