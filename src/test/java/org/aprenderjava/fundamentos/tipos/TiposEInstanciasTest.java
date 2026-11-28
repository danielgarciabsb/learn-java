package org.aprenderjava.fundamentos.tipos;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.fundamentos.tipos.TiposEInstancias.*;

/** Verifica os resultados do capítulo de Tipos, variáveis e instanciação. */
class TiposEInstanciasTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of(1, 2, 2, 2, 1), copiarValoresEReferencias());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertTrue(criarObjetosIndependentes());
    }
}
