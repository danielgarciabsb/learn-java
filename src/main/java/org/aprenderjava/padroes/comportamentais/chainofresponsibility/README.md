# Chain of Responsibility

Encaminha uma solicitação por tratadores encadeados. Cada Tratador tenta responder. Se não for responsável, delega ao próximo. Uma cadeia de suporte contém etapas técnicas e financeiras.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Exemplos

Um pedido sobre acesso é respondido pelo suporte técnico.

**Atenção.** A ordem da cadeia define a precedência. Documente também o resultado quando nenhum elo trata a solicitação.

- [Código dos exemplos](ChainOfResponsibility.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/chainofresponsibility/ChainOfResponsibilityTest.java)

```bash
./mvnw -Dtest=ChainOfResponsibilityTest test
```

## Exercício

Acrescente o suporte financeiro depois do técnico e cubra solicitação sem dono.

Resultado esperado. fatura é tratada pelo financeiro e envio retorna sem atendimento.

[Solução em `resolverFatura`](ChainOfResponsibility.java#L23) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/chainofresponsibility/ChainOfResponsibilityTest.java#L19)
