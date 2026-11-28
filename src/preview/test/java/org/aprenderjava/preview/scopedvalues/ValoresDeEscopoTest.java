package org.aprenderjava.preview.scopedvalues;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.preview.scopedvalues.ValoresDeEscopo.*;

/** Verifica os resultados do capítulo de Scoped Values (Java 21 preview). */
class ValoresDeEscopoTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        assertEquals("Java", lerDentro("Java"));
        assertFalse(estaVinculado());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals(List.of("Java", "JVM", "Java"), sombrear());
        assertFalse(estaVinculado());
    }
}
