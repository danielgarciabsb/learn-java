package org.aprenderjava.padroes.estruturais.facade;

/** Simplifica uma operação que depende de vários subsistemas. */
public final class Facade {

    private Facade() {
    }

    /**
     * Executa as etapas de um pedido pelo balcão.
     *
     * @return mensagem com o valor e a confirmação de entrega
     */
    public static String fazerPedido() {
        return balcao().pedir("livro");
    }

    /**
     * Responde a uma falha de estoque por meio da fachada.
     *
     * @return mensagem de indisponibilidade
     */
    public static String pedirItemAusente() {
        return balcao().pedir("caderno");
    }

    /** Fachada que agrupa passos de estoque, cobrança e entrega. */
    record Balcao(Estoque estoque, Cobranca cobranca, Entrega entrega) {
        String pedir(String item) {
            if (!estoque.disponivel(item)) {
                return "item indisponível";
            }
            return "valor " + cobranca.calcular(item) + ", " + entrega.agendar(item);
        }
    }

    /** Fonte de disponibilidade dos itens. */
    interface Estoque {
        boolean disponivel(String item);
    }

    /** Calcula o preço do item. */
    interface Cobranca {
        int calcular(String item);
    }

    /** Agenda a entrega do item fornecido. */
    interface Entrega {
        String agendar(String item);
    }

    /** Conecta os subsistemas usados nesta demonstração. */
    private static Balcao balcao() {
        return new Balcao("livro"::equals, item -> 30, item -> "entrega agendada");
    }
}
