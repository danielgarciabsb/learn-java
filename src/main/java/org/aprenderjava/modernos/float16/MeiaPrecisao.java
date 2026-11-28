package org.aprenderjava.modernos.float16;

/** Converte números de ponto flutuante entre float e IEEE 754 binary16. */
public final class MeiaPrecisao {

    private MeiaPrecisao() {
    }

    /**
     * Converte um valor representável em meia precisão.
     *
     * @return valor reconstruído em float
     */
    public static float converterExato() {
        return idaEVolta(1.5f);
    }

    /**
     * Empacota e recupera um valor em binary16.
     *
     * @param valor número no formato float
     * @return número após a redução de precisão
     */
    public static float idaEVolta(float valor) {
        short bits = Float.floatToFloat16(valor);
        return Float.float16ToFloat(bits);
    }
}
