# Operadores, conversões e boxing

Explora promoção numérica, divisão, curto-circuito e autoboxing. A divisão inteira descarta a parte fracionária. && avalia o segundo operando somente quando necessário.

## Para que serve

Use operadores para calcular totais, combinar condições e converter resultados. Ao exibir a porcentagem de tarefas concluídas, por exemplo, promova os operandos antes da divisão para preservar a fração. O boxing aparece quando números são guardados em uma coleção como `List<Integer>`.

## Como funciona

O tipo dos operandos determina o tipo da operação antes da atribuição. Em `double media = 5 / 2`, a divisão inteira já produziu `2` quando ocorre a conversão para `double`. Em `5 / 2.0`, a promoção ocorre antes da divisão. O cast para `byte` conserva os oito bits menos significativos e o unboxing exige um wrapper com valor presente.

## Exemplos

Os exemplos calculam 5 / 2 como 2, 5.0 / 2 como 2,5 e 5 % 2 como 1. O cast de 257 para byte resulta em 1.

**Atenção.** O unboxing de um Integer nulo lança NullPointerException. Compare o valor de wrappers com equals.

- [Código dos exemplos](OperadoresEConversoes.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/fundamentos/operadores/OperadoresEConversoesTest.java)

```bash
./mvnw -Dtest=OperadoresEConversoesTest test
```

## Exercício

Calcule a média de dois int, preservando decimais e evitando overflow.

Resultado esperado. A média de Integer.MAX_VALUE e Integer.MAX_VALUE − 1 é 2147483646,5.

[Solução em `media`](OperadoresEConversoes.java#L48) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/fundamentos/operadores/OperadoresEConversoesTest.java#L24)
