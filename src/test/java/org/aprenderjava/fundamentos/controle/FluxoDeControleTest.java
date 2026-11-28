package org.aprenderjava.fundamentos.controle;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.fundamentos.controle.FluxoDeControle.*;

/** Verifica os resultados do capítulo de Controle de fluxo. */
class FluxoDeControleTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("aprovado", classificar(10));
        assertEquals("em revisão", classificar(9));
        assertThrows(IllegalArgumentException.class, () -> classificar(21));
        assertEquals("segunda", dia(1));
        assertEquals("terça", dia(2));
        assertEquals("outro", dia(3));
        assertEquals(List.of(0, 0, 1), contarRepeticoes());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(16, somarImpares(7));
        assertEquals(0, somarImpares(0));
    }
}
