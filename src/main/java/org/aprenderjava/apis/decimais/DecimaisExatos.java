package org.aprenderjava.apis.decimais;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Representa cálculos decimais com precisão controlada. */
public final class DecimaisExatos {

    private DecimaisExatos() {
    }

    /**
     * Soma valores decimais construídos a partir de texto.
     *
     * @return soma decimal com a escala preservada
     */
    public static BigDecimal somar() {
        return new BigDecimal("0.10").add(new BigDecimal("0.20"));
    }

    /**
     * Compara igualdade e ordenação de decimais com escalas distintas.
     *
     * @return true quando os valores são iguais somente na ordenação
     */
    public static boolean distinguirEscalas() {
        var um = new BigDecimal("1.0");
        var outro = new BigDecimal("1.00");
        return !um.equals(outro) && um.compareTo(outro) == 0;
    }

    /**
     * Divide o total e arredonda cada cota com HALF_UP.
     *
     * @param total valor a dividir
     * @param partes número de cotas
     * @return valor individual com duas casas
     * @throws ArithmeticException se partes for zero
     */
    public static BigDecimal calcularCota(BigDecimal total, int partes) {
        return total.divide(BigDecimal.valueOf(partes), 2, RoundingMode.HALF_UP);
    }
}
