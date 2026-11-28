package org.aprenderjava.apis.datas;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;

/** Trabalha com java.time e separa data civil, instante e fuso. */
public final class DatasEFusos {

    private DatasEFusos() {
    }

    /**
     * Converte um instante usando as regras do fuso de Lisboa.
     *
     * @return data e hora no fuso de Lisboa
     */
    public static ZonedDateTime horaEmLisboa() {
        return Instant.parse("2024-03-31T01:30:00Z").atZone(ZoneId.of("Europe/Lisbon"));
    }

    /**
     * Calcula o próximo dia civil usando um relógio injetado.
     *
     * @param relogio fonte de instante e fuso
     * @return próxima data civil
     */
    public static LocalDate amanha(Clock relogio) {
        return LocalDate.now(relogio).plusDays(1);
    }
}
