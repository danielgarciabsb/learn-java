package org.aprenderjava.preview.semnome;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.preview.semnome.PadroesSemNome.*;

/** Verifica os resultados do capítulo de Padrões e variáveis sem nome (Java 21 preview). */
class PadroesSemNomeTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java", apenasTema(new Aula("Java", 21)));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(3, contar(List.of(8, 17, 21)));
    }
}
