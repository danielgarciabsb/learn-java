# Singleton

Fornece uma instância única de configuração por carregador de classes. Enum garante uma única instância por constante, e o padrão usa uma constante de configuração imutável.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Singleton quando existe uma razão concreta para compartilhar exatamente uma instância no escopo escolhido, como um catálogo de códigos fixos da aplicação. O padrão fornece acesso à mesma instância. Passar essa instância aos consumidores pelo construtor mantém a dependência visível.

## Como funciona

O `enum` do capítulo tem uma constante que é criada durante a inicialização do tipo. As consultas a essa constante obtêm a mesma referência para aquele carregador de classes. A JVM garante que as threads vejam a instância inicializada. Se a instância guardar estado mutável, as alterações nesse estado precisam de sua própria sincronização.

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
