package org.aprenderjava.preview.semnome;

import java.util.List;

/** Descarta dados com o identificador reservado sublinhado. */
public final class PadroesSemNome {

    private PadroesSemNome() {
    }

    /**
     * Decompõe o registro e descarta a duração.
     *
     * @param aula aula a decompor
     * @return tema da aula
     */
    public static String apenasTema(Aula aula) {
        return switch (aula) {
            case Aula(String tema, _) -> tema;
        };
    }

    /**
     * Conta iterações sem ler o elemento.
     *
     * @param elementos itens a percorrer
     * @return número de itens
     */
    public static int contar(List<?> elementos) {
        int contagem = 0;
        for (var _ : elementos) {
            contagem++;
        }
        return contagem;
    }

    /**
     * Item que contém um componente ignorado pelo padrão.
     *
     * @param tema nome da aula
     * @param minutos sua duração
     */
    public record Aula(String tema, int minutos) {
    }
}
