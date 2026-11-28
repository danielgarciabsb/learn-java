package org.aprenderjava.preview.memoriaestrangeira;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.preview.memoriaestrangeira.MemoriaEstrangeira.*;

/** Verifica os resultados do capítulo de Foreign Function & Memory (Java 21 preview). */
class MemoriaEstrangeiraTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(21, gravarInteiro());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(21, somarCelulas());
    }
}
