# Expressões switch e yield

Transforma uma seleção em um valor com switch. Casos com seta executam somente o braço escolhido. Um braço em bloco devolve o valor com yield. Um switch expressão precisa ser exaustivo.

Switch expressão foi preview no Java 12 e 13 e tornou-se definitivo no 14.

## Para que serve

Use uma expressão `switch` quando cada caso produz um valor, como converter um estado de pedido em um rótulo. Um bloco com `yield` permite fazer um cálculo intermediário antes de devolver o valor do caso.

## Como funciona

Uma expressão `switch` precisa produzir um valor para cada entrada aceita ou terminar com uma exceção. Braços com seta executam apenas o caso selecionado. Em um braço escrito como bloco, `yield` entrega o valor calculado à expressão `switch` que o contém.

## Exemplos

O modo curto resulta em Java e o longo resulta em Linguagem Java.

**Atenção.** Yield devolve o valor do braço à expressão. Return sairia do método e não é permitido para esse fim dentro do braço.

- [Código dos exemplos](ExpressoesSwitch.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/modernos/switchexpressao/ExpressoesSwitchTest.java)

```bash
./mvnw -Dtest=ExpressoesSwitchTest test
```

## Exercício

Adicione o modo legível com bloco, normalizando espaços antes de montar uma descrição.

Resultado esperado. O modo descritivo para Java com espaços retorna Tema: Java.

[Solução em `descrever`](ExpressoesSwitch.java#L30) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/modernos/switchexpressao/ExpressoesSwitchTest.java#L20)
