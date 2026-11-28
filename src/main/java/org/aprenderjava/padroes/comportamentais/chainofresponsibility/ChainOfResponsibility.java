package org.aprenderjava.padroes.comportamentais.chainofresponsibility;

/** Encaminha uma solicitação por tratadores encadeados. */
public final class ChainOfResponsibility {

    private ChainOfResponsibility() {
    }

    /**
     * Atende uma solicitação que o primeiro elo reconhece.
     *
     * @return nome da equipe que atende o acesso
     */
    public static String resolverAcesso() {
        return cadeia().atender("acesso");
    }

    /**
     * Delega ao elo financeiro quando o técnico não atende.
     *
     * @return nome da equipe que atende a fatura
     */
    public static String resolverFatura() {
        return cadeia().atender("fatura");
    }

    /** Elo que tenta tratar um pedido antes de encaminhá-lo. */
    record Tratador(String assunto, String equipe, Tratador proximo) {
        String atender(String pedido) {
            if (assunto.equals(pedido)) {
                return equipe;
            }
            return proximo == null ? "sem atendimento" : proximo.atender(pedido);
        }
    }

    /** Monta os elos na ordem em que devem ser consultados. */
    static Tratador cadeia() {
        return new Tratador("acesso", "técnico", new Tratador("fatura", "financeiro", null));
    }
}
