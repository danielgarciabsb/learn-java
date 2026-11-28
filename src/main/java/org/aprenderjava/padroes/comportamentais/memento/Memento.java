package org.aprenderjava.padroes.comportamentais.memento;

import java.util.ArrayDeque;
import java.util.List;

/** Salva o estado de um objeto para restaurá-lo posteriormente. */
public final class Memento {

    private Memento() {
    }

    /**
     * Recupera o texto a partir do snapshot.
     *
     * @return texto restaurado
     */
    public static String restaurar() {
        Editor editor = new Editor();
        editor.texto = "Java";
        Estado salvo = editor.salvar();
        editor.texto = "JVM";
        editor.restaurar(salvo);
        return editor.texto;
    }

    /**
     * Restaura as versões da mais recente para a mais antiga.
     *
     * @return textos restaurados em ordem cronológica inversa
     */
    public static List<String> percorrerHistorico() {
        Editor editor = new Editor();
        var historico = new ArrayDeque<Estado>();
        editor.texto = "Java";
        historico.push(editor.salvar());
        editor.texto = "Java 21";
        historico.push(editor.salvar());
        editor.texto = "Nova edição";
        editor.restaurar(historico.pop());
        String recente = editor.texto;
        editor.restaurar(historico.pop());
        return List.of(recente, editor.texto);
    }

    /** Visão opaca que o cuidador pode apenas armazenar. */
    private sealed interface Estado permits TextoSalvo {
    }

    /** Representação que apenas o originador interpreta. */
    private record TextoSalvo(String texto) implements Estado {
    }

    /** Originador responsável por criar e aplicar seus snapshots. */
    private static final class Editor {
        private String texto = "";

        Estado salvar() {
            return new TextoSalvo(texto);
        }

        void restaurar(Estado estado) {
            texto = ((TextoSalvo) estado).texto();
        }
    }
}
