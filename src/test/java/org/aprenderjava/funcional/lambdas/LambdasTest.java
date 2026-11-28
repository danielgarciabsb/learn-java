package org.aprenderjava.funcional.lambdas;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.funcional.lambdas.Lambdas.*;

/** Verifica os resultados do capítulo de Lambdas e referências a métodos. */
class LambdasTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("java tem 4", "jdk tem 3"), filtrar());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("io", "nio", "java"), porComprimento(List.of("java", "io", "nio")));
        assertEquals(List.of("ab", "cd"), porComprimento(List.of("ab", "cd")));
    }
}
