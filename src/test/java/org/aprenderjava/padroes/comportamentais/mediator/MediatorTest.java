package org.aprenderjava.padroes.comportamentais.mediator;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.mediator.Mediator.*;

/** Verifica os resultados do capítulo de Mediator. */
class MediatorTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of(0, 1), enviarParaColega());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of(0, 1, 1), enviarParaTurma());
    }
}
