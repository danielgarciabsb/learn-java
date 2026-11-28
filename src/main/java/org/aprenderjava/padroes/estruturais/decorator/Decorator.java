package org.aprenderjava.padroes.estruturais.decorator;

/** Acrescenta comportamento envolvendo um objeto com o mesmo contrato. */
public final class Decorator {

    private Decorator() {
    }

    /**
     * Aplica um decorador a um texto.
     *
     * @return texto com prefixo
     */
    public static String adicionarPrefixo() {
        return new Prefixo(() -> "Java").conteudo();
    }

    /**
     * Empilha dois decoradores mantendo o contrato de texto.
     *
     * @return texto com prefixo e colchetes
     */
    public static String combinarDecoradores() {
        return new Colchetes(new Prefixo(() -> "Java")).conteudo();
    }

    /** Componente compartilhado pelos textos originais e decoradores. */
    private interface Texto {
        String conteudo();
    }

    /** Acrescenta o prefixo ao conteúdo delegado. */
    private record Prefixo(Texto origem) implements Texto {
        public String conteudo() {
            return "Tema: " + origem.conteudo();
        }
    }

    /** Envolve o conteúdo delegado em colchetes. */
    private record Colchetes(Texto origem) implements Texto {
        public String conteudo() {
            return "[" + origem.conteudo() + "]";
        }
    }
}
