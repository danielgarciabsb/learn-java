# Facade

Simplifica uma operação que depende de vários subsistemas. Balcao é a fachada que consulta o estoque, calcula cobrança e agenda entrega. O cliente pede um item em uma chamada.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Facade para esconder do chamador os detalhes de como vários subsistemas trabalham juntos. Uma tela pode chamar apenas `publicarRelatorio()`. A fachada sabe quais serviços geram o PDF, armazenam o arquivo e registram a publicação, e em que ordem chamá-los. Com isso, os serviços e a sequência podem evoluir sem mudar a tela, desde que o contrato de `publicarRelatorio()` seja preservado.

Os subsistemas podem continuar acessíveis para quem precisa de operações mais específicas.

## Como funciona

O método da fachada concentra o conhecimento da sequência e dos serviços que participam dela. No código, `Balcao.pedir()` verifica o estoque antes de solicitar a cobrança e o agendamento. Cada subsistema mantém suas próprias regras. O chamador depende do contrato de `pedir()`, incluindo a resposta para item indisponível.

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
