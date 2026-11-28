package org.aprenderjava.padroes.estruturais.bridge;

/** Separa a abstração de exibição do mecanismo de renderização. */
public final class Bridge {

    private Bridge() {
    }

    /**
     * Usa o cartão simples e o mecanismo de texto.
     *
     * @return cartão renderizado como texto simples
     */
    public static String renderizarSimples() {
        return new Cartao(texto -> texto).exibir("Java");
    }

    /**
     * Usa o cartão destacado e o renderizador entre colchetes.
     *
     * @return cartão destacado e envolvido em colchetes
     */
    public static String renderizarDestacado() {
        return new CartaoDestacado(texto -> "[" + texto + "]").exibir("Java");
    }

    /** Contrato do lado de implementação da ponte. */
    private interface Renderizador {
        String renderizar(String texto);
    }

    /** Abstração que delega a formatação à implementação escolhida. */
    private static class Cartao {
        private final Renderizador renderizador;

        Cartao(Renderizador renderizador) {
            this.renderizador = renderizador;
        }

        String exibir(String nome) {
            return renderizador.renderizar(nome);
        }
    }

    /** Abstração refinada que possui a mesma ponte para qualquer renderizador. */
    private static final class CartaoDestacado extends Cartao {
        CartaoDestacado(Renderizador renderizador) {
            super(renderizador);
        }

        @Override
        String exibir(String nome) {
            return super.exibir("Destaque: " + nome);
        }
    }
}
