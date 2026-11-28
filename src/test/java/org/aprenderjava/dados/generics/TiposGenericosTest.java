package org.aprenderjava.dados.generics;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.dados.generics.TiposGenericos.*;

/** Verifica os resultados do capítulo de Generics, bounds e wildcards. */
class TiposGenericosTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(9, somar(List.of(2, 3, 4)));
        List<Number> destino = new ArrayList<>();
        copiar(List.of(2, 3), destino);
        assertEquals(List.of(2, 3), destino);
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Java", primeiraOuPadrao(List.of(), "Java").valor());
        assertEquals(21, primeiraOuPadrao(List.of(21), 8).valor());
    }
}
