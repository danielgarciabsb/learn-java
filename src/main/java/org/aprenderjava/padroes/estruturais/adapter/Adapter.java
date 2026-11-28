package org.aprenderjava.padroes.estruturais.adapter;

/** Adapta uma interface existente a um contrato esperado pelo cliente. */
public final class Adapter {

    private Adapter() {
    }

    /**
     * Converte quilômetros para o serviço em metros.
     *
     * @return resposta do medidor para 1500 metros
     */
    public static String medirUmQuilometroEMeio() {
        return new Adaptador(new Legado()).medir(1.5);
    }

    /**
     * Converte uma medida com fração de metro.
     *
     * @return resposta do medidor em metros arredondados
     */
    public static String arredondarMedicao() {
        return new Adaptador(new Legado()).medir(1.2346);
    }

    /** Interface esperada pelos clientes novos. */
    private interface Medidor {
        String medir(double quilometros);
    }

    /** Serviço original que conhece somente metros inteiros. */
    private static final class Legado {
        String medirEmMetros(long metros) {
            return metros + " m";
        }
    }

    /** Traduz a unidade e delega ao serviço legado. */
    private record Adaptador(Legado legado) implements Medidor {
        @Override
        public String medir(double quilometros) {
            return legado.medirEmMetros(Math.round(quilometros * 1000));
        }
    }
}
