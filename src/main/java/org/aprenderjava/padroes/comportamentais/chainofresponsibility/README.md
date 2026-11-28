# Chain of Responsibility

Encaminha uma solicitação por tratadores encadeados. Cada Tratador tenta responder. Se não for responsável, delega ao próximo. Uma cadeia de suporte contém etapas técnicas e financeiras.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Chain of Responsibility quando várias etapas podem responder à mesma solicitação e você quer definir a ordem das tentativas. Um pedido de suporte pode passar por triagem automática, suporte técnico e atendimento humano até que alguém consiga resolvê-lo.

## Como funciona

Cada elo guarda a referência ao próximo e avalia se pode responder ao pedido recebido. Quando encontra uma correspondência, devolve sua resposta e encerra o encaminhamento. O último elo precisa definir o que acontece quando ninguém atende, e a ordem da cadeia determina a prioridade entre respostas possíveis.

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
