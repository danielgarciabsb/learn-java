# Coleções sequenciadas

Usa a mesma API para obter extremos e inverter a ordem de encontro. SequencedCollection oferece getFirst, getLast e reversed. SequencedSet e SequencedMap também têm contrato de ordem de encontro. A vista invertida acompanha a coleção original.

SequencedCollection, SequencedSet e SequencedMap chegaram no Java 21.

## Para que serve

Use coleções sequenciadas quando a ordem de encontro faz parte do comportamento, como no histórico de itens abertos recentemente. A mesma interface ajuda a ler o primeiro e o último item ou percorrer do mais recente para o mais antigo.

## Como funciona

O contrato define uma ordem de encontro e operações nos extremos. A primeira posição da vista `reversed()` corresponde à última da origem. Em `ArrayList`, alterações na lista aparecem na vista, e o exemplo usa `List.copyOf` quando precisa guardar a ordem observada naquele instante. As operações mutáveis disponíveis dependem do tipo concreto. [API de SequencedCollection no JDK 21](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/SequencedCollection.html)

## Exemplos

Uma lista Java, JVM tem Java como primeiro e JVM como último. O mapa sequenciado lê a chave final 21.

**Atenção.** A vista retornada por reversed não é uma cópia. Operações de modificação dependem da implementação subjacente.

- [Código dos exemplos](ColecoesSequenciadas.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/sequenciadas/ColecoesSequenciadasTest.java)

```bash
./mvnw -Dtest=ColecoesSequenciadasTest test
```

## Exercício

Demonstre uma alteração na lista original após obter a vista reversa.

Resultado esperado. Com a adição de JVM à lista original, a vista passa a começar por JVM.

[Solução em `observarVistaReversa`](ColecoesSequenciadas.java#L36) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/sequenciadas/ColecoesSequenciadasTest.java#L21)
