package org.aprenderjava.padroes.estruturais.flyweight;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.estruturais.flyweight.Flyweight.*;

/** Verifica os resultados do capítulo de Flyweight. */
class FlyweightTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertTrue(compartilharGlifo());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("J@0", "J@3"), posicionarGlifo());
    }
}
