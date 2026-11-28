package org.aprenderjava.padroes.comportamentais.templatemethod;

/** Fixa a sequência de um algoritmo e permite personalizar etapas. */
public final class TemplateMethod {

    private TemplateMethod() {
    }

    /**
     * Usa o algoritmo de montagem com formato em texto.
     *
     * @return relatório com o item em texto simples
     */
    public static String gerarTexto() {
        return new Texto().gerar("Java");
    }

    /**
     * Sobrescreve o passo de formatação sem alterar a montagem.
     *
     * @return relatório com o item em colchetes
     */
    public static String gerarComColchetes() {
        return new ComColchetes().gerar("Java");
    }

    /** Esqueleto do relatório que controla a ordem das operações. */
    private abstract static class Relatorio {
        final String gerar(String item) {
            return titulo() + "\n" + formatar(item);
        }

        String titulo() {
            return "Temas";
        }

        abstract String formatar(String item);
    }

    /** Implementação de texto simples para a etapa variável. */
    private static final class Texto extends Relatorio {
        @Override
        String formatar(String item) {
            return item;
        }
    }

    /** Implementação que personaliza a formatação com marcadores. */
    private static final class ComColchetes extends Relatorio {
        @Override
        String formatar(String item) {
            return "[" + item + "]";
        }
    }
}
