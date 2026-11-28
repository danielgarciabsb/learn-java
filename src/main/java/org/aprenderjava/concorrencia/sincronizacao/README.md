# Condições de corrida, sincronização e visibilidade

Compara interleavings, monitores, atomics, volatile e atualização atômica de mapas. Um incremento envolve leitura, cálculo e escrita. Duas tarefas podem perder atualizações. synchronized usa o mesmo monitor para exclusão mútua e visibilidade. AtomicInteger concentra o incremento em uma operação atômica. volatile publica alterações da variável, mas não torna ++ atômico.

## Para que serve

Use sincronização quando várias threads acessam dados compartilhados e uma atualização precisa preservar uma regra, como aumentar um contador sem perder incrementos. Atomics atendem operações simples sobre um valor, bloqueios protegem operações compostas e `volatile` ajuda a publicar sinais como o pedido de encerramento.

## Como funciona

Liberar um monitor em `synchronized` publica as escritas que precedem a liberação para uma aquisição posterior do mesmo monitor. Escrever em `volatile` publica para uma leitura posterior daquele campo. Isso resolve visibilidade na publicação do exemplo, mas um incremento compartilhado precisa de uma operação única, como `AtomicInteger.incrementAndGet()`, ou de uma seção protegida. [Modelo de memória do Java](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html)

## Exemplos

Duas tarefas leem 0 antes de escrever e o contador inseguro termina em 1. As versões protegidas chegam a 2.

**Atenção.** Para uma operação composta sobre um mapa concorrente, prefira operações atômicas como merge ou compute a combinar get com put.

- [Código dos exemplos](EstadoCompartilhado.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/sincronizacao/EstadoCompartilhadoTest.java)

```bash
./mvnw -Dtest=EstadoCompartilhadoTest test
```

## Exercício

Conte duas ocorrências concorrentes da mesma chave usando ConcurrentHashMap.merge.

Resultado esperado. A contagem final para Java é 2.

[Solução em `contarNoMapa`](EstadoCompartilhado.java#L96) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/sincronizacao/EstadoCompartilhadoTest.java#L24)
