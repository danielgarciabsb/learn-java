package curso.api;

import curso.interno.Prefixo;

/** API pública que formata os nomes dos temas. */
public final class Rotulos {
    private Rotulos() {
    }

    /**
     * Formata um nome com o prefixo do catálogo.
     *
     * @param nome nome do tema
     * @return nome formatado
     */
    public static String tema(String nome) {
        return Prefixo.VALOR + nome;
    }
}
