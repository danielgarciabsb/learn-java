package org.aprenderjava.padroes.criacionais.factorymethod;

/** Delega a criação de um produto a subclasses de um criador. */
public final class FactoryMethod {

    private FactoryMethod() {
    }

    /**
     * Aciona o canal escolhido pelo criador de e-mail.
     *
     * @return confirmação com o resultado do canal de e-mail
     */
    public static String notificarPorEmail() {
        return new NotificadorEmail().notificar("ok");
    }

    /**
     * Aciona o novo criador SMS sem mudar o fluxo comum.
     *
     * @return confirmação com o resultado do canal SMS
     */
    public static String notificarPorSms() {
        return new NotificadorSms().notificar("ok");
    }

    /** Produto do método de fábrica. */
    private interface Canal {
        String entregar(String mensagem);
    }

    /** Criador que usa o produto sem conhecer sua implementação. */
    private abstract static class Notificador {
        abstract Canal criarCanal();

        final String notificar(String mensagem) {
            return "enviado: " + criarCanal().entregar(mensagem);
        }
    }

    /** Fornece o produto de e-mail. */
    private static final class NotificadorEmail extends Notificador {
        @Override
        Canal criarCanal() {
            return mensagem -> "e-mail " + mensagem;
        }
    }

    /** Fornece o produto de SMS. */
    private static final class NotificadorSms extends Notificador {
        @Override
        Canal criarCanal() {
            return mensagem -> "SMS " + mensagem;
        }
    }
}
