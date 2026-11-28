# Facade

Simplifica uma operação que depende de vários subsistemas. Balcao é a fachada que consulta o estoque, calcula cobrança e agenda entrega. O cliente pede um item em uma chamada.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Exemplos

O pedido do livro tem valor 30 e entrega agendada.

**Atenção.** A fachada deve orquestrar o fluxo. Mantenha as regras próprias nos respectivos colaboradores.

- [Código dos exemplos](Facade.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/facade/FacadeTest.java)

```bash
./mvnw -Dtest=FacadeTest test
```

## Exercício

Interrompa o fluxo se o item não estiver em estoque.

Resultado esperado. Pedir caderno entrega a mensagem de indisponibilidade e não agenda a entrega.

[Solução em `pedirItemAusente`](Facade.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/estruturais/facade/FacadeTest.java#L19)
