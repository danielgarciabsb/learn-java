# Bridge

Separa a abstração de exibição do mecanismo de renderização. Cartao e CartaoDestacado compõem um Renderizador. O destaque altera o texto enquanto os renderizadores alteram seu formato.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Exemplos

O cartão simples usa renderização em texto, e o destacado combina com os dois renderizadores.

**Atenção.** Uma abstração que verifica tipos concretos do renderizador reintroduz o acoplamento.

- [Código dos exemplos](Bridge.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/bridge/BridgeTest.java)

```bash
./mvnw -Dtest=BridgeTest test
```

## Exercício

Combine o cartão destacado com um renderizador entre colchetes.

Resultado esperado. O resultado é [Destaque: Java].

[Solução em `renderizarDestacado`](Bridge.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/bridge/BridgeTest.java#L19)
