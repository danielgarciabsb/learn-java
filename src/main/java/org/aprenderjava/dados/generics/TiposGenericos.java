package org.aprenderjava.dados.generics;

import java.util.List;

/** Define tipos parametrizados e separa quem produz dados de quem os recebe. */
public final class TiposGenericos {

    private TiposGenericos() {
    }

    /**
     * Soma listas que contêm qualquer subtipo de Number.
     *
     * @param valores fonte numérica
     * @return soma dos valores
     */
    public static double somar(List<? extends Number> valores) {
        return valores.stream().mapToDouble(Number::doubleValue).sum();
    }

    /**
     * Copia itens entre uma fonte e um destino de tipos compatíveis.
     *
     * @param <T> tipo dos elementos transferidos
     * @param fonte lista de origem
     * @param destino lista que recebe os elementos
     */
    public static <T> void copiar(List<? extends T> fonte, List<? super T> destino) {
        destino.addAll(fonte);
    }

    /**
     * Encapsula o primeiro item ou, se ausente, o valor padrão.
     *
     * @param <T> tipo do valor encapsulado
     * @param itens itens candidatos
     * @param padrao valor para entrada vazia
     * @return caixa com o valor selecionado
     */
    public static <T> Caixa<T> primeiraOuPadrao(List<? extends T> itens, T padrao) {
        return new Caixa<>(itens.isEmpty() ? padrao : itens.getFirst());
    }

    /**
     * Encapsula um valor sem fixar seu tipo.
     *
     * @param <T> tipo do conteúdo
     * @param valor conteúdo da caixa
     */
    public record Caixa<T>(T valor) {
    }
}
