package org.aprenderjava.padroes.comportamentais.command;

import java.util.ArrayDeque;
import java.util.Deque;

/** Encapsula uma ação e seus argumentos como objeto. */
public final class Command {

    private Command() {
    }

    /**
     * Envia uma ação de edição ao invocador.
     *
     * @return conteúdo após a edição
     */
    public static String executarEdicao() {
        var editor = new StringBuilder();
        new Teclado().pressionar(new AdicionarTexto(editor, "Java"));
        return editor.toString();
    }

    /**
     * Retira do histórico a última edição executada.
     *
     * @return conteúdo após desfazer a última edição
     */
    public static String desfazerEdicao() {
        var editor = new StringBuilder();
        var teclado = new Teclado();
        teclado.pressionar(new AdicionarTexto(editor, "Java"));
        teclado.pressionar(new AdicionarTexto(editor, " 21"));
        teclado.desfazerUltimo();
        return editor.toString();
    }

    /** Operação de edição que pode ser revertida. */
    private interface Acao {
        void executar();
        void desfazer();
    }

    /** Comando concreto que contém o receptor e seu argumento. */
    private record AdicionarTexto(StringBuilder editor, String trecho) implements Acao {
        public void executar() {
            editor.append(trecho);
        }

        public void desfazer() {
            editor.setLength(editor.length() - trecho.length());
        }
    }

    /** Invocador que preserva a ordem das ações para desfazer em LIFO. */
    private static final class Teclado {
        private final Deque<Acao> historico = new ArrayDeque<>();

        void pressionar(Acao acao) {
            acao.executar();
            historico.push(acao);
        }

        void desfazerUltimo() {
            if (!historico.isEmpty()) {
                historico.pop().desfazer();
            }
        }
    }
}
