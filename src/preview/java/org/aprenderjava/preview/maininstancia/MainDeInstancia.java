package org.aprenderjava.preview.maininstancia;

/** Demonstra duas formas de inicialização com o lançador do JDK. */
public final class MainDeInstancia {

    /** Construtor utilizado pelo lançador de classes. */
    public MainDeInstancia() {
    }

    private final String tema = "Java";

    /** Permite que o lançador invoque um main de instância sem argumentos. */
    void main() {
        System.out.println("Classe nomeada: " + tema);
    }
}
