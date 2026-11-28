# Saturação de pools e backpressure

Um pool com capacidade limitada fica saturado quando todos os workers estão ocupados, a fila está cheia e o executor já atingiu seu limite de threads. A próxima submissão aciona a política de rejeição. Backpressure, ou contrapressão, é o mecanismo que faz o produtor ajustar seu ritmo quando o consumidor chega ao limite.

## Para que serve

Defina limites para que picos no envio de tarefas tenham uma consequência previsível. Num serviço que gera relatórios, por exemplo, uma fila limitada protege a memória e torna explícito o que fazer quando a entrada de trabalho supera a capacidade de processamento. O serviço pode sinalizar a sobrecarga ao produtor ou fazê-lo gastar tempo executando parte do trabalho.

## Como funciona

Ao receber uma tarefa, `ThreadPoolExecutor` tenta criar um worker até atingir `corePoolSize`. A partir daí, tenta enfileirar. Se a fila estiver cheia, tenta criar um worker até `maximumPoolSize` e, se isso também falhar, chama a política de rejeição. Uma fila sem limite prático, como a usada por `Executors.newFixedThreadPool()`, pode acumular trabalho e aumentar a latência e o consumo de memória sob carga sustentada. [Documentação de `ThreadPoolExecutor`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ThreadPoolExecutor.html)

Com o executor ativo, `AbortPolicy` sinaliza a rejeição com `RejectedExecutionException`. `CallerRunsPolicy` executa a tarefa na thread que a submeteu, desacelerando esse produtor enquanto a tarefa roda. Isso também pode ocupar uma thread que precisa continuar responsiva, como a de um loop de eventos. Monitore tempo de espera na fila, ocupação, conclusões e rejeições. [Políticas de rejeição do `ThreadPoolExecutor`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/ThreadPoolExecutor.html)

## Exemplos

O executor tem um worker e uma posição na fila. Um `CountDownLatch` mantém a primeira tarefa ocupando o worker enquanto a segunda preenche a fila. A terceira aciona a política configurada.

- [Código dos exemplos](SaturacaoDoPool.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/saturacao/SaturacaoDoPoolTest.java)

```bash
./mvnw -Dtest=SaturacaoDoPoolTest test
```

## Exercício

Troque `AbortPolicy` por `CallerRunsPolicy` e compare a thread que submeteu a terceira tarefa com a thread que a executou.

Resultado esperado. As duas referências apontam para a mesma thread.

[Solução em `executarNoChamador`](SaturacaoDoPool.java#L38) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/saturacao/SaturacaoDoPoolTest.java#L20)
