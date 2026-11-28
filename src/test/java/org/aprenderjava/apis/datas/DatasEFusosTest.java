package org.aprenderjava.apis.datas;

import org.junit.jupiter.api.Test;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;


import static org.junit.jupiter.api.Assertions.*;
import static org.aprenderjava.apis.datas.DatasEFusos.*;

/** Verifica os resultados do capítulo de Datas, relógios e fusos. */
class DatasEFusosTest {

    /** Executa os exemplos do capítulo. */
    @Test
    void exemplosDoCapitulo() {
        assertEquals(LocalTime.of(2, 30), horaEmLisboa().toLocalTime());
        assertEquals(ZoneOffset.ofHours(1), horaEmLisboa().getOffset());
    }

    /** Confere a solução do exercício. */
    @Test
    void solucaoDoExercicio() {
        var relogio = Clock.fixed(Instant.parse("2024-03-31T23:30:00Z"), ZoneId.of("Europe/Lisbon"));
        assertEquals(LocalDate.of(2024, 4, 2), amanha(relogio));
    }
}
