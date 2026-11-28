# Exceções e recursos

Usa exceções para distinguir conteúdo inválido de falhas de I/O. IOException exige tratamento ou declaração. IllegalArgumentException é unchecked. O try-with-resources fecha o recurso, inclusive na presença de exceções.

## Para que serve

Use exceções para comunicar que uma operação falhou, como ao importar um arquivo corrompido, e capturá-las onde é possível tomar uma decisão sobre a falha. Use `try-with-resources` para fechar arquivos, conexões e outros recursos ao sair do bloco, inclusive se a leitura lançar uma exceção.

## Como funciona

Uma exceção sai do ponto de falha e percorre a pilha até encontrar um `catch` compatível. Exceções checked como `IOException` exigem captura ou declaração no método. `try-with-resources` fecha os recursos na ordem inversa da abertura. Se a leitura e o fechamento falharem, a falha de fechamento fica em `getSuppressed()` na exceção da leitura.

## Exemplos

Um BufferedReader lê 21 e sempre é fechado. O texto abc gera DadoInvalido com NumberFormatException como causa.

**Atenção.** Quando o corpo e o fechamento falham, a exceção do fechamento é suprimida pela principal.

- [Código dos exemplos](TratamentoDeExcecoes.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/objetos/excecoes/TratamentoDeExcecoesTest.java)

```bash
./mvnw -Dtest=TratamentoDeExcecoesTest test
```

## Exercício

Capture uma exceção que sai do corpo do try junto com a falha de close.

Resultado esperado. A mensagem principal é leitura e a suprimida é fechamento.

[Solução em `mostrarErrosSuprimidos`](TratamentoDeExcecoes.java#L38) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/objetos/excecoes/TratamentoDeExcecoesTest.java#L34)
