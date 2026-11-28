# Threads virtuais

Executa tarefas independentes em threads virtuais do Java 21. Executors.newVirtualThreadPerTaskExecutor cria uma thread virtual por tarefa. Essas threads são adequadas para concorrência com bloqueio, como esperar I/O. O trabalho intensivo de CPU continua limitado pelos recursos da máquina.

Threads virtuais se tornaram definitivas no Java 21 (JEP 444), após preview no 19 e no 20.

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
