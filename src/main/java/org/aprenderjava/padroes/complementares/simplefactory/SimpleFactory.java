package org.aprenderjava.padroes.complementares.simplefactory;

/** Centraliza a seleção de um produto em uma operação. */
public final class SimpleFactory {

    private SimpleFactory() {
    }

    /**
     * Cria e usa o formatador de colchetes.
     *
     * @return texto envolvido por colchetes
     */
    public static String formatarComColchetes() {
        return criar("colchetes").formatar("Java");
    }

    /**
     * Cria e usa o formatador de título.
     *
     * @return texto com o prefixo de título
     */
    public static String formatarTitulo() {
        return criar("titulo").formatar("Java");
    }

    /** Produto comum retornado pela fábrica. */
    interface Formatador {
        String formatar(String texto);
    }

    /** Escolhe o produto a partir do formato pedido. */
    static Formatador criar(String formato) {
        return switch (formato) {
            case "simples" -> texto -> texto;
            case "colchetes" -> texto -> "[" + texto + "]";
            case "titulo" -> texto -> "Tema: " + texto;
            default -> throw new IllegalArgumentException("Formato desconhecido: " + formato);
        };
    }
}
