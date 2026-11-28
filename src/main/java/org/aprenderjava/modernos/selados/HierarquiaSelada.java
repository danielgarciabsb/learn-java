package org.aprenderjava.modernos.selados;

import java.util.Arrays;
import java.util.List;

/** Modela um domínio com um conjunto controlado de implementações. */
public final class HierarquiaSelada {

    private HierarquiaSelada() {
    }

    /**
     * Confere as variantes registradas na hierarquia selada.
     *
     * @return nomes dos subtipos permitidos, em ordem alfabética
     */
    public static List<String> listarVariantes() {
        return Arrays.stream(Resultado.class.getPermittedSubclasses())
                .map(Class::getSimpleName)
                .sorted()
                .toList();
    }

    /**
     * Usa a variante Falha por meio do contrato Resultado.
     *
     * @return descrição da falha
     */
    public static String descreverFalha() {
        Resultado resultado = new Falha("arquivo vazio");
        return resultado.descricao();
    }

    /** Resultado de uma importação antes de prosseguir no fluxo. */
    private sealed interface Resultado permits Sucesso, Falha {
        String descricao();
    }

    /** Variante que informa quantas linhas foram importadas. */
    private record Sucesso(int linhas) implements Resultado {
        public String descricao() {
            return "linhas: " + linhas;
        }
    }

    /** Variante que informa a causa legível da recusa. */
    private record Falha(String motivo) implements Resultado {
        public String descricao() {
            return "falha: " + motivo;
        }
    }
}
