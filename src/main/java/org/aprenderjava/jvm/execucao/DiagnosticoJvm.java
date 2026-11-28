package org.aprenderjava.jvm.execucao;

import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.nio.file.Path;
import java.util.List;
import jdk.jfr.Event;
import jdk.jfr.Label;
import jdk.jfr.Name;
import jdk.jfr.Recording;
import jdk.jfr.consumer.RecordingFile;

/** Observa a JVM com classes carregadas, MXBeans e Java Flight Recorder. */
public final class DiagnosticoJvm {

    private DiagnosticoJvm() {
    }

    /**
     * Confirma a presença de métricas e do carregador da aplicação.
     *
     * @return true se a JVM expuser as métricas e os carregadores esperados
     */
    public static boolean observarRuntime() {
        var memoria = ManagementFactory.getMemoryMXBean().getHeapMemoryUsage();
        var coletores = ManagementFactory.getGarbageCollectorMXBeans();
        return DiagnosticoJvm.class.getClassLoader() != null
                && String.class.getClassLoader() == null
                && memoria.getCommitted() >= memoria.getUsed()
                && !coletores.isEmpty();
    }

    /**
     * Registra um evento próprio e lê os seus valores da gravação.
     *
     * @param destino arquivo da gravação
     * @return mensagens dos eventos didáticos gravados
     * @throws IOException se gravação ou leitura falhar
     */
    public static List<String> gravarEvento(Path destino) throws IOException {
        try (Recording gravacao = new Recording()) {
            gravacao.enable(EventoEstudo.class);
            gravacao.start();
            EventoEstudo evento = new EventoEstudo();
            evento.mensagem = "revisão";
            evento.commit();
            gravacao.stop();
            gravacao.dump(destino);
        }
        return RecordingFile.readAllEvents(destino).stream()
                .filter(evento -> evento.getEventType().getName().equals("aprendizado.estudo"))
                .map(evento -> evento.getString("mensagem"))
                .toList();
    }

    /** Evento pequeno para aprender a registrar dados de uma operação. */
    @Name("aprendizado.estudo")
    @Label("Evento de estudo")
    private static final class EventoEstudo extends Event {
        private String mensagem;
    }
}
