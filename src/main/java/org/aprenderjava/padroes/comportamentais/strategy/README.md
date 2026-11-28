# Strategy

Permite trocar um algoritmo mantendo o fluxo que o invoca. Carrinho delega o desconto a uma Politica. O cliente escolhe uma implementação para a compra.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Strategy quando o mesmo fluxo deve poder escolher entre várias formas de resolver uma etapa. Num checkout, o cálculo de frete pode usar retirada, entrega expressa ou entrega padrão. O checkout chama a estratégia selecionada de acordo com o pedido.

## Como funciona

O contexto guarda uma implementação do contrato do algoritmo e a invoca no ponto de decisão. O cliente fornece a estratégia percentual ou fixa ao criar o carrinho. A regra comum de calcular o total continua no carrinho, incluindo o limite inferior zero e o arredondamento.

## Exemplos

A estratégia de 10% reduz 100,00 para 90,00.

**Atenção.** Deixe explícito quem seleciona a estratégia e quais unidades e arredondamento fazem parte do contrato.

- [Código dos exemplos](Strategy.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/strategy/StrategyTest.java)

```bash
./mvnw -Dtest=StrategyTest test
```

## Exercício

Adicione uma política de desconto fixa de 15,00 que não deixe o total negativo.

Resultado esperado. Uma compra de 100,00 totaliza 85,00 e uma de 10,00 totaliza 0,00.

[Solução em `aplicarFixo`](Strategy.java#L28) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/strategy/StrategyTest.java#L22)
