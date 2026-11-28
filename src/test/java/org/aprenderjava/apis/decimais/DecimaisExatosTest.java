package org.aprenderjava.apis.decimais;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.apis.decimais.DecimaisExatos.*;

/** Verifica os resultados do capítulo de BigDecimal e arredondamento. */
class DecimaisExatosTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(new BigDecimal("0.30"), somar());
        assertTrue(distinguirEscalas());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(new BigDecimal("3.33"), calcularCota(new BigDecimal("10.00"), 3));
        assertThrows(ArithmeticException.class, () -> calcularCota(BigDecimal.TEN, 0));
    }
}
