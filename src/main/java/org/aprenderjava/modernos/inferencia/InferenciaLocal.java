package org.aprenderjava.modernos.inferencia;

import java.util.ArrayList;
import java.util.List;

/** Deixa o compilador inferir o tipo estático a partir do inicializador. */
public final class InferenciaLocal {

    private InferenciaLocal() {
    }

    /**
     * Infere a lista local a partir da expressão de construção.
     *
     * @return lista dos assuntos incluídos
     */
    public static List<String> montarLista() {
        var assuntos = new ArrayList<String>();
        assuntos.add("io");
        assuntos.add("nio");
        return List.copyOf(assuntos);
    }

    /**
     * Infere cada grupo do tipo de elemento no laço.
     *
     * @param grupos sublistas a percorrer
     * @return quantidade de itens
     */
    public static int contar(List<List<String>> grupos) {
        var total = 0;
        for (var grupo : grupos) {
            total += grupo.size();
        }
        return total;
    }
}
