package org.aprenderjava.modernos.textblocks;

/** Representa strings multilinha com delimitadores de três aspas. */
public final class BlocosDeTexto {

    private BlocosDeTexto() {
    }

    /**
     * Mantém a indentação interna relativa e a quebra final.
     *
     * @return texto do bloco com a indentação relativa
     */
    public static String manterIndentacao() {
        return """
                Java
                  JVM
                """;
    }

    /**
     * Aplica um parâmetro a um bloco de texto.
     *
     * @param tema título a inserir
     * @return conteúdo formatado do cartaz
     */
    public static String cartaz(String tema) {
        return """
                Tema: %s
                Exercício
                """.formatted(tema);
    }
}
