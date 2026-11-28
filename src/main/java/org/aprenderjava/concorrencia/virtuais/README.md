# Threads virtuais

Executa tarefas independentes em threads virtuais do Java 21. Executors.newVirtualThreadPerTaskExecutor cria uma thread virtual por tarefa. Essas threads são adequadas para concorrência com bloqueio, como esperar I/O. O trabalho intensivo de CPU continua limitado pelos recursos da máquina.

Threads virtuais se tornaram definitivas no Java 21 (JEP 444), após preview no 19 e no 20.

## Para que serve

Use threads virtuais quando precisa manter muitas tarefas concorrentes que passam boa parte do tempo aguardando I/O, como chamadas HTTP. Cada tarefa pode usar código bloqueante comum. Se o serviço remoto ou o banco tiver capacidade limitada, um semáforo pode limitar quantas tarefas o acessam ao mesmo tempo.

## Como funciona

A JVM executa threads virtuais sobre threads de plataforma chamadas portadoras. Em muitos bloqueios de I/O, a thread virtual pode liberar a portadora até poder progredir. Isso permite aumentar a concorrência em cargas com espera. Um semáforo controla o acesso simultâneo a um recurso com capacidade própria, como um pool de conexões.

No Java 21, uma thread virtual que bloqueia dentro de um bloco `synchronized` ou de código nativo pode manter sua portadora ocupada (*pinning*). Se isso acontece com frequência e por muito tempo, sobra menos capacidade para executar outras threads virtuais. O evento `jdk.VirtualThreadPinned` do JDK Flight Recorder ajuda a localizar esses casos. [Guia de threads virtuais do Java 21](https://docs.oracle.com/en/java/javase/21/core/virtual-threads.html)

## Exemplos

Duas tarefas sinalizam que são virtuais e que rodam em threads distintas.

**Atenção.** Não use um pool para reutilizar threads virtuais em um executor por tarefa. Limite o acesso ao recurso escasso com um semáforo.

- [Código dos exemplos](ThreadsVirtuais.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/virtuais/ThreadsVirtuaisTest.java)

```bash
./mvnw -Dtest=ThreadsVirtuaisTest test
```

## Exercício

Execute duas tarefas virtuais que compartilham apenas uma permissão.

Resultado esperado. O pico de tarefas dentro da região protegida é 1.

[Solução em `limitarAcesso`](ThreadsVirtuais.java#L44) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/virtuais/ThreadsVirtuaisTest.java#L19)
