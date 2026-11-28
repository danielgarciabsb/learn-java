package org.aprenderjava.padroes.estruturais.adapter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.estruturais.adapter.Adapter.*;

/** Verifica os resultados do capítulo de Adapter. */
class AdapterTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("1500 m", medirUmQuilometroEMeio());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("1235 m", arredondarMedicao());
    }
}
