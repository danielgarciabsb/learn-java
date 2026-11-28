# Singleton

Fornece uma instância única de configuração por carregador de classes. Enum garante uma única instância por constante, e o padrão usa uma constante de configuração imutável.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Exemplos

Dois acessos a INSTANCIA produzem a mesma referência.

**Atenção.** Estado global mutável dificulta isolamento em testes. Prefira injetar o colaborador em consumidores.

- [Código dos exemplos](Singleton.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/singleton/SingletonTest.java)

```bash
./mvnw -Dtest=SingletonTest test
```

## Exercício

Escreva um consumidor que receba a configuração única por construtor e produza o título do catálogo.

Resultado esperado. O título obtido é Catálogo de Java.

[Solução em `tituloDoCatalogo`](Singleton.java#L25) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/criacionais/singleton/SingletonTest.java#L19)
