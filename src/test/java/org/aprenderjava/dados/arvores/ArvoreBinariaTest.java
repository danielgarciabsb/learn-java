package org.aprenderjava.dados.arvores;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.dados.arvores.ArvoreBinaria.*;

/** Verifica os resultados do capítulo de Árvores binárias de busca. */
class ArvoreBinariaTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of(1, 2, 3, 4), ordenarNaArvore());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertTrue(contem(2));
        assertFalse(contem(7));
    }
}
