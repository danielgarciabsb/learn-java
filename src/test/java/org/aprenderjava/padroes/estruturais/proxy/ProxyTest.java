package org.aprenderjava.padroes.estruturais.proxy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.padroes.estruturais.proxy.Proxy.*;

/** Verifica os resultados do capítulo de Proxy. */
class ProxyTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals("Java", lerAutorizado());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        assertTrue(impedirLeitura());
        assertThrows(SecurityException.class, () -> new DocumentoProtegido(usuario -> fail("acesso indevido")).ler("visitante"));
    }
}
