package org.aprenderjava.objetos.polimorfismo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.objetos.polimorfismo.Polimorfismo.*;

/** Verifica os resultados do capítulo de Encapsulamento, composição, herança e polimorfismo. */
class PolimorfismoTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(17, somarFiguras());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(6, areaDeTriangulo());
    }
}
