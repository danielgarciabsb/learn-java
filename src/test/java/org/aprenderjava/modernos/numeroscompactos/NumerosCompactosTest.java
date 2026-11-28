package org.aprenderjava.modernos.numeroscompactos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.numeroscompactos.NumerosCompactos.*;

/** Verifica os resultados do capítulo de Formatação compacta de números. */
class NumerosCompactosTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("1.5K", formatoCurto());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("2 million", formatoLongo());
    }
}
