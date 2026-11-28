# Streams, collectors e paralelismo

Combina transformações preguiçosas, agrupamento e reduções. Operações intermediárias como filter e map constroem o pipeline. A operação terminal percorre os dados. Agrupamento via collector pode acumular outra redução.

Streams, modo paralelo e Collectors chegaram no Java 8.

## Para que serve

Use streams para expressar um processamento em etapas, como filtrar pedidos pagos, extrair seus valores e somá-los. Os collectors ajudam a produzir resumos por grupo, como o total por cidade. Avalie paralelismo quando houver processamento suficiente, operações independentes e uma medição indicar benefício.

## Como funciona

As operações intermediárias descrevem um pipeline e o consumo começa na operação terminal. Um collector pode criar acumuladores parciais e combiná-los ao executar em paralelo. A operação de combinação precisa ser associativa e as funções devem evitar depender de estado externo mutável para produzir um resultado previsível.

## Exemplos

A soma paralela dos quadrados de 1 a 4 resulta em 30. O pipeline agrupa palavras em contagens pelo comprimento.

**Atenção.** Uma stream só pode ser consumida uma vez. Em paralelo, use funções sem estado e reduções associativas.

- [Código dos exemplos](Pipelines.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/funcional/streams/PipelinesTest.java)

```bash
./mvnw -Dtest=PipelinesTest test
```

## Exercício

Implemente um pipeline que remove strings vazias, normaliza e elimina duplicatas.

Resultado esperado. Java, java, espaço e JVM resultam em java e jvm nessa ordem.

[Solução em `normalizar`](Pipelines.java#L40) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/funcional/streams/PipelinesTest.java#L23)
