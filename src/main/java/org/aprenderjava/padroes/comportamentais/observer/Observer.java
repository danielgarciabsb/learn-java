package org.aprenderjava.padroes.comportamentais.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** Notifica assinantes quando o publicador emite um evento. */
public final class Observer {

    private Observer() {
    }

    /**
     * Entrega o evento ao observador registrado.
     *
     * @return eventos recebidos pelo observador
     */
    public static List<String> publicar() {
        var boletim = new Boletim();
        var recebidos = new ArrayList<String>();
        boletim.assinar(recebidos::add);
        boletim.publicar("Java");
        return recebidos;
    }

    /**
     * Remove o observador antes da publicação seguinte.
     *
     * @return eventos recebidos antes do cancelamento
     */
    public static List<String> cancelarInscricao() {
        var boletim = new Boletim();
        var recebidos = new ArrayList<String>();
        Runnable cancelar = boletim.assinar(recebidos::add);
        boletim.publicar("Java");
        cancelar.run();
        boletim.publicar("JVM");
        return recebidos;
    }

    /** Sujeito que mantém e notifica os seus observadores. */
    private static final class Boletim {
        private final List<Inscricao> inscricoes = new ArrayList<>();

        Runnable assinar(Consumer<String> observador) {
            var inscricao = new Inscricao(observador);
            inscricoes.add(inscricao);
            return () -> inscricoes.removeIf(atual -> atual == inscricao);
        }

        void publicar(String tema) {
            List.copyOf(inscricoes).forEach(inscricao -> inscricao.observador().accept(tema));
        }
    }

    /** Representa um registro individual, mesmo quando o observador já está inscrito. */
    private record Inscricao(Consumer<String> observador) {
    }
}
