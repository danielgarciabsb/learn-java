package org.aprenderjava.apis.reflexao;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.apis.reflexao.Metadados.*;

/** Verifica os resultados do capítulo de Anotações e reflexão. */
class MetadadosTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("Curso", "Java"), inspecionarTipo());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("bytecode", "sintaxe"), metodosAnotados());
    }
}
