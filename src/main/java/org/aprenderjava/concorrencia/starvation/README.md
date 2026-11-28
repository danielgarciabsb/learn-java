# Thread starvation e acesso justo

Starvation, ou inanição de threads, ocorre quando uma thread fica sem acesso a um recurso necessário para progredir, como CPU, um lock ou uma vaga em um executor. O restante do sistema pode continuar trabalhando. Uma espera pontual sob contenção é normal. Para investigar starvation, procure um padrão de espera prolongada acompanhado de falta de progresso. [Java Tutorials sobre starvation e livelock](https://docs.oracle.com/javase/tutorial/essential/concurrency/starvelive.html)

## Para que serve

Use esse conceito para diagnosticar tarefas que ficam paradas mesmo com o serviço ainda respondendo. Um exemplo é um executor de relatórios em que cada tarefa ocupa um worker, enfileira uma etapa de cálculo no mesmo pool e espera o resultado. Se todos os workers fizerem isso, nenhuma etapa dependente consegue começar.

## Como funciona

### Starvation em um pool de threads

Cada tarefa principal segura uma vaga enquanto espera o resultado de outra que depende dessa mesma capacidade. Se a espera for indefinida, essa dependência impede o pool de avançar (*thread pool starvation deadlock*). `ThreadMXBean.findDeadlockedThreads()` detecta ciclos de aquisição de monitores e de sincronizadores com dono entre threads de plataforma. Uma espera em `Future.get()` por uma tarefa que está na fila pode ficar fora desse diagnóstico. Compare a ocupação do pool, o tempo de fila, a taxa de conclusão e as pilhas dos workers. [Documentação de `ThreadMXBean`](https://docs.oracle.com/en/java/javase/21/docs/api/java.management/java/lang/management/ThreadMXBean.html)

Com `CompletableFuture`, a primeira etapa termina e devolve o worker ao pool. A próxima etapa pode usar a mesma vaga. Quando o chamador precisa aguardar o resultado de forma síncrona, faça essa espera fora do pool responsável pelo cálculo.

### Justiça de locks (*fairness*)

Sob contenção, `new ReentrantLock(true)` favorece quem espera há mais tempo. Isso reduz a variação da espera e pode diminuir a vazão. A política do lock e o escalonamento de CPU são mecanismos independentes. A chamada `tryLock()` sem prazo pode adquirir um lock livre mesmo quando há threads na fila. Para uma tentativa imediata que respeite a política justa, use `tryLock(0, TimeUnit.SECONDS)`, que também verifica interrupção. [Documentação de `ReentrantLock`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/concurrent/locks/ReentrantLock.html)

### Inversão de prioridade

Uma thread de prioridade alta espera um lock mantido por outra de prioridade baixa. Uma terceira de prioridade intermediária pode ocupar a CPU e atrasar a liberação do lock, atrasando indiretamente a de prioridade alta. Reduzir o trabalho dentro da seção crítica diminui esse tempo de dependência. O efeito depende do escalonador. [Descrição do mecanismo na documentação do kernel Linux](https://www.kernel.org/doc/html/v6.1/locking/rt-mutex-design.html)

## Exemplos

Um executor com apenas um worker executa a tarefa principal. Ela enfileira a dependente e usa `get(0, TimeUnit.NANOSECONDS)` para observar o timeout imediato. A dependente só pode começar quando o worker terminar a tarefa atual. Assim, a demonstração tem resultado previsível sem pausas artificiais.

- [Código dos exemplos](Starvation.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/starvation/StarvationTest.java)

```bash
./mvnw -Dtest=StarvationTest test
```

## Exercício

Use o mesmo executor para calcular 20 na primeira etapa e somar 1 na segunda. Encadeie as etapas e espere o resultado na thread chamadora.

Resultado esperado. O único worker executa as duas etapas e o resultado é 21.

[Solução em `encadearSemBloquear`](Starvation.java#L47) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/starvation/StarvationTest.java#L19)
