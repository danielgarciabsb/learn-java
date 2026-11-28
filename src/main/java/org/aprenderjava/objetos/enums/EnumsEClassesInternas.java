package org.aprenderjava.objetos.enums;

/** Representa estados finitos com enum e cria tipos associados a um pedido. */
public final class EnumsEClassesInternas {

    private EnumsEClassesInternas() {
    }

    /**
     * Lê os dados da instância externa em uma classe interna.
     *
     * @return identificador do pedido e descrição do seu estado
     */
    public static String emitirRecibo() {
        Pedido pedido = new Pedido(42, Estado.PAGO);
        return pedido.new Recibo().texto();
    }

    /**
     * Gera uma etiqueta com a classe aninhada estática.
     *
     * @param id identificador do pedido
     * @return etiqueta formatada
     */
    public static String gerarEtiqueta(int id) {
        return Etiqueta.texto(id);
    }

    /** Estados possíveis e suas descrições estáveis. */
    private enum Estado {
        PENDENTE("aguardando"), PAGO("pago");

        private final String descricao;

        Estado(String descricao) {
            this.descricao = descricao;
        }
    }

    /** Mantém o identificador e o estado do pedido. */
    private record Pedido(int id, Estado estado) {
        /** Recibo ligado ao pedido que o emitiu. */
        private final class Recibo {
            String texto() {
                return id + " " + estado.descricao;
            }
        }
    }

    /** Formata etiquetas a partir de um identificador. */
    private static final class Etiqueta {
        static String texto(int id) {
            return "Pedido #" + id;
        }
    }
}
