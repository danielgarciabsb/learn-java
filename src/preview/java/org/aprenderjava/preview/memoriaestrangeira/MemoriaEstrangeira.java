package org.aprenderjava.preview.memoriaestrangeira;

import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

/** Aloca memória local em uma arena e acessa o segmento com um layout. */
public final class MemoriaEstrangeira {

    private MemoriaEstrangeira() {
    }

    /**
     * Escreve e lê uma célula numa arena confinada.
     *
     * @return valor obtido do segmento
     */
    public static int gravarInteiro() {
        try (var arena = Arena.ofConfined()) {
            MemorySegment celula = arena.allocate(ValueLayout.JAVA_INT);
            celula.set(ValueLayout.JAVA_INT, 0, 21);
            return celula.get(ValueLayout.JAVA_INT, 0);
        }
    }

    /**
     * Indexa duas células usando o layout JAVA_INT.
     *
     * @return soma dos dois valores lidos
     */
    public static int somarCelulas() {
        try (var arena = Arena.ofConfined()) {
            MemorySegment celulas = arena.allocateArray(ValueLayout.JAVA_INT, 2L);
            celulas.setAtIndex(ValueLayout.JAVA_INT, 0, 8);
            celulas.setAtIndex(ValueLayout.JAVA_INT, 1, 13);
            return celulas.getAtIndex(ValueLayout.JAVA_INT, 0)
                    + celulas.getAtIndex(ValueLayout.JAVA_INT, 1);
        }
    }
}
