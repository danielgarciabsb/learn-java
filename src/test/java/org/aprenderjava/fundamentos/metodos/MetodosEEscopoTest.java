package org.aprenderjava.fundamentos.metodos;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.fundamentos.metodos.MetodosEEscopo.*;

/** Verifica os resultados do capítulo de Métodos, escopo, static e final. */
class MetodosEEscopoTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java 21", descrever(21));
        assertEquals("Java LTS", descrever("LTS"));
        assertEquals(List.of(7, 9), mostrarEscopo());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(10, somar(2, 3, 5));
        assertEquals(0, somar());
    }
}
