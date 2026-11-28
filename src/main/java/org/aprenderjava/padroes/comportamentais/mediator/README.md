# Mediator

Centraliza o protocolo de interação entre participantes. Um Participante conhece a Sala mediadora. A sala entrega recados a colegas registrados sem expor a lista de participantes ao remetente.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Mediator quando vários componentes precisam reagir uns aos outros e as regras dessa interação devem ficar em um ponto só. Num formulário de reserva, o mediador pode atualizar os horários ao selecionar uma data e habilitar o botão depois que todos os campos obrigatórios forem preenchidos.

## Como funciona

Os participantes enviam eventos ou solicitações ao mediador. Ele conhece quem participa e decide quais destinatários devem reagir. No capítulo, `Sala` controla a distribuição e exclui o remetente. Para mudar a regra de entrega, a alteração fica na sala e os participantes continuam chamando o mesmo método.

## Exemplos

Ana envia Java a Bia usando a sala.

**Atenção.** O mediador deve coordenar a interação. Evite concentrar nele regras que pertencem a cada participante.

- [Código dos exemplos](Mediator.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/mediator/MediatorTest.java)

```bash
./mvnw -Dtest=MediatorTest test
```

## Exercício

Envie a mensagem a todos da sala, exceto ao remetente, com três participantes.

Resultado esperado. O resultado contém zero mensagens no remetente e uma para cada destinatário.

[Solução em `enviarParaTurma`](Mediator.java#L30) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/mediator/MediatorTest.java#L21)
