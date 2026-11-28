package org.aprenderjava.modernos.sequenciadas;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.sequenciadas.ColecoesSequenciadas.*;

/** Verifica os resultados do capítulo de Coleções sequenciadas. */
class ColecoesSequenciadasTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("Java", "JVM", "virtuais"), lerExtremos());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("JVM", "Java"), observarVistaReversa());
    }
}
