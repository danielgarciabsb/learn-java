package org.aprenderjava.modernos.switchexpressao;

/** Transforma uma seleção em um valor com switch. */
public final class ExpressoesSwitch {

    private ExpressoesSwitch() {
    }

    /**
     * Mostra um switch com braços sem fall-through.
     *
     * @param longo se o rótulo deve ser expandido
     * @return rótulo escolhido
     */
    public static String rotulo(boolean longo) {
        return switch (longo ? 1 : 0) {
            case 0 -> "Java";
            case 1 -> "Linguagem Java";
            default -> throw new IllegalStateException("Modo inesperado");
        };
    }

    /**
     * Calcula o valor do braço descritivo através de yield.
     *
     * @param tema texto do tema
     * @param modo nome do formato
     * @return texto no formato selecionado
     */
    public static String descrever(String tema, String modo) {
        return switch (modo) {
            case "descritivo" -> {
                String limpo = tema.strip();
                yield "Tema: " + limpo;
            }
            default -> tema;
        };
    }
}
