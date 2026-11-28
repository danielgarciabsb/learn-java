package org.aprenderjava.padroes.comportamentais.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.interpreter.Interpreter.*;

/** Verifica os resultados do capítulo de Interpreter. */
class InterpreterTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(5, interpretarSoma());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(20, interpretarProduto());
    }
}
