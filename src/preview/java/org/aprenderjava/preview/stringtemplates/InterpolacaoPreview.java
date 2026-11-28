package org.aprenderjava.preview.stringtemplates;

/** Interpola expressões com STR. */
public final class InterpolacaoPreview {

    private InterpolacaoPreview() {
    }

    /**
     * Aplica STR ao tema e à versão.
     *
     * @param tema tema exibido
     * @param versao versão a interpolar
     * @return rótulo interpolado
     */
    public static String rotulo(String tema, int versao) {
        return STR."Tema: \{tema} (\{versao})";
    }

    /**
     * Interpola uma expressão aritmética.
     *
     * @return rótulo com a versão calculada
     */
    public static String calcularVersao() {
        int base = 8;
        int incremento = 13;
        return STR."Java \{base + incremento}";
    }
}
