# Observer

Notifica assinantes quando o publicador emite um evento. Boletim guarda observadores registrados e os chama com o tema. O assinante decide o que fazer ao receber uma publicação.

Este padrão faz parte dos 23 padrões do catálogo GoF.

## Para que serve

Use Observer quando uma mudança precisa avisar vários interessados de forma independente. Ao registrar a atualização de um produto, um publicador pode avisar o painel de estoque e o serviço de alertas. Cada assinante decide como reagir e pode cancelar sua inscrição.

## Como funciona

O publicador mantém um conjunto de inscrições e invoca cada observador por um contrato comum. O capítulo copia a lista de inscrições no início da publicação, protegendo essa passagem de alterações feitas durante uma notificação. O cancelamento retira aquela inscrição das publicações seguintes.

## Exemplos

Um observador recebe Java quando o boletim publica.

**Atenção.** Assinaturas que não são encerradas mantêm observadores referenciados. Este exemplo entrega eventos de forma síncrona.

- [Código dos exemplos](Observer.java)
- [Testes do capítulo](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/observer/ObserverTest.java)

```bash
./mvnw -Dtest=ObserverTest test
```

## Exercício

Cancele uma inscrição antes de publicar um segundo evento.

Resultado esperado. O assinante recebe Java, mas não recebe JVM após cancelar.

[Solução em `cancelarInscricao`](Observer.java#L31) · [Teste do exercício](../../../../../../../../src/test/java/org/aprenderjava/padroes/comportamentais/observer/ObserverTest.java#L21)
