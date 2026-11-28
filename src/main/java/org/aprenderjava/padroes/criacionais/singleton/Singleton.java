package org.aprenderjava.padroes.criacionais.singleton;

/** Fornece uma instância única de configuração por carregador de classes. */
public final class Singleton {

    private Singleton() {
    }

    /**
     * Compara as referências obtidas por dois caminhos.
     *
     * @return true se os dois acessos entregarem a mesma referência
     */
    public static boolean compartilharInstancia() {
        Configuracao primeira = Configuracao.INSTANCIA;
        Configuracao segunda = Configuracao.valueOf("INSTANCIA");
        return primeira == segunda;
    }

    /**
     * Obtém o título pelo consumidor que recebe a configuração.
     *
     * @return título montado pelo catálogo
     */
    public static String tituloDoCatalogo() {
        Catalogo catalogo = new Catalogo(Configuracao.INSTANCIA);
        return catalogo.titulo();
    }

    /** Singleton de configuração sem estado mutável. */
    private enum Configuracao {
        INSTANCIA;

        final String plataforma = "Java";
    }

    /** Consumidor cuja dependência é declarada no construtor. */
    private record Catalogo(Configuracao configuracao) {
        String titulo() {
            return "Catálogo de " + configuracao.plataforma;
        }
    }
}
