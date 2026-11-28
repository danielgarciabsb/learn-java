# Threads, Runnable e interrupção

Inicia uma thread de plataforma e coopera com a interrupção. Runnable representa o trabalho. start cria um fluxo de execução separado. join aguarda sua conclusão e torna visíveis suas escritas ao chamador. InterruptedException sinaliza um pedido de interrupção.

## Exemplos

A tarefa executa em outra thread e a identifica como thread de plataforma.

**Atenção.** Chamar run executa diretamente na thread atual. Ao capturar InterruptedException sem propagá-la, restaure o sinal se o nível superior precisa observá-lo.

- [Código dos exemplos](ThreadsDePlataforma.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/concorrencia/threads/ThreadsDePlataformaTest.java)

```bash
./mvnw -Dtest=ThreadsDePlataformaTest test
```

## Exercício

Interrompa uma tarefa que aguarda um latch e registre se ela restaurou o sinal.

Resultado esperado. A tarefa sai da espera e confirma o estado de interrupção.

[Solução em `interromperTarefa`](ThreadsDePlataforma.java#L39) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/concorrencia/threads/ThreadsDePlataformaTest.java#L19)
