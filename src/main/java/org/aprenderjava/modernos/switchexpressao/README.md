# Expressões switch e yield

Transforma uma seleção em um valor com switch. Casos com seta executam somente o braço escolhido. Um braço em bloco devolve o valor com yield. Um switch expressão precisa ser exaustivo.

Switch expressão foi preview no Java 12 e 13 e tornou-se definitivo no 14.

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
