# Executores, Callable e Future

Envia uma tarefa para um executor e observa sucesso, falha, timeout e cancelamento. Callable produz um resultado ou lança uma exceção. Future permite esperar, inspecionar um resultado concluído ou solicitar cancelamento. Timeout em get limita a espera do chamador e não cancela a tarefa.

Os executores e Future são anteriores ao Java 8. Future.resultNow e state chegaram no Java 19.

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
