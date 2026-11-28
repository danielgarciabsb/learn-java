# Iterator

Percorre uma coleção sem revelar sua forma de armazenamento. Temas implementa Iterable. Cada iterator mantém a própria posição em um array privado.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Iterator para percorrer elementos de maneira uniforme, mesmo quando cada estrutura os armazena de um jeito diferente. Um leitor de catálogo pode entregar itens na ordem escolhida e preservar a posição de cada leitura, permitindo que dois consumidores percorram o catálogo independentemente.

## Exemplos

O laço for-each visita Java e JVM na ordem cadastrada.

**Atenção.** Next deve lançar NoSuchElementException depois do fim. Cada novo iterador precisa de cursor próprio.

- [Código dos exemplos](IteratorPattern.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/iterator/IteratorPatternTest.java)

```bash
./mvnw -Dtest=IteratorPatternTest test
```

## Exercício

Use dois iteradores da mesma coleção e avance apenas o primeiro duas vezes.

Resultado esperado. Ambos começam em Java e o primeiro ainda chega a JVM de forma independente.

[Solução em `percorrerComCursoresIndependentes`](IteratorPattern.java#L32) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/iterator/IteratorPatternTest.java#L23)
