# State

Muda o comportamento de um objeto conforme seu estado interno. A Inscricao delega a confirmação ao Estado. Pendente avança para Confirmada. Confirmada preserva o estado, tornando a operação idempotente.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use State quando as operações de um objeto dependem da etapa do seu ciclo de vida. Um pedido pendente aceita pagamento, e um pedido pago passa a aceitar envio. Cada estado define o que acontece em cada operação e qual é a próxima etapa quando há transição.

## Como funciona

O contexto guarda uma referência ao estado atual e delega operações a ele. Cada implementação de estado define o comportamento da operação e o próximo estado. No capítulo, `Pendente.confirmar()` produz `Confirmada`, e `Confirmada.confirmar()` devolve a própria instância para preservar uma confirmação já feita.

## Exemplos

Uma inscrição pendente passa a confirmada.

**Atenção.** Mantenha as transições em um lugar definido. Replicar condições em todos os métodos facilita inconsistências.

- [Código dos exemplos](State.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/state/StateTest.java)

```bash
./mvnw -Dtest=StateTest test
```

## Exercício

Faça confirmar duas vezes sem criar uma segunda inscrição.

Resultado esperado. A segunda confirmação conserva o objeto de estado resultante da primeira.

[Solução em `confirmarDuasVezes`](State.java#L25) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/state/StateTest.java#L19)
