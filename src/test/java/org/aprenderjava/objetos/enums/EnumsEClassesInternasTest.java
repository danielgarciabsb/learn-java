package org.aprenderjava.objetos.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.objetos.enums.EnumsEClassesInternas.*;

/** Verifica os resultados do capítulo de Enums e classes internas. */
class EnumsEClassesInternasTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("42 pago", emitirRecibo());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals("Pedido #42", gerarEtiqueta(42));
    }
}
