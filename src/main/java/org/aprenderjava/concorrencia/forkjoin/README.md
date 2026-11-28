# Fork/Join

Divide uma tarefa recursivamente e combina resultados em um pool próprio. RecursiveTask permite dividir o trabalho em subproblemas. Faça fork de um ramo, processe o outro e use join para combinar. A granularidade determina quando calcular diretamente.

## Para que serve

Use Fork/Join para trabalho de CPU que divide a entrada em partes independentes e depois combina os resultados, como calcular estatísticas sobre um grande conjunto de números. Um limite mínimo de trabalho por tarefa ajuda a manter o custo da divisão sob controle.

## Como funciona

Uma `RecursiveTask` pode enfileirar uma parte com `fork()`, calcular a outra na thread atual e combinar com o resultado de `join()`. Workers ociosos podem obter tarefas pendentes de outros workers. O limiar decide quando calcular em um laço, reduzindo a criação de subtarefas pequenas.

## Exemplos

A soma de 1, 2, 3 e 4 é 10.

**Atenção.** Dividir até tarefas unitárias pode custar mais que o trabalho original. Use um limiar e evite bloqueio de I/O nesse pool.

- [Código dos exemplos](DividirEConquistar.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/forkjoin/DividirEConquistarTest.java)

```bash
./mvnw -Dtest=DividirEConquistarTest test
```

## Exercício

Teste a redução com valores negativos e com um array vazio. Explique por que o caso vazio devolve zero.

Resultado esperado. A soma de 5, −7 e 3 é 1. A soma vazia é 0.

[Solução em `somar`](DividirEConquistar.java#L18) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/forkjoin/DividirEConquistarTest.java#L19)
