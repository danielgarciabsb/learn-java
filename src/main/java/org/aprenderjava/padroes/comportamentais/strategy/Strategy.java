package org.aprenderjava.padroes.comportamentais.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** Permite trocar um algoritmo mantendo o fluxo que o invoca. */
public final class Strategy {

    private Strategy() {
    }

    /**
     * Calcula o total com desconto de dez por cento.
     *
     * @return total após o desconto percentual
     */
    public static BigDecimal aplicarPercentual() {
        Politica percentual = subtotal -> subtotal.multiply(new BigDecimal("0.10"));
        return new Carrinho(percentual).total(new BigDecimal("100.00"));
    }

    /**
     * Calcula o total com a nova política de desconto fixo.
     *
     * @return totais das duas compras após o desconto fixo
     */
    public static List<BigDecimal> aplicarFixo() {
        Politica fixo = subtotal -> new BigDecimal("15.00");
        var carrinho = new Carrinho(fixo);
        return List.of(carrinho.total(new BigDecimal("100.00")),
                carrinho.total(new BigDecimal("10.00")));
    }

    /** Algoritmo de desconto usado pelo contexto. */
    private interface Politica {
        BigDecimal desconto(BigDecimal subtotal);
    }

    /** Aplica a estratégia escolhida mantendo a mesma regra de total. */
    private record Carrinho(Politica politica) {
        BigDecimal total(BigDecimal subtotal) {
            return subtotal.subtract(politica.desconto(subtotal))
                    .max(BigDecimal.ZERO)
                    .setScale(2, RoundingMode.HALF_UP);
        }
    }
}
