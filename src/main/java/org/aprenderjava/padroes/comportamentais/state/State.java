package org.aprenderjava.padroes.comportamentais.state;

/** Muda o comportamento de um objeto conforme seu estado interno. */
public final class State {

    private State() {
    }

    /**
     * Executa a transição de pendente para confirmada.
     *
     * @return rótulo do estado depois da confirmação
     */
    public static String confirmar() {
        Inscricao inscricao = new Inscricao();
        inscricao.confirmar();
        return inscricao.estado.rotulo();
    }

    /**
     * Verifica que a confirmação repetida preserva o estado.
     *
     * @return true se o estado permanecer o mesmo após a segunda confirmação
     */
    public static boolean confirmarDuasVezes() {
        Inscricao inscricao = new Inscricao();
        inscricao.confirmar();
        Estado anterior = inscricao.estado;
        inscricao.confirmar();
        return anterior == inscricao.estado;
    }

    /** Define a resposta de cada estado a operações do contexto. */
    private interface Estado {
        Estado confirmar();
        String rotulo();
    }

    /** Estado que aceita avançar para confirmação. */
    private record Pendente() implements Estado {
        public Estado confirmar() {
            return new Confirmada();
        }

        public String rotulo() {
            return "pendente";
        }
    }

    /** Estado final que não repete uma transição concluída. */
    private record Confirmada() implements Estado {
        public Estado confirmar() {
            return this;
        }

        public String rotulo() {
            return "confirmada";
        }
    }

    /** Contexto que delega a transição ao estado ativo. */
    private static final class Inscricao {
        private Estado estado = new Pendente();

        void confirmar() {
            estado = estado.confirmar();
        }
    }
}
