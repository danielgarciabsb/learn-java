package org.aprenderjava.fundamentos.controle;

import java.util.List;

/** Usa if, switch, for, while e do-while para dirigir a execução. */
public final class FluxoDeControle {

    private FluxoDeControle() {
    }

    /**
     * Classifica uma nota de zero a vinte.
     *
     * @param nota nota no intervalo de zero a vinte
     * @return classificação obtida
     * @throws IllegalArgumentException se a nota estiver fora do intervalo
     */
    public static String classificar(int nota) {
        if (nota < 0 || nota > 20) {
            throw new IllegalArgumentException("A nota deve estar entre 0 e 20");
        }
        if (nota >= 10) {
            return "aprovado";
        }
        return "em revisão";
    }

    /**
     * Identifica dois dias com a forma clássica de switch.
     *
     * @param numero posição do dia
     * @return nome do dia demonstrado ou outro
     */
    public static String dia(int numero) {
        String nome;
        switch (numero) {
            case 1:
                nome = "segunda";
                break;
            case 2:
                nome = "terça";
                break;
            default:
                nome = "outro";
        }
        return nome;
    }

    /**
     * Compara os laços quando a condição inicial é falsa.
     *
     * @return contagens de for, while e do-while, respectivamente
     */
    public static List<Integer> contarRepeticoes() {
        int comFor = 0;
        int limite = 0;
        for (int i = 0; i < limite; i++) {
            comFor++;
        }
        int comWhile = 0;
        while (comWhile < limite) {
            comWhile++;
        }
        int comDoWhile = 0;
        do {
            comDoWhile++;
        } while (comDoWhile < limite);
        return List.of(comFor, comWhile, comDoWhile);
    }

    /**
     * Soma os ímpares positivos até o limite inclusivo.
     *
     * @param limite maior valor permitido
     * @return soma dos ímpares positivos
     */
    public static long somarImpares(int limite) {
        long soma = 0;
        for (long valor = 1; valor <= limite; valor += 2) {
            soma += valor;
        }
        return soma;
    }
}
