# Controle de fluxo

Usa if, switch, for, while e do-while para dirigir a execução. If decide com uma condição booleana. Um do-while executa seu corpo ao menos uma vez.

## Para que serve

Use condicionais para escolher uma ação, como aprovar um pedido dentro do limite de crédito. Use `for` para percorrer uma coleção ou um intervalo conhecido, `while` para continuar até um evento e `do-while` para executar pelo menos uma tentativa, como mostrar um menu interativo.

## Como funciona

Em `for` e `while`, a condição é avaliada antes de cada execução do corpo. Em `do-while`, ela é avaliada depois do corpo. Um `switch` com rótulos clássicos pode seguir executando o próximo caso após o primeiro selecionado. `break` encerra essa execução no ponto escolhido.

## Exemplos

O exemplo classifica uma nota, indica um dia pelo switch e compara os três tipos de laço.

**Atenção.** No switch clássico, use break para evitar a execução do próximo caso.

- [Código dos exemplos](FluxoDeControle.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/fundamentos/controle/FluxoDeControleTest.java)

```bash
./mvnw -Dtest=FluxoDeControleTest test
```

## Exercício

Some os ímpares positivos até um limite inclusivo.

Resultado esperado. O limite 7 resulta em 16 e o limite zero em 0.

[Solução em `somarImpares`](FluxoDeControle.java#L77) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/fundamentos/controle/FluxoDeControleTest.java#L27)
