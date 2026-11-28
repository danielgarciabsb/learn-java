package org.aprenderjava.objetos.excecoes;

import org.junit.jupiter.api.Test;
import java.io.StringReader;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.objetos.excecoes.TratamentoDeExcecoes.*;

/** Verifica os resultados do capítulo de Exceções e recursos. */
class TratamentoDeExcecoesTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() throws Exception {
        var fechou = new AtomicBoolean();
        var leitor = new StringReader("21") {
            @Override
            public void close() {
                fechou.set(true);
                super.close();
            }
        };
        assertEquals(21, lerInteiro(leitor));
        assertTrue(fechou.get());
        assertInstanceOf(NumberFormatException.class,
                assertThrows(DadoInvalido.class, () -> lerInteiro(new StringReader("abc"))).getCause());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() throws Exception {
        assertEquals(List.of("leitura", "fechamento"), mostrarErrosSuprimidos());
    }
}
