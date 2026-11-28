package org.aprenderjava.modernos.fabricascolecoes;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.fabricascolecoes.FabricasDeColecoes.*;

/** Verifica os resultados do capítulo de Fábricas de coleções imutáveis. */
class FabricasDeColecoesTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertTrue(criarColecoes());
        assertThrows(NullPointerException.class, () -> List.of("Java", null));
        assertThrows(IllegalArgumentException.class, () -> Set.of(8, 8));
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        var temas = new ArrayList<>(List.of("Java"));
        var copia = instantaneo(temas);
        temas.add("JVM");
        assertEquals(List.of("Java"), copia);
    }
}
