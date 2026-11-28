package org.aprenderjava.objetos.contratos;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.objetos.contratos.ContratosDeValor.*;

/** Verifica os resultados do capítulo de Imutabilidade e contratos de valor. */
class ContratosDeValorTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertTrue(compararChaves());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        var original = new ArrayList<>(List.of("Java"));
        var instantaneo = copiarTemas(original);
        original.add("SQL");
        assertEquals(List.of("Java"), instantaneo);
        assertThrows(UnsupportedOperationException.class, () -> instantaneo.add("HTML"));
    }
}
