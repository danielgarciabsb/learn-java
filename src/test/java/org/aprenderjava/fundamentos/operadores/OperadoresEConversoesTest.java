package org.aprenderjava.fundamentos.operadores;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.fundamentos.operadores.OperadoresEConversoes.*;

/** Verifica os resultados do capítulo de Operadores, conversões e boxing. */
class OperadoresEConversoesTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of(2, 2.5, 1), dividir());
        assertEquals(1, converterParaByte());
        assertTrue(positivo(3));
        assertFalse(positivo(null));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(2147483646.5, media(Integer.MAX_VALUE, Integer.MAX_VALUE - 1));
    }
}
