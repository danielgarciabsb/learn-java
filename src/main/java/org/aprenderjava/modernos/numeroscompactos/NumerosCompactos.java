package org.aprenderjava.modernos.numeroscompactos;

import java.text.NumberFormat;
import java.util.Locale;

/** Usa NumberFormat para apresentar magnitudes em um locale conhecido. */
public final class NumerosCompactos {

    private NumerosCompactos() {
    }

    /**
     * Formata 1500 no padrão compacto curto.
     *
     * @return representação no estilo curto e locale dos EUA
     */
    public static String formatoCurto() {
        NumberFormat formato = NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.SHORT);
        formato.setMaximumFractionDigits(1);
        return formato.format(1500);
    }

    /**
     * Exibe dois milhões no estilo compacto longo.
     *
     * @return representação no estilo longo e locale dos EUA
     */
    public static String formatoLongo() {
        return NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.LONG).format(2_000_000);
    }
}
