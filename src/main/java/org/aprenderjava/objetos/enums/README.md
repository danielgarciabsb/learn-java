# Enums e classes internas

Representa estados finitos com enum e cria tipos associados a um pedido. Uma constante enum pode conter dados e comportamento. Uma classe interna tem acesso à instância externa. Uma classe estática aninhada depende dos dados que recebe.

## Para que serve

Use `enum` para representar opções conhecidas, como os estados de uma entrega. Uma classe interna ajuda a modelar objetos que dependem de uma instância externa, como o iterador de uma coleção. Uma classe aninhada estática pode agrupar um tipo auxiliar, como o montador de uma configuração.

## Exemplos

Um pedido pago emite o recibo 42 pago.

**Atenção.** Persistir ordinal é frágil. Reordenar as constantes muda os valores numéricos.

- [Código dos exemplos](EnumsEClassesInternas.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/objetos/enums/EnumsEClassesInternasTest.java)

```bash
./mvnw -Dtest=EnumsEClassesInternasTest test
```

## Exercício

Use uma classe aninhada estática para gerar uma etiqueta sem capturar o pedido.

Resultado esperado. O identificador 42 produz Pedido #42.

[Solução em `gerarEtiqueta`](EnumsEClassesInternas.java#L25) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/objetos/enums/EnumsEClassesInternasTest.java#L19)
