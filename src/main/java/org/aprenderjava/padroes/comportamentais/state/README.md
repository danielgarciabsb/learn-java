# State

Muda o comportamento de um objeto conforme seu estado interno. A Inscricao delega a confirmação ao Estado. Pendente avança para Confirmada. Confirmada preserva o estado, tornando a operação idempotente.

Este padrão faz parte dos 23 padrões do catálogo GoF.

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
