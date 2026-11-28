package org.aprenderjava.modernos.float16;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.float16.MeiaPrecisao.*;

/** Verifica os resultados do capítulo de Conversões float16. */
class MeiaPrecisaoTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(1.5f, converterExato());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(1.0f, idaEVolta(1.0001f));
        assertNotEquals(1.0001f, idaEVolta(1.0001f));
    }
}
