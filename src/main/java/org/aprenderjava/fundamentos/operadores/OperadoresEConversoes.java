package org.aprenderjava.fundamentos.operadores;

import java.util.List;

/** Explora promoção numérica, divisão, curto-circuito e autoboxing. */
public final class OperadoresEConversoes {

    private OperadoresEConversoes() {
    }

    /**
     * Calcula quociente inteiro, quociente real e resto.
     *
     * @return quociente inteiro, quociente real e resto
     */
    public static List<Number> dividir() {
        return List.of(5 / 2, (double) 5 / 2, 5 % 2);
    }

    /**
     * Mostra a perda de bits ao estreitar um inteiro para byte.
     *
     * @return valor resultante do estreitamento para byte
     */
    public static int converterParaByte() {
        int valor = 257;
        byte estreito = (byte) valor;
        return estreito;
    }

    /**
     * Verifica o valor com curto-circuito antes do unboxing.
     *
     * @param numero valor opcional
     * @return true somente para inteiros positivos
     */
    public static boolean positivo(Integer numero) {
        return numero != null && numero > 0;
    }

    /**
     * Calcula a média promovendo o primeiro operando antes da soma.
     *
     * @param primeiro primeiro valor
     * @param segundo segundo valor
     * @return média aritmética
     */
    public static double media(int primeiro, int segundo) {
        return ((double) primeiro + segundo) / 2;
    }
}
