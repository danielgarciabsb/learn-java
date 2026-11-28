package org.aprenderjava.padroes.criacionais.abstractfactory;

import java.util.List;

/** Cria famílias de componentes compatíveis. */
public final class AbstractFactory {

    private AbstractFactory() {
    }

    /**
     * Monta a tela com os produtos da família clara.
     *
     * @return rótulos do botão e do menu claros
     */
    public static List<String> montarTelaClara() {
        return montar(new TemaClaro());
    }

    /**
     * Monta a tela com os produtos da família escura.
     *
     * @return rótulos do botão e do menu escuros
     */
    public static List<String> montarTelaEscura() {
        return montar(new TemaEscuro());
    }

    /** Produto que representa uma ação. */
    private record Botao(String rotulo) {
    }

    /** Produto que representa a navegação. */
    private record Menu(String rotulo) {
    }

    /** Define as operações para criar uma família de produtos. */
    private interface FabricaTela {
        Botao botao();
        Menu menu();
    }

    /** Cria os componentes do tema claro. */
    private static final class TemaClaro implements FabricaTela {
        public Botao botao() {
            return new Botao("botão claro");
        }

        public Menu menu() {
            return new Menu("menu claro");
        }
    }

    /** Cria os componentes do tema escuro. */
    private static final class TemaEscuro implements FabricaTela {
        public Botao botao() {
            return new Botao("botão escuro");
        }

        public Menu menu() {
            return new Menu("menu escuro");
        }
    }

    /** Cliente da fábrica que usa os componentes sem conhecer as classes concretas. */
    private static List<String> montar(FabricaTela fabrica) {
        return List.of(fabrica.botao().rotulo(), fabrica.menu().rotulo());
    }
}
