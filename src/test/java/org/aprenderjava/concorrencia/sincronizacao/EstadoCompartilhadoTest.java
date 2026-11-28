package org.aprenderjava.concorrencia.sincronizacao;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.concorrencia.sincronizacao.EstadoCompartilhado.*;

/** Verifica os resultados do capítulo de Condições de corrida, sincronização e visibilidade. */
class EstadoCompartilhadoTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        assertEquals(1, perderAtualizacao());
        assertEquals(List.of(2, 2), contarComProtecao());
        assertEquals(21, lerPublicacao());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals(Map.of("Java", 2), contarNoMapa());
    }
}
