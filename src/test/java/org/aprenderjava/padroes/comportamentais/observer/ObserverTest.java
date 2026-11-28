package org.aprenderjava.padroes.comportamentais.observer;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.comportamentais.observer.Observer.*;

/** Verifica os resultados do capítulo de Observer. */
class ObserverTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("Java"), publicar());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of("Java"), cancelarInscricao());
    }
}
