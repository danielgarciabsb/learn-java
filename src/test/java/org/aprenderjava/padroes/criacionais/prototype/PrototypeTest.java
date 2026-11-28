package org.aprenderjava.padroes.criacionais.prototype;

import org.junit.jupiter.api.Test;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.criacionais.prototype.Prototype.*;

/** Verifica os resultados do capítulo de Prototype. */
class PrototypeTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(List.of(List.of("fundamentos"), List.of("fundamentos", "coleções")), personalizarCopia());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertEquals(List.of(List.of("fundamentos", "threads"), List.of("fundamentos", "testes")), personalizarDuasCopias());
    }
}
