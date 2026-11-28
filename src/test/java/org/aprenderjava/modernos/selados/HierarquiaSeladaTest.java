package org.aprenderjava.modernos.selados;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.modernos.selados.HierarquiaSelada.*;

/** Verifica os resultados do capítulo de Tipos selados. */
class HierarquiaSeladaTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of("Falha", "Sucesso"), listarVariantes());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("falha: arquivo vazio", descreverFalha());
    }
}
