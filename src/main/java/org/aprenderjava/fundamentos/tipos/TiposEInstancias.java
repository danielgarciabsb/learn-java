package org.aprenderjava.fundamentos.tipos;

import java.util.List;

/** Demonstra como valores primitivos e referências se comportam. */
public final class TiposEInstancias {

    private TiposEInstancias() {
    }

    /**
     * Mostra os valores finais dos dois primitivos e das duas referências.
     *
     * @return valores dos dois primitivos, das duas referências e o indicador de nulidade
     */
    public static List<Integer> copiarValoresEReferencias() {
        int original = 1;
        int copia = original;
        copia++;
        Caixa primeira = new Caixa(1);
        Caixa segunda = primeira;
        segunda.valor++;
        Caixa ausente = null;
        return List.of(original, copia, primeira.valor, segunda.valor, ausente == null ? 1 : 0);
    }

    /**
     * Confirma que caixas criadas separadamente são independentes.
     *
     * @return true se as caixas tiverem referências distintas e a alteração ficar restrita à primeira
     */
    public static boolean criarObjetosIndependentes() {
        Caixa primeira = new Caixa(3);
        Caixa segunda = new Caixa(3);
        primeira.valor = 9;
        return primeira != segunda && segunda.valor == 3;
    }

    /** Guarda um valor mutável para tornar visível o compartilhamento de referências. */
    private static final class Caixa {
        private int valor;

        private Caixa(int valor) {
            this.valor = valor;
        }
    }
}
