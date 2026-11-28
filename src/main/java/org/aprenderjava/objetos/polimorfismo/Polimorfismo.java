package org.aprenderjava.objetos.polimorfismo;

import java.util.List;

/** Calcula áreas de figuras através de um contrato compartilhado. */
public final class Polimorfismo {

    private Polimorfismo() {
    }

    /**
     * Soma as áreas disponíveis pela mesma interface.
     *
     * @return soma das áreas do retângulo e da figura de área fixa
     */
    public static double somarFiguras() {
        Figura retangulo = new Retangulo("cartaz", 3, 4);
        Figura areaFixa = () -> 5;
        return total(List.of(retangulo, areaFixa));
    }

    /**
     * Calcula a área de um triângulo por meio do catálogo.
     *
     * @return área do triângulo
     */
    public static double areaDeTriangulo() {
        return total(List.of(new Triangulo(3, 4)));
    }

    /** Contrato de uma figura que ocupa uma área. */
    private interface Figura {
        /** Calcula a área da figura. */
        double area();
    }

    /** Centraliza a identificação de figuras nomeadas. */
    private abstract static class FiguraNomeada implements Figura {
        private final String nome;

        FiguraNomeada(String nome) {
            this.nome = nome;
        }

        @Override
        public String toString() {
            return nome;
        }
    }

    /** Especializa a área como largura vezes altura. */
    private static final class Retangulo extends FiguraNomeada {
        private final double largura;
        private final double altura;

        Retangulo(String nome, double largura, double altura) {
            super(nome);
            this.largura = largura;
            this.altura = altura;
        }

        @Override
        public double area() {
            return largura * altura;
        }
    }

    /** Calcula a área como metade do produto entre base e altura. */
    private record Triangulo(double base, double altura) implements Figura {
        @Override
        public double area() {
            return base * altura / 2;
        }
    }

    /** Percorre os membros do catálogo por meio da interface comum. */
    private static double total(List<Figura> figuras) {
        return figuras.stream().mapToDouble(Figura::area).sum();
    }
}
