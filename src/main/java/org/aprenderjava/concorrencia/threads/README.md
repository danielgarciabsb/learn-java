# Threads, Runnable e interrupção

Inicia uma thread de plataforma e coopera com a interrupção. Runnable representa o trabalho. start cria um fluxo de execução separado. join aguarda sua conclusão e torna visíveis suas escritas ao chamador. InterruptedException sinaliza um pedido de interrupção.

## Para que serve

Use `Runnable` para descrever uma ação sem valor de retorno, e uma thread para executá-la fora do fluxo atual. Por exemplo, um processo em segundo plano pode consumir mensagens até receber um pedido de interrupção. O controle direto da `Thread` também é útil para aprender quem inicia, aguarda e interrompe o trabalho.

## Como funciona

`start()` solicita a execução de `run()` em uma thread separada. Chamar `run()` diretamente executa o método no fluxo atual. Após um `join()` bem-sucedido, as ações da thread terminada são visíveis ao chamador. `interrupt()` sinaliza um pedido cooperativo. Esperas como `await()` podem lançar `InterruptedException` e limpar o sinal, que o código pode restaurar ao sair. [Modelo de memória do Java](https://docs.oracle.com/javase/specs/jls/se21/html/jls-17.html)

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
