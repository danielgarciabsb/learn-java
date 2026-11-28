# Decorator

Acrescenta comportamento envolvendo um objeto com o mesmo contrato. Prefixo e Colchetes implementam Texto e delegam à origem antes de modificar o resultado. Podem envolver outro decorador.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Decorator para acrescentar comportamento a um objeto mantendo a mesma interface. Na leitura de um arquivo compactado, você pode envolver um `InputStream` com buffer e descompressão. O código consumidor continua usando a operação de leitura e a ordem das camadas fica explícita na composição.

## Como funciona

O decorador implementa a mesma interface do objeto que recebe no construtor. Cada chamada passa pelo decorador, que pode fazer trabalho antes ou depois de delegar ao objeto envolvido. Como outro decorador tem a mesma interface, é possível empilhar camadas. Inverter a composição de prefixo e colchetes altera o texto produzido.

## Exemplos

O texto Java recebe o prefixo Tema: e produz Tema: Java.

**Atenção.** A ordem de composição muda o resultado e deve ficar clara ao montar a cadeia.

- [Código dos exemplos](Decorator.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/decorator/DecoratorTest.java)

```bash
./mvnw -Dtest=DecoratorTest test
```

## Exercício

Envolva o prefixo com o decorador de colchetes.

Resultado esperado. O resultado é [Tema: Java].

[Solução em `combinarDecoradores`](Decorator.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/decorator/DecoratorTest.java#L19)
