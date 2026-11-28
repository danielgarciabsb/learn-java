package org.aprenderjava.modernos.records;

import org.junit.jupiter.api.Test;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.records.RegistrosETipos.*;

/** Verifica os resultados do capítulo de Records e pattern matching com instanceof. */
class RegistrosETiposTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(Optional.of("Java (20 min)"), rotulo(new Aula("Java", 20)));
        assertEquals(Optional.empty(), rotulo("Java"));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertThrows(IllegalArgumentException.class, () -> new Aula("Java", 0));
        assertEquals(new Aula("Java", 20), new Aula("Java", 20));
    }
}
