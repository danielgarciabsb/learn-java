# Locks, deadlock e prevenção

Demonstra um ciclo de espera entre duas threads e o evita com ordem global de locks. Cada thread segura um lock e aguarda o outro. Um latch garante que as duas adquiram o primeiro antes de tentar o segundo. ThreadMXBean detecta o ciclo de espera. A solução adquire os dois locks na mesma ordem.

## Para que serve

Estude deadlock para diagnosticar situações em que várias tarefas param esperando umas pelas outras. Em transferências simultâneas entre duas contas, por exemplo, todas as operações podem adquirir primeiro o lock da conta de menor identificador para impedir um ciclo de espera.

## Como funciona

O deadlock do exemplo forma um ciclo de dependência. A primeira thread possui A e espera B, enquanto a segunda possui B e espera A. `ThreadMXBean` examina os bloqueios para detectar esse ciclo. Se todas as operações adquirem A antes de B, ninguém pode reservar B e esperar A, eliminando essa possibilidade de ciclo.

No diagnóstico de uma aplicação, verifique também a capacidade disponível para executar tarefas dependentes e a frequência de novas tentativas. [Thread starvation](../starvation/README.md) · [Livelock](../livelock/README.md)

## Exemplos

O teste inicia uma JVM filha e confirma que ThreadMXBean encontrou os dois participantes do ciclo.

**Atenção.** Use a mesma ordem para qualquer código que adquire o mesmo par de locks. O exemplo inseguro roda em processo isolado.

- [Código dos exemplos](Deadlock.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/deadlock/DeadlockTest.java)

```bash
./mvnw -Dtest=DeadlockTest test
```

## Exercício

Inicie duas operações que precisam dos mesmos locks e capture ambas as conclusões.

Resultado esperado. As duas operações terminam no prazo e retornam a contagem 2.

[Solução em `executarEmOrdem`](Deadlock.java#L59) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/deadlock/DeadlockTest.java#L45)
