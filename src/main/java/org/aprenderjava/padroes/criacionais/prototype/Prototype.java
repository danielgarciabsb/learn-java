package org.aprenderjava.padroes.criacionais.prototype;

import java.util.ArrayList;
import java.util.List;

/** Cria um objeto com base em um exemplar configurado. */
public final class Prototype {

    private Prototype() {
    }

    /**
     * Mostra a diferença entre o protótipo e uma cópia alterada.
     *
     * @return itens do protótipo e da cópia alterada
     */
    public static List<List<String>> personalizarCopia() {
        Roteiro original = new Roteiro(List.of("fundamentos"));
        Roteiro copia = original.copiar();
        copia.adicionar("coleções");
        return List.of(original.itens(), copia.itens());
    }

    /**
     * Cria dois roteiros independentes a partir do mesmo protótipo.
     *
     * @return itens dos dois roteiros personalizados
     */
    public static List<List<String>> personalizarDuasCopias() {
        Roteiro original = new Roteiro(List.of("fundamentos"));
        Roteiro avancado = original.copiar();
        Roteiro pratica = original.copiar();
        avancado.adicionar("threads");
        pratica.adicionar("testes");
        return List.of(avancado.itens(), pratica.itens());
    }

    /** Mantém e copia a configuração inicial de um roteiro. */
    private static final class Roteiro {
        private final List<String> itens;

        Roteiro(List<String> itens) {
            this.itens = new ArrayList<>(itens);
        }

        Roteiro copiar() {
            return new Roteiro(itens);
        }

        void adicionar(String item) {
            itens.add(item);
        }

        List<String> itens() {
            return List.copyOf(itens);
        }
    }
}
