package org.aprenderjava.padroes.comportamentais.strategy;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.strategy.Strategy.*;

/** Verifica os resultados do capítulo de Strategy. */
class StrategyTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(new BigDecimal("90.00"), aplicarPercentual());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of(new BigDecimal("85.00"), new BigDecimal("0.00")), aplicarFixo());
    }
}
