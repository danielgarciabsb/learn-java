package org.aprenderjava.padroes.comportamentais.mediator;

import java.util.ArrayList;
import java.util.List;

/** Centraliza o protocolo de interação entre participantes. */
public final class Mediator {

    private Mediator() {
    }

    /**
     * Mostra que a mensagem chega ao outro participante.
     *
     * @return contagem de mensagens no remetente e no destinatário
     */
    public static List<Integer> enviarParaColega() {
        Sala sala = new Sala();
        Participante ana = new Participante(sala);
        Participante bia = new Participante(sala);
        ana.enviar("Java");
        return List.of(ana.recebidas.size(), bia.recebidas.size());
    }

    /**
     * Mostra a entrega coordenada para dois colegas.
     *
     * @return contagem de mensagens no remetente e em cada destinatário
     */
    public static List<Integer> enviarParaTurma() {
        Sala sala = new Sala();
        Participante ana = new Participante(sala);
        Participante bia = new Participante(sala);
        Participante caio = new Participante(sala);
        ana.enviar("Java");
        return List.of(ana.recebidas.size(), bia.recebidas.size(), caio.recebidas.size());
    }

    /** Decide a quem entregar cada recado enviado na sala. */
    private static final class Sala {
        private final List<Participante> participantes = new ArrayList<>();

        void distribuir(Participante origem, String recado) {
            for (Participante destino : participantes) {
                if (destino != origem) {
                    destino.recebidas.add(recado);
                }
            }
        }
    }

    /** Colega que se comunica somente através do mediador. */
    private static final class Participante {
        private final Sala sala;
        private final List<String> recebidas = new ArrayList<>();

        Participante(Sala sala) {
            this.sala = sala;
            sala.participantes.add(this);
        }

        void enviar(String recado) {
            sala.distribuir(this, recado);
        }
    }
}
