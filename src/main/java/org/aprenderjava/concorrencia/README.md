# Concorrência

Concorrência trata de fazer tarefas progredirem no mesmo período. Os capítulos passam pelo início de uma thread, pelo envio e pela composição de tarefas e pela coordenação de acesso a dados compartilhados. Os problemas de progresso, chamados de *liveness*, aparecem quando uma tarefa demora indefinidamente para concluir, mesmo com o processo de pé.

## Capítulos

- [Threads, Runnable e interrupção](threads/README.md)
- [Executores, Callable e Future](future/README.md)
- [Saturação de pools e backpressure](saturacao/README.md)
- [CompletableFuture](completable/README.md)
- [Condições de corrida, sincronização e visibilidade](sincronizacao/README.md)
- [Fork/Join](forkjoin/README.md)
- [Locks, deadlock e prevenção](deadlock/README.md)
- [Thread starvation e acesso justo](starvation/README.md)
- [Livelock](livelock/README.md)
- [Threads virtuais](virtuais/README.md)

## Como reconhecer problemas de progresso

| Fenômeno | O que observar |
| --- | --- |
| Deadlock | Há um ciclo de dependências. Cada participante espera que outro libere um recurso ou conclua uma ação. |
| Thread starvation | Uma tarefa espera acesso repetidamente, enquanto outras podem seguir progredindo. |
| Livelock | As tarefas continuam executando tentativas, mas as operações envolvidas permanecem pendentes. |
| Saturação | A capacidade de admitir novas tarefas se esgota. Os workers ainda podem concluir o trabalho em andamento. |

Compare capturas de pilha em instantes diferentes com indicadores de progresso, como tarefas concluídas, tempo de espera, novas tentativas e tamanho da fila. Uma captura isolada mostra onde as threads estavam naquele instante.

[Voltar à trilha completa](../../../../../../README.md)
