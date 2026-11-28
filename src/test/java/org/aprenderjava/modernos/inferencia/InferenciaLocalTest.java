package org.aprenderjava.modernos.inferencia;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.inferencia.InferenciaLocal.*;

/** Verifica os resultados do capítulo de Inferência local com var. */
class InferenciaLocalTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("io", "nio"), montarLista());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(3, contar(List.of(List.of("io"), List.of("nio", "http"))));
    }
}
