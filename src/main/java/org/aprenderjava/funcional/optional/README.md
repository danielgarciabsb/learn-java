# Optional

Representa a ausência de um resultado de forma explícita. Optional.ofNullable aceita entradas nulas. map transforma o valor quando presente, filter restringe a presença e orElseGet calcula o valor alternativo só quando necessário.

Optional está disponível desde Java 8.

## Para que serve

Use `Optional` no retorno de operações em que a ausência é um resultado esperado, como procurar um cliente por código. O chamador pode transformar o valor se ele existir, calcular uma alternativa quando estiver ausente ou lançar uma exceção apropriada no ponto em que o valor passa a ser obrigatório.

## Como funciona

Um `Optional` carrega um valor presente ou representa ausência. `map` e `filter` só executam suas funções quando há valor. `flatMap` encadeia uma operação que já retorna `Optional`. Em `orElseGet`, o fornecedor é chamado apenas para o caso vazio, o que evita calcular antecipadamente uma alternativa custosa.

## Exemplos

A busca pelo nome Java entrega JAVA e nomes vazios ou ausentes são tratados como ausência.

**Atenção.** Chamar get sem verificar a presença pode lançar NoSuchElementException. orElse avalia seu argumento mesmo com valor presente.

- [Código dos exemplos](ValoresOpcionais.java)
- [Testes do capítulo](../../../../../../../src/test/java/org/aprenderjava/funcional/optional/ValoresOpcionaisTest.java)

```bash
./mvnw -Dtest=ValoresOpcionaisTest test
```

## Exercício

Adicione um fallback com Supplier e prove que ele é preguiçoso.

Resultado esperado. A entrada Java preserva JAVA e o fornecedor nem é chamado.

[Solução em `rotuloOuPadrao`](ValoresOpcionais.java#L33) · [Teste do exercício](../../../../../../../src/test/java/org/aprenderjava/funcional/optional/ValoresOpcionaisTest.java#L23)
