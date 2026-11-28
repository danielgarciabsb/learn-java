# Executores, Callable e Future

Envia uma tarefa para um executor e observa sucesso, falha, timeout e cancelamento. Callable produz um resultado ou lança uma exceção. Future permite esperar, inspecionar um resultado concluído ou solicitar cancelamento. Timeout em get limita a espera do chamador e não cancela a tarefa.

Os executores e Future são anteriores ao Java 8. Future.resultNow e state chegaram no Java 19.

## Para que serve

Use `ExecutorService` quando um componente precisa enviar tarefas para execução e gerenciar o ciclo de vida do executor, como ao gerar relatórios em segundo plano. Um `Callable` representa um cálculo que devolve resultado, e o `Future` permite que o chamador consulte a conclusão, limite a espera ou solicite cancelamento.

## Como funciona

`submit()` entrega a tarefa ao executor e devolve um `Future` que acompanha sua conclusão. Quando a tarefa falha, `get()` expõe a causa em `ExecutionException`. O prazo de `get(timeout, unidade)` limita o tempo do chamador, e `cancel(true)` solicita interrupção se a tarefa já estiver executando. Depois do sucesso, `resultNow()` obtém o valor imediatamente.

Uma tarefa que chama `get()` para aguardar outra tarefa do mesmo pool ocupa um worker durante a espera. Quando todos os workers estão ocupados, a tarefa dependente pode ficar presa na fila. Ao definir o executor, considere também como ele reage quando sua capacidade de receber trabalho se esgota. [Thread starvation](../starvation/README.md) · [Saturação e backpressure](../saturacao/README.md)

## Exemplos

A tarefa calcula 21, e uma segunda tarefa lança uma exceção que chega como causa de ExecutionException.

**Atenção.** Cancelamento com interrupção é cooperativo. A tarefa precisa responder ao sinal.

- [Código dos exemplos](ExecutoresEFuture.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/future/ExecutoresEFutureTest.java)

```bash
./mvnw -Dtest=ExecutoresEFutureTest test
```

## Exercício

Provoque um timeout com uma tarefa bloqueada e cancele o Future explicitamente.

Resultado esperado. O primeiro get lança TimeoutException e, depois do cancelamento, get lança CancellationException.

[Solução em `expirarECancelar`](ExecutoresEFuture.java#L57) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/future/ExecutoresEFutureTest.java#L24)
